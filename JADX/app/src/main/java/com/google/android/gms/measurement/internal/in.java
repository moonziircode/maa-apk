package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class in implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ dd f8036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ iq f8037b;

    in(iq iqVar, dd ddVar) {
        this.f8037b = iqVar;
        this.f8036a = ddVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f8037b) {
            this.f8037b.f8041b = false;
            if (!this.f8037b.f8040a.q()) {
                this.f8037b.f8040a.s.y_().J_().a("Connected to remote service");
                this.f8037b.f8040a.a(this.f8036a);
            }
        }
    }
}
