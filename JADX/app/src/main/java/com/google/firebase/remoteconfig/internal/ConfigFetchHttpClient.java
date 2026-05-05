package com.google.firebase.remoteconfig.internal;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Log;
import com.google.android.gms.common.util.k;
import com.google.firebase.remoteconfig.internal.b;
import com.google.firebase.remoteconfig.internal.c;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class ConfigFetchHttpClient {
    private static final Pattern h = Pattern.compile("^[^:]+:([0-9]+):(android|ios|web):([0-9a-f]+)");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f10565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f10566b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f10567c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f10568d;
    private final String e;
    private final long f;
    private final long g;

    public ConfigFetchHttpClient(Context context, String str, String str2, String str3, long j, long j2) {
        this.f10565a = context;
        this.f10566b = str;
        this.f10567c = str2;
        this.f10568d = a(str);
        this.e = str3;
        this.f = j;
        this.g = j2;
    }

    private static String a(String str) {
        Matcher matcher = h.matcher(str);
        if (matcher.matches()) {
            return matcher.group(1);
        }
        return null;
    }

    HttpURLConnection a() throws com.google.firebase.remoteconfig.c {
        try {
            return (HttpURLConnection) new URL(a(this.f10568d, this.e)).openConnection();
        } catch (IOException e) {
            throw new com.google.firebase.remoteconfig.c(e.getMessage());
        }
    }

    c.a fetch(HttpURLConnection httpURLConnection, String str, String str2, Map<String, String> map, String str3, Map<String, String> map2, Date date) throws com.google.firebase.remoteconfig.c {
        a(httpURLConnection, str3, str2, map2);
        try {
            try {
                a(httpURLConnection, a(str, str2, map).toString().getBytes("utf-8"));
                httpURLConnection.connect();
                int responseCode = httpURLConnection.getResponseCode();
                if (responseCode != 200) {
                    throw new com.google.firebase.remoteconfig.f(responseCode, httpURLConnection.getResponseMessage());
                }
                String headerField = httpURLConnection.getHeaderField("ETag");
                JSONObject jSONObjectA = a(httpURLConnection);
                try {
                    httpURLConnection.getInputStream().close();
                } catch (IOException unused) {
                }
                if (!a(jSONObjectA)) {
                    return c.a.a(date);
                }
                return c.a.a(a(jSONObjectA, date), headerField);
            } catch (IOException | JSONException e) {
                throw new com.google.firebase.remoteconfig.b("The client had an error while calling the backend!", e);
            }
        } finally {
            httpURLConnection.disconnect();
            try {
                httpURLConnection.getInputStream().close();
            } catch (IOException unused2) {
            }
        }
    }

    private void a(HttpURLConnection httpURLConnection, String str, String str2, Map<String, String> map) {
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setConnectTimeout((int) TimeUnit.SECONDS.toMillis(this.f));
        httpURLConnection.setReadTimeout((int) TimeUnit.SECONDS.toMillis(this.g));
        httpURLConnection.setRequestProperty("If-None-Match", str);
        a(httpURLConnection, str2);
        a(httpURLConnection, map);
    }

    private String a(String str, String str2) {
        return String.format("https://firebaseremoteconfig.googleapis.com/v1/projects/%s/namespaces/%s:fetch", str, str2);
    }

    private void a(HttpURLConnection httpURLConnection, String str) {
        httpURLConnection.setRequestProperty("X-Goog-Api-Key", this.f10567c);
        httpURLConnection.setRequestProperty("X-Android-Package", this.f10565a.getPackageName());
        httpURLConnection.setRequestProperty("X-Android-Cert", b());
        httpURLConnection.setRequestProperty("X-Google-GFE-Can-Retry", "yes");
        httpURLConnection.setRequestProperty("X-Goog-Firebase-Installations-Auth", str);
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept", "application/json");
    }

    private void a(HttpURLConnection httpURLConnection, Map<String, String> map) {
        for (Map.Entry<String, String> entry : map.entrySet()) {
            httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
        }
    }

    private String b() {
        try {
            Context context = this.f10565a;
            byte[] bArrA = com.google.android.gms.common.util.a.a(context, context.getPackageName());
            if (bArrA == null) {
                Log.e("FirebaseRemoteConfig", "Could not get fingerprint hash for package: " + this.f10565a.getPackageName());
                return null;
            }
            return k.a(bArrA, false);
        } catch (PackageManager.NameNotFoundException e) {
            Log.e("FirebaseRemoteConfig", "No such package: " + this.f10565a.getPackageName(), e);
            return null;
        }
    }

    private JSONObject a(String str, String str2, Map<String, String> map) throws com.google.firebase.remoteconfig.b {
        String string;
        HashMap map2 = new HashMap();
        if (str == null) {
            throw new com.google.firebase.remoteconfig.b("Fetch failed: Firebase installation id is null.");
        }
        map2.put("appInstanceId", str);
        map2.put("appInstanceIdToken", str2);
        map2.put("appId", this.f10566b);
        Locale locale = this.f10565a.getResources().getConfiguration().locale;
        map2.put("countryCode", locale.getCountry());
        if (Build.VERSION.SDK_INT >= 21) {
            string = locale.toLanguageTag();
        } else {
            string = locale.toString();
        }
        map2.put("languageCode", string);
        map2.put("platformVersion", Integer.toString(Build.VERSION.SDK_INT));
        map2.put("timeZone", TimeZone.getDefault().getID());
        try {
            PackageInfo packageInfo = this.f10565a.getPackageManager().getPackageInfo(this.f10565a.getPackageName(), 0);
            if (packageInfo != null) {
                map2.put("appVersion", packageInfo.versionName);
                map2.put("appBuild", Long.toString(androidx.core.content.a.a.a(packageInfo)));
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        map2.put("packageName", this.f10565a.getPackageName());
        map2.put("sdkVersion", "21.0.1");
        map2.put("analyticsUserProperties", new JSONObject(map));
        return new JSONObject(map2);
    }

    private void a(HttpURLConnection httpURLConnection, byte[] bArr) throws IOException {
        httpURLConnection.setFixedLengthStreamingMode(bArr.length);
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
        bufferedOutputStream.write(bArr);
        bufferedOutputStream.flush();
        bufferedOutputStream.close();
    }

    private JSONObject a(URLConnection uRLConnection) throws JSONException, IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(uRLConnection.getInputStream(), "utf-8"));
        StringBuilder sb = new StringBuilder();
        while (true) {
            int i = bufferedReader.read();
            if (i != -1) {
                sb.append((char) i);
            } else {
                return new JSONObject(sb.toString());
            }
        }
    }

    private boolean a(JSONObject jSONObject) {
        try {
            return !jSONObject.get("state").equals("NO_CHANGE");
        } catch (JSONException unused) {
            return true;
        }
    }

    private static b a(JSONObject jSONObject, Date date) throws com.google.firebase.remoteconfig.b {
        JSONObject jSONObject2;
        JSONArray jSONArray;
        try {
            b.a aVarA = b.e().a(date);
            JSONObject jSONObject3 = null;
            try {
                jSONObject2 = jSONObject.getJSONObject("entries");
            } catch (JSONException unused) {
                jSONObject2 = null;
            }
            if (jSONObject2 != null) {
                aVarA.a(jSONObject2);
            }
            try {
                jSONArray = jSONObject.getJSONArray("experimentDescriptions");
            } catch (JSONException unused2) {
                jSONArray = null;
            }
            if (jSONArray != null) {
                aVarA.a(jSONArray);
            }
            try {
                jSONObject3 = jSONObject.getJSONObject("personalizationMetadata");
            } catch (JSONException unused3) {
            }
            if (jSONObject3 != null) {
                aVarA.b(jSONObject3);
            }
            return aVarA.a();
        } catch (JSONException e) {
            throw new com.google.firebase.remoteconfig.b("Fetch failed: fetch response could not be parsed.", e);
        }
    }
}
