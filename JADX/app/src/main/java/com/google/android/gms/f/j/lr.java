package com.google.android.gms.f.j;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
abstract class lr {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Unsafe f6144a;

    lr(Unsafe unsafe) {
        this.f6144a = unsafe;
    }

    public abstract double a(Object obj, long j);

    public final int a(Class<?> cls) {
        return this.f6144a.arrayBaseOffset(cls);
    }

    public final long a(Field field) {
        return this.f6144a.objectFieldOffset(field);
    }

    public abstract void a(Object obj, long j, byte b2);

    public abstract void a(Object obj, long j, double d2);

    public abstract void a(Object obj, long j, float f);

    public final void a(Object obj, long j, int i) {
        this.f6144a.putInt(obj, j, i);
    }

    public final void a(Object obj, long j, long j2) {
        this.f6144a.putLong(obj, j, j2);
    }

    public final void a(Object obj, long j, Object obj2) {
        this.f6144a.putObject(obj, j, obj2);
    }

    public abstract void a(Object obj, long j, boolean z);

    public abstract float b(Object obj, long j);

    public final int b(Class<?> cls) {
        return this.f6144a.arrayIndexScale(cls);
    }

    public abstract boolean c(Object obj, long j);

    public final int d(Object obj, long j) {
        return this.f6144a.getInt(obj, j);
    }

    public final long e(Object obj, long j) {
        return this.f6144a.getLong(obj, j);
    }

    public final Object f(Object obj, long j) {
        return this.f6144a.getObject(obj, j);
    }
}
