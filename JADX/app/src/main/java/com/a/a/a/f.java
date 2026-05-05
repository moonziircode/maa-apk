package com.a.a.a;

import com.google.firebase.perf.network.FirebasePerfHttpClient;
import java.io.IOException;
import java.net.URI;
import java.util.Map;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpDelete;
import org.apache.http.client.methods.HttpEntityEnclosingRequestBase;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpHead;
import org.apache.http.client.methods.HttpOptions;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpPut;
import org.apache.http.client.methods.HttpTrace;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.entity.ByteArrayEntity;
import org.apache.http.params.HttpConnectionParams;
import org.apache.http.params.HttpParams;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class f implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final HttpClient f3595a;

    protected void a(HttpUriRequest httpUriRequest) throws IOException {
    }

    public f(HttpClient httpClient) {
        this.f3595a = httpClient;
    }

    private static void a(HttpUriRequest httpUriRequest, Map<String, String> map) {
        for (String str : map.keySet()) {
            httpUriRequest.setHeader(str, map.get(str));
        }
    }

    @Override // com.a.a.a.i
    public HttpResponse b(com.a.a.n<?> nVar, Map<String, String> map) throws com.a.a.a, IOException {
        HttpUriRequest httpUriRequestA = a(nVar, map);
        a(httpUriRequestA, map);
        a(httpUriRequestA, nVar.getHeaders());
        a(httpUriRequestA);
        HttpParams params = httpUriRequestA.getParams();
        int timeoutMs = nVar.getTimeoutMs();
        HttpConnectionParams.setConnectionTimeout(params, 5000);
        HttpConnectionParams.setSoTimeout(params, timeoutMs);
        return FirebasePerfHttpClient.execute(this.f3595a, httpUriRequestA);
    }

    static HttpUriRequest a(com.a.a.n<?> nVar, Map<String, String> map) throws com.a.a.a {
        switch (nVar.getMethod()) {
            case -1:
                byte[] postBody = nVar.getPostBody();
                if (postBody != null) {
                    HttpPost httpPost = new HttpPost(nVar.getUrl());
                    httpPost.addHeader("Content-Type", nVar.getPostBodyContentType());
                    httpPost.setEntity(new ByteArrayEntity(postBody));
                    return httpPost;
                }
                return new HttpGet(nVar.getUrl());
            case 0:
                return new HttpGet(nVar.getUrl());
            case 1:
                HttpPost httpPost2 = new HttpPost(nVar.getUrl());
                httpPost2.addHeader("Content-Type", nVar.getBodyContentType());
                a(httpPost2, nVar);
                return httpPost2;
            case 2:
                HttpPut httpPut = new HttpPut(nVar.getUrl());
                httpPut.addHeader("Content-Type", nVar.getBodyContentType());
                a(httpPut, nVar);
                return httpPut;
            case 3:
                return new HttpDelete(nVar.getUrl());
            case 4:
                return new HttpHead(nVar.getUrl());
            case 5:
                return new HttpOptions(nVar.getUrl());
            case 6:
                return new HttpTrace(nVar.getUrl());
            case 7:
                a aVar = new a(nVar.getUrl());
                aVar.addHeader("Content-Type", nVar.getBodyContentType());
                a(aVar, nVar);
                return aVar;
            default:
                throw new IllegalStateException("Unknown request method.");
        }
    }

    private static void a(HttpEntityEnclosingRequestBase httpEntityEnclosingRequestBase, com.a.a.n<?> nVar) throws com.a.a.a {
        byte[] body = nVar.getBody();
        if (body != null) {
            httpEntityEnclosingRequestBase.setEntity(new ByteArrayEntity(body));
        }
    }

    public static final class a extends HttpEntityEnclosingRequestBase {
        @Override // org.apache.http.client.methods.HttpRequestBase, org.apache.http.client.methods.HttpUriRequest
        public String getMethod() {
            return "PATCH";
        }

        public a() {
        }

        public a(String str) {
            setURI(URI.create(str));
        }
    }
}
