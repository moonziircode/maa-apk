package com.bumptech.glide.load.a;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class c extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final OutputStream f3947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f3948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.bumptech.glide.load.b.a.b f3949c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f3950d;

    public c(OutputStream outputStream, com.bumptech.glide.load.b.a.b bVar) {
        this(outputStream, bVar, 65536);
    }

    c(OutputStream outputStream, com.bumptech.glide.load.b.a.b bVar, int i) {
        this.f3947a = outputStream;
        this.f3949c = bVar;
        this.f3948b = (byte[]) bVar.a(i, byte[].class);
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        byte[] bArr = this.f3948b;
        int i2 = this.f3950d;
        this.f3950d = i2 + 1;
        bArr[i2] = (byte) i;
        b();
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        int i3 = 0;
        do {
            int i4 = i2 - i3;
            int i5 = i + i3;
            int i6 = this.f3950d;
            if (i6 == 0 && i4 >= this.f3948b.length) {
                this.f3947a.write(bArr, i5, i4);
                return;
            }
            int iMin = Math.min(i4, this.f3948b.length - i6);
            System.arraycopy(bArr, i5, this.f3948b, this.f3950d, iMin);
            this.f3950d += iMin;
            i3 += iMin;
            b();
        } while (i3 < i2);
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        a();
        this.f3947a.flush();
    }

    private void a() throws IOException {
        int i = this.f3950d;
        if (i > 0) {
            this.f3947a.write(this.f3948b, 0, i);
            this.f3950d = 0;
        }
    }

    private void b() throws IOException {
        if (this.f3950d == this.f3948b.length) {
            a();
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            flush();
            this.f3947a.close();
            c();
        } catch (Throwable th) {
            this.f3947a.close();
            throw th;
        }
    }

    private void c() {
        byte[] bArr = this.f3948b;
        if (bArr != null) {
            this.f3949c.a(bArr);
            this.f3948b = null;
        }
    }
}
