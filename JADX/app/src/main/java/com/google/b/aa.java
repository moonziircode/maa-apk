package com.google.b;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.List;
import java.util.Objects;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class aa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Charset f8915a = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Charset f8916b = Charset.forName("ISO-8859-1");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f8917c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ByteBuffer f8918d;
    public static final com.google.b.i e;

    public interface a extends j<Boolean> {
    }

    public interface b extends j<Double> {
    }

    public interface c {
        int a();
    }

    public interface d<T extends c> {
        T b(int i);
    }

    public interface e {
        boolean a(int i);
    }

    public interface f extends j<Float> {
    }

    public interface g extends j<Integer> {
        g a(int i);

        int c(int i);

        void d(int i);
    }

    public interface i extends j<Long> {
    }

    public interface j<E> extends List<E>, RandomAccess {
        boolean a();

        void b();

        j<E> e(int i);
    }

    public static int a(long j2) {
        return (int) (j2 ^ (j2 >>> 32));
    }

    public static int a(boolean z) {
        return z ? 1231 : 1237;
    }

    static {
        byte[] bArr = new byte[0];
        f8917c = bArr;
        f8918d = ByteBuffer.wrap(bArr);
        e = com.google.b.i.a(bArr);
    }

    static <T> T a(T t) {
        Objects.requireNonNull(t);
        return t;
    }

    static <T> T a(T t, String str) {
        Objects.requireNonNull(t, str);
        return t;
    }

    public static boolean a(byte[] bArr) {
        return bu.a(bArr);
    }

    public static String b(byte[] bArr) {
        return new String(bArr, f8915a);
    }

    public static int c(byte[] bArr) {
        return a(bArr, 0, bArr.length);
    }

    static int a(byte[] bArr, int i2, int i3) {
        int iA = a(i3, bArr, i2, i3);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }

    static int a(int i2, byte[] bArr, int i3, int i4) {
        for (int i5 = i3; i5 < i3 + i4; i5++) {
            i2 = (i2 * 31) + bArr[i5];
        }
        return i2;
    }

    static Object a(Object obj, Object obj2) {
        return ((ar) obj).L().c((ar) obj2).p();
    }

    public static class h<F, T> extends AbstractList<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<F> f8919a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a<F, T> f8920b;

        public interface a<F, T> {
            T a(F f);
        }

        @Override // java.util.AbstractList, java.util.List
        public T get(int i) {
            return (T) this.f8920b.a(this.f8919a.get(i));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f8919a.size();
        }
    }
}
