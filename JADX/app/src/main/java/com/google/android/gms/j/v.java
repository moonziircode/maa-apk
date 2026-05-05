package com.google.android.gms.j;

/* JADX INFO: loaded from: classes.dex */
final class v implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ w f7465a;

    v(w wVar) {
        this.f7465a = wVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f7465a.f7467b) {
            if (this.f7465a.f7468c != null) {
                this.f7465a.f7468c.a();
            }
        }
    }
}
