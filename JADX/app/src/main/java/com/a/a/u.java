package com.a.a;

/* JADX INFO: loaded from: classes.dex */
public class u extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f3653a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f3654b;

    public u() {
        this.f3653a = null;
    }

    public u(k kVar) {
        this.f3653a = kVar;
    }

    public u(Throwable th) {
        super(th);
        this.f3653a = null;
    }

    void a(long j) {
        this.f3654b = j;
    }
}
