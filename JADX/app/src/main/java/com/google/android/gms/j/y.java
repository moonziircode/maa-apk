package com.google.android.gms.j;

/* JADX INFO: loaded from: classes.dex */
final class y implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ l f7472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final /* synthetic */ x f7473b;

    y(x xVar, l lVar) {
        this.f7473b = xVar;
        this.f7472a = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f7473b.f7470b) {
            if (this.f7473b.f7471c != null) {
                this.f7473b.f7471c.onComplete(this.f7472a);
            }
        }
    }
}
