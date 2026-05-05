package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class jc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ jg f8070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private jb f8071b;

    jc(jg jgVar) {
        this.f8070a = jgVar;
    }

    final void a() {
        this.f8070a.u_();
        if (this.f8071b != null) {
            this.f8070a.f8081d.removeCallbacks(this.f8071b);
        }
        this.f8070a.s.m().l.a(false);
    }

    final void a(long j) {
        this.f8071b = new jb(this, this.f8070a.s.c().a(), j);
        this.f8070a.f8081d.postDelayed(this.f8071b, 2000L);
    }
}
