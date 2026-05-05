package com.google.android.gms.f.g;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class q extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f5766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f5767b;

    q(InputStream inputStream, long j) {
        super(inputStream);
        this.f5767b = -1L;
        Objects.requireNonNull(inputStream);
        this.f5766a = 1048577L;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() throws IOException {
        return (int) Math.min(this.in.available(), this.f5766a);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void mark(int i) {
        this.in.mark(i);
        this.f5767b = this.f5766a;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        if (this.f5766a == 0) {
            return -1;
        }
        int i = this.in.read();
        if (i != -1) {
            this.f5766a--;
        }
        return i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() throws IOException {
        if (!this.in.markSupported()) {
            throw new IOException("Mark not supported");
        }
        if (this.f5767b == -1) {
            throw new IOException("Mark not set");
        }
        this.in.reset();
        this.f5766a = this.f5767b;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j) throws IOException {
        long jSkip = this.in.skip(Math.min(j, this.f5766a));
        this.f5766a -= jSkip;
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        long j = this.f5766a;
        if (j == 0) {
            return -1;
        }
        int i3 = this.in.read(bArr, i, (int) Math.min(i2, j));
        if (i3 != -1) {
            this.f5766a -= (long) i3;
        }
        return i3;
    }
}
