package com.google.android.gms.f.j;

import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class ia extends id {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f6025b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f6026c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f6027d;

    ia(byte[] bArr, int i, int i2) {
        super(null);
        Objects.requireNonNull(bArr, "buffer");
        int length = bArr.length;
        if (((length - i2) | i2) < 0) {
            throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(length), 0, Integer.valueOf(i2)));
        }
        this.f6025b = bArr;
        this.f6027d = 0;
        this.f6026c = i2;
    }

    @Override // com.google.android.gms.f.j.id
    public final int a() {
        return this.f6026c - this.f6027d;
    }

    @Override // com.google.android.gms.f.j.id
    public final void a(int i) throws IOException {
        try {
            byte[] bArr = this.f6025b;
            int i2 = this.f6027d;
            int i3 = i2 + 1;
            this.f6027d = i3;
            bArr[i2] = (byte) (i & 255);
            int i4 = i3 + 1;
            this.f6027d = i4;
            bArr[i3] = (byte) ((i >> 8) & 255);
            int i5 = i4 + 1;
            this.f6027d = i5;
            bArr[i4] = (byte) ((i >> 16) & 255);
            this.f6027d = i5 + 1;
            bArr[i5] = (byte) ((i >> 24) & 255);
        } catch (IndexOutOfBoundsException e) {
            throw new ib(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f6027d), Integer.valueOf(this.f6026c), 1), e);
        }
    }

    @Override // com.google.android.gms.f.j.id
    public final void a(int i, int i2) throws IOException {
        c((i << 3) | 5);
        a(i2);
    }

    @Override // com.google.android.gms.f.j.id
    public final void a(int i, long j) throws IOException {
        c((i << 3) | 1);
        a(j);
    }

    @Override // com.google.android.gms.f.j.id
    public final void a(int i, hu huVar) throws IOException {
        c((i << 3) | 2);
        c(huVar.b());
        huVar.a(this);
    }

    @Override // com.google.android.gms.f.j.id
    public final void a(int i, String str) throws IOException {
        c((i << 3) | 2);
        a(str);
    }

    @Override // com.google.android.gms.f.j.id
    public final void a(int i, boolean z) throws IOException {
        c(i << 3);
        a(z ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.f.j.id
    public final void a(long j) throws IOException {
        try {
            byte[] bArr = this.f6025b;
            int i = this.f6027d;
            int i2 = i + 1;
            this.f6027d = i2;
            bArr[i] = (byte) (((int) j) & 255);
            int i3 = i2 + 1;
            this.f6027d = i3;
            bArr[i2] = (byte) (((int) (j >> 8)) & 255);
            int i4 = i3 + 1;
            this.f6027d = i4;
            bArr[i3] = (byte) (((int) (j >> 16)) & 255);
            int i5 = i4 + 1;
            this.f6027d = i5;
            bArr[i4] = (byte) (((int) (j >> 24)) & 255);
            int i6 = i5 + 1;
            this.f6027d = i6;
            bArr[i5] = (byte) (((int) (j >> 32)) & 255);
            int i7 = i6 + 1;
            this.f6027d = i7;
            bArr[i6] = (byte) (((int) (j >> 40)) & 255);
            int i8 = i7 + 1;
            this.f6027d = i8;
            bArr[i7] = (byte) (((int) (j >> 48)) & 255);
            this.f6027d = i8 + 1;
            bArr[i8] = (byte) (((int) (j >> 56)) & 255);
        } catch (IndexOutOfBoundsException e) {
            throw new ib(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f6027d), Integer.valueOf(this.f6026c), 1), e);
        }
    }

    public final void a(String str) throws IOException {
        int i = this.f6027d;
        try {
            int iF = f(str.length() * 3);
            int iF2 = f(str.length());
            if (iF2 != iF) {
                c(lx.a(str));
                byte[] bArr = this.f6025b;
                int i2 = this.f6027d;
                this.f6027d = lx.a(str, bArr, i2, this.f6026c - i2);
                return;
            }
            int i3 = i + iF2;
            this.f6027d = i3;
            int iA = lx.a(str, this.f6025b, i3, this.f6026c - i3);
            this.f6027d = i;
            c((iA - i) - iF2);
            this.f6027d = iA;
        } catch (lw e) {
            this.f6027d = i;
            a(str, e);
        } catch (IndexOutOfBoundsException e2) {
            throw new ib(e2);
        }
    }

    @Override // com.google.android.gms.f.j.id
    public final void b(int i) throws IOException {
        if (i >= 0) {
            c(i);
        } else {
            b(i);
        }
    }

    @Override // com.google.android.gms.f.j.id
    public final void b(int i, int i2) throws IOException {
        c(i << 3);
        b(i2);
    }

    @Override // com.google.android.gms.f.j.id
    public final void b(int i, long j) throws IOException {
        c(i << 3);
        b(j);
    }

    @Override // com.google.android.gms.f.j.id
    public final void b(byte[] bArr, int i, int i2) throws IOException {
        a(bArr, 0, i2);
    }

    @Override // com.google.android.gms.f.j.id
    public final void c(int i) throws IOException {
        if (id.f6029c) {
            int i2 = hf.f6001a;
        }
        while ((i & (-128)) != 0) {
            try {
                byte[] bArr = this.f6025b;
                int i3 = this.f6027d;
                this.f6027d = i3 + 1;
                bArr[i3] = (byte) ((i & 127) | 128);
                i >>>= 7;
            } catch (IndexOutOfBoundsException e) {
                throw new ib(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f6027d), Integer.valueOf(this.f6026c), 1), e);
            }
        }
        byte[] bArr2 = this.f6025b;
        int i4 = this.f6027d;
        this.f6027d = i4 + 1;
        bArr2[i4] = (byte) i;
    }

    @Override // com.google.android.gms.f.j.id
    public final void c(int i, int i2) throws IOException {
        c((i << 3) | i2);
    }

    @Override // com.google.android.gms.f.j.id
    public final void d(int i, int i2) throws IOException {
        c(i << 3);
        c(i2);
    }

    @Override // com.google.android.gms.f.j.id
    public final void a(byte b2) throws IOException {
        try {
            byte[] bArr = this.f6025b;
            int i = this.f6027d;
            this.f6027d = i + 1;
            bArr[i] = b2;
        } catch (IndexOutOfBoundsException e) {
            throw new ib(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f6027d), Integer.valueOf(this.f6026c), 1), e);
        }
    }

    public final void a(byte[] bArr, int i, int i2) throws IOException {
        try {
            System.arraycopy(bArr, 0, this.f6025b, this.f6027d, i2);
            this.f6027d += i2;
        } catch (IndexOutOfBoundsException e) {
            throw new ib(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f6027d), Integer.valueOf(this.f6026c), Integer.valueOf(i2)), e);
        }
    }

    @Override // com.google.android.gms.f.j.id
    public final void b(long j) throws IOException {
        if (id.f6029c && this.f6026c - this.f6027d >= 10) {
            while ((j & (-128)) != 0) {
                byte[] bArr = this.f6025b;
                int i = this.f6027d;
                this.f6027d = i + 1;
                ls.a(bArr, i, (byte) ((((int) j) & 127) | 128));
                j >>>= 7;
            }
            byte[] bArr2 = this.f6025b;
            int i2 = this.f6027d;
            this.f6027d = i2 + 1;
            ls.a(bArr2, i2, (byte) j);
            return;
        }
        while ((j & (-128)) != 0) {
            try {
                byte[] bArr3 = this.f6025b;
                int i3 = this.f6027d;
                this.f6027d = i3 + 1;
                bArr3[i3] = (byte) ((((int) j) & 127) | 128);
                j >>>= 7;
            } catch (IndexOutOfBoundsException e) {
                throw new ib(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f6027d), Integer.valueOf(this.f6026c), 1), e);
            }
        }
        byte[] bArr4 = this.f6025b;
        int i4 = this.f6027d;
        this.f6027d = i4 + 1;
        bArr4[i4] = (byte) j;
    }
}
