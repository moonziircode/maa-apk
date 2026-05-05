package com.google.b;

import com.google.crypto.tink.shaded.protobuf.Reader;
import com.karumi.dexter.BuildConfig;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f9065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f9066b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f9067c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    j f9068d;
    private boolean e;

    public static long a(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    public static int e(int i) {
        return (-(i & 1)) ^ (i >>> 1);
    }

    public abstract int a() throws IOException;

    public abstract void a(int i) throws ab;

    public abstract double b() throws IOException;

    public abstract boolean b(int i) throws IOException;

    public abstract float c() throws IOException;

    public abstract int c(int i) throws ab;

    public abstract long d() throws IOException;

    public abstract void d(int i);

    public abstract long e() throws IOException;

    public abstract int f() throws IOException;

    public abstract long g() throws IOException;

    public abstract int h() throws IOException;

    public abstract boolean i() throws IOException;

    public abstract String j() throws IOException;

    public abstract String k() throws IOException;

    public abstract h l() throws IOException;

    public abstract int m() throws IOException;

    public abstract int n() throws IOException;

    public abstract int o() throws IOException;

    public abstract long p() throws IOException;

    public abstract int q() throws IOException;

    public abstract long r() throws IOException;

    abstract long s() throws IOException;

    public abstract boolean t() throws IOException;

    public abstract int u();

    public static i a(byte[] bArr) {
        return a(bArr, 0, bArr.length);
    }

    public static i a(byte[] bArr, int i, int i2) {
        return a(bArr, i, i2, false);
    }

    static i a(byte[] bArr, int i, int i2, boolean z) {
        a aVar = new a(bArr, i, i2, z);
        try {
            aVar.c(i2);
            return aVar;
        } catch (ab e) {
            throw new IllegalArgumentException(e);
        }
    }

    private i() {
        this.f9066b = 100;
        this.f9067c = Reader.READ_DONE;
        this.e = false;
    }

    private static final class a extends i {
        private final byte[] e;
        private final boolean f;
        private int g;
        private int h;
        private int i;
        private int j;
        private int k;
        private boolean l;
        private int m;

        private a(byte[] bArr, int i, int i2, boolean z) {
            super();
            this.m = Reader.READ_DONE;
            this.e = bArr;
            this.g = i2 + i;
            this.i = i;
            this.j = i;
            this.f = z;
        }

        @Override // com.google.b.i
        public int a() throws IOException {
            if (t()) {
                this.k = 0;
                return 0;
            }
            int iW = w();
            this.k = iW;
            if (bv.b(iW) == 0) {
                throw ab.d();
            }
            return this.k;
        }

        @Override // com.google.b.i
        public void a(int i) throws ab {
            if (this.k != i) {
                throw ab.e();
            }
        }

        @Override // com.google.b.i
        public boolean b(int i) throws IOException {
            int iA = bv.a(i);
            if (iA == 0) {
                B();
                return true;
            }
            if (iA == 1) {
                g(8);
                return true;
            }
            if (iA == 2) {
                g(w());
                return true;
            }
            if (iA == 3) {
                v();
                a(bv.a(bv.b(i), 4));
                return true;
            }
            if (iA == 4) {
                return false;
            }
            if (iA == 5) {
                g(4);
                return true;
            }
            throw ab.f();
        }

        public void v() throws IOException {
            int iA;
            do {
                iA = a();
                if (iA == 0) {
                    return;
                }
            } while (b(iA));
        }

        @Override // com.google.b.i
        public double b() throws IOException {
            return Double.longBitsToDouble(z());
        }

        @Override // com.google.b.i
        public float c() throws IOException {
            return Float.intBitsToFloat(y());
        }

        @Override // com.google.b.i
        public long d() throws IOException {
            return x();
        }

        @Override // com.google.b.i
        public long e() throws IOException {
            return x();
        }

        @Override // com.google.b.i
        public int f() throws IOException {
            return w();
        }

        @Override // com.google.b.i
        public long g() throws IOException {
            return z();
        }

        @Override // com.google.b.i
        public int h() throws IOException {
            return y();
        }

        @Override // com.google.b.i
        public boolean i() throws IOException {
            return x() != 0;
        }

        @Override // com.google.b.i
        public String j() throws IOException {
            int iW = w();
            if (iW > 0 && iW <= this.g - this.i) {
                String str = new String(this.e, this.i, iW, aa.f8915a);
                this.i += iW;
                return str;
            }
            if (iW == 0) {
                return BuildConfig.FLAVOR;
            }
            if (iW < 0) {
                throw ab.b();
            }
            throw ab.a();
        }

        @Override // com.google.b.i
        public String k() throws IOException {
            int iW = w();
            if (iW > 0) {
                int i = this.g;
                int i2 = this.i;
                if (iW <= i - i2) {
                    String strB = bu.b(this.e, i2, iW);
                    this.i += iW;
                    return strB;
                }
            }
            if (iW == 0) {
                return BuildConfig.FLAVOR;
            }
            if (iW <= 0) {
                throw ab.b();
            }
            throw ab.a();
        }

        @Override // com.google.b.i
        public h l() throws IOException {
            h hVarA;
            int iW = w();
            if (iW > 0) {
                int i = this.g;
                int i2 = this.i;
                if (iW <= i - i2) {
                    if (this.f && this.l) {
                        hVarA = h.b(this.e, i2, iW);
                    } else {
                        hVarA = h.a(this.e, i2, iW);
                    }
                    this.i += iW;
                    return hVarA;
                }
            }
            if (iW == 0) {
                return h.f9053a;
            }
            return h.a(f(iW));
        }

        @Override // com.google.b.i
        public int m() throws IOException {
            return w();
        }

        @Override // com.google.b.i
        public int n() throws IOException {
            return w();
        }

        @Override // com.google.b.i
        public int o() throws IOException {
            return y();
        }

        @Override // com.google.b.i
        public long p() throws IOException {
            return z();
        }

        @Override // com.google.b.i
        public int q() throws IOException {
            return e(w());
        }

        @Override // com.google.b.i
        public long r() throws IOException {
            return a(x());
        }

        /* JADX WARN: Code restructure failed: missing block: B:33:0x0068, code lost:
        
            if (r2[r3] < 0) goto L34;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public int w() throws java.io.IOException {
            /*
                r5 = this;
                int r0 = r5.i
                int r1 = r5.g
                if (r1 != r0) goto L7
                goto L6a
            L7:
                byte[] r2 = r5.e
                int r3 = r0 + 1
                r0 = r2[r0]
                if (r0 < 0) goto L12
                r5.i = r3
                return r0
            L12:
                int r1 = r1 - r3
                r4 = 9
                if (r1 >= r4) goto L18
                goto L6a
            L18:
                int r1 = r3 + 1
                r3 = r2[r3]
                int r3 = r3 << 7
                r0 = r0 ^ r3
                if (r0 >= 0) goto L24
                r0 = r0 ^ (-128(0xffffffffffffff80, float:NaN))
                goto L70
            L24:
                int r3 = r1 + 1
                r1 = r2[r1]
                int r1 = r1 << 14
                r0 = r0 ^ r1
                if (r0 < 0) goto L31
                r0 = r0 ^ 16256(0x3f80, float:2.278E-41)
            L2f:
                r1 = r3
                goto L70
            L31:
                int r1 = r3 + 1
                r3 = r2[r3]
                int r3 = r3 << 21
                r0 = r0 ^ r3
                if (r0 >= 0) goto L3f
                r2 = -2080896(0xffffffffffe03f80, float:NaN)
                r0 = r0 ^ r2
                goto L70
            L3f:
                int r3 = r1 + 1
                r1 = r2[r1]
                int r4 = r1 << 28
                r0 = r0 ^ r4
                r4 = 266354560(0xfe03f80, float:2.2112565E-29)
                r0 = r0 ^ r4
                if (r1 >= 0) goto L2f
                int r1 = r3 + 1
                r3 = r2[r3]
                if (r3 >= 0) goto L70
                int r3 = r1 + 1
                r1 = r2[r1]
                if (r1 >= 0) goto L2f
                int r1 = r3 + 1
                r3 = r2[r3]
                if (r3 >= 0) goto L70
                int r3 = r1 + 1
                r1 = r2[r1]
                if (r1 >= 0) goto L2f
                int r1 = r3 + 1
                r2 = r2[r3]
                if (r2 >= 0) goto L70
            L6a:
                long r0 = r5.s()
                int r1 = (int) r0
                return r1
            L70:
                r5.i = r1
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.b.i.a.w():int");
        }

        private void B() throws IOException {
            if (this.g - this.i >= 10) {
                C();
            } else {
                D();
            }
        }

        private void C() throws IOException {
            for (int i = 0; i < 10; i++) {
                byte[] bArr = this.e;
                int i2 = this.i;
                this.i = i2 + 1;
                if (bArr[i2] >= 0) {
                    return;
                }
            }
            throw ab.c();
        }

        private void D() throws IOException {
            for (int i = 0; i < 10; i++) {
                if (A() >= 0) {
                    return;
                }
            }
            throw ab.c();
        }

        /* JADX WARN: Code restructure failed: missing block: B:39:0x00b4, code lost:
        
            if (r2[r0] < 0) goto L40;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public long x() throws java.io.IOException {
            /*
                r11 = this;
                int r0 = r11.i
                int r1 = r11.g
                if (r1 != r0) goto L8
                goto Lb6
            L8:
                byte[] r2 = r11.e
                int r3 = r0 + 1
                r0 = r2[r0]
                if (r0 < 0) goto L14
                r11.i = r3
                long r0 = (long) r0
                return r0
            L14:
                int r1 = r1 - r3
                r4 = 9
                if (r1 >= r4) goto L1b
                goto Lb6
            L1b:
                int r1 = r3 + 1
                r3 = r2[r3]
                int r3 = r3 << 7
                r0 = r0 ^ r3
                if (r0 >= 0) goto L29
                r0 = r0 ^ (-128(0xffffffffffffff80, float:NaN))
            L26:
                long r2 = (long) r0
                goto Lbd
            L29:
                int r3 = r1 + 1
                r1 = r2[r1]
                int r1 = r1 << 14
                r0 = r0 ^ r1
                if (r0 < 0) goto L3a
                r0 = r0 ^ 16256(0x3f80, float:2.278E-41)
                long r0 = (long) r0
                r9 = r0
                r1 = r3
                r2 = r9
                goto Lbd
            L3a:
                int r1 = r3 + 1
                r3 = r2[r3]
                int r3 = r3 << 21
                r0 = r0 ^ r3
                if (r0 >= 0) goto L48
                r2 = -2080896(0xffffffffffe03f80, float:NaN)
                r0 = r0 ^ r2
                goto L26
            L48:
                long r3 = (long) r0
                int r0 = r1 + 1
                r1 = r2[r1]
                long r5 = (long) r1
                r1 = 28
                long r5 = r5 << r1
                long r3 = r3 ^ r5
                r5 = 0
                int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r1 < 0) goto L5f
                r1 = 266354560(0xfe03f80, double:1.315966377E-315)
            L5b:
                long r2 = r3 ^ r1
                r1 = r0
                goto Lbd
            L5f:
                int r1 = r0 + 1
                r0 = r2[r0]
                long r7 = (long) r0
                r0 = 35
                long r7 = r7 << r0
                long r3 = r3 ^ r7
                int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r0 >= 0) goto L74
                r5 = -34093383808(0xfffffff80fe03f80, double:NaN)
            L71:
                long r2 = r3 ^ r5
                goto Lbd
            L74:
                int r0 = r1 + 1
                r1 = r2[r1]
                long r7 = (long) r1
                r1 = 42
                long r7 = r7 << r1
                long r3 = r3 ^ r7
                int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r1 < 0) goto L87
                r1 = 4363953127296(0x3f80fe03f80, double:2.1560793202584E-311)
                goto L5b
            L87:
                int r1 = r0 + 1
                r0 = r2[r0]
                long r7 = (long) r0
                r0 = 49
                long r7 = r7 << r0
                long r3 = r3 ^ r7
                int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r0 >= 0) goto L9a
                r5 = -558586000294016(0xfffe03f80fe03f80, double:NaN)
                goto L71
            L9a:
                int r0 = r1 + 1
                r1 = r2[r1]
                long r7 = (long) r1
                r1 = 56
                long r7 = r7 << r1
                long r3 = r3 ^ r7
                r7 = 71499008037633920(0xfe03f80fe03f80, double:6.838959413692434E-304)
                long r3 = r3 ^ r7
                int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r1 >= 0) goto Lbb
                int r1 = r0 + 1
                r0 = r2[r0]
                long r7 = (long) r0
                int r0 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
                if (r0 >= 0) goto Lbc
            Lb6:
                long r0 = r11.s()
                return r0
            Lbb:
                r1 = r0
            Lbc:
                r2 = r3
            Lbd:
                r11.i = r1
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.b.i.a.x():long");
        }

        @Override // com.google.b.i
        long s() throws IOException {
            long j = 0;
            for (int i = 0; i < 64; i += 7) {
                byte bA = A();
                j |= ((long) (bA & 127)) << i;
                if ((bA & 128) == 0) {
                    return j;
                }
            }
            throw ab.c();
        }

        public int y() throws IOException {
            int i = this.i;
            if (this.g - i < 4) {
                throw ab.a();
            }
            byte[] bArr = this.e;
            this.i = i + 4;
            return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
        }

        public long z() throws IOException {
            int i = this.i;
            if (this.g - i < 8) {
                throw ab.a();
            }
            byte[] bArr = this.e;
            this.i = i + 8;
            return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
        }

        @Override // com.google.b.i
        public int c(int i) throws ab {
            if (i < 0) {
                throw ab.b();
            }
            int iU = i + u();
            int i2 = this.m;
            if (iU > i2) {
                throw ab.a();
            }
            this.m = iU;
            E();
            return i2;
        }

        private void E() {
            int i = this.g + this.h;
            this.g = i;
            int i2 = i - this.j;
            int i3 = this.m;
            if (i2 > i3) {
                int i4 = i2 - i3;
                this.h = i4;
                this.g = i - i4;
                return;
            }
            this.h = 0;
        }

        @Override // com.google.b.i
        public void d(int i) {
            this.m = i;
            E();
        }

        @Override // com.google.b.i
        public boolean t() throws IOException {
            return this.i == this.g;
        }

        @Override // com.google.b.i
        public int u() {
            return this.i - this.j;
        }

        public byte A() throws IOException {
            int i = this.i;
            if (i == this.g) {
                throw ab.a();
            }
            byte[] bArr = this.e;
            this.i = i + 1;
            return bArr[i];
        }

        public byte[] f(int i) throws IOException {
            if (i > 0) {
                int i2 = this.g;
                int i3 = this.i;
                if (i <= i2 - i3) {
                    int i4 = i + i3;
                    this.i = i4;
                    return Arrays.copyOfRange(this.e, i3, i4);
                }
            }
            if (i > 0) {
                throw ab.a();
            }
            if (i == 0) {
                return aa.f8917c;
            }
            throw ab.b();
        }

        public void g(int i) throws IOException {
            if (i >= 0) {
                int i2 = this.g;
                int i3 = this.i;
                if (i <= i2 - i3) {
                    this.i = i3 + i;
                    return;
                }
            }
            if (i < 0) {
                throw ab.b();
            }
            throw ab.a();
        }
    }
}
