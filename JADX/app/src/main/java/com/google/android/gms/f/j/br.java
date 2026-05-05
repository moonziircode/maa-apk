package com.google.android.gms.f.j;

import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
final class br extends cl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f5848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f5849b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ Bundle f5850c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ cw f5851d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    br(cw cwVar, String str, String str2, Bundle bundle) {
        super(cwVar, true);
        this.f5851d = cwVar;
        this.f5848a = str;
        this.f5849b = str2;
        this.f5850c = bundle;
    }

    @Override // com.google.android.gms.f.j.cl
    final void a() throws RemoteException {
        ((bf) com.google.android.gms.common.internal.q.a(this.f5851d.j)).clearConditionalUserProperty(this.f5848a, this.f5849b, this.f5850c);
    }
}
