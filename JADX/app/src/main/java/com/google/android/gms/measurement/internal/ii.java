package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import android.text.TextUtils;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
final class ii implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ AtomicReference f8020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f8021b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f8022c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ kk f8023d;
    final /* synthetic */ ir e;

    ii(ir irVar, AtomicReference atomicReference, String str, String str2, String str3, kk kkVar) {
        this.e = irVar;
        this.f8020a = atomicReference;
        this.f8021b = str2;
        this.f8022c = str3;
        this.f8023d = kkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        dd ddVar;
        synchronized (this.f8020a) {
            try {
                try {
                    ddVar = this.e.f8044b;
                } catch (RemoteException e) {
                    this.e.s.y_().K_().a("(legacy) Failed to get conditional properties; remote exception", null, this.f8021b, e);
                    this.f8020a.set(Collections.emptyList());
                    atomicReference = this.f8020a;
                }
                if (ddVar == null) {
                    this.e.s.y_().K_().a("(legacy) Failed to get conditional properties; not connected to service", null, this.f8021b, this.f8022c);
                    this.f8020a.set(Collections.emptyList());
                    return;
                }
                if (TextUtils.isEmpty(null)) {
                    com.google.android.gms.common.internal.q.a(this.f8023d);
                    this.f8020a.set(ddVar.a(this.f8021b, this.f8022c, this.f8023d));
                } else {
                    this.f8020a.set(ddVar.a((String) null, this.f8021b, this.f8022c));
                }
                this.e.u();
                atomicReference = this.f8020a;
                atomicReference.notify();
            } finally {
                this.f8020a.notify();
            }
        }
    }
}
