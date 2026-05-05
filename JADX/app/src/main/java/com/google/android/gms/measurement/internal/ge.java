package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class ge implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ boolean f7869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ hc f7870b;

    ge(hc hcVar, boolean z) {
        this.f7870b = hcVar;
        this.f7869a = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zD = this.f7870b.s.D();
        boolean zC = this.f7870b.s.C();
        this.f7870b.s.a(this.f7869a);
        if (zC == this.f7869a) {
            this.f7870b.s.y_().h().a("Default data collection state already set to", Boolean.valueOf(this.f7869a));
        }
        if (this.f7870b.s.D() == zD || this.f7870b.s.D() != this.f7870b.s.C()) {
            this.f7870b.s.y_().j().a("Default data collection is different than actual status", Boolean.valueOf(this.f7869a), Boolean.valueOf(zD));
        }
        this.f7870b.u();
    }
}
