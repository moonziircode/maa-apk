package com.google.android.gms.f.j;

import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
final class cg extends cl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f5889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ bb f5890b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ cw f5891c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    cg(cw cwVar, String str, bb bbVar) {
        super(cwVar, true);
        this.f5891c = cwVar;
        this.f5889a = str;
        this.f5890b = bbVar;
    }

    @Override // com.google.android.gms.f.j.cl
    final void a() throws RemoteException {
        ((bf) com.google.android.gms.common.internal.q.a(this.f5891c.j)).getMaxUserProperties(this.f5889a, this.f5890b);
    }

    @Override // com.google.android.gms.f.j.cl
    protected final void b() {
        this.f5890b.a((Bundle) null);
    }
}
