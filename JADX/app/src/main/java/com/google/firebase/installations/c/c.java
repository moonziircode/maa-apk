package com.google.firebase.installations.c;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.TrafficStats;
import android.text.TextUtils;
import android.util.JsonReader;
import android.util.Log;
import com.google.android.gms.common.internal.q;
import com.google.android.gms.common.util.k;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import com.google.firebase.d.c;
import com.google.firebase.g.g;
import com.google.firebase.installations.c.d;
import com.google.firebase.installations.c.f;
import com.google.firebase.installations.e;
import com.karumi.dexter.BuildConfig;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.util.regex.Pattern;
import java.util.zip.GZIPOutputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f10152a = Pattern.compile("[0-9]+s");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Charset f10153b = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f10154c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.firebase.e.b<g> f10155d;
    private final com.google.firebase.e.b<com.google.firebase.d.c> e;
    private final e f = new e();

    private static boolean a(int i) {
        return i >= 200 && i < 300;
    }

    public c(Context context, com.google.firebase.e.b<g> bVar, com.google.firebase.e.b<com.google.firebase.d.c> bVar2) {
        this.f10154c = context;
        this.f10155d = bVar;
        this.e = bVar2;
    }

    public d a(String str, String str2, String str3, String str4, String str5) throws com.google.firebase.installations.e {
        int responseCode;
        d dVarB;
        if (!this.f.a()) {
            throw new com.google.firebase.installations.e("Firebase Installations Service is unavailable. Please try again later.", e.a.UNAVAILABLE);
        }
        URL urlB = b(String.format("projects/%s/installations", str3));
        for (int i = 0; i <= 1; i++) {
            TrafficStats.setThreadStatsTag(32769);
            HttpURLConnection httpURLConnectionA = a(urlB, str);
            try {
                try {
                    httpURLConnectionA.setRequestMethod("POST");
                    httpURLConnectionA.setDoOutput(true);
                    if (str5 != null) {
                        httpURLConnectionA.addRequestProperty("x-goog-fis-android-iid-migration-auth", str5);
                    }
                    a(httpURLConnectionA, str2, str4);
                    responseCode = httpURLConnectionA.getResponseCode();
                    this.f.a(responseCode);
                } finally {
                    httpURLConnectionA.disconnect();
                    TrafficStats.clearThreadStatsTag();
                }
            } catch (IOException | AssertionError unused) {
            }
            if (a(responseCode)) {
                dVarB = b(httpURLConnectionA);
            } else {
                a(httpURLConnectionA, str4, str, str3);
                if (responseCode == 429) {
                    throw new com.google.firebase.installations.e("Firebase servers have received too many requests from this client in a short period of time. Please try again later.", e.a.TOO_MANY_REQUESTS);
                }
                if (responseCode < 500 || responseCode >= 600) {
                    b();
                    dVarB = d.f().a(d.b.BAD_CONFIG).a();
                } else {
                    httpURLConnectionA.disconnect();
                    TrafficStats.clearThreadStatsTag();
                }
            }
            return dVarB;
        }
        throw new com.google.firebase.installations.e("Firebase Installations Service is unavailable. Please try again later.", e.a.UNAVAILABLE);
    }

    private void a(HttpURLConnection httpURLConnection, String str, String str2) throws IOException {
        a(httpURLConnection, a(a(str, str2)));
    }

    private static byte[] a(JSONObject jSONObject) throws IOException {
        return jSONObject.toString().getBytes("UTF-8");
    }

    private static void a(URLConnection uRLConnection, byte[] bArr) throws IOException {
        OutputStream outputStream = uRLConnection.getOutputStream();
        if (outputStream == null) {
            throw new IOException("Cannot send request to FIS servers. No OutputStream available.");
        }
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
        try {
            gZIPOutputStream.write(bArr);
        } finally {
            try {
                gZIPOutputStream.close();
                outputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    private static JSONObject a(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("fid", str);
            jSONObject.put("appId", str2);
            jSONObject.put("authVersion", "FIS_v2");
            jSONObject.put("sdkVersion", "a:17.0.0");
            return jSONObject;
        } catch (JSONException e) {
            throw new IllegalStateException(e);
        }
    }

    private void a(HttpURLConnection httpURLConnection) throws IOException {
        a(httpURLConnection, a(a()));
    }

    private static JSONObject a() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("sdkVersion", "a:17.0.0");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("installation", jSONObject);
            return jSONObject2;
        } catch (JSONException e) {
            throw new IllegalStateException(e);
        }
    }

    private URL b(String str) throws com.google.firebase.installations.e {
        try {
            return new URL(String.format("https://%s/%s/%s", "firebaseinstallations.googleapis.com", "v1", str));
        } catch (MalformedURLException e) {
            throw new com.google.firebase.installations.e(e.getMessage(), e.a.UNAVAILABLE);
        }
    }

    public f a(String str, String str2, String str3, String str4) throws com.google.firebase.installations.e {
        int responseCode;
        f fVarC;
        if (!this.f.a()) {
            throw new com.google.firebase.installations.e("Firebase Installations Service is unavailable. Please try again later.", e.a.UNAVAILABLE);
        }
        URL urlB = b(String.format("projects/%s/installations/%s/authTokens:generate", str3, str2));
        for (int i = 0; i <= 1; i++) {
            TrafficStats.setThreadStatsTag(32771);
            HttpURLConnection httpURLConnectionA = a(urlB, str);
            try {
                try {
                    httpURLConnectionA.setRequestMethod("POST");
                    httpURLConnectionA.addRequestProperty("Authorization", "FIS_v2 " + str4);
                    httpURLConnectionA.setDoOutput(true);
                    a(httpURLConnectionA);
                    responseCode = httpURLConnectionA.getResponseCode();
                    this.f.a(responseCode);
                } catch (IOException | AssertionError unused) {
                }
                if (a(responseCode)) {
                    fVarC = c(httpURLConnectionA);
                } else {
                    a(httpURLConnectionA, (String) null, str, str3);
                    if (responseCode == 401 || responseCode == 404) {
                        fVarC = f.d().a(f.b.AUTH_ERROR).a();
                    } else {
                        if (responseCode == 429) {
                            throw new com.google.firebase.installations.e("Firebase servers have received too many requests from this client in a short period of time. Please try again later.", e.a.TOO_MANY_REQUESTS);
                        }
                        if (responseCode < 500 || responseCode >= 600) {
                            b();
                            fVarC = f.d().a(f.b.BAD_CONFIG).a();
                        } else {
                            httpURLConnectionA.disconnect();
                            TrafficStats.clearThreadStatsTag();
                        }
                    }
                }
                return fVarC;
            } finally {
                httpURLConnectionA.disconnect();
                TrafficStats.clearThreadStatsTag();
            }
        }
        throw new com.google.firebase.installations.e("Firebase Installations Service is unavailable. Please try again later.", e.a.UNAVAILABLE);
    }

    private static void b() {
        Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
    }

    private HttpURLConnection a(URL url, String str) throws com.google.firebase.installations.e {
        c.a aVarA;
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            httpURLConnection.setConnectTimeout(ModuleDescriptor.MODULE_VERSION);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setReadTimeout(ModuleDescriptor.MODULE_VERSION);
            httpURLConnection.addRequestProperty("Content-Type", "application/json");
            httpURLConnection.addRequestProperty("Accept", "application/json");
            httpURLConnection.addRequestProperty("Content-Encoding", "gzip");
            httpURLConnection.addRequestProperty("Cache-Control", "no-cache");
            httpURLConnection.addRequestProperty("X-Android-Package", this.f10154c.getPackageName());
            if (this.e.get() != null && this.f10155d.get() != null && (aVarA = this.e.get().a("fire-installations-id")) != c.a.NONE) {
                httpURLConnection.addRequestProperty("x-firebase-client", this.f10155d.get().a());
                httpURLConnection.addRequestProperty("x-firebase-client-log-type", Integer.toString(aVarA.a()));
            }
            httpURLConnection.addRequestProperty("X-Android-Cert", c());
            httpURLConnection.addRequestProperty("x-goog-api-key", str);
            return httpURLConnection;
        } catch (IOException unused) {
            throw new com.google.firebase.installations.e("Firebase Installations Service is unavailable. Please try again later.", e.a.UNAVAILABLE);
        }
    }

    private d b(HttpURLConnection httpURLConnection) throws IOException, AssertionError {
        InputStream inputStream = httpURLConnection.getInputStream();
        JsonReader jsonReader = new JsonReader(new InputStreamReader(inputStream, f10153b));
        f.a aVarD = f.d();
        d.a aVarF = d.f();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if (strNextName.equals("name")) {
                aVarF.a(jsonReader.nextString());
            } else if (strNextName.equals("fid")) {
                aVarF.b(jsonReader.nextString());
            } else if (strNextName.equals("refreshToken")) {
                aVarF.c(jsonReader.nextString());
            } else if (strNextName.equals("authToken")) {
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String strNextName2 = jsonReader.nextName();
                    if (strNextName2.equals("token")) {
                        aVarD.a(jsonReader.nextString());
                    } else if (strNextName2.equals("expiresIn")) {
                        aVarD.a(a(jsonReader.nextString()));
                    } else {
                        jsonReader.skipValue();
                    }
                }
                aVarF.a(aVarD.a());
                jsonReader.endObject();
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        jsonReader.close();
        inputStream.close();
        return aVarF.a(d.b.OK).a();
    }

    private f c(HttpURLConnection httpURLConnection) throws IOException, AssertionError {
        InputStream inputStream = httpURLConnection.getInputStream();
        JsonReader jsonReader = new JsonReader(new InputStreamReader(inputStream, f10153b));
        f.a aVarD = f.d();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if (strNextName.equals("token")) {
                aVarD.a(jsonReader.nextString());
            } else if (strNextName.equals("expiresIn")) {
                aVarD.a(a(jsonReader.nextString()));
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        jsonReader.close();
        inputStream.close();
        return aVarD.a(f.b.OK).a();
    }

    private String c() {
        try {
            Context context = this.f10154c;
            byte[] bArrA = com.google.android.gms.common.util.a.a(context, context.getPackageName());
            if (bArrA == null) {
                Log.e("ContentValues", "Could not get fingerprint hash for package: " + this.f10154c.getPackageName());
                return null;
            }
            return k.a(bArrA, false);
        } catch (PackageManager.NameNotFoundException e) {
            Log.e("ContentValues", "No such package: " + this.f10154c.getPackageName(), e);
            return null;
        }
    }

    static long a(String str) {
        q.b(f10152a.matcher(str).matches(), "Invalid Expiration Timestamp.");
        if (str == null || str.length() == 0) {
            return 0L;
        }
        return Long.parseLong(str.substring(0, str.length() - 1));
    }

    private static void a(HttpURLConnection httpURLConnection, String str, String str2, String str3) {
        String strD = d(httpURLConnection);
        if (TextUtils.isEmpty(strD)) {
            return;
        }
        Log.w("Firebase-Installations", strD);
        Log.w("Firebase-Installations", a(str, str2, str3));
    }

    private static String a(String str, String str2, String str3) {
        String str4;
        Object[] objArr = new Object[3];
        objArr[0] = str2;
        objArr[1] = str3;
        if (TextUtils.isEmpty(str)) {
            str4 = BuildConfig.FLAVOR;
        } else {
            str4 = ", " + str;
        }
        objArr[2] = str4;
        return String.format("Firebase options used while communicating with Firebase server APIs: %s, %s%s", objArr);
    }

    private static String d(HttpURLConnection httpURLConnection) {
        StringBuilder sb;
        InputStream errorStream = httpURLConnection.getErrorStream();
        if (errorStream == null) {
            return null;
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(errorStream, f10153b));
        try {
            try {
                sb = new StringBuilder();
            } catch (IOException unused) {
                bufferedReader.close();
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (IOException unused2) {
                }
                throw th;
            }
        } catch (IOException unused3) {
        }
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                break;
            }
            sb.append(line);
            sb.append('\n');
            return null;
        }
        String str = String.format("Error when communicating with the Firebase Installations server API. HTTP response: [%d %s: %s]", Integer.valueOf(httpURLConnection.getResponseCode()), httpURLConnection.getResponseMessage(), sb);
        try {
            bufferedReader.close();
        } catch (IOException unused4) {
        }
        return str;
    }
}
