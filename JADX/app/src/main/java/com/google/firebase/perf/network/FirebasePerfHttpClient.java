package com.google.firebase.perf.network;

import java.io.IOException;
import org.apache.http.HttpHost;
import org.apache.http.HttpMessage;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.ResponseHandler;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.protocol.HttpContext;

/* JADX INFO: loaded from: classes2.dex */
public class FirebasePerfHttpClient {
    private FirebasePerfHttpClient() {
    }

    public static HttpResponse execute(HttpClient httpClient, HttpUriRequest httpUriRequest) throws IOException {
        return a(httpClient, httpUriRequest, new com.google.firebase.perf.e.g(), com.google.firebase.perf.d.d.a());
    }

    public static HttpResponse execute(HttpClient httpClient, HttpUriRequest httpUriRequest, HttpContext httpContext) throws IOException {
        return a(httpClient, httpUriRequest, httpContext, new com.google.firebase.perf.e.g(), com.google.firebase.perf.d.d.a());
    }

    public static <T> T execute(HttpClient httpClient, HttpUriRequest httpUriRequest, ResponseHandler<T> responseHandler) throws IOException {
        return (T) a(httpClient, httpUriRequest, responseHandler, new com.google.firebase.perf.e.g(), com.google.firebase.perf.d.d.a());
    }

    public static <T> T execute(HttpClient httpClient, HttpUriRequest httpUriRequest, ResponseHandler<T> responseHandler, HttpContext httpContext) throws IOException {
        return (T) a(httpClient, httpUriRequest, responseHandler, httpContext, new com.google.firebase.perf.e.g(), com.google.firebase.perf.d.d.a());
    }

    public static HttpResponse execute(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest) throws IOException {
        return a(httpClient, httpHost, httpRequest, new com.google.firebase.perf.e.g(), com.google.firebase.perf.d.d.a());
    }

    public static HttpResponse execute(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, HttpContext httpContext) throws IOException {
        return a(httpClient, httpHost, httpRequest, httpContext, new com.google.firebase.perf.e.g(), com.google.firebase.perf.d.d.a());
    }

    public static <T> T execute(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, ResponseHandler<? extends T> responseHandler) throws IOException {
        return (T) a(httpClient, httpHost, httpRequest, responseHandler, new com.google.firebase.perf.e.g(), com.google.firebase.perf.d.d.a());
    }

    public static <T> T execute(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, ResponseHandler<? extends T> responseHandler, HttpContext httpContext) throws IOException {
        return (T) a(httpClient, httpHost, httpRequest, responseHandler, httpContext, new com.google.firebase.perf.e.g(), com.google.firebase.perf.d.d.a());
    }

    static HttpResponse a(HttpClient httpClient, HttpUriRequest httpUriRequest, com.google.firebase.perf.e.g gVar, com.google.firebase.perf.d.d dVar) throws IOException {
        com.google.firebase.perf.metrics.b bVarA = com.google.firebase.perf.metrics.b.a(dVar);
        try {
            bVarA.a(httpUriRequest.getURI().toString()).c(httpUriRequest.getMethod());
            Long lA = h.a(httpUriRequest);
            if (lA != null) {
                bVarA.a(lA.longValue());
            }
            gVar.a();
            bVarA.b(gVar.b());
            HttpResponse httpResponseExecute = httpClient.execute(httpUriRequest);
            bVarA.e(gVar.c());
            bVarA.a(httpResponseExecute.getStatusLine().getStatusCode());
            Long lA2 = h.a((HttpMessage) httpResponseExecute);
            if (lA2 != null) {
                bVarA.f(lA2.longValue());
            }
            String strA = h.a(httpResponseExecute);
            if (strA != null) {
                bVarA.d(strA);
            }
            bVarA.d();
            return httpResponseExecute;
        } catch (IOException e) {
            bVarA.e(gVar.c());
            h.a(bVarA);
            throw e;
        }
    }

    static HttpResponse a(HttpClient httpClient, HttpUriRequest httpUriRequest, HttpContext httpContext, com.google.firebase.perf.e.g gVar, com.google.firebase.perf.d.d dVar) throws IOException {
        com.google.firebase.perf.metrics.b bVarA = com.google.firebase.perf.metrics.b.a(dVar);
        try {
            bVarA.a(httpUriRequest.getURI().toString()).c(httpUriRequest.getMethod());
            Long lA = h.a(httpUriRequest);
            if (lA != null) {
                bVarA.a(lA.longValue());
            }
            gVar.a();
            bVarA.b(gVar.b());
            HttpResponse httpResponseExecute = httpClient.execute(httpUriRequest, httpContext);
            bVarA.e(gVar.c());
            bVarA.a(httpResponseExecute.getStatusLine().getStatusCode());
            Long lA2 = h.a((HttpMessage) httpResponseExecute);
            if (lA2 != null) {
                bVarA.f(lA2.longValue());
            }
            String strA = h.a(httpResponseExecute);
            if (strA != null) {
                bVarA.d(strA);
            }
            bVarA.d();
            return httpResponseExecute;
        } catch (IOException e) {
            bVarA.e(gVar.c());
            h.a(bVarA);
            throw e;
        }
    }

    static <T> T a(HttpClient httpClient, HttpUriRequest httpUriRequest, ResponseHandler<T> responseHandler, com.google.firebase.perf.e.g gVar, com.google.firebase.perf.d.d dVar) throws IOException {
        com.google.firebase.perf.metrics.b bVarA = com.google.firebase.perf.metrics.b.a(dVar);
        try {
            bVarA.a(httpUriRequest.getURI().toString()).c(httpUriRequest.getMethod());
            Long lA = h.a(httpUriRequest);
            if (lA != null) {
                bVarA.a(lA.longValue());
            }
            gVar.a();
            bVarA.b(gVar.b());
            return (T) httpClient.execute(httpUriRequest, new f(responseHandler, gVar, bVarA));
        } catch (IOException e) {
            bVarA.e(gVar.c());
            h.a(bVarA);
            throw e;
        }
    }

    static <T> T a(HttpClient httpClient, HttpUriRequest httpUriRequest, ResponseHandler<T> responseHandler, HttpContext httpContext, com.google.firebase.perf.e.g gVar, com.google.firebase.perf.d.d dVar) throws IOException {
        com.google.firebase.perf.metrics.b bVarA = com.google.firebase.perf.metrics.b.a(dVar);
        try {
            bVarA.a(httpUriRequest.getURI().toString()).c(httpUriRequest.getMethod());
            Long lA = h.a(httpUriRequest);
            if (lA != null) {
                bVarA.a(lA.longValue());
            }
            gVar.a();
            bVarA.b(gVar.b());
            return (T) httpClient.execute(httpUriRequest, new f(responseHandler, gVar, bVarA), httpContext);
        } catch (IOException e) {
            bVarA.e(gVar.c());
            h.a(bVarA);
            throw e;
        }
    }

    static HttpResponse a(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, com.google.firebase.perf.e.g gVar, com.google.firebase.perf.d.d dVar) throws IOException {
        com.google.firebase.perf.metrics.b bVarA = com.google.firebase.perf.metrics.b.a(dVar);
        try {
            bVarA.a(httpHost.toURI() + httpRequest.getRequestLine().getUri()).c(httpRequest.getRequestLine().getMethod());
            Long lA = h.a(httpRequest);
            if (lA != null) {
                bVarA.a(lA.longValue());
            }
            gVar.a();
            bVarA.b(gVar.b());
            HttpResponse httpResponseExecute = httpClient.execute(httpHost, httpRequest);
            bVarA.e(gVar.c());
            bVarA.a(httpResponseExecute.getStatusLine().getStatusCode());
            Long lA2 = h.a((HttpMessage) httpResponseExecute);
            if (lA2 != null) {
                bVarA.f(lA2.longValue());
            }
            String strA = h.a(httpResponseExecute);
            if (strA != null) {
                bVarA.d(strA);
            }
            bVarA.d();
            return httpResponseExecute;
        } catch (IOException e) {
            bVarA.e(gVar.c());
            h.a(bVarA);
            throw e;
        }
    }

    static HttpResponse a(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, HttpContext httpContext, com.google.firebase.perf.e.g gVar, com.google.firebase.perf.d.d dVar) throws IOException {
        com.google.firebase.perf.metrics.b bVarA = com.google.firebase.perf.metrics.b.a(dVar);
        try {
            bVarA.a(httpHost.toURI() + httpRequest.getRequestLine().getUri()).c(httpRequest.getRequestLine().getMethod());
            Long lA = h.a(httpRequest);
            if (lA != null) {
                bVarA.a(lA.longValue());
            }
            gVar.a();
            bVarA.b(gVar.b());
            HttpResponse httpResponseExecute = httpClient.execute(httpHost, httpRequest, httpContext);
            bVarA.e(gVar.c());
            bVarA.a(httpResponseExecute.getStatusLine().getStatusCode());
            Long lA2 = h.a((HttpMessage) httpResponseExecute);
            if (lA2 != null) {
                bVarA.f(lA2.longValue());
            }
            String strA = h.a(httpResponseExecute);
            if (strA != null) {
                bVarA.d(strA);
            }
            bVarA.d();
            return httpResponseExecute;
        } catch (IOException e) {
            bVarA.e(gVar.c());
            h.a(bVarA);
            throw e;
        }
    }

    static <T> T a(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, ResponseHandler<? extends T> responseHandler, com.google.firebase.perf.e.g gVar, com.google.firebase.perf.d.d dVar) throws IOException {
        com.google.firebase.perf.metrics.b bVarA = com.google.firebase.perf.metrics.b.a(dVar);
        try {
            bVarA.a(httpHost.toURI() + httpRequest.getRequestLine().getUri()).c(httpRequest.getRequestLine().getMethod());
            Long lA = h.a(httpRequest);
            if (lA != null) {
                bVarA.a(lA.longValue());
            }
            gVar.a();
            bVarA.b(gVar.b());
            return (T) httpClient.execute(httpHost, httpRequest, new f(responseHandler, gVar, bVarA));
        } catch (IOException e) {
            bVarA.e(gVar.c());
            h.a(bVarA);
            throw e;
        }
    }

    static <T> T a(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, ResponseHandler<? extends T> responseHandler, HttpContext httpContext, com.google.firebase.perf.e.g gVar, com.google.firebase.perf.d.d dVar) throws IOException {
        com.google.firebase.perf.metrics.b bVarA = com.google.firebase.perf.metrics.b.a(dVar);
        try {
            bVarA.a(httpHost.toURI() + httpRequest.getRequestLine().getUri()).c(httpRequest.getRequestLine().getMethod());
            Long lA = h.a(httpRequest);
            if (lA != null) {
                bVarA.a(lA.longValue());
            }
            gVar.a();
            bVarA.b(gVar.b());
            return (T) httpClient.execute(httpHost, httpRequest, new f(responseHandler, gVar, bVarA), httpContext);
        } catch (IOException e) {
            bVarA.e(gVar.c());
            h.a(bVarA);
            throw e;
        }
    }
}
