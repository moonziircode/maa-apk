package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
final class gr implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ AtomicReference f7901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ hc f7902b;

    gr(hc hcVar, AtomicReference atomicReference) {
        this.f7902b = hcVar;
        this.f7901a = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f7901a) {
            try {
                this.f7901a.set(this.f7902b.s.f().d(this.f7902b.s.h().e(), da.K));
            } finally {
                this.f7901a.notify();
            }
        }
    }
}
