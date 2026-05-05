package androidx.camera.a.a.a;

import com.karumi.dexter.BuildConfig;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes.dex */
final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Charset f909a = StandardCharsets.US_ASCII;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final String[] f910b = {BuildConfig.FLAVOR, "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int[] f911c = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final byte[] f912d = {65, 83, 67, 73, 73, 0, 0, 0};
    public final int e;
    public final int f;
    public final long g;
    public final byte[] h;

    d(int i, int i2, byte[] bArr) {
        this(i, i2, -1L, bArr);
    }

    d(int i, int i2, long j, byte[] bArr) {
        this.e = i;
        this.f = i2;
        this.g = j;
        this.h = bArr;
    }

    public static d a(int[] iArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[f911c[3] * iArr.length]);
        byteBufferWrap.order(byteOrder);
        for (int i : iArr) {
            byteBufferWrap.putShort((short) i);
        }
        return new d(3, iArr.length, byteBufferWrap.array());
    }

    public static d a(long[] jArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[f911c[4] * jArr.length]);
        byteBufferWrap.order(byteOrder);
        for (long j : jArr) {
            byteBufferWrap.putInt((int) j);
        }
        return new d(4, jArr.length, byteBufferWrap.array());
    }

    public static d a(long j, ByteOrder byteOrder) {
        return a(new long[]{j}, byteOrder);
    }

    public static d b(int[] iArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[f911c[9] * iArr.length]);
        byteBufferWrap.order(byteOrder);
        for (int i : iArr) {
            byteBufferWrap.putInt(i);
        }
        return new d(9, iArr.length, byteBufferWrap.array());
    }

    public static d a(String str) {
        if (str.length() == 1 && str.charAt(0) >= '0' && str.charAt(0) <= '1') {
            return new d(1, 1, new byte[]{(byte) (str.charAt(0) - '0')});
        }
        byte[] bytes = str.getBytes(f909a);
        return new d(1, bytes.length, bytes);
    }

    public static d b(String str) {
        byte[] bytes = (str + (char) 0).getBytes(f909a);
        return new d(2, bytes.length, bytes);
    }

    public static d a(h[] hVarArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[f911c[5] * hVarArr.length]);
        byteBufferWrap.order(byteOrder);
        for (h hVar : hVarArr) {
            byteBufferWrap.putInt((int) hVar.a());
            byteBufferWrap.putInt((int) hVar.b());
        }
        return new d(5, hVarArr.length, byteBufferWrap.array());
    }

    public static d b(h[] hVarArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[f911c[10] * hVarArr.length]);
        byteBufferWrap.order(byteOrder);
        for (h hVar : hVarArr) {
            byteBufferWrap.putInt((int) hVar.a());
            byteBufferWrap.putInt((int) hVar.b());
        }
        return new d(10, hVarArr.length, byteBufferWrap.array());
    }

    public static d a(double[] dArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[f911c[12] * dArr.length]);
        byteBufferWrap.order(byteOrder);
        for (double d2 : dArr) {
            byteBufferWrap.putDouble(d2);
        }
        return new d(12, dArr.length, byteBufferWrap.array());
    }

    public String toString() {
        return "(" + f910b[this.e] + ", data length:" + this.h.length + ")";
    }

    public int a() {
        return f911c[this.e] * this.f;
    }
}
