package com.google.b;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
final class bt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final long f9020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final boolean f9021b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Unsafe f9022c = c();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Class<?> f9023d = com.google.b.d.b();
    private static final boolean e = d(Long.TYPE);
    private static final boolean f = d(Integer.TYPE);
    private static final d g = d();
    private static final boolean h = f();
    private static final boolean i = e();
    private static final long j;
    private static final long k;
    private static final long l;
    private static final long m;
    private static final long n;
    private static final long o;
    private static final long p;
    private static final long q;
    private static final long r;
    private static final long s;
    private static final long t;
    private static final long u;
    private static final long v;
    private static final int w;

    static {
        long jB = b((Class<?>) byte[].class);
        f9020a = jB;
        j = b((Class<?>) boolean[].class);
        k = c(boolean[].class);
        l = b((Class<?>) int[].class);
        m = c(int[].class);
        n = b((Class<?>) long[].class);
        o = c(long[].class);
        p = b((Class<?>) float[].class);
        q = c(float[].class);
        r = b((Class<?>) double[].class);
        s = c(double[].class);
        t = b((Class<?>) Object[].class);
        u = c(Object[].class);
        v = b(g());
        w = (int) (7 & jB);
        f9021b = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    private bt() {
    }

    static boolean a() {
        return i;
    }

    static boolean b() {
        return h;
    }

    static <T> T a(Class<T> cls) {
        try {
            return (T) f9022c.allocateInstance(cls);
        } catch (InstantiationException e2) {
            throw new IllegalStateException(e2);
        }
    }

    static long a(Field field) {
        return g.a(field);
    }

    private static int b(Class<?> cls) {
        if (i) {
            return g.a(cls);
        }
        return -1;
    }

    private static int c(Class<?> cls) {
        if (i) {
            return g.b(cls);
        }
        return -1;
    }

    static int a(Object obj, long j2) {
        return g.e(obj, j2);
    }

    static void a(Object obj, long j2, int i2) {
        g.a(obj, j2, i2);
    }

    static long b(Object obj, long j2) {
        return g.f(obj, j2);
    }

    static void a(Object obj, long j2, long j3) {
        g.a(obj, j2, j3);
    }

    static boolean c(Object obj, long j2) {
        return g.b(obj, j2);
    }

    static void a(Object obj, long j2, boolean z) {
        g.a(obj, j2, z);
    }

    static float d(Object obj, long j2) {
        return g.c(obj, j2);
    }

    static void a(Object obj, long j2, float f2) {
        g.a(obj, j2, f2);
    }

    static double e(Object obj, long j2) {
        return g.d(obj, j2);
    }

    static void a(Object obj, long j2, double d2) {
        g.a(obj, j2, d2);
    }

    static Object f(Object obj, long j2) {
        return g.g(obj, j2);
    }

    static void a(Object obj, long j2, Object obj2) {
        g.a(obj, j2, obj2);
    }

    static byte a(byte[] bArr, long j2) {
        return g.a(bArr, f9020a + j2);
    }

    static void a(byte[] bArr, long j2, byte b2) {
        g.a((Object) bArr, f9020a + j2, b2);
    }

    static Unsafe c() {
        try {
            return (Unsafe) AccessController.doPrivileged(new PrivilegedExceptionAction<Unsafe>() { // from class: com.google.b.bt.1
                @Override // java.security.PrivilegedExceptionAction
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public Unsafe run() throws Exception {
                    for (Field field : Unsafe.class.getDeclaredFields()) {
                        field.setAccessible(true);
                        Object obj = field.get(null);
                        if (Unsafe.class.isInstance(obj)) {
                            return (Unsafe) Unsafe.class.cast(obj);
                        }
                    }
                    return null;
                }
            });
        } catch (Throwable unused) {
            return null;
        }
    }

    private static d d() {
        Unsafe unsafe = f9022c;
        if (unsafe == null) {
            return null;
        }
        if (com.google.b.d.a()) {
            if (e) {
                return new b(unsafe);
            }
            if (f) {
                return new a(unsafe);
            }
            return null;
        }
        return new c(unsafe);
    }

    private static boolean e() {
        Unsafe unsafe = f9022c;
        if (unsafe == null) {
            return false;
        }
        try {
            Class<?> cls = unsafe.getClass();
            cls.getMethod("objectFieldOffset", Field.class);
            cls.getMethod("arrayBaseOffset", Class.class);
            cls.getMethod("arrayIndexScale", Class.class);
            cls.getMethod("getInt", Object.class, Long.TYPE);
            cls.getMethod("putInt", Object.class, Long.TYPE, Integer.TYPE);
            cls.getMethod("getLong", Object.class, Long.TYPE);
            cls.getMethod("putLong", Object.class, Long.TYPE, Long.TYPE);
            cls.getMethod("getObject", Object.class, Long.TYPE);
            cls.getMethod("putObject", Object.class, Long.TYPE, Object.class);
            if (com.google.b.d.a()) {
                return true;
            }
            cls.getMethod("getByte", Object.class, Long.TYPE);
            cls.getMethod("putByte", Object.class, Long.TYPE, Byte.TYPE);
            cls.getMethod("getBoolean", Object.class, Long.TYPE);
            cls.getMethod("putBoolean", Object.class, Long.TYPE, Boolean.TYPE);
            cls.getMethod("getFloat", Object.class, Long.TYPE);
            cls.getMethod("putFloat", Object.class, Long.TYPE, Float.TYPE);
            cls.getMethod("getDouble", Object.class, Long.TYPE);
            cls.getMethod("putDouble", Object.class, Long.TYPE, Double.TYPE);
            return true;
        } catch (Throwable th) {
            Logger.getLogger(bt.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
            return false;
        }
    }

    private static boolean f() {
        Unsafe unsafe = f9022c;
        if (unsafe == null) {
            return false;
        }
        try {
            Class<?> cls = unsafe.getClass();
            cls.getMethod("objectFieldOffset", Field.class);
            cls.getMethod("getLong", Object.class, Long.TYPE);
            if (g() == null) {
                return false;
            }
            if (com.google.b.d.a()) {
                return true;
            }
            cls.getMethod("getByte", Long.TYPE);
            cls.getMethod("putByte", Long.TYPE, Byte.TYPE);
            cls.getMethod("getInt", Long.TYPE);
            cls.getMethod("putInt", Long.TYPE, Integer.TYPE);
            cls.getMethod("getLong", Long.TYPE);
            cls.getMethod("putLong", Long.TYPE, Long.TYPE);
            cls.getMethod("copyMemory", Long.TYPE, Long.TYPE, Long.TYPE);
            cls.getMethod("copyMemory", Object.class, Long.TYPE, Object.class, Long.TYPE, Long.TYPE);
            return true;
        } catch (Throwable th) {
            Logger.getLogger(bt.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
            return false;
        }
    }

    private static boolean d(Class<?> cls) {
        if (!com.google.b.d.a()) {
            return false;
        }
        try {
            Class<?> cls2 = f9023d;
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

    private static Field g() {
        Field fieldA;
        if (com.google.b.d.a() && (fieldA = a((Class<?>) Buffer.class, "effectiveDirectAddress")) != null) {
            return fieldA;
        }
        Field fieldA2 = a((Class<?>) Buffer.class, "address");
        if (fieldA2 == null || fieldA2.getType() != Long.TYPE) {
            return null;
        }
        return fieldA2;
    }

    private static long b(Field field) {
        d dVar;
        if (field == null || (dVar = g) == null) {
            return -1L;
        }
        return dVar.a(field);
    }

    private static Field a(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static abstract class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Unsafe f9024a;

        public abstract byte a(Object obj, long j);

        public abstract void a(Object obj, long j, byte b2);

        public abstract void a(Object obj, long j, double d2);

        public abstract void a(Object obj, long j, float f);

        public abstract void a(Object obj, long j, boolean z);

        public abstract boolean b(Object obj, long j);

        public abstract float c(Object obj, long j);

        public abstract double d(Object obj, long j);

        d(Unsafe unsafe) {
            this.f9024a = unsafe;
        }

        public final long a(Field field) {
            return this.f9024a.objectFieldOffset(field);
        }

        public final int e(Object obj, long j) {
            return this.f9024a.getInt(obj, j);
        }

        public final void a(Object obj, long j, int i) {
            this.f9024a.putInt(obj, j, i);
        }

        public final long f(Object obj, long j) {
            return this.f9024a.getLong(obj, j);
        }

        public final void a(Object obj, long j, long j2) {
            this.f9024a.putLong(obj, j, j2);
        }

        public final Object g(Object obj, long j) {
            return this.f9024a.getObject(obj, j);
        }

        public final void a(Object obj, long j, Object obj2) {
            this.f9024a.putObject(obj, j, obj2);
        }

        public final int a(Class<?> cls) {
            return this.f9024a.arrayBaseOffset(cls);
        }

        public final int b(Class<?> cls) {
            return this.f9024a.arrayIndexScale(cls);
        }
    }

    private static final class c extends d {
        c(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.b.bt.d
        public byte a(Object obj, long j) {
            return this.f9024a.getByte(obj, j);
        }

        @Override // com.google.b.bt.d
        public void a(Object obj, long j, byte b2) {
            this.f9024a.putByte(obj, j, b2);
        }

        @Override // com.google.b.bt.d
        public boolean b(Object obj, long j) {
            return this.f9024a.getBoolean(obj, j);
        }

        @Override // com.google.b.bt.d
        public void a(Object obj, long j, boolean z) {
            this.f9024a.putBoolean(obj, j, z);
        }

        @Override // com.google.b.bt.d
        public float c(Object obj, long j) {
            return this.f9024a.getFloat(obj, j);
        }

        @Override // com.google.b.bt.d
        public void a(Object obj, long j, float f) {
            this.f9024a.putFloat(obj, j, f);
        }

        @Override // com.google.b.bt.d
        public double d(Object obj, long j) {
            return this.f9024a.getDouble(obj, j);
        }

        @Override // com.google.b.bt.d
        public void a(Object obj, long j, double d2) {
            this.f9024a.putDouble(obj, j, d2);
        }
    }

    private static final class b extends d {
        b(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.b.bt.d
        public byte a(Object obj, long j) {
            return bt.f9021b ? bt.k(obj, j) : bt.l(obj, j);
        }

        @Override // com.google.b.bt.d
        public void a(Object obj, long j, byte b2) {
            if (bt.f9021b) {
                bt.c(obj, j, b2);
            } else {
                bt.d(obj, j, b2);
            }
        }

        @Override // com.google.b.bt.d
        public boolean b(Object obj, long j) {
            return bt.f9021b ? bt.m(obj, j) : bt.n(obj, j);
        }

        @Override // com.google.b.bt.d
        public void a(Object obj, long j, boolean z) {
            if (bt.f9021b) {
                bt.d(obj, j, z);
            } else {
                bt.e(obj, j, z);
            }
        }

        @Override // com.google.b.bt.d
        public float c(Object obj, long j) {
            return Float.intBitsToFloat(e(obj, j));
        }

        @Override // com.google.b.bt.d
        public void a(Object obj, long j, float f) {
            a(obj, j, Float.floatToIntBits(f));
        }

        @Override // com.google.b.bt.d
        public double d(Object obj, long j) {
            return Double.longBitsToDouble(f(obj, j));
        }

        @Override // com.google.b.bt.d
        public void a(Object obj, long j, double d2) {
            a(obj, j, Double.doubleToLongBits(d2));
        }
    }

    private static final class a extends d {
        a(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.b.bt.d
        public byte a(Object obj, long j) {
            return bt.f9021b ? bt.k(obj, j) : bt.l(obj, j);
        }

        @Override // com.google.b.bt.d
        public void a(Object obj, long j, byte b2) {
            if (bt.f9021b) {
                bt.c(obj, j, b2);
            } else {
                bt.d(obj, j, b2);
            }
        }

        @Override // com.google.b.bt.d
        public boolean b(Object obj, long j) {
            return bt.f9021b ? bt.m(obj, j) : bt.n(obj, j);
        }

        @Override // com.google.b.bt.d
        public void a(Object obj, long j, boolean z) {
            if (bt.f9021b) {
                bt.d(obj, j, z);
            } else {
                bt.e(obj, j, z);
            }
        }

        @Override // com.google.b.bt.d
        public float c(Object obj, long j) {
            return Float.intBitsToFloat(e(obj, j));
        }

        @Override // com.google.b.bt.d
        public void a(Object obj, long j, float f) {
            a(obj, j, Float.floatToIntBits(f));
        }

        @Override // com.google.b.bt.d
        public double d(Object obj, long j) {
            return Double.longBitsToDouble(f(obj, j));
        }

        @Override // com.google.b.bt.d
        public void a(Object obj, long j, double d2) {
            a(obj, j, Double.doubleToLongBits(d2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte k(Object obj, long j2) {
        return (byte) ((a(obj, (-4) & j2) >>> ((int) (((~j2) & 3) << 3))) & 255);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte l(Object obj, long j2) {
        return (byte) ((a(obj, (-4) & j2) >>> ((int) ((j2 & 3) << 3))) & 255);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(Object obj, long j2, byte b2) {
        long j3 = (-4) & j2;
        int iA = a(obj, j3);
        int i2 = ((~((int) j2)) & 3) << 3;
        a(obj, j3, ((255 & b2) << i2) | (iA & (~(255 << i2))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(Object obj, long j2, byte b2) {
        long j3 = (-4) & j2;
        int i2 = (((int) j2) & 3) << 3;
        a(obj, j3, ((255 & b2) << i2) | (a(obj, j3) & (~(255 << i2))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean m(Object obj, long j2) {
        return k(obj, j2) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean n(Object obj, long j2) {
        return l(obj, j2) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(Object obj, long j2, boolean z) {
        c(obj, j2, z ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void e(Object obj, long j2, boolean z) {
        d(obj, j2, z ? (byte) 1 : (byte) 0);
    }
}
