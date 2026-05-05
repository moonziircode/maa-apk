package com.google.android.gms.measurement.internal;

import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile Handler f8164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final fu f8165b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Runnable f8166c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile long f8167d;

    n(fu fuVar) {
        com.google.android.gms.common.internal.q.a(fuVar);
        this.f8165b = fuVar;
        this.f8166c = new m(this, fuVar);
    }

    private final Handler d() {
        Handler handler;
        if (f8164a != null) {
            return f8164a;
        }
        synchronized (n.class) {
            if (f8164a == null) {
                f8164a = new com.google.android.gms.f.j.ba(this.f8165b.O_().getMainLooper());
            }
            handler = f8164a;
        }
        return handler;
    }

    final void a() {
        this.f8167d = 0L;
        d().removeCallbacks(this.f8166c);
    }

    public final void a(long j) {
        a();
        if (j >= 0) {
            this.f8167d = this.f8165b.c().a();
            if (d().postDelayed(this.f8166c, j)) {
                return;
            }
            this.f8165b.y_().K_().a("Failed to schedule delayed post. time", Long.valueOf(j));
        }
    }

    public abstract void b();

    public final boolean c() {
        return this.f8167d != 0;
    }
}
