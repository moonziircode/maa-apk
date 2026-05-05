package com.google.android.gms.j;

/* JADX INFO: loaded from: classes.dex */
final class ac implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ l f7422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final /* synthetic */ ab f7423b;

    ac(ab abVar, l lVar) {
        this.f7423b = abVar;
        this.f7422a = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f7423b.f7420b) {
            if (this.f7423b.f7421c != null) {
                this.f7423b.f7421c.onSuccess(this.f7422a.d());
            }
        }
    }
}
