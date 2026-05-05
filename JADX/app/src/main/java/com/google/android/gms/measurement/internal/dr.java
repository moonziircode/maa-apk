package com.google.android.gms.measurement.internal;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class dr implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final dp f7707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f7708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Throwable f7709c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f7710d;
    private final String e;
    private final Map<String, List<String>> f;

    /* synthetic */ dr(String str, dp dpVar, int i, Throwable th, byte[] bArr, Map map, dq dqVar) {
        com.google.android.gms.common.internal.q.a(dpVar);
        this.f7707a = dpVar;
        this.f7708b = i;
        this.f7709c = th;
        this.f7710d = bArr;
        this.e = str;
        this.f = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f7707a.a(this.e, this.f7708b, this.f7709c, this.f7710d, this.f);
    }
}
