package com.google.android.gms.common.api.internal;

/* JADX INFO: loaded from: classes.dex */
final class bf implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ LifecycleCallback f5015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final /* synthetic */ String f5016b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final /* synthetic */ be f5017c;

    bf(be beVar, LifecycleCallback lifecycleCallback, String str) {
        this.f5017c = beVar;
        this.f5015a = lifecycleCallback;
        this.f5016b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f5017c.f5013c > 0) {
            this.f5015a.a(this.f5017c.f5014d != null ? this.f5017c.f5014d.getBundle(this.f5016b) : null);
        }
        if (this.f5017c.f5013c >= 2) {
            this.f5015a.b();
        }
        if (this.f5017c.f5013c >= 3) {
            this.f5015a.c();
        }
        if (this.f5017c.f5013c >= 4) {
            this.f5015a.d();
        }
        if (this.f5017c.f5013c >= 5) {
            this.f5015a.e();
        }
    }
}
