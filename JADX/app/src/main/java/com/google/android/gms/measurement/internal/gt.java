package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
final class gt implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ AtomicReference f7905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ hc f7906b;

    gt(hc hcVar, AtomicReference atomicReference) {
        this.f7906b = hcVar;
        this.f7905a = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f7905a) {
            try {
                this.f7905a.set(Integer.valueOf(this.f7906b.s.f().b(this.f7906b.s.h().e(), da.M)));
            } finally {
                this.f7905a.notify();
            }
        }
    }
}
