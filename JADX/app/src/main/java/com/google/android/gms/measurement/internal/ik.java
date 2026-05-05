package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import android.text.TextUtils;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
final class ik implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ AtomicReference f8028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f8029b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f8030c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ kk f8031d;
    final /* synthetic */ boolean e;
    final /* synthetic */ ir f;

    ik(ir irVar, AtomicReference atomicReference, String str, String str2, String str3, kk kkVar, boolean z) {
        this.f = irVar;
        this.f8028a = atomicReference;
        this.f8029b = str2;
        this.f8030c = str3;
        this.f8031d = kkVar;
        this.e = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        dd ddVar;
        synchronized (this.f8028a) {
            try {
                try {
                    ddVar = this.f.f8044b;
                } catch (RemoteException e) {
                    this.f.s.y_().K_().a("(legacy) Failed to get user properties; remote exception", null, this.f8029b, e);
                    this.f8028a.set(Collections.emptyList());
                    atomicReference = this.f8028a;
                }
                if (ddVar == null) {
                    this.f.s.y_().K_().a("(legacy) Failed to get user properties; not connected to service", null, this.f8029b, this.f8030c);
                    this.f8028a.set(Collections.emptyList());
                    return;
                }
                if (TextUtils.isEmpty(null)) {
                    com.google.android.gms.common.internal.q.a(this.f8031d);
                    this.f8028a.set(ddVar.a(this.f8029b, this.f8030c, this.e, this.f8031d));
                } else {
                    this.f8028a.set(ddVar.a((String) null, this.f8029b, this.f8030c, this.e));
                }
                this.f.u();
                atomicReference = this.f8028a;
                atomicReference.notify();
            } finally {
                this.f8028a.notify();
            }
        }
    }
}
