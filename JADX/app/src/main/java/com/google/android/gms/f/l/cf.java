package com.google.android.gms.f.l;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
final class cf extends WeakReference<Throwable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f6419a;

    public cf(Throwable th, ReferenceQueue<Throwable> referenceQueue) {
        super(th, referenceQueue);
        this.f6419a = System.identityHashCode(th);
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == getClass()) {
            if (this == obj) {
                return true;
            }
            cf cfVar = (cf) obj;
            if (this.f6419a == cfVar.f6419a && get() == cfVar.get()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f6419a;
    }
}
