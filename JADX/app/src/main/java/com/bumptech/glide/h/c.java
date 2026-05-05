package com.bumptech.glide.h;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class c extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f3894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f3895b;

    public static InputStream a(InputStream inputStream, long j) {
        return new c(inputStream, j);
    }

    private c(InputStream inputStream, long j) {
        super(inputStream);
        this.f3894a = j;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() throws IOException {
        return (int) Math.max(this.f3894a - ((long) this.f3895b), this.in.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() throws IOException {
        int i;
        i = super.read();
        a(i >= 0 ? 1 : -1);
        return i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i, int i2) throws IOException {
        return a(super.read(bArr, i, i2));
    }

    private int a(int i) throws IOException {
        if (i >= 0) {
            this.f3895b += i;
        } else if (this.f3894a - ((long) this.f3895b) > 0) {
            throw new IOException("Failed to read all expected data, expected: " + this.f3894a + ", but read: " + this.f3895b);
        }
        return i;
    }
}
