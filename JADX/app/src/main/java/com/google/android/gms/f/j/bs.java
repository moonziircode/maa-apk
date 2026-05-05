package com.google.android.gms.f.j;

import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
final class bs extends cl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f5852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f5853b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ bb f5854c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ cw f5855d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    bs(cw cwVar, String str, String str2, bb bbVar) {
        super(cwVar, true);
        this.f5855d = cwVar;
        this.f5852a = str;
        this.f5853b = str2;
        this.f5854c = bbVar;
    }

    @Override // com.google.android.gms.f.j.cl
    final void a() throws RemoteException {
        ((bf) com.google.android.gms.common.internal.q.a(this.f5855d.j)).getConditionalUserProperties(this.f5852a, this.f5853b, this.f5854c);
    }

    @Override // com.google.android.gms.f.j.cl
    protected final void b() {
        this.f5854c.a((Bundle) null);
    }
}
