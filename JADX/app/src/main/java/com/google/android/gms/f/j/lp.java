package com.google.android.gms.f.j;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
final class lp extends lr {
    lp(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.f.j.lr
    public final double a(Object obj, long j) {
        return Double.longBitsToDouble(e(obj, j));
    }

    @Override // com.google.android.gms.f.j.lr
    public final void a(Object obj, long j, byte b2) {
        if (ls.f6146b) {
            ls.c(obj, j, b2);
        } else {
            ls.d(obj, j, b2);
        }
    }

    @Override // com.google.android.gms.f.j.lr
    public final void a(Object obj, long j, double d2) {
        a(obj, j, Double.doubleToLongBits(d2));
    }

    @Override // com.google.android.gms.f.j.lr
    public final void a(Object obj, long j, float f) {
        a(obj, j, Float.floatToIntBits(f));
    }

    @Override // com.google.android.gms.f.j.lr
    public final void a(Object obj, long j, boolean z) {
        if (ls.f6146b) {
            ls.c(obj, j, z ? (byte) 1 : (byte) 0);
        } else {
            ls.d(obj, j, z ? (byte) 1 : (byte) 0);
        }
    }

    @Override // com.google.android.gms.f.j.lr
    public final float b(Object obj, long j) {
        return Float.intBitsToFloat(d(obj, j));
    }

    @Override // com.google.android.gms.f.j.lr
    public final boolean c(Object obj, long j) {
        return ls.f6146b ? ls.f(obj, j) : ls.g(obj, j);
    }
}
