package com.google.android.gms.f.j;

/* JADX INFO: loaded from: classes.dex */
final class ih {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f6035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f6036b;

    ih(Object obj, int i) {
        this.f6035a = obj;
        this.f6036b = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ih)) {
            return false;
        }
        ih ihVar = (ih) obj;
        return this.f6035a == ihVar.f6035a && this.f6036b == ihVar.f6036b;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.f6035a) * 65535) + this.f6036b;
    }
}
