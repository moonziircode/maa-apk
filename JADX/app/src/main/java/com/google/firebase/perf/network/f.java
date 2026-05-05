package com.google.firebase.perf.network;

import java.io.IOException;
import org.apache.http.HttpMessage;
import org.apache.http.HttpResponse;
import org.apache.http.client.ResponseHandler;

/* JADX INFO: loaded from: classes2.dex */
public class f<T> implements ResponseHandler<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ResponseHandler<? extends T> f10527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.perf.e.g f10528b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.firebase.perf.metrics.b f10529c;

    public f(ResponseHandler<? extends T> responseHandler, com.google.firebase.perf.e.g gVar, com.google.firebase.perf.metrics.b bVar) {
        this.f10527a = responseHandler;
        this.f10528b = gVar;
        this.f10529c = bVar;
    }

    @Override // org.apache.http.client.ResponseHandler
    public T handleResponse(HttpResponse httpResponse) throws IOException {
        this.f10529c.e(this.f10528b.c());
        this.f10529c.a(httpResponse.getStatusLine().getStatusCode());
        Long lA = h.a((HttpMessage) httpResponse);
        if (lA != null) {
            this.f10529c.f(lA.longValue());
        }
        String strA = h.a(httpResponse);
        if (strA != null) {
            this.f10529c.d(strA);
        }
        this.f10529c.d();
        return this.f10527a.handleResponse(httpResponse);
    }
}
