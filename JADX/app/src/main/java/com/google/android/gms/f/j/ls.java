package com.google.android.gms.f.j;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
final class ls {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final long f6145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final boolean f6146b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Unsafe f6147c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Class<?> f6148d;
    private static final boolean e;
    private static final boolean f;
    private static final lr g;
    private static final boolean h;
    private static final boolean i;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0044  */
    static {
        /*
            Method dump skipped, instruction units count: 350
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.f.j.ls.<clinit>():void");
    }

    private ls() {
    }

    static double a(Object obj, long j) {
        return g.a(obj, j);
    }

    static <T> T a(Class<T> cls) {
        try {
            return (T) f6147c.allocateInstance(cls);
        } catch (InstantiationException e2) {
            throw new IllegalStateException(e2);
        }
    }

    private static Field a(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    static Unsafe a() {
        try {
            return (Unsafe) AccessController.doPrivileged(new lo());
        } catch (Throwable unused) {
            return null;
        }
    }

    static void a(Object obj, long j, double d2) {
        g.a(obj, j, d2);
    }

    static void a(Object obj, long j, float f2) {
        g.a(obj, j, f2);
    }

    static void a(Object obj, long j, int i2) {
        g.a(obj, j, i2);
    }

    static void a(Object obj, long j, long j2) {
        g.a(obj, j, j2);
    }

    static void a(Object obj, long j, Object obj2) {
        g.a(obj, j, obj2);
    }

    static /* synthetic */ void a(Throwable th) {
        Logger logger = Logger.getLogger(ls.class.getName());
        Level level = Level.WARNING;
        String strValueOf = String.valueOf(th);
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 71);
        sb.append("platform method missing - proto runtime falling back to safer methods: ");
        sb.append(strValueOf);
        logger.logp(level, "com.google.protobuf.UnsafeUtil", "logMissingMethod", sb.toString());
    }

    static void a(byte[] bArr, long j, byte b2) {
        g.a((Object) bArr, f6145a + j, b2);
    }

    static float b(Object obj, long j) {
        return g.b(obj, j);
    }

    static boolean b() {
        return i;
    }

    static boolean b(Class<?> cls) {
        int i2 = hf.f6001a;
        try {
            Class<?> cls2 = f6148d;
            cls2.getMethod("peekLong", cls, Boolean.TYPE);
            cls2.getMethod("pokeLong", cls, Long.TYPE, Boolean.TYPE);
            cls2.getMethod("pokeInt", cls, Integer.TYPE, Boolean.TYPE);
            cls2.getMethod("peekInt", cls, Boolean.TYPE);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, Integer.TYPE, Integer.TYPE);
            cls2.getMethod("peekByteArray", cls, byte[].class, Integer.TYPE, Integer.TYPE);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    private static int c(Class<?> cls) {
        if (i) {
            return g.a(cls);
        }
        return -1;
    }

    static int c(Object obj, long j) {
        return g.d(obj, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(Object obj, long j, byte b2) {
        long j2 = (-4) & j;
        lr lrVar = g;
        int iD = lrVar.d(obj, j2);
        int i2 = ((~((int) j)) & 3) << 3;
        lrVar.a(obj, j2, ((255 & b2) << i2) | (iD & (~(255 << i2))));
    }

    static void c(Object obj, long j, boolean z) {
        g.a(obj, j, z);
    }

    static boolean c() {
        return h;
    }

    private static int d(Class<?> cls) {
        if (i) {
            return g.b(cls);
        }
        return -1;
    }

    static long d(Object obj, long j) {
        return g.e(obj, j);
    }

    private static Field d() {
        int i2 = hf.f6001a;
        Field fieldA = a((Class<?>) Buffer.class, "effectiveDirectAddress");
        if (fieldA != null) {
            return fieldA;
        }
        Field fieldA2 = a((Class<?>) Buffer.class, "address");
        if (fieldA2 == null || fieldA2.getType() != Long.TYPE) {
            return null;
        }
        return fieldA2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(Object obj, long j, byte b2) {
        long j2 = (-4) & j;
        lr lrVar = g;
        int i2 = (((int) j) & 3) << 3;
        lrVar.a(obj, j2, ((255 & b2) << i2) | (lrVar.d(obj, j2) & (~(255 << i2))));
    }

    static Object e(Object obj, long j) {
        return g.f(obj, j);
    }

    static /* synthetic */ boolean f(Object obj, long j) {
        return ((byte) ((g.d(obj, (-4) & j) >>> ((int) (((~j) & 3) << 3))) & 255)) != 0;
    }

    static /* synthetic */ boolean g(Object obj, long j) {
        return ((byte) ((g.d(obj, (-4) & j) >>> ((int) ((j & 3) << 3))) & 255)) != 0;
    }

    static boolean h(Object obj, long j) {
        return g.c(obj, j);
    }
}
