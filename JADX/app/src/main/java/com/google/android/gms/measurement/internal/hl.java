package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
final class hl implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Bundle f7952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ hk f7953b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ hk f7954c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ long f7955d;
    final /* synthetic */ hr e;

    hl(hr hrVar, Bundle bundle, hk hkVar, hk hkVar2, long j) {
        this.e = hrVar;
        this.f7952a = bundle;
        this.f7953b = hkVar;
        this.f7954c = hkVar2;
        this.f7955d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hr.a(this.e, this.f7952a, this.f7953b, this.f7954c, this.f7955d);
    }
}
