package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class hs implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f7971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f7972b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ kk f7973c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ boolean f7974d;
    final /* synthetic */ com.google.android.gms.f.j.bi e;
    final /* synthetic */ ir f;

    hs(ir irVar, String str, String str2, kk kkVar, boolean z, com.google.android.gms.f.j.bi biVar) {
        this.f = irVar;
        this.f7971a = str;
        this.f7972b = str2;
        this.f7973c = kkVar;
        this.f7974d = z;
        this.e = biVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Bundle bundle;
        RemoteException e;
        Bundle bundle2 = new Bundle();
        try {
            dd ddVar = this.f.f8044b;
            if (ddVar == null) {
                this.f.s.y_().K_().a("Failed to get user properties; not connected to service", this.f7971a, this.f7972b);
                this.f.s.u().a(this.e, bundle2);
                return;
            }
            com.google.android.gms.common.internal.q.a(this.f7973c);
            List<jz> listA = ddVar.a(this.f7971a, this.f7972b, this.f7974d, this.f7973c);
            bundle = new Bundle();
            if (listA != null) {
                for (jz jzVar : listA) {
                    String str = jzVar.e;
                    if (str != null) {
                        bundle.putString(jzVar.f8113b, str);
                    } else {
                        Long l = jzVar.f8115d;
                        if (l != null) {
                            bundle.putLong(jzVar.f8113b, l.longValue());
                        } else {
                            Double d2 = jzVar.g;
                            if (d2 != null) {
                                bundle.putDouble(jzVar.f8113b, d2.doubleValue());
                            }
                        }
                    }
                }
            }
            try {
                try {
                    this.f.u();
                    this.f.s.u().a(this.e, bundle);
                } catch (Throwable th) {
                    th = th;
                    bundle2 = bundle;
                    this.f.s.u().a(this.e, bundle2);
                    throw th;
                }
            } catch (RemoteException e2) {
                e = e2;
                this.f.s.y_().K_().a("Failed to get user properties; remote exception", this.f7971a, e);
                this.f.s.u().a(this.e, bundle);
            }
        } catch (RemoteException e3) {
            bundle = bundle2;
            e = e3;
        } catch (Throwable th2) {
            th = th2;
            this.f.s.u().a(this.e, bundle2);
            throw th;
        }
    }
}
