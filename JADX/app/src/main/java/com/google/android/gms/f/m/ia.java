package com.google.android.gms.f.m;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
final class ia extends WeakReference<Throwable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f7361a;

    public ia(Throwable th, ReferenceQueue<Throwable> referenceQueue) {
        super(th, referenceQueue);
        this.f7361a = System.identityHashCode(th);
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == getClass()) {
            if (this == obj) {
                return true;
            }
            ia iaVar = (ia) obj;
            if (this.f7361a == iaVar.f7361a && get() == iaVar.get()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f7361a;
    }
}
