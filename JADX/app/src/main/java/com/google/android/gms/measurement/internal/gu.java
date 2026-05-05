package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
final class gu implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ AtomicReference f7907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ hc f7908b;

    gu(hc hcVar, AtomicReference atomicReference) {
        this.f7908b = hcVar;
        this.f7907a = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f7907a) {
            try {
                this.f7907a.set(Double.valueOf(this.f7908b.s.f().a(this.f7908b.s.h().e(), da.N)));
            } finally {
                this.f7907a.notify();
            }
        }
    }
}
