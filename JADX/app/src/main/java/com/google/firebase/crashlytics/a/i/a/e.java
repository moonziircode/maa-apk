package com.google.firebase.crashlytics.a.i.a;

/* JADX INFO: loaded from: classes.dex */
public class e implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f10041a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f10042b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f10043c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f10044d;
    public final int e;
    public final int f;

    public e(long j, a aVar, c cVar, b bVar, int i, int i2) {
        this.f10044d = j;
        this.f10041a = aVar;
        this.f10042b = cVar;
        this.f10043c = bVar;
        this.e = i;
        this.f = i2;
    }

    public a c() {
        return this.f10041a;
    }

    public boolean a(long j) {
        return this.f10044d < j;
    }

    @Override // com.google.firebase.crashlytics.a.i.a.d
    public c a() {
        return this.f10042b;
    }

    @Override // com.google.firebase.crashlytics.a.i.a.d
    public b b() {
        return this.f10043c;
    }

    public long d() {
        return this.f10044d;
    }
}
