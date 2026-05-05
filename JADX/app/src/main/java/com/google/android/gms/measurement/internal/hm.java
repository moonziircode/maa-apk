package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
final class hm implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ hk f7956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ hk f7957b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ long f7958c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ boolean f7959d;
    final /* synthetic */ hr e;

    hm(hr hrVar, hk hkVar, hk hkVar2, long j, boolean z) {
        this.e = hrVar;
        this.f7956a = hkVar;
        this.f7957b = hkVar2;
        this.f7958c = j;
        this.f7959d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.e.a(this.f7956a, this.f7957b, this.f7958c, this.f7959d, (Bundle) null);
    }
}
