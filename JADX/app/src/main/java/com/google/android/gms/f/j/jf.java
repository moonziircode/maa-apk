package com.google.android.gms.f.j;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class jf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Charset f6066a = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Charset f6067b = Charset.forName("ISO-8859-1");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f6068c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ByteBuffer f6069d;
    public static final hz e;

    static {
        byte[] bArr = new byte[0];
        f6068c = bArr;
        f6069d = ByteBuffer.wrap(bArr);
        int i = hz.f6022a;
        hx hxVar = new hx(bArr, 0, 0, false, null);
        try {
            hxVar.a(0);
            e = hxVar;
        } catch (jh e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    static int a(int i, byte[] bArr, int i2, int i3) {
        for (int i4 = 0; i4 < i3; i4++) {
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

    public static int a(byte[] bArr) {
        int length = bArr.length;
        int iA = a(length, bArr, 0, length);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }

    static <T> T a(T t) {
        Objects.requireNonNull(t);
        return t;
    }

    static Object a(Object obj, Object obj2) {
        return ((kf) obj).as().a((kf) obj2).x();
    }

    static <T> T a(T t, String str) {
        Objects.requireNonNull(t, str);
        return t;
    }

    public static String b(byte[] bArr) {
        return new String(bArr, f6066a);
    }

    public static boolean c(byte[] bArr) {
        return lx.a(bArr);
    }
}
