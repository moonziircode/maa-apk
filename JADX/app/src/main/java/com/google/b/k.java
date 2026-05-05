package com.google.b;

import com.google.b.bu;
import java.io.IOException;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class k extends g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Logger f9074b = Logger.getLogger(k.class.getName());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f9075c = bt.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    l f9076a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f9077d;

    public static int b(double d2) {
        return 8;
    }

    public static int b(float f) {
        return 4;
    }

    public static int b(boolean z) {
        return 1;
    }

    public static int g(long j) {
        int i;
        if (((-128) & j) == 0) {
            return 1;
        }
        if (j < 0) {
            return 10;
        }
        if (((-34359738368L) & j) != 0) {
            i = 6;
            j >>>= 28;
        } else {
            i = 2;
        }
        if (((-2097152) & j) != 0) {
            i += 2;
            j >>>= 14;
        }
        return (j & (-16384)) != 0 ? i + 1 : i;
    }

    public static int i(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }

    public static int i(long j) {
        return 8;
    }

    public static int j(long j) {
        return 8;
    }

    public static int k(int i) {
        return 4;
    }

    public static long k(long j) {
        return (j >> 63) ^ (j << 1);
    }

    public static int l(int i) {
        return 4;
    }

    public static int o(int i) {
        return (i >> 31) ^ (i << 1);
    }

    public abstract void a(byte b2) throws IOException;

    public abstract void a(int i) throws IOException;

    public abstract void a(int i, int i2) throws IOException;

    public abstract void a(int i, ar arVar) throws IOException;

    abstract void a(int i, ar arVar, bi biVar) throws IOException;

    public abstract void a(int i, h hVar) throws IOException;

    public abstract void a(int i, String str) throws IOException;

    public abstract void a(int i, boolean z) throws IOException;

    public abstract void a(ar arVar) throws IOException;

    public abstract void a(h hVar) throws IOException;

    public abstract void a(String str) throws IOException;

    @Override // com.google.b.g
    public abstract void a(byte[] bArr, int i, int i2) throws IOException;

    public abstract int b();

    public abstract void b(int i) throws IOException;

    public abstract void b(int i, int i2) throws IOException;

    public abstract void b(int i, long j) throws IOException;

    public abstract void b(int i, h hVar) throws IOException;

    public abstract void b(long j) throws IOException;

    public abstract void c(int i, int i2) throws IOException;

    abstract void c(byte[] bArr, int i, int i2) throws IOException;

    public abstract void d(int i) throws IOException;

    public abstract void d(int i, long j) throws IOException;

    public abstract void d(long j) throws IOException;

    public abstract void e(int i, int i2) throws IOException;

    public static k a(byte[] bArr) {
        return b(bArr, 0, bArr.length);
    }

    public static k b(byte[] bArr, int i, int i2) {
        return new a(bArr, i, i2);
    }

    boolean a() {
        return this.f9077d;
    }

    private k() {
    }

    public final void d(int i, int i2) throws IOException {
        c(i, o(i2));
    }

    public final void f(int i, int i2) throws IOException {
        e(i, i2);
    }

    public final void a(int i, long j) throws IOException {
        b(i, j);
    }

    public final void c(int i, long j) throws IOException {
        b(i, k(j));
    }

    public final void e(int i, long j) throws IOException {
        d(i, j);
    }

    public final void a(int i, float f) throws IOException {
        e(i, Float.floatToRawIntBits(f));
    }

    public final void a(int i, double d2) throws IOException {
        d(i, Double.doubleToRawLongBits(d2));
    }

    public final void g(int i, int i2) throws IOException {
        b(i, i2);
    }

    public final void c(int i) throws IOException {
        b(o(i));
    }

    public final void e(int i) throws IOException {
        d(i);
    }

    public final void a(long j) throws IOException {
        b(j);
    }

    public final void c(long j) throws IOException {
        b(k(j));
    }

    public final void e(long j) throws IOException {
        d(j);
    }

    public final void a(float f) throws IOException {
        d(Float.floatToRawIntBits(f));
    }

    public final void a(double d2) throws IOException {
        d(Double.doubleToRawLongBits(d2));
    }

    public final void a(boolean z) throws IOException {
        a(z ? (byte) 1 : (byte) 0);
    }

    public final void f(int i) throws IOException {
        a(i);
    }

    public final void b(byte[] bArr) throws IOException {
        c(bArr, 0, bArr.length);
    }

    public static int h(int i, int i2) {
        return g(i) + h(i2);
    }

    public static int i(int i, int i2) {
        return g(i) + i(i2);
    }

    public static int j(int i, int i2) {
        return g(i) + j(i2);
    }

    public static int k(int i, int i2) {
        return g(i) + k(i2);
    }

    public static int l(int i, int i2) {
        return g(i) + l(i2);
    }

    public static int f(int i, long j) {
        return g(i) + f(j);
    }

    public static int g(int i, long j) {
        return g(i) + g(j);
    }

    public static int h(int i, long j) {
        return g(i) + h(j);
    }

    public static int i(int i, long j) {
        return g(i) + i(j);
    }

    public static int j(int i, long j) {
        return g(i) + j(j);
    }

    public static int b(int i, float f) {
        return g(i) + b(f);
    }

    public static int b(int i, double d2) {
        return g(i) + b(d2);
    }

    public static int b(int i, boolean z) {
        return g(i) + b(z);
    }

    public static int m(int i, int i2) {
        return g(i) + m(i2);
    }

    public static int b(int i, String str) {
        return g(i) + b(str);
    }

    public static int c(int i, h hVar) {
        return g(i) + b(hVar);
    }

    public static int a(int i, ae aeVar) {
        return g(i) + a(aeVar);
    }

    public static int b(int i, ar arVar) {
        return g(i) + b(arVar);
    }

    static int b(int i, ar arVar, bi biVar) {
        return g(i) + a(arVar, biVar);
    }

    public static int c(int i, ar arVar) {
        return (g(1) * 2) + i(2, i) + b(3, arVar);
    }

    public static int d(int i, h hVar) {
        return (g(1) * 2) + i(2, i) + c(3, hVar);
    }

    public static int b(int i, ae aeVar) {
        return (g(1) * 2) + i(2, i) + a(3, aeVar);
    }

    public static int g(int i) {
        return i(bv.a(i, 0));
    }

    public static int h(int i) {
        if (i >= 0) {
            return i(i);
        }
        return 10;
    }

    public static int j(int i) {
        return i(o(i));
    }

    public static int f(long j) {
        return g(j);
    }

    public static int h(long j) {
        return g(k(j));
    }

    public static int m(int i) {
        return h(i);
    }

    public static int b(String str) {
        int length;
        try {
            length = bu.a(str);
        } catch (bu.d unused) {
            length = str.getBytes(aa.f8915a).length;
        }
        return n(length);
    }

    public static int a(ae aeVar) {
        return n(aeVar.b());
    }

    public static int b(h hVar) {
        return n(hVar.b());
    }

    public static int c(byte[] bArr) {
        return n(bArr.length);
    }

    public static int b(ar arVar) {
        return n(arVar.H());
    }

    static int a(ar arVar, bi biVar) {
        return n(((com.google.b.a) arVar).a(biVar));
    }

    static int n(int i) {
        return i(i) + i;
    }

    public final void c() {
        if (b() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    public static class b extends IOException {
        b() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }

        b(Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
        }

        b(String str, Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.: " + str, th);
        }
    }

    final void a(String str, bu.d dVar) throws IOException {
        f9074b.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) dVar);
        byte[] bytes = str.getBytes(aa.f8915a);
        try {
            b(bytes.length);
            a(bytes, 0, bytes.length);
        } catch (b e) {
            throw e;
        } catch (IndexOutOfBoundsException e2) {
            throw new b(e2);
        }
    }

    @Deprecated
    public final void d(int i, ar arVar) throws IOException {
        a(i, 3);
        c(arVar);
        a(i, 4);
    }

    @Deprecated
    final void c(int i, ar arVar, bi biVar) throws IOException {
        a(i, 3);
        b(arVar, biVar);
        a(i, 4);
    }

    @Deprecated
    public final void c(ar arVar) throws IOException {
        arVar.a(this);
    }

    @Deprecated
    final void b(ar arVar, bi biVar) throws IOException {
        biVar.a(arVar, this.f9076a);
    }

    @Deprecated
    static int d(int i, ar arVar, bi biVar) {
        return (g(i) * 2) + c(arVar, biVar);
    }

    @Deprecated
    public static int d(ar arVar) {
        return arVar.H();
    }

    @Deprecated
    static int c(ar arVar, bi biVar) {
        return ((com.google.b.a) arVar).a(biVar);
    }

    @Deprecated
    public static int p(int i) {
        return i(i);
    }

    private static class a extends k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f9078b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f9079c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f9080d;
        private int e;

        a(byte[] bArr, int i, int i2) {
            super();
            Objects.requireNonNull(bArr, "buffer");
            int i3 = i + i2;
            if ((i | i2 | (bArr.length - i3)) < 0) {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)));
            }
            this.f9078b = bArr;
            this.f9079c = i;
            this.e = i;
            this.f9080d = i3;
        }

        @Override // com.google.b.k
        public final void a(int i, int i2) throws IOException {
            b(bv.a(i, i2));
        }

        @Override // com.google.b.k
        public final void b(int i, int i2) throws IOException {
            a(i, 0);
            a(i2);
        }

        @Override // com.google.b.k
        public final void c(int i, int i2) throws IOException {
            a(i, 0);
            b(i2);
        }

        @Override // com.google.b.k
        public final void e(int i, int i2) throws IOException {
            a(i, 5);
            d(i2);
        }

        @Override // com.google.b.k
        public final void b(int i, long j) throws IOException {
            a(i, 0);
            b(j);
        }

        @Override // com.google.b.k
        public final void d(int i, long j) throws IOException {
            a(i, 1);
            d(j);
        }

        @Override // com.google.b.k
        public final void a(int i, boolean z) throws IOException {
            a(i, 0);
            a(z ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.b.k
        public final void a(int i, String str) throws IOException {
            a(i, 2);
            a(str);
        }

        @Override // com.google.b.k
        public final void a(int i, h hVar) throws IOException {
            a(i, 2);
            a(hVar);
        }

        @Override // com.google.b.k
        public final void a(h hVar) throws IOException {
            b(hVar.b());
            hVar.a(this);
        }

        @Override // com.google.b.k
        public final void c(byte[] bArr, int i, int i2) throws IOException {
            b(i2);
            d(bArr, i, i2);
        }

        public final void e(int i, ar arVar) throws IOException {
            a(i, 2);
            a(arVar);
        }

        @Override // com.google.b.k
        final void a(int i, ar arVar, bi biVar) throws IOException {
            a(i, 2);
            b(((com.google.b.a) arVar).a(biVar));
            biVar.a(arVar, this.f9076a);
        }

        @Override // com.google.b.k
        public final void a(int i, ar arVar) throws IOException {
            a(1, 3);
            c(2, i);
            e(3, arVar);
            a(1, 4);
        }

        @Override // com.google.b.k
        public final void b(int i, h hVar) throws IOException {
            a(1, 3);
            c(2, i);
            a(3, hVar);
            a(1, 4);
        }

        @Override // com.google.b.k
        public final void a(ar arVar) throws IOException {
            b(arVar.H());
            arVar.a(this);
        }

        @Override // com.google.b.k
        public final void a(byte b2) throws IOException {
            try {
                byte[] bArr = this.f9078b;
                int i = this.e;
                this.e = i + 1;
                bArr[i] = b2;
            } catch (IndexOutOfBoundsException e) {
                throw new b(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.e), Integer.valueOf(this.f9080d), 1), e);
            }
        }

        @Override // com.google.b.k
        public final void a(int i) throws IOException {
            if (i >= 0) {
                b(i);
            } else {
                b(i);
            }
        }

        @Override // com.google.b.k
        public final void b(int i) throws IOException {
            if (!k.f9075c || d.a() || b() < 5) {
                while ((i & (-128)) != 0) {
                    try {
                        byte[] bArr = this.f9078b;
                        int i2 = this.e;
                        this.e = i2 + 1;
                        bArr[i2] = (byte) ((i & 127) | 128);
                        i >>>= 7;
                    } catch (IndexOutOfBoundsException e) {
                        throw new b(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.e), Integer.valueOf(this.f9080d), 1), e);
                    }
                }
                byte[] bArr2 = this.f9078b;
                int i3 = this.e;
                this.e = i3 + 1;
                bArr2[i3] = (byte) i;
                return;
            }
            if ((i & (-128)) == 0) {
                byte[] bArr3 = this.f9078b;
                int i4 = this.e;
                this.e = i4 + 1;
                bt.a(bArr3, i4, (byte) i);
                return;
            }
            byte[] bArr4 = this.f9078b;
            int i5 = this.e;
            this.e = i5 + 1;
            bt.a(bArr4, i5, (byte) (i | 128));
            int i6 = i >>> 7;
            if ((i6 & (-128)) == 0) {
                byte[] bArr5 = this.f9078b;
                int i7 = this.e;
                this.e = i7 + 1;
                bt.a(bArr5, i7, (byte) i6);
                return;
            }
            byte[] bArr6 = this.f9078b;
            int i8 = this.e;
            this.e = i8 + 1;
            bt.a(bArr6, i8, (byte) (i6 | 128));
            int i9 = i6 >>> 7;
            if ((i9 & (-128)) == 0) {
                byte[] bArr7 = this.f9078b;
                int i10 = this.e;
                this.e = i10 + 1;
                bt.a(bArr7, i10, (byte) i9);
                return;
            }
            byte[] bArr8 = this.f9078b;
            int i11 = this.e;
            this.e = i11 + 1;
            bt.a(bArr8, i11, (byte) (i9 | 128));
            int i12 = i9 >>> 7;
            if ((i12 & (-128)) == 0) {
                byte[] bArr9 = this.f9078b;
                int i13 = this.e;
                this.e = i13 + 1;
                bt.a(bArr9, i13, (byte) i12);
                return;
            }
            byte[] bArr10 = this.f9078b;
            int i14 = this.e;
            this.e = i14 + 1;
            bt.a(bArr10, i14, (byte) (i12 | 128));
            byte[] bArr11 = this.f9078b;
            int i15 = this.e;
            this.e = i15 + 1;
            bt.a(bArr11, i15, (byte) (i12 >>> 7));
        }

        @Override // com.google.b.k
        public final void d(int i) throws IOException {
            try {
                byte[] bArr = this.f9078b;
                int i2 = this.e;
                int i3 = i2 + 1;
                this.e = i3;
                bArr[i2] = (byte) (i & 255);
                int i4 = i3 + 1;
                this.e = i4;
                bArr[i3] = (byte) ((i >> 8) & 255);
                int i5 = i4 + 1;
                this.e = i5;
                bArr[i4] = (byte) ((i >> 16) & 255);
                this.e = i5 + 1;
                bArr[i5] = (byte) ((i >> 24) & 255);
            } catch (IndexOutOfBoundsException e) {
                throw new b(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.e), Integer.valueOf(this.f9080d), 1), e);
            }
        }

        @Override // com.google.b.k
        public final void b(long j) throws IOException {
            if (k.f9075c && b() >= 10) {
                while ((j & (-128)) != 0) {
                    byte[] bArr = this.f9078b;
                    int i = this.e;
                    this.e = i + 1;
                    bt.a(bArr, i, (byte) ((((int) j) & 127) | 128));
                    j >>>= 7;
                }
                byte[] bArr2 = this.f9078b;
                int i2 = this.e;
                this.e = i2 + 1;
                bt.a(bArr2, i2, (byte) j);
                return;
            }
            while ((j & (-128)) != 0) {
                try {
                    byte[] bArr3 = this.f9078b;
                    int i3 = this.e;
                    this.e = i3 + 1;
                    bArr3[i3] = (byte) ((((int) j) & 127) | 128);
                    j >>>= 7;
                } catch (IndexOutOfBoundsException e) {
                    throw new b(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.e), Integer.valueOf(this.f9080d), 1), e);
                }
            }
            byte[] bArr4 = this.f9078b;
            int i4 = this.e;
            this.e = i4 + 1;
            bArr4[i4] = (byte) j;
        }

        @Override // com.google.b.k
        public final void d(long j) throws IOException {
            try {
                byte[] bArr = this.f9078b;
                int i = this.e;
                int i2 = i + 1;
                this.e = i2;
                bArr[i] = (byte) (((int) j) & 255);
                int i3 = i2 + 1;
                this.e = i3;
                bArr[i2] = (byte) (((int) (j >> 8)) & 255);
                int i4 = i3 + 1;
                this.e = i4;
                bArr[i3] = (byte) (((int) (j >> 16)) & 255);
                int i5 = i4 + 1;
                this.e = i5;
                bArr[i4] = (byte) (((int) (j >> 24)) & 255);
                int i6 = i5 + 1;
                this.e = i6;
                bArr[i5] = (byte) (((int) (j >> 32)) & 255);
                int i7 = i6 + 1;
                this.e = i7;
                bArr[i6] = (byte) (((int) (j >> 40)) & 255);
                int i8 = i7 + 1;
                this.e = i8;
                bArr[i7] = (byte) (((int) (j >> 48)) & 255);
                this.e = i8 + 1;
                bArr[i8] = (byte) (((int) (j >> 56)) & 255);
            } catch (IndexOutOfBoundsException e) {
                throw new b(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.e), Integer.valueOf(this.f9080d), 1), e);
            }
        }

        public final void d(byte[] bArr, int i, int i2) throws IOException {
            try {
                System.arraycopy(bArr, i, this.f9078b, this.e, i2);
                this.e += i2;
            } catch (IndexOutOfBoundsException e) {
                throw new b(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.e), Integer.valueOf(this.f9080d), Integer.valueOf(i2)), e);
            }
        }

        @Override // com.google.b.k, com.google.b.g
        public final void a(byte[] bArr, int i, int i2) throws IOException {
            d(bArr, i, i2);
        }

        @Override // com.google.b.k
        public final void a(String str) throws IOException {
            int i = this.e;
            try {
                int i2 = i(str.length() * 3);
                int i3 = i(str.length());
                if (i3 == i2) {
                    int i4 = i + i3;
                    this.e = i4;
                    int iA = bu.a(str, this.f9078b, i4, b());
                    this.e = i;
                    b((iA - i) - i3);
                    this.e = iA;
                } else {
                    b(bu.a(str));
                    this.e = bu.a(str, this.f9078b, this.e, b());
                }
            } catch (bu.d e) {
                this.e = i;
                a(str, e);
            } catch (IndexOutOfBoundsException e2) {
                throw new b(e2);
            }
        }

        @Override // com.google.b.k
        public final int b() {
            return this.f9080d - this.e;
        }
    }
}
