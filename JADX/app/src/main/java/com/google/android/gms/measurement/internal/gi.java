package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
final class gi implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f7876a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f7877b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ long f7878c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ Bundle f7879d;
    final /* synthetic */ boolean e;
    final /* synthetic */ boolean f;
    final /* synthetic */ boolean g;
    final /* synthetic */ String h;
    final /* synthetic */ hc i;

    gi(hc hcVar, String str, String str2, long j, Bundle bundle, boolean z, boolean z2, boolean z3, String str3) {
        this.i = hcVar;
        this.f7876a = str;
        this.f7877b = str2;
        this.f7878c = j;
        this.f7879d = bundle;
        this.e = z;
        this.f = z2;
        this.g = z3;
        this.h = str3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.i.a(this.f7876a, this.f7877b, this.f7878c, this.f7879d, this.e, this.f, this.g, this.h);
    }
}
