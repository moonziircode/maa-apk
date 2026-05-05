package com.google.android.gms.f.j;

import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
final class cj extends cl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Long f5896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f5897b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f5898c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ Bundle f5899d;
    final /* synthetic */ boolean e;
    final /* synthetic */ boolean f;
    final /* synthetic */ cw g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    cj(cw cwVar, Long l, String str, String str2, Bundle bundle, boolean z, boolean z2) {
        super(cwVar, true);
        this.g = cwVar;
        this.f5896a = l;
        this.f5897b = str;
        this.f5898c = str2;
        this.f5899d = bundle;
        this.e = z;
        this.f = z2;
    }

    @Override // com.google.android.gms.f.j.cl
    final void a() throws RemoteException {
        Long l = this.f5896a;
        ((bf) com.google.android.gms.common.internal.q.a(this.g.j)).logEvent(this.f5897b, this.f5898c, this.f5899d, this.e, this.f, l == null ? this.h : l.longValue());
    }
}
