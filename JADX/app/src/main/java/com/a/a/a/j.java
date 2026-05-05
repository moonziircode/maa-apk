package com.a.a.a;

import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.DataOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes.dex */
public class j extends com.a.a.a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f3600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SSLSocketFactory f3601b;

    public interface b extends p {
    }

    private static boolean a(int i, int i2) {
        return (i == 4 || (100 <= i2 && i2 < 200) || i2 == 204 || i2 == 304) ? false : true;
    }

    public j() {
        this(null);
    }

    public j(b bVar) {
        this(bVar, null);
    }

    public j(b bVar, SSLSocketFactory sSLSocketFactory) {
        this.f3600a = bVar;
        this.f3601b = sSLSocketFactory;
    }

    @Override // com.a.a.a.b
    public h a(com.a.a.n<?> nVar, Map<String, String> map) throws com.a.a.a, IOException {
        String url = nVar.getUrl();
        HashMap map2 = new HashMap();
        map2.putAll(map);
        map2.putAll(nVar.getHeaders());
        b bVar = this.f3600a;
        if (bVar != null) {
            String strA = bVar.a(url);
            if (strA == null) {
                throw new IOException("URL blocked by rewriter: " + url);
            }
            url = strA;
        }
        HttpURLConnection httpURLConnectionA = a(new URL(url), nVar);
        try {
            for (String str : map2.keySet()) {
                httpURLConnectionA.setRequestProperty(str, (String) map2.get(str));
            }
            a(httpURLConnectionA, nVar);
            int responseCode = httpURLConnectionA.getResponseCode();
            if (responseCode == -1) {
                throw new IOException("Could not retrieve response code from HttpUrlConnection.");
            }
            if (!a(nVar.getMethod(), responseCode)) {
                h hVar = new h(responseCode, a(httpURLConnectionA.getHeaderFields()));
                httpURLConnectionA.disconnect();
                return hVar;
            }
            return new h(responseCode, a(httpURLConnectionA.getHeaderFields()), httpURLConnectionA.getContentLength(), a(nVar, httpURLConnectionA));
        } catch (Throwable th) {
            if (0 == 0) {
                httpURLConnectionA.disconnect();
            }
            throw th;
        }
    }

    static List<com.a.a.g> a(Map<String, List<String>> map) {
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            if (entry.getKey() != null) {
                Iterator<String> it = entry.getValue().iterator();
                while (it.hasNext()) {
                    arrayList.add(new com.a.a.g(entry.getKey(), it.next()));
                }
            }
        }
        return arrayList;
    }

    static class a extends FilterInputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final HttpURLConnection f3602a;

        a(HttpURLConnection httpURLConnection) {
            super(j.b(httpURLConnection));
            this.f3602a = httpURLConnection;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            super.close();
            this.f3602a.disconnect();
        }
    }

    protected InputStream a(com.a.a.n<?> nVar, HttpURLConnection httpURLConnection) {
        return new a(httpURLConnection);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static InputStream b(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getInputStream();
        } catch (IOException unused) {
            return httpURLConnection.getErrorStream();
        }
    }

    protected HttpURLConnection a(URL url) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection()));
        httpURLConnection.setInstanceFollowRedirects(HttpURLConnection.getFollowRedirects());
        return httpURLConnection;
    }

    private HttpURLConnection a(URL url, com.a.a.n<?> nVar) throws IOException {
        SSLSocketFactory sSLSocketFactory;
        HttpURLConnection httpURLConnectionA = a(url);
        int timeoutMs = nVar.getTimeoutMs();
        httpURLConnectionA.setConnectTimeout(timeoutMs);
        httpURLConnectionA.setReadTimeout(timeoutMs);
        httpURLConnectionA.setUseCaches(false);
        httpURLConnectionA.setDoInput(true);
        if ("https".equals(url.getProtocol()) && (sSLSocketFactory = this.f3601b) != null) {
            ((HttpsURLConnection) httpURLConnectionA).setSSLSocketFactory(sSLSocketFactory);
        }
        return httpURLConnectionA;
    }

    void a(HttpURLConnection httpURLConnection, com.a.a.n<?> nVar) throws com.a.a.a, IOException {
        switch (nVar.getMethod()) {
            case -1:
                byte[] postBody = nVar.getPostBody();
                if (postBody != null) {
                    httpURLConnection.setRequestMethod("POST");
                    a(httpURLConnection, nVar, postBody);
                    return;
                }
                return;
            case 0:
                httpURLConnection.setRequestMethod("GET");
                return;
            case 1:
                httpURLConnection.setRequestMethod("POST");
                b(httpURLConnection, nVar);
                return;
            case 2:
                httpURLConnection.setRequestMethod("PUT");
                b(httpURLConnection, nVar);
                return;
            case 3:
                httpURLConnection.setRequestMethod("DELETE");
                return;
            case 4:
                httpURLConnection.setRequestMethod("HEAD");
                return;
            case 5:
                httpURLConnection.setRequestMethod("OPTIONS");
                return;
            case 6:
                httpURLConnection.setRequestMethod("TRACE");
                return;
            case 7:
                httpURLConnection.setRequestMethod("PATCH");
                b(httpURLConnection, nVar);
                return;
            default:
                throw new IllegalStateException("Unknown method type.");
        }
    }

    private void b(HttpURLConnection httpURLConnection, com.a.a.n<?> nVar) throws com.a.a.a, IOException {
        byte[] body = nVar.getBody();
        if (body != null) {
            a(httpURLConnection, nVar, body);
        }
    }

    private void a(HttpURLConnection httpURLConnection, com.a.a.n<?> nVar, byte[] bArr) throws IOException {
        httpURLConnection.setDoOutput(true);
        if (!httpURLConnection.getRequestProperties().containsKey("Content-Type")) {
            httpURLConnection.setRequestProperty("Content-Type", nVar.getBodyContentType());
        }
        DataOutputStream dataOutputStream = new DataOutputStream(a(nVar, httpURLConnection, bArr.length));
        dataOutputStream.write(bArr);
        dataOutputStream.close();
    }

    protected OutputStream a(com.a.a.n<?> nVar, HttpURLConnection httpURLConnection, int i) throws IOException {
        return httpURLConnection.getOutputStream();
    }
}
