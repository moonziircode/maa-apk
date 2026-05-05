package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
final class js implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f8098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f8099b = "_err";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ Bundle f8100c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ jt f8101d;

    js(jt jtVar, String str, String str2, Bundle bundle) {
        this.f8101d = jtVar;
        this.f8098a = str;
        this.f8100c = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f8101d.f8102a.a((u) com.google.android.gms.common.internal.q.a(this.f8101d.f8102a.r().a(this.f8098a, this.f8099b, this.f8100c, "auto", this.f8101d.f8102a.c().a(), false, true)), this.f8098a);
    }
}
