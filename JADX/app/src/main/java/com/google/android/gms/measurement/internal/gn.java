package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
final class gn implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ AtomicReference f7890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ hc f7891b;

    gn(hc hcVar, AtomicReference atomicReference) {
        this.f7891b = hcVar;
        this.f7890a = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f7890a) {
            try {
                this.f7890a.set(Boolean.valueOf(this.f7891b.s.f().e(this.f7891b.s.h().e(), da.J)));
            } finally {
                this.f7890a.notify();
            }
        }
    }
}
