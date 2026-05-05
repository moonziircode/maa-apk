package com.google.android.gms.common.util;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public class i implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final i f5237a = new i();

    public static f d() {
        return f5237a;
    }

    @Override // com.google.android.gms.common.util.f
    public long a() {
        return System.currentTimeMillis();
    }

    @Override // com.google.android.gms.common.util.f
    public long b() {
        return SystemClock.elapsedRealtime();
    }

    @Override // com.google.android.gms.common.util.f
    public long c() {
        return System.nanoTime();
    }

    private i() {
    }
}
