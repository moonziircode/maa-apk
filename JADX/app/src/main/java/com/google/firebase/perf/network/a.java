package com.google.firebase.perf.network;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InputStream f10512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.perf.metrics.b f10513b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.firebase.perf.e.g f10514c;
    private long e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f10515d = -1;
    private long f = -1;

    public a(InputStream inputStream, com.google.firebase.perf.metrics.b bVar, com.google.firebase.perf.e.g gVar) {
        this.f10514c = gVar;
        this.f10512a = inputStream;
        this.f10513b = bVar;
        this.e = bVar.b();
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        try {
            return this.f10512a.available();
        } catch (IOException e) {
            this.f10513b.e(this.f10514c.c());
            h.a(this.f10513b);
            throw e;
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        long jC = this.f10514c.c();
        if (this.f == -1) {
            this.f = jC;
        }
        try {
            this.f10512a.close();
            long j = this.f10515d;
            if (j != -1) {
                this.f10513b.f(j);
            }
            long j2 = this.e;
            if (j2 != -1) {
                this.f10513b.d(j2);
            }
            this.f10513b.e(this.f);
            this.f10513b.d();
        } catch (IOException e) {
            this.f10513b.e(this.f10514c.c());
            h.a(this.f10513b);
            throw e;
        }
    }

    @Override // java.io.InputStream
    public void mark(int i) {
        this.f10512a.mark(i);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f10512a.markSupported();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        try {
            int i = this.f10512a.read();
            long jC = this.f10514c.c();
            if (this.e == -1) {
                this.e = jC;
            }
            if (i == -1 && this.f == -1) {
                this.f = jC;
                this.f10513b.e(jC);
                this.f10513b.d();
            } else {
                long j = this.f10515d + 1;
                this.f10515d = j;
                this.f10513b.f(j);
            }
            return i;
        } catch (IOException e) {
            this.f10513b.e(this.f10514c.c());
            h.a(this.f10513b);
            throw e;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        try {
            int i3 = this.f10512a.read(bArr, i, i2);
            long jC = this.f10514c.c();
            if (this.e == -1) {
                this.e = jC;
            }
            if (i3 == -1 && this.f == -1) {
                this.f = jC;
                this.f10513b.e(jC);
                this.f10513b.d();
            } else {
                long j = this.f10515d + ((long) i3);
                this.f10515d = j;
                this.f10513b.f(j);
            }
            return i3;
        } catch (IOException e) {
            this.f10513b.e(this.f10514c.c());
            h.a(this.f10513b);
            throw e;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        try {
            int i = this.f10512a.read(bArr);
            long jC = this.f10514c.c();
            if (this.e == -1) {
                this.e = jC;
            }
            if (i == -1 && this.f == -1) {
                this.f = jC;
                this.f10513b.e(jC);
                this.f10513b.d();
            } else {
                long j = this.f10515d + ((long) i);
                this.f10515d = j;
                this.f10513b.f(j);
            }
            return i;
        } catch (IOException e) {
            this.f10513b.e(this.f10514c.c());
            h.a(this.f10513b);
            throw e;
        }
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        try {
            this.f10512a.reset();
        } catch (IOException e) {
            this.f10513b.e(this.f10514c.c());
            h.a(this.f10513b);
            throw e;
        }
    }

    @Override // java.io.InputStream
    public long skip(long j) throws IOException {
        try {
            long jSkip = this.f10512a.skip(j);
            long jC = this.f10514c.c();
            if (this.e == -1) {
                this.e = jC;
            }
            if (jSkip == -1 && this.f == -1) {
                this.f = jC;
                this.f10513b.e(jC);
            } else {
                long j2 = this.f10515d + jSkip;
                this.f10515d = j2;
                this.f10513b.f(j2);
            }
            return jSkip;
        } catch (IOException e) {
            this.f10513b.e(this.f10514c.c());
            h.a(this.f10513b);
            throw e;
        }
    }
}
