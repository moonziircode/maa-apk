package com.google.android.gms.f.d;

import java.io.IOException;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class ap extends ac {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Logger f5384b = Logger.getLogger(ap.class.getName());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f5385c = ej.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ar f5386a;

    static class a extends ap {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f5387b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f5388c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f5389d;
        private int e;

        a(byte[] bArr, int i, int i2) {
            super();
            Objects.requireNonNull(bArr, "buffer");
            int i3 = i + i2;
            if ((i | i2 | (bArr.length - i3)) < 0) {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)));
            }
            this.f5387b = bArr;
            this.f5388c = i;
            this.e = i;
            this.f5389d = i3;
        }

        @Override // com.google.android.gms.f.d.ap
        public void a() {
        }

        @Override // com.google.android.gms.f.d.ap
        public final void a(byte b2) throws IOException {
            try {
                byte[] bArr = this.f5387b;
                int i = this.e;
                this.e = i + 1;
                bArr[i] = b2;
            } catch (IndexOutOfBoundsException e) {
                throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.e), Integer.valueOf(this.f5389d), 1), e);
            }
        }

        @Override // com.google.android.gms.f.d.ap
        public final void a(int i) throws IOException {
            if (i >= 0) {
                b(i);
            } else {
                a(i);
            }
        }

        @Override // com.google.android.gms.f.d.ap
        public final void a(int i, int i2) throws IOException {
            b((i << 3) | i2);
        }

        @Override // com.google.android.gms.f.d.ap
        public final void a(int i, long j) throws IOException {
            a(i, 0);
            a(j);
        }

        @Override // com.google.android.gms.f.d.ap
        public final void a(int i, ad adVar) throws IOException {
            a(i, 2);
            a(adVar);
        }

        @Override // com.google.android.gms.f.d.ap
        public final void a(int i, cs csVar) throws IOException {
            a(i, 2);
            a(csVar);
        }

        @Override // com.google.android.gms.f.d.ap
        final void a(int i, cs csVar, dk dkVar) throws IOException {
            a(i, 2);
            t tVar = (t) csVar;
            int iC = tVar.c();
            if (iC == -1) {
                iC = dkVar.b(tVar);
                tVar.a(iC);
            }
            b(iC);
            dkVar.a(csVar, this.f5386a);
        }

        @Override // com.google.android.gms.f.d.ap
        public final void a(int i, String str) throws IOException {
            a(i, 2);
            a(str);
        }

        @Override // com.google.android.gms.f.d.ap
        public final void a(int i, boolean z) throws IOException {
            a(i, 0);
            a(z ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.android.gms.f.d.ap
        public final void a(long j) throws IOException {
            if (ap.f5385c && b() >= 10) {
                while ((j & (-128)) != 0) {
                    byte[] bArr = this.f5387b;
                    int i = this.e;
                    this.e = i + 1;
                    ej.a(bArr, i, (byte) ((((int) j) & 127) | 128));
                    j >>>= 7;
                }
                byte[] bArr2 = this.f5387b;
                int i2 = this.e;
                this.e = i2 + 1;
                ej.a(bArr2, i2, (byte) j);
                return;
            }
            while ((j & (-128)) != 0) {
                try {
                    byte[] bArr3 = this.f5387b;
                    int i3 = this.e;
                    this.e = i3 + 1;
                    bArr3[i3] = (byte) ((((int) j) & 127) | 128);
                    j >>>= 7;
                } catch (IndexOutOfBoundsException e) {
                    throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.e), Integer.valueOf(this.f5389d), 1), e);
                }
            }
            byte[] bArr4 = this.f5387b;
            int i4 = this.e;
            this.e = i4 + 1;
            bArr4[i4] = (byte) j;
        }

        @Override // com.google.android.gms.f.d.ap
        public final void a(ad adVar) throws IOException {
            b(adVar.a());
            adVar.a(this);
        }

        @Override // com.google.android.gms.f.d.ap
        public final void a(cs csVar) throws IOException {
            b(csVar.e());
            csVar.a(this);
        }

        @Override // com.google.android.gms.f.d.ap
        final void a(cs csVar, dk dkVar) throws IOException {
            t tVar = (t) csVar;
            int iC = tVar.c();
            if (iC == -1) {
                iC = dkVar.b(tVar);
                tVar.a(iC);
            }
            b(iC);
            dkVar.a(csVar, this.f5386a);
        }

        @Override // com.google.android.gms.f.d.ap
        public final void a(String str) throws IOException {
            int i = this.e;
            try {
                int iG = g(str.length() * 3);
                int iG2 = g(str.length());
                if (iG2 != iG) {
                    b(el.a(str));
                    this.e = el.a(str, this.f5387b, this.e, b());
                    return;
                }
                int i2 = i + iG2;
                this.e = i2;
                int iA = el.a(str, this.f5387b, i2, b());
                this.e = i;
                b((iA - i) - iG2);
                this.e = iA;
            } catch (eo e) {
                this.e = i;
                a(str, e);
            } catch (IndexOutOfBoundsException e2) {
                throw new c(e2);
            }
        }

        @Override // com.google.android.gms.f.d.ac
        public final void a(byte[] bArr, int i, int i2) throws IOException {
            b(bArr, i, i2);
        }

        @Override // com.google.android.gms.f.d.ap
        public final int b() {
            return this.f5389d - this.e;
        }

        @Override // com.google.android.gms.f.d.ap
        public final void b(int i) throws IOException {
            if (ap.f5385c && b() >= 10) {
                while ((i & (-128)) != 0) {
                    byte[] bArr = this.f5387b;
                    int i2 = this.e;
                    this.e = i2 + 1;
                    ej.a(bArr, i2, (byte) ((i & 127) | 128));
                    i >>>= 7;
                }
                byte[] bArr2 = this.f5387b;
                int i3 = this.e;
                this.e = i3 + 1;
                ej.a(bArr2, i3, (byte) i);
                return;
            }
            while ((i & (-128)) != 0) {
                try {
                    byte[] bArr3 = this.f5387b;
                    int i4 = this.e;
                    this.e = i4 + 1;
                    bArr3[i4] = (byte) ((i & 127) | 128);
                    i >>>= 7;
                } catch (IndexOutOfBoundsException e) {
                    throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.e), Integer.valueOf(this.f5389d), 1), e);
                }
            }
            byte[] bArr4 = this.f5387b;
            int i5 = this.e;
            this.e = i5 + 1;
            bArr4[i5] = (byte) i;
        }

        @Override // com.google.android.gms.f.d.ap
        public final void b(int i, int i2) throws IOException {
            a(i, 0);
            a(i2);
        }

        @Override // com.google.android.gms.f.d.ap
        public final void b(int i, ad adVar) throws IOException {
            a(1, 3);
            c(2, i);
            a(3, adVar);
            a(1, 4);
        }

        @Override // com.google.android.gms.f.d.ap
        public final void b(int i, cs csVar) throws IOException {
            a(1, 3);
            c(2, i);
            a(3, csVar);
            a(1, 4);
        }

        @Override // com.google.android.gms.f.d.ap
        public final void b(byte[] bArr, int i, int i2) throws IOException {
            try {
                System.arraycopy(bArr, i, this.f5387b, this.e, i2);
                this.e += i2;
            } catch (IndexOutOfBoundsException e) {
                throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.e), Integer.valueOf(this.f5389d), Integer.valueOf(i2)), e);
            }
        }

        @Override // com.google.android.gms.f.d.ap
        public final void c(int i, int i2) throws IOException {
            a(i, 0);
            b(i2);
        }

        @Override // com.google.android.gms.f.d.ap
        public final void c(int i, long j) throws IOException {
            a(i, 1);
            c(j);
        }

        @Override // com.google.android.gms.f.d.ap
        public final void c(long j) throws IOException {
            try {
                byte[] bArr = this.f5387b;
                int i = this.e;
                int i2 = i + 1;
                this.e = i2;
                bArr[i] = (byte) j;
                int i3 = i2 + 1;
                this.e = i3;
                bArr[i2] = (byte) (j >> 8);
                int i4 = i3 + 1;
                this.e = i4;
                bArr[i3] = (byte) (j >> 16);
                int i5 = i4 + 1;
                this.e = i5;
                bArr[i4] = (byte) (j >> 24);
                int i6 = i5 + 1;
                this.e = i6;
                bArr[i5] = (byte) (j >> 32);
                int i7 = i6 + 1;
                this.e = i7;
                bArr[i6] = (byte) (j >> 40);
                int i8 = i7 + 1;
                this.e = i8;
                bArr[i7] = (byte) (j >> 48);
                this.e = i8 + 1;
                bArr[i8] = (byte) (j >> 56);
            } catch (IndexOutOfBoundsException e) {
                throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.e), Integer.valueOf(this.f5389d), 1), e);
            }
        }

        @Override // com.google.android.gms.f.d.ap
        public final void c(byte[] bArr, int i, int i2) throws IOException {
            b(i2);
            b(bArr, 0, i2);
        }

        public final int d() {
            return this.e - this.f5388c;
        }

        @Override // com.google.android.gms.f.d.ap
        public final void d(int i) throws IOException {
            try {
                byte[] bArr = this.f5387b;
                int i2 = this.e;
                int i3 = i2 + 1;
                this.e = i3;
                bArr[i2] = (byte) i;
                int i4 = i3 + 1;
                this.e = i4;
                bArr[i3] = (byte) (i >> 8);
                int i5 = i4 + 1;
                this.e = i5;
                bArr[i4] = (byte) (i >> 16);
                this.e = i5 + 1;
                bArr[i5] = i >> 24;
            } catch (IndexOutOfBoundsException e) {
                throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.e), Integer.valueOf(this.f5389d), 1), e);
            }
        }

        @Override // com.google.android.gms.f.d.ap
        public final void e(int i, int i2) throws IOException {
            a(i, 5);
            d(i2);
        }
    }

    static final class b extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ByteBuffer f5390b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f5391c;

        b(ByteBuffer byteBuffer) {
            super(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining());
            this.f5390b = byteBuffer;
            this.f5391c = byteBuffer.position();
        }

        @Override // com.google.android.gms.f.d.ap.a, com.google.android.gms.f.d.ap
        public final void a() {
            this.f5390b.position(this.f5391c + d());
        }
    }

    public static class c extends IOException {
        c() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }

        /* JADX WARN: Illegal instructions before constructor call */
        c(String str) {
            String strValueOf = String.valueOf(str);
            super(strValueOf.length() != 0 ? "CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(strValueOf) : new String("CodedOutputStream was writing to a flat byte array and ran out of space.: "));
        }

        /* JADX WARN: Illegal instructions before constructor call */
        c(String str, Throwable th) {
            String strValueOf = String.valueOf(str);
            super(strValueOf.length() != 0 ? "CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(strValueOf) : new String("CodedOutputStream was writing to a flat byte array and ran out of space.: "), th);
        }

        c(Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
        }
    }

    static final class d extends ap {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ByteBuffer f5392b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ByteBuffer f5393c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f5394d;

        d(ByteBuffer byteBuffer) {
            super();
            this.f5392b = byteBuffer;
            this.f5393c = byteBuffer.duplicate().order(ByteOrder.LITTLE_ENDIAN);
            this.f5394d = byteBuffer.position();
        }

        private final void c(String str) throws IOException {
            try {
                el.a(str, this.f5393c);
            } catch (IndexOutOfBoundsException e) {
                throw new c(e);
            }
        }

        @Override // com.google.android.gms.f.d.ap
        public final void a() {
            this.f5392b.position(this.f5393c.position());
        }

        @Override // com.google.android.gms.f.d.ap
        public final void a(byte b2) throws IOException {
            try {
                this.f5393c.put(b2);
            } catch (BufferOverflowException e) {
                throw new c(e);
            }
        }

        @Override // com.google.android.gms.f.d.ap
        public final void a(int i) throws IOException {
            if (i >= 0) {
                b(i);
            } else {
                a(i);
            }
        }

        @Override // com.google.android.gms.f.d.ap
        public final void a(int i, int i2) throws IOException {
            b((i << 3) | i2);
        }

        @Override // com.google.android.gms.f.d.ap
        public final void a(int i, long j) throws IOException {
            a(i, 0);
            a(j);
        }

        @Override // com.google.android.gms.f.d.ap
        public final void a(int i, ad adVar) throws IOException {
            a(i, 2);
            a(adVar);
        }

        @Override // com.google.android.gms.f.d.ap
        public final void a(int i, cs csVar) throws IOException {
            a(i, 2);
            a(csVar);
        }

        @Override // com.google.android.gms.f.d.ap
        final void a(int i, cs csVar, dk dkVar) throws IOException {
            a(i, 2);
            a(csVar, dkVar);
        }

        @Override // com.google.android.gms.f.d.ap
        public final void a(int i, String str) throws IOException {
            a(i, 2);
            a(str);
        }

        @Override // com.google.android.gms.f.d.ap
        public final void a(int i, boolean z) throws IOException {
            a(i, 0);
            a(z ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.android.gms.f.d.ap
        public final void a(long j) throws IOException {
            while (((-128) & j) != 0) {
                try {
                    this.f5393c.put((byte) ((((int) j) & 127) | 128));
                    j >>>= 7;
                } catch (BufferOverflowException e) {
                    throw new c(e);
                }
            }
            this.f5393c.put((byte) j);
        }

        @Override // com.google.android.gms.f.d.ap
        public final void a(ad adVar) throws IOException {
            b(adVar.a());
            adVar.a(this);
        }

        @Override // com.google.android.gms.f.d.ap
        public final void a(cs csVar) throws IOException {
            b(csVar.e());
            csVar.a(this);
        }

        @Override // com.google.android.gms.f.d.ap
        final void a(cs csVar, dk dkVar) throws IOException {
            t tVar = (t) csVar;
            int iC = tVar.c();
            if (iC == -1) {
                iC = dkVar.b(tVar);
                tVar.a(iC);
            }
            b(iC);
            dkVar.a(csVar, this.f5386a);
        }

        @Override // com.google.android.gms.f.d.ap
        public final void a(String str) throws IOException {
            int iPosition = this.f5393c.position();
            try {
                int iG = g(str.length() * 3);
                int iG2 = g(str.length());
                if (iG2 != iG) {
                    b(el.a(str));
                    c(str);
                    return;
                }
                int iPosition2 = this.f5393c.position() + iG2;
                this.f5393c.position(iPosition2);
                c(str);
                int iPosition3 = this.f5393c.position();
                this.f5393c.position(iPosition);
                b(iPosition3 - iPosition2);
                this.f5393c.position(iPosition3);
            } catch (eo e) {
                this.f5393c.position(iPosition);
                a(str, e);
            } catch (IllegalArgumentException e2) {
                throw new c(e2);
            }
        }

        @Override // com.google.android.gms.f.d.ac
        public final void a(byte[] bArr, int i, int i2) throws IOException {
            b(bArr, i, i2);
        }

        @Override // com.google.android.gms.f.d.ap
        public final int b() {
            return this.f5393c.remaining();
        }

        @Override // com.google.android.gms.f.d.ap
        public final void b(int i) throws IOException {
            while ((i & (-128)) != 0) {
                try {
                    this.f5393c.put((byte) ((i & 127) | 128));
                    i >>>= 7;
                } catch (BufferOverflowException e) {
                    throw new c(e);
                }
            }
            this.f5393c.put((byte) i);
        }

        @Override // com.google.android.gms.f.d.ap
        public final void b(int i, int i2) throws IOException {
            a(i, 0);
            a(i2);
        }

        @Override // com.google.android.gms.f.d.ap
        public final void b(int i, ad adVar) throws IOException {
            a(1, 3);
            c(2, i);
            a(3, adVar);
            a(1, 4);
        }

        @Override // com.google.android.gms.f.d.ap
        public final void b(int i, cs csVar) throws IOException {
            a(1, 3);
            c(2, i);
            a(3, csVar);
            a(1, 4);
        }

        @Override // com.google.android.gms.f.d.ap
        public final void b(byte[] bArr, int i, int i2) throws IOException {
            try {
                this.f5393c.put(bArr, i, i2);
            } catch (IndexOutOfBoundsException e) {
                throw new c(e);
            } catch (BufferOverflowException e2) {
                throw new c(e2);
            }
        }

        @Override // com.google.android.gms.f.d.ap
        public final void c(int i, int i2) throws IOException {
            a(i, 0);
            b(i2);
        }

        @Override // com.google.android.gms.f.d.ap
        public final void c(int i, long j) throws IOException {
            a(i, 1);
            c(j);
        }

        @Override // com.google.android.gms.f.d.ap
        public final void c(long j) throws IOException {
            try {
                this.f5393c.putLong(j);
            } catch (BufferOverflowException e) {
                throw new c(e);
            }
        }

        @Override // com.google.android.gms.f.d.ap
        public final void c(byte[] bArr, int i, int i2) throws IOException {
            b(i2);
            b(bArr, 0, i2);
        }

        @Override // com.google.android.gms.f.d.ap
        public final void d(int i) throws IOException {
            try {
                this.f5393c.putInt(i);
            } catch (BufferOverflowException e) {
                throw new c(e);
            }
        }

        @Override // com.google.android.gms.f.d.ap
        public final void e(int i, int i2) throws IOException {
            a(i, 5);
            d(i2);
        }
    }

    static final class e extends ap {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ByteBuffer f5395b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ByteBuffer f5396c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f5397d;
        private final long e;
        private final long f;
        private final long g;
        private long h;

        e(ByteBuffer byteBuffer) {
            super();
            this.f5395b = byteBuffer;
            this.f5396c = byteBuffer.duplicate().order(ByteOrder.LITTLE_ENDIAN);
            long jA = ej.a(byteBuffer);
            this.f5397d = jA;
            long jPosition = ((long) byteBuffer.position()) + jA;
            this.e = jPosition;
            long jLimit = jA + ((long) byteBuffer.limit());
            this.f = jLimit;
            this.g = jLimit - 10;
            this.h = jPosition;
        }

        private final void i(long j) {
            this.f5396c.position((int) (j - this.f5397d));
        }

        @Override // com.google.android.gms.f.d.ap
        public final void a() {
            this.f5395b.position((int) (this.h - this.f5397d));
        }

        @Override // com.google.android.gms.f.d.ap
        public final void a(byte b2) throws IOException {
            long j = this.h;
            if (j >= this.f) {
                throw new c(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.h), Long.valueOf(this.f), 1));
            }
            this.h = 1 + j;
            ej.a(j, b2);
        }

        @Override // com.google.android.gms.f.d.ap
        public final void a(int i) throws IOException {
            if (i >= 0) {
                b(i);
            } else {
                a(i);
            }
        }

        @Override // com.google.android.gms.f.d.ap
        public final void a(int i, int i2) throws IOException {
            b((i << 3) | i2);
        }

        @Override // com.google.android.gms.f.d.ap
        public final void a(int i, long j) throws IOException {
            a(i, 0);
            a(j);
        }

        @Override // com.google.android.gms.f.d.ap
        public final void a(int i, ad adVar) throws IOException {
            a(i, 2);
            a(adVar);
        }

        @Override // com.google.android.gms.f.d.ap
        public final void a(int i, cs csVar) throws IOException {
            a(i, 2);
            a(csVar);
        }

        @Override // com.google.android.gms.f.d.ap
        final void a(int i, cs csVar, dk dkVar) throws IOException {
            a(i, 2);
            a(csVar, dkVar);
        }

        @Override // com.google.android.gms.f.d.ap
        public final void a(int i, String str) throws IOException {
            a(i, 2);
            a(str);
        }

        @Override // com.google.android.gms.f.d.ap
        public final void a(int i, boolean z) throws IOException {
            a(i, 0);
            a(z ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.android.gms.f.d.ap
        public final void a(long j) throws IOException {
            long j2;
            if (this.h <= this.g) {
                while (true) {
                    long j3 = j & (-128);
                    j2 = this.h;
                    if (j3 == 0) {
                        break;
                    }
                    this.h = j2 + 1;
                    ej.a(j2, (byte) ((((int) j) & 127) | 128));
                    j >>>= 7;
                }
            } else {
                while (true) {
                    j2 = this.h;
                    if (j2 >= this.f) {
                        throw new c(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.h), Long.valueOf(this.f), 1));
                    }
                    if ((j & (-128)) == 0) {
                        break;
                    }
                    this.h = j2 + 1;
                    ej.a(j2, (byte) ((((int) j) & 127) | 128));
                    j >>>= 7;
                }
            }
            this.h = 1 + j2;
            ej.a(j2, (byte) j);
        }

        @Override // com.google.android.gms.f.d.ap
        public final void a(ad adVar) throws IOException {
            b(adVar.a());
            adVar.a(this);
        }

        @Override // com.google.android.gms.f.d.ap
        public final void a(cs csVar) throws IOException {
            b(csVar.e());
            csVar.a(this);
        }

        @Override // com.google.android.gms.f.d.ap
        final void a(cs csVar, dk dkVar) throws IOException {
            t tVar = (t) csVar;
            int iC = tVar.c();
            if (iC == -1) {
                iC = dkVar.b(tVar);
                tVar.a(iC);
            }
            b(iC);
            dkVar.a(csVar, this.f5386a);
        }

        @Override // com.google.android.gms.f.d.ap
        public final void a(String str) throws IOException {
            long j = this.h;
            try {
                int iG = g(str.length() * 3);
                int iG2 = g(str.length());
                if (iG2 != iG) {
                    int iA = el.a(str);
                    b(iA);
                    i(this.h);
                    el.a(str, this.f5396c);
                    this.h += (long) iA;
                    return;
                }
                int i = ((int) (this.h - this.f5397d)) + iG2;
                this.f5396c.position(i);
                el.a(str, this.f5396c);
                int iPosition = this.f5396c.position() - i;
                b(iPosition);
                this.h += (long) iPosition;
            } catch (eo e) {
                this.h = j;
                i(j);
                a(str, e);
            } catch (IllegalArgumentException e2) {
                throw new c(e2);
            } catch (IndexOutOfBoundsException e3) {
                throw new c(e3);
            }
        }

        @Override // com.google.android.gms.f.d.ac
        public final void a(byte[] bArr, int i, int i2) throws IOException {
            b(bArr, i, i2);
        }

        @Override // com.google.android.gms.f.d.ap
        public final int b() {
            return (int) (this.f - this.h);
        }

        @Override // com.google.android.gms.f.d.ap
        public final void b(int i) throws IOException {
            long j;
            if (this.h <= this.g) {
                while ((i & (-128)) != 0) {
                    long j2 = this.h;
                    this.h = j2 + 1;
                    ej.a(j2, (byte) ((i & 127) | 128));
                    i >>>= 7;
                }
                j = this.h;
            } else {
                while (true) {
                    j = this.h;
                    if (j >= this.f) {
                        throw new c(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.h), Long.valueOf(this.f), 1));
                    }
                    if ((i & (-128)) == 0) {
                        break;
                    }
                    this.h = j + 1;
                    ej.a(j, (byte) ((i & 127) | 128));
                    i >>>= 7;
                }
            }
            this.h = 1 + j;
            ej.a(j, (byte) i);
        }

        @Override // com.google.android.gms.f.d.ap
        public final void b(int i, int i2) throws IOException {
            a(i, 0);
            a(i2);
        }

        @Override // com.google.android.gms.f.d.ap
        public final void b(int i, ad adVar) throws IOException {
            a(1, 3);
            c(2, i);
            a(3, adVar);
            a(1, 4);
        }

        @Override // com.google.android.gms.f.d.ap
        public final void b(int i, cs csVar) throws IOException {
            a(1, 3);
            c(2, i);
            a(3, csVar);
            a(1, 4);
        }

        @Override // com.google.android.gms.f.d.ap
        public final void b(byte[] bArr, int i, int i2) throws IOException {
            if (bArr != null && i >= 0 && i2 >= 0 && bArr.length - i2 >= i) {
                long j = i2;
                long j2 = this.f - j;
                long j3 = this.h;
                if (j2 >= j3) {
                    ej.a(bArr, i, j3, j);
                    this.h += j;
                    return;
                }
            }
            Objects.requireNonNull(bArr, "value");
            throw new c(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.h), Long.valueOf(this.f), Integer.valueOf(i2)));
        }

        @Override // com.google.android.gms.f.d.ap
        public final void c(int i, int i2) throws IOException {
            a(i, 0);
            b(i2);
        }

        @Override // com.google.android.gms.f.d.ap
        public final void c(int i, long j) throws IOException {
            a(i, 1);
            c(j);
        }

        @Override // com.google.android.gms.f.d.ap
        public final void c(long j) throws IOException {
            this.f5396c.putLong((int) (this.h - this.f5397d), j);
            this.h += 8;
        }

        @Override // com.google.android.gms.f.d.ap
        public final void c(byte[] bArr, int i, int i2) throws IOException {
            b(i2);
            b(bArr, 0, i2);
        }

        @Override // com.google.android.gms.f.d.ap
        public final void d(int i) throws IOException {
            this.f5396c.putInt((int) (this.h - this.f5397d), i);
            this.h += 4;
        }

        @Override // com.google.android.gms.f.d.ap
        public final void e(int i, int i2) throws IOException {
            a(i, 5);
            d(i2);
        }
    }

    private ap() {
    }

    public static int a(int i, by byVar) {
        int iE = e(i);
        int iB = byVar.b();
        return iE + g(iB) + iB;
    }

    public static int a(by byVar) {
        int iB = byVar.b();
        return g(iB) + iB;
    }

    public static ap a(ByteBuffer byteBuffer) {
        if (byteBuffer.hasArray()) {
            return new b(byteBuffer);
        }
        if (!byteBuffer.isDirect() || byteBuffer.isReadOnly()) {
            throw new IllegalArgumentException("ByteBuffer is read-only");
        }
        return ej.b() ? new e(byteBuffer) : new d(byteBuffer);
    }

    public static ap a(byte[] bArr) {
        return new a(bArr, 0, bArr.length);
    }

    public static int b(double d2) {
        return 8;
    }

    public static int b(float f) {
        return 4;
    }

    public static int b(int i, double d2) {
        return e(i) + 8;
    }

    public static int b(int i, float f) {
        return e(i) + 4;
    }

    public static int b(int i, by byVar) {
        return (e(1) << 1) + g(2, i) + a(3, byVar);
    }

    static int b(int i, cs csVar, dk dkVar) {
        return e(i) + b(csVar, dkVar);
    }

    public static int b(int i, String str) {
        return e(i) + b(str);
    }

    public static int b(int i, boolean z) {
        return e(i) + 1;
    }

    public static int b(ad adVar) {
        int iA = adVar.a();
        return g(iA) + iA;
    }

    public static int b(cs csVar) {
        int iE = csVar.e();
        return g(iE) + iE;
    }

    static int b(cs csVar, dk dkVar) {
        t tVar = (t) csVar;
        int iC = tVar.c();
        if (iC == -1) {
            iC = dkVar.b(tVar);
            tVar.a(iC);
        }
        return g(iC) + iC;
    }

    public static int b(String str) {
        int length;
        try {
            length = el.a(str);
        } catch (eo unused) {
            length = str.getBytes(bl.f5452a).length;
        }
        return g(length) + length;
    }

    public static int b(boolean z) {
        return 1;
    }

    public static int b(byte[] bArr) {
        int length = bArr.length;
        return g(length) + length;
    }

    public static int c(int i, ad adVar) {
        int iE = e(i);
        int iA = adVar.a();
        return iE + g(iA) + iA;
    }

    public static int c(int i, cs csVar) {
        return e(i) + b(csVar);
    }

    @Deprecated
    static int c(int i, cs csVar, dk dkVar) {
        int iE = e(i) << 1;
        t tVar = (t) csVar;
        int iC = tVar.c();
        if (iC == -1) {
            iC = dkVar.b(tVar);
            tVar.a(iC);
        }
        return iE + iC;
    }

    @Deprecated
    public static int c(cs csVar) {
        return csVar.e();
    }

    public static int d(int i, long j) {
        return e(i) + e(j);
    }

    public static int d(int i, ad adVar) {
        return (e(1) << 1) + g(2, i) + c(3, adVar);
    }

    public static int d(int i, cs csVar) {
        return (e(1) << 1) + g(2, i) + c(3, csVar);
    }

    public static int d(long j) {
        return e(j);
    }

    public static int e(int i) {
        return g(i << 3);
    }

    public static int e(int i, long j) {
        return e(i) + e(j);
    }

    public static int e(long j) {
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

    public static int f(int i) {
        if (i >= 0) {
            return g(i);
        }
        return 10;
    }

    public static int f(int i, int i2) {
        return e(i) + f(i2);
    }

    public static int f(int i, long j) {
        return e(i) + e(i(j));
    }

    public static int f(long j) {
        return e(i(j));
    }

    public static int g(int i) {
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

    public static int g(int i, int i2) {
        return e(i) + g(i2);
    }

    public static int g(int i, long j) {
        return e(i) + 8;
    }

    public static int g(long j) {
        return 8;
    }

    public static int h(int i) {
        return g(m(i));
    }

    public static int h(int i, int i2) {
        return e(i) + g(m(i2));
    }

    public static int h(int i, long j) {
        return e(i) + 8;
    }

    public static int h(long j) {
        return 8;
    }

    public static int i(int i) {
        return 4;
    }

    public static int i(int i, int i2) {
        return e(i) + 4;
    }

    private static long i(long j) {
        return (j >> 63) ^ (j << 1);
    }

    public static int j(int i) {
        return 4;
    }

    public static int j(int i, int i2) {
        return e(i) + 4;
    }

    public static int k(int i) {
        return f(i);
    }

    public static int k(int i, int i2) {
        return e(i) + f(i2);
    }

    @Deprecated
    public static int l(int i) {
        return g(i);
    }

    private static int m(int i) {
        return (i >> 31) ^ (i << 1);
    }

    public abstract void a() throws IOException;

    public abstract void a(byte b2) throws IOException;

    public final void a(double d2) throws IOException {
        c(Double.doubleToRawLongBits(d2));
    }

    public final void a(float f) throws IOException {
        d(Float.floatToRawIntBits(f));
    }

    public abstract void a(int i) throws IOException;

    public final void a(int i, double d2) throws IOException {
        c(i, Double.doubleToRawLongBits(d2));
    }

    public final void a(int i, float f) throws IOException {
        e(i, Float.floatToRawIntBits(f));
    }

    public abstract void a(int i, int i2) throws IOException;

    public abstract void a(int i, long j) throws IOException;

    public abstract void a(int i, ad adVar) throws IOException;

    public abstract void a(int i, cs csVar) throws IOException;

    abstract void a(int i, cs csVar, dk dkVar) throws IOException;

    public abstract void a(int i, String str) throws IOException;

    public abstract void a(int i, boolean z) throws IOException;

    public abstract void a(long j) throws IOException;

    public abstract void a(ad adVar) throws IOException;

    public abstract void a(cs csVar) throws IOException;

    abstract void a(cs csVar, dk dkVar) throws IOException;

    public abstract void a(String str) throws IOException;

    final void a(String str, eo eoVar) throws IOException {
        f5384b.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) eoVar);
        byte[] bytes = str.getBytes(bl.f5452a);
        try {
            b(bytes.length);
            a(bytes, 0, bytes.length);
        } catch (c e2) {
            throw e2;
        } catch (IndexOutOfBoundsException e3) {
            throw new c(e3);
        }
    }

    public final void a(boolean z) throws IOException {
        a(z ? (byte) 1 : (byte) 0);
    }

    public abstract int b();

    public abstract void b(int i) throws IOException;

    public abstract void b(int i, int i2) throws IOException;

    public final void b(int i, long j) throws IOException {
        a(i, i(j));
    }

    public abstract void b(int i, ad adVar) throws IOException;

    public abstract void b(int i, cs csVar) throws IOException;

    public final void b(long j) throws IOException {
        a(i(j));
    }

    public abstract void b(byte[] bArr, int i, int i2) throws IOException;

    public final void c(int i) throws IOException {
        b(m(i));
    }

    public abstract void c(int i, int i2) throws IOException;

    public abstract void c(int i, long j) throws IOException;

    public abstract void c(long j) throws IOException;

    abstract void c(byte[] bArr, int i, int i2) throws IOException;

    public abstract void d(int i) throws IOException;

    public final void d(int i, int i2) throws IOException {
        c(i, m(i2));
    }

    public abstract void e(int i, int i2) throws IOException;
}
