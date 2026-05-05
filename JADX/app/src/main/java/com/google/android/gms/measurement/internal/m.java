package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ fu f8162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ n f8163b;

    m(n nVar, fu fuVar) {
        this.f8163b = nVar;
        this.f8162a = fuVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f8162a.D_();
        if (b.a()) {
            this.f8162a.z_().b(this);
            return;
        }
        boolean zC = this.f8163b.c();
        this.f8163b.f8167d = 0L;
        if (zC) {
            this.f8163b.b();
        }
    }
}
