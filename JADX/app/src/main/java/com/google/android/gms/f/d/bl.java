package com.google.android.gms.f.d;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class bl {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f5453b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ByteBuffer f5455d;
    private static final am e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Charset f5452a = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Charset f5454c = Charset.forName("ISO-8859-1");

    static {
        byte[] bArr = new byte[0];
        f5453b = bArr;
        f5455d = ByteBuffer.wrap(bArr);
        e = am.a(bArr, 0, bArr.length, false);
    }

    static int a(int i, byte[] bArr, int i2, int i3) {
        for (int i4 = i2; i4 < i2 + i3; i4++) {
            i = (i * 31) + bArr[i4];
        }
        return i;
    }

    public static int a(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public static int a(boolean z) {
        return z ? 1231 : 1237;
    }

    static <T> T a(T t) {
        Objects.requireNonNull(t);
        return t;
    }

    static Object a(Object obj, Object obj2) {
        return ((cs) obj).i().a((cs) obj2).f();
    }

    static <T> T a(T t, String str) {
        Objects.requireNonNull(t, str);
        return t;
    }

    static boolean a(cs csVar) {
        return false;
    }

    public static boolean a(byte[] bArr) {
        return el.a(bArr);
    }

    public static String b(byte[] bArr) {
        return new String(bArr, f5452a);
    }

    public static int c(byte[] bArr) {
        int length = bArr.length;
        int iA = a(length, bArr, 0, length);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }
}
