package com.google.android.gms.common.api.internal;

/* JADX INFO: loaded from: classes.dex */
final class bc implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ LifecycleCallback f5004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final /* synthetic */ String f5005b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final /* synthetic */ bd f5006c;

    bc(bd bdVar, LifecycleCallback lifecycleCallback, String str) {
        this.f5006c = bdVar;
        this.f5004a = lifecycleCallback;
        this.f5005b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f5006c.f5009c > 0) {
            this.f5004a.a(this.f5006c.f5010d != null ? this.f5006c.f5010d.getBundle(this.f5005b) : null);
        }
        if (this.f5006c.f5009c >= 2) {
            this.f5004a.b();
        }
        if (this.f5006c.f5009c >= 3) {
            this.f5004a.c();
        }
        if (this.f5006c.f5009c >= 4) {
            this.f5004a.d();
        }
        if (this.f5006c.f5009c >= 5) {
            this.f5004a.e();
        }
    }
}
