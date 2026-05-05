package com.google.firebase.perf.network;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    com.google.firebase.perf.metrics.b f10516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    long f10517b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final OutputStream f10518c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.firebase.perf.e.g f10519d;

    public b(OutputStream outputStream, com.google.firebase.perf.metrics.b bVar, com.google.firebase.perf.e.g gVar) {
        this.f10518c = outputStream;
        this.f10516a = bVar;
        this.f10519d = gVar;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        long j = this.f10517b;
        if (j != -1) {
            this.f10516a.a(j);
        }
        this.f10516a.c(this.f10519d.c());
        try {
            this.f10518c.close();
        } catch (IOException e) {
            this.f10516a.e(this.f10519d.c());
            h.a(this.f10516a);
            throw e;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        try {
            this.f10518c.flush();
        } catch (IOException e) {
            this.f10516a.e(this.f10519d.c());
            h.a(this.f10516a);
            throw e;
        }
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        try {
            this.f10518c.write(i);
            long j = this.f10517b + 1;
            this.f10517b = j;
            this.f10516a.a(j);
        } catch (IOException e) {
            this.f10516a.e(this.f10519d.c());
            h.a(this.f10516a);
            throw e;
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        try {
            this.f10518c.write(bArr);
            long length = this.f10517b + ((long) bArr.length);
            this.f10517b = length;
            this.f10516a.a(length);
        } catch (IOException e) {
            this.f10516a.e(this.f10519d.c());
            h.a(this.f10516a);
            throw e;
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        try {
            this.f10518c.write(bArr, i, i2);
            long j = this.f10517b + ((long) i2);
            this.f10517b = j;
            this.f10516a.a(j);
        } catch (IOException e) {
            this.f10516a.e(this.f10519d.c());
            h.a(this.f10516a);
            throw e;
        }
    }
}
