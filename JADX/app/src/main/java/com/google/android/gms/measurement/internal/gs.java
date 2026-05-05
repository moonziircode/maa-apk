package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
final class gs implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ AtomicReference f7903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ hc f7904b;

    gs(hc hcVar, AtomicReference atomicReference) {
        this.f7904b = hcVar;
        this.f7903a = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f7903a) {
            try {
                this.f7903a.set(Long.valueOf(this.f7904b.s.f().c(this.f7904b.s.h().e(), da.L)));
            } finally {
                this.f7903a.notify();
            }
        }
    }
}
