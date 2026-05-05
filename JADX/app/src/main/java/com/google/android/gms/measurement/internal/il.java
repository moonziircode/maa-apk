package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class il implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ dd f8032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ iq f8033b;

    il(iq iqVar, dd ddVar) {
        this.f8033b = iqVar;
        this.f8032a = ddVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f8033b) {
            this.f8033b.f8041b = false;
            if (!this.f8033b.f8040a.q()) {
                this.f8033b.f8040a.s.y_().h().a("Connected to service");
                this.f8033b.f8040a.a(this.f8032a);
            }
        }
    }
}
