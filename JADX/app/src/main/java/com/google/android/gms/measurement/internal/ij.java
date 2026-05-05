package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
final class ij implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f8024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f8025b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ kk f8026c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.f.j.bi f8027d;
    final /* synthetic */ ir e;

    ij(ir irVar, String str, String str2, kk kkVar, com.google.android.gms.f.j.bi biVar) {
        this.e = irVar;
        this.f8024a = str;
        this.f8025b = str2;
        this.f8026c = kkVar;
        this.f8027d = biVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ey eyVar;
        ArrayList<Bundle> arrayList = new ArrayList<>();
        try {
            try {
                dd ddVar = this.e.f8044b;
                if (ddVar == null) {
                    this.e.s.y_().K_().a("Failed to get conditional properties; not connected to service", this.f8024a, this.f8025b);
                    eyVar = this.e.s;
                } else {
                    com.google.android.gms.common.internal.q.a(this.f8026c);
                    arrayList = kd.a(ddVar.a(this.f8024a, this.f8025b, this.f8026c));
                    this.e.u();
                    eyVar = this.e.s;
                }
            } catch (RemoteException e) {
                this.e.s.y_().K_().a("Failed to get conditional properties; remote exception", this.f8024a, this.f8025b, e);
                eyVar = this.e.s;
            }
            eyVar.u().a(this.f8027d, arrayList);
        } catch (Throwable th) {
            this.e.s.u().a(this.f8027d, arrayList);
            throw th;
        }
    }
}
