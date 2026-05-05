package com.google.android.gms.f.k;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
final class t extends WeakReference<Throwable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f6354a;

    public t(Throwable th, ReferenceQueue<Throwable> referenceQueue) {
        super(th, referenceQueue);
        this.f6354a = System.identityHashCode(th);
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == getClass()) {
            if (this == obj) {
                return true;
            }
            t tVar = (t) obj;
            if (this.f6354a == tVar.f6354a && get() == tVar.get()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f6354a;
    }
}
