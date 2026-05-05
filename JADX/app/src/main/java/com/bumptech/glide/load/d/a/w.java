package com.bumptech.glide.load.d.a;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class w extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile byte[] f4342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4343b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f4344c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f4345d;
    private int e;
    private final com.bumptech.glide.load.b.a.b f;

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    public w(InputStream inputStream, com.bumptech.glide.load.b.a.b bVar) {
        this(inputStream, bVar, 65536);
    }

    w(InputStream inputStream, com.bumptech.glide.load.b.a.b bVar, int i) {
        super(inputStream);
        this.f4345d = -1;
        this.f = bVar;
        this.f4342a = (byte[]) bVar.a(i, byte[].class);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() throws IOException {
        InputStream inputStream;
        inputStream = this.in;
        if (this.f4342a == null || inputStream == null) {
            throw c();
        }
        return (this.f4343b - this.e) + inputStream.available();
    }

    private static IOException c() throws IOException {
        throw new IOException("BufferedInputStream is closed");
    }

    public synchronized void a() {
        this.f4344c = this.f4342a.length;
    }

    public synchronized void b() {
        if (this.f4342a != null) {
            this.f.a(this.f4342a);
            this.f4342a = null;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f4342a != null) {
            this.f.a(this.f4342a);
            this.f4342a = null;
        }
        InputStream inputStream = this.in;
        this.in = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    private int a(InputStream inputStream, byte[] bArr) throws IOException {
        int i = this.f4345d;
        if (i != -1) {
            int i2 = this.e - i;
            int i3 = this.f4344c;
            if (i2 < i3) {
                if (i == 0 && i3 > bArr.length && this.f4343b == bArr.length) {
                    int length = bArr.length * 2;
                    if (length <= i3) {
                        i3 = length;
                    }
                    byte[] bArr2 = (byte[]) this.f.a(i3, byte[].class);
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    this.f4342a = bArr2;
                    this.f.a(bArr);
                    bArr = bArr2;
                } else if (i > 0) {
                    System.arraycopy(bArr, i, bArr, 0, bArr.length - i);
                }
                int i4 = this.e - this.f4345d;
                this.e = i4;
                this.f4345d = 0;
                this.f4343b = 0;
                int i5 = inputStream.read(bArr, i4, bArr.length - i4);
                int i6 = this.e;
                if (i5 > 0) {
                    i6 += i5;
                }
                this.f4343b = i6;
                return i5;
            }
        }
        int i7 = inputStream.read(bArr);
        if (i7 > 0) {
            this.f4345d = -1;
            this.e = 0;
            this.f4343b = i7;
        }
        return i7;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i) {
        this.f4344c = Math.max(this.f4344c, i);
        this.f4345d = this.e;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() throws IOException {
        byte[] bArr = this.f4342a;
        InputStream inputStream = this.in;
        if (bArr == null || inputStream == null) {
            throw c();
        }
        if (this.e >= this.f4343b && a(inputStream, bArr) == -1) {
            return -1;
        }
        if (bArr != this.f4342a && (bArr = this.f4342a) == null) {
            throw c();
        }
        int i = this.f4343b;
        int i2 = this.e;
        if (i - i2 <= 0) {
            return -1;
        }
        this.e = i2 + 1;
        return bArr[i2] & 255;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i, int i2) throws IOException {
        int i3;
        int i4;
        byte[] bArr2 = this.f4342a;
        if (bArr2 == null) {
            throw c();
        }
        if (i2 == 0) {
            return 0;
        }
        InputStream inputStream = this.in;
        if (inputStream == null) {
            throw c();
        }
        int i5 = this.e;
        int i6 = this.f4343b;
        if (i5 < i6) {
            int i7 = i6 - i5 >= i2 ? i2 : i6 - i5;
            System.arraycopy(bArr2, i5, bArr, i, i7);
            this.e += i7;
            if (i7 == i2 || inputStream.available() == 0) {
                return i7;
            }
            i += i7;
            i3 = i2 - i7;
        } else {
            i3 = i2;
        }
        while (true) {
            if (this.f4345d == -1 && i3 >= bArr2.length) {
                i4 = inputStream.read(bArr, i, i3);
                if (i4 == -1) {
                    return i3 != i2 ? i2 - i3 : -1;
                }
            } else {
                if (a(inputStream, bArr2) == -1) {
                    return i3 != i2 ? i2 - i3 : -1;
                }
                if (bArr2 != this.f4342a && (bArr2 = this.f4342a) == null) {
                    throw c();
                }
                int i8 = this.f4343b;
                int i9 = this.e;
                i4 = i8 - i9 >= i3 ? i3 : i8 - i9;
                System.arraycopy(bArr2, i9, bArr, i, i4);
                this.e += i4;
            }
            i3 -= i4;
            if (i3 == 0) {
                return i2;
            }
            if (inputStream.available() == 0) {
                return i2 - i3;
            }
            i += i4;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() throws IOException {
        if (this.f4342a == null) {
            throw new IOException("Stream is closed");
        }
        int i = this.f4345d;
        if (-1 == i) {
            throw new a("Mark has been invalidated, pos: " + this.e + " markLimit: " + this.f4344c);
        }
        this.e = i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized long skip(long j) throws IOException {
        if (j < 1) {
            return 0L;
        }
        byte[] bArr = this.f4342a;
        if (bArr == null) {
            throw c();
        }
        InputStream inputStream = this.in;
        if (inputStream == null) {
            throw c();
        }
        int i = this.f4343b;
        int i2 = this.e;
        if (i - i2 >= j) {
            this.e = (int) (((long) i2) + j);
            return j;
        }
        long j2 = ((long) i) - ((long) i2);
        this.e = i;
        if (this.f4345d != -1 && j <= this.f4344c) {
            if (a(inputStream, bArr) == -1) {
                return j2;
            }
            int i3 = this.f4343b;
            int i4 = this.e;
            if (i3 - i4 >= j - j2) {
                this.e = (int) ((((long) i4) + j) - j2);
                return j;
            }
            long j3 = (j2 + ((long) i3)) - ((long) i4);
            this.e = i3;
            return j3;
        }
        return j2 + inputStream.skip(j - j2);
    }

    static class a extends IOException {
        a(String str) {
            super(str);
        }
    }
}
