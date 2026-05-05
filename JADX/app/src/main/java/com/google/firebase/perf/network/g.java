package com.google.firebase.perf.network;

import java.io.IOException;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.HttpUrl;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes2.dex */
public class g implements Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Callback f10530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.perf.metrics.b f10531b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.firebase.perf.e.g f10532c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f10533d;

    public g(Callback callback, com.google.firebase.perf.d.d dVar, com.google.firebase.perf.e.g gVar, long j) {
        this.f10530a = callback;
        this.f10531b = com.google.firebase.perf.metrics.b.a(dVar);
        this.f10533d = j;
        this.f10532c = gVar;
    }

    @Override // okhttp3.Callback
    public void a(Call call, IOException iOException) {
        Request q = call.getQ();
        if (q != null) {
            HttpUrl f17695b = q.getF17695b();
            if (f17695b != null) {
                this.f10531b.a(f17695b.b().toString());
            }
            if (q.getF17696c() != null) {
                this.f10531b.c(q.getF17696c());
            }
        }
        this.f10531b.b(this.f10533d);
        this.f10531b.e(this.f10532c.c());
        h.a(this.f10531b);
        this.f10530a.a(call, iOException);
    }

    @Override // okhttp3.Callback
    public void a(Call call, Response response) throws IOException {
        FirebasePerfOkHttpClient.a(response, this.f10531b, this.f10533d, this.f10532c.c());
        this.f10530a.a(call, response);
    }
}
