package com.google.android.gms.j;

/* JADX INFO: loaded from: classes.dex */
final class z implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ l f7474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final /* synthetic */ aa f7475b;

    z(aa aaVar, l lVar) {
        this.f7475b = aaVar;
        this.f7474a = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f7475b.f7417b) {
            if (this.f7475b.f7418c != null) {
                this.f7475b.f7418c.onFailure((Exception) com.google.android.gms.common.internal.q.a(this.f7474a.e()));
            }
        }
    }
}
