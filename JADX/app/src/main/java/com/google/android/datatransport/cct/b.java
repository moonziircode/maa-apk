package com.google.android.datatransport.cct;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.google.android.datatransport.cct.a.j;
import com.google.android.datatransport.cct.a.k;
import com.google.android.datatransport.cct.a.l;
import com.google.android.datatransport.cct.a.m;
import com.google.android.datatransport.cct.a.n;
import com.google.android.datatransport.cct.a.o;
import com.google.android.datatransport.cct.a.p;
import com.google.android.datatransport.cct.b;
import com.google.android.datatransport.runtime.backends.f;
import com.google.android.datatransport.runtime.backends.m;
import com.google.android.datatransport.runtime.g;
import com.google.android.datatransport.runtime.h;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes.dex */
final class b implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final URL f4677a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.b.a f4678b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ConnectivityManager f4679c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Context f4680d;
    private final com.google.android.datatransport.runtime.e.a e;
    private final com.google.android.datatransport.runtime.e.a f;
    private final int g;

    private static URL a(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException("Invalid url: " + str, e);
        }
    }

    b(Context context, com.google.android.datatransport.runtime.e.a aVar, com.google.android.datatransport.runtime.e.a aVar2, int i) {
        this.f4678b = j.b();
        this.f4680d = context;
        this.f4679c = (ConnectivityManager) context.getSystemService("connectivity");
        this.f4677a = a(com.google.android.datatransport.cct.a.f4602a);
        this.e = aVar2;
        this.f = aVar;
        this.g = i;
    }

    b(Context context, com.google.android.datatransport.runtime.e.a aVar, com.google.android.datatransport.runtime.e.a aVar2) {
        this(context, aVar, aVar2, 40000);
    }

    private static TelephonyManager a(Context context) {
        return (TelephonyManager) context.getSystemService("phone");
    }

    private static int b(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            com.google.android.datatransport.runtime.b.a.a("CctTransportBackend", "Unable to find version code for package", (Throwable) e);
            return -1;
        }
    }

    @Override // com.google.android.datatransport.runtime.backends.m
    public h a(h hVar) {
        NetworkInfo activeNetworkInfo = this.f4679c.getActiveNetworkInfo();
        return hVar.h().a("sdk-version", Build.VERSION.SDK_INT).a("model", Build.MODEL).a("hardware", Build.HARDWARE).a("device", Build.DEVICE).a("product", Build.PRODUCT).a("os-uild", Build.ID).a("manufacturer", Build.MANUFACTURER).a("fingerprint", Build.FINGERPRINT).a("tz-offset", a()).a("net-type", a(activeNetworkInfo)).a("mobile-subtype", b(activeNetworkInfo)).a("country", Locale.getDefault().getCountry()).a("locale", Locale.getDefault().getLanguage()).a("mcc_mnc", a(this.f4680d).getSimOperator()).a("application_build", Integer.toString(b(this.f4680d))).b();
    }

    private static int a(NetworkInfo networkInfo) {
        if (networkInfo == null) {
            return o.c.NONE.a();
        }
        return networkInfo.getType();
    }

    private static int b(NetworkInfo networkInfo) {
        if (networkInfo == null) {
            return o.b.UNKNOWN_MOBILE_SUBTYPE.a();
        }
        int subtype = networkInfo.getSubtype();
        if (subtype == -1) {
            return o.b.COMBINED.a();
        }
        if (o.b.a(subtype) != null) {
            return subtype;
        }
        return 0;
    }

    private j b(f fVar) {
        l.a aVarA;
        HashMap map = new HashMap();
        for (h hVar : fVar.a()) {
            String strA = hVar.a();
            if (!map.containsKey(strA)) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(hVar);
                map.put(strA, arrayList);
            } else {
                ((List) map.get(strA)).add(hVar);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            h hVar2 = (h) ((List) entry.getValue()).get(0);
            m.a aVarA2 = com.google.android.datatransport.cct.a.m.h().a(p.DEFAULT).a(this.f.a()).b(this.e.a()).a(k.c().a(k.b.ANDROID_FIREBASE).a(com.google.android.datatransport.cct.a.a.m().a(Integer.valueOf(hVar2.a("sdk-version"))).a(hVar2.c("model")).b(hVar2.c("hardware")).c(hVar2.c("device")).d(hVar2.c("product")).e(hVar2.c("os-uild")).f(hVar2.c("manufacturer")).g(hVar2.c("fingerprint")).h(hVar2.c("country")).i(hVar2.c("locale")).j(hVar2.c("mcc_mnc")).k(hVar2.c("application_build")).a()).a());
            try {
                aVarA2.a(Integer.parseInt((String) entry.getKey()));
            } catch (NumberFormatException unused) {
                aVarA2.b((String) entry.getKey());
            }
            ArrayList arrayList3 = new ArrayList();
            for (h hVar3 : (List) entry.getValue()) {
                g gVarC = hVar3.c();
                com.google.android.datatransport.b bVarA = gVarC.a();
                if (bVarA.equals(com.google.android.datatransport.b.a("proto"))) {
                    aVarA = l.a(gVarC.b());
                } else if (bVarA.equals(com.google.android.datatransport.b.a("json"))) {
                    aVarA = l.a(new String(gVarC.b(), Charset.forName("UTF-8")));
                } else {
                    com.google.android.datatransport.runtime.b.a.b("CctTransportBackend", "Received event of unsupported encoding %s. Skipping...", bVarA);
                }
                aVarA.a(hVar3.d()).b(hVar3.e()).c(hVar3.b("tz-offset")).a(o.c().a(o.c.a(hVar3.a("net-type"))).a(o.b.a(hVar3.a("mobile-subtype"))).a());
                if (hVar3.b() != null) {
                    aVarA.a(hVar3.b());
                }
                arrayList3.add(aVarA.a());
            }
            aVarA2.a(arrayList3);
            arrayList2.add(aVarA2.a());
        }
        return j.a(arrayList2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C0118b a(a aVar) throws IOException {
        com.google.android.datatransport.runtime.b.a.a("CctTransportBackend", "Making request to: %s", aVar.f4681a);
        HttpURLConnection httpURLConnection = (HttpURLConnection) aVar.f4681a.openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(this.g);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("User-Agent", String.format("datatransport/%s android/", "3.0.0"));
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        if (aVar.f4683c != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", aVar.f4683c);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    this.f4678b.a(aVar.f4682b, new BufferedWriter(new OutputStreamWriter(gZIPOutputStream)));
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    com.google.android.datatransport.runtime.b.a.a("CctTransportBackend", "Status Code: " + responseCode);
                    com.google.android.datatransport.runtime.b.a.a("CctTransportBackend", "Content-Type: " + httpURLConnection.getHeaderField("Content-Type"));
                    com.google.android.datatransport.runtime.b.a.a("CctTransportBackend", "Content-Encoding: " + httpURLConnection.getHeaderField("Content-Encoding"));
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new C0118b(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
                    }
                    if (responseCode != 200) {
                        return new C0118b(responseCode, null, 0L);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream inputStreamA = a(inputStream, httpURLConnection.getHeaderField("Content-Encoding"));
                        try {
                            C0118b c0118b = new C0118b(responseCode, null, n.a(new BufferedReader(new InputStreamReader(inputStreamA))).a());
                            if (inputStreamA != null) {
                                inputStreamA.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return c0118b;
                        } finally {
                        }
                    } catch (Throwable th) {
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                } finally {
                }
            } catch (Throwable th3) {
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                }
                throw th3;
            }
        } catch (com.google.firebase.b.c e) {
            e = e;
            com.google.android.datatransport.runtime.b.a.a("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new C0118b(400, null, 0L);
        } catch (ConnectException e2) {
            e = e2;
            com.google.android.datatransport.runtime.b.a.a("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new C0118b(500, null, 0L);
        } catch (UnknownHostException e3) {
            e = e3;
            com.google.android.datatransport.runtime.b.a.a("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new C0118b(500, null, 0L);
        } catch (IOException e4) {
            e = e4;
            com.google.android.datatransport.runtime.b.a.a("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new C0118b(400, null, 0L);
        }
    }

    private static InputStream a(InputStream inputStream, String str) throws IOException {
        return "gzip".equals(str) ? new GZIPInputStream(inputStream) : inputStream;
    }

    @Override // com.google.android.datatransport.runtime.backends.m
    public com.google.android.datatransport.runtime.backends.g a(f fVar) {
        j jVarB = b(fVar);
        URL urlA = this.f4677a;
        if (fVar.b() != null) {
            try {
                com.google.android.datatransport.cct.a aVarA = com.google.android.datatransport.cct.a.a(fVar.b());
                strD = aVarA.d() != null ? aVarA.d() : null;
                if (aVarA.e() != null) {
                    urlA = a(aVarA.e());
                }
            } catch (IllegalArgumentException unused) {
                return com.google.android.datatransport.runtime.backends.g.d();
            }
        }
        try {
            C0118b c0118b = (C0118b) com.google.android.datatransport.runtime.c.b.a(5, new a(urlA, jVarB, strD), new com.google.android.datatransport.runtime.c.a() { // from class: com.google.android.datatransport.cct.-$$Lambda$b$ePYcSkM0KQMiBX4N85-H5amd9bA
                @Override // com.google.android.datatransport.runtime.c.a
                public final Object apply(Object obj) {
                    return this.f$0.a((b.a) obj);
                }
            }, new com.google.android.datatransport.runtime.c.c() { // from class: com.google.android.datatransport.cct.-$$Lambda$b$jbdA9absD5N-J24UEPKQbokVUPY
                @Override // com.google.android.datatransport.runtime.c.c
                public final Object shouldRetry(Object obj, Object obj2) {
                    return b.a((b.a) obj, (b.C0118b) obj2);
                }
            });
            if (c0118b.f4684a == 200) {
                return com.google.android.datatransport.runtime.backends.g.a(c0118b.f4686c);
            }
            if (c0118b.f4684a < 500 && c0118b.f4684a != 404) {
                return com.google.android.datatransport.runtime.backends.g.d();
            }
            return com.google.android.datatransport.runtime.backends.g.c();
        } catch (IOException e) {
            com.google.android.datatransport.runtime.b.a.a("CctTransportBackend", "Could not make request to the backend", (Throwable) e);
            return com.google.android.datatransport.runtime.backends.g.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ a a(a aVar, C0118b c0118b) {
        if (c0118b.f4685b == null) {
            return null;
        }
        com.google.android.datatransport.runtime.b.a.a("CctTransportBackend", "Following redirect to: %s", c0118b.f4685b);
        return aVar.a(c0118b.f4685b);
    }

    static long a() {
        Calendar.getInstance();
        return TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / com.a.a.a.k.DEFAULT_IMAGE_TIMEOUT_MS;
    }

    /* JADX INFO: renamed from: com.google.android.datatransport.cct.b$b, reason: collision with other inner class name */
    static final class C0118b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f4684a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final URL f4685b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final long f4686c;

        C0118b(int i, URL url, long j) {
            this.f4684a = i;
            this.f4685b = url;
            this.f4686c = j;
        }
    }

    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final URL f4681a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final j f4682b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final String f4683c;

        a(URL url, j jVar, String str) {
            this.f4681a = url;
            this.f4682b = jVar;
            this.f4683c = str;
        }

        a a(URL url) {
            return new a(url, this.f4682b, this.f4683c);
        }
    }
}
