package com.google.android.gms.common.util.a;

import android.os.Process;

/* JADX INFO: loaded from: classes.dex */
final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Runnable f5231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5232b = 0;

    public b(Runnable runnable, int i) {
        this.f5231a = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(this.f5232b);
        this.f5231a.run();
    }
}
