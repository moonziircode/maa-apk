package com.google.android.gms.f.j;

import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
final class cd extends cl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f5881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f5882b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ boolean f5883c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ bb f5884d;
    final /* synthetic */ cw e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    cd(cw cwVar, String str, String str2, boolean z, bb bbVar) {
        super(cwVar, true);
        this.e = cwVar;
        this.f5881a = str;
        this.f5882b = str2;
        this.f5883c = z;
        this.f5884d = bbVar;
    }

    @Override // com.google.android.gms.f.j.cl
    final void a() throws RemoteException {
        ((bf) com.google.android.gms.common.internal.q.a(this.e.j)).getUserProperties(this.f5881a, this.f5882b, this.f5883c, this.f5884d);
    }

    @Override // com.google.android.gms.f.j.cl
    protected final void b() {
        this.f5884d.a((Bundle) null);
    }
}
