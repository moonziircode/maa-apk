package com.bumptech.glide.h;

import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
public class d extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Queue<d> f3896a = k.a(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private InputStream f3897b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private IOException f3898c;

    public static d a(InputStream inputStream) {
        d dVarPoll;
        Queue<d> queue = f3896a;
        synchronized (queue) {
            dVarPoll = queue.poll();
        }
        if (dVarPoll == null) {
            dVarPoll = new d();
        }
        dVarPoll.b(inputStream);
        return dVarPoll;
    }

    d() {
    }

    void b(InputStream inputStream) {
        this.f3897b = inputStream;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.f3897b.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f3897b.close();
    }

    @Override // java.io.InputStream
    public void mark(int i) {
        this.f3897b.mark(i);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f3897b.markSupported();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        try {
            return this.f3897b.read(bArr);
        } catch (IOException e) {
            this.f3898c = e;
            return -1;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        try {
            return this.f3897b.read(bArr, i, i2);
        } catch (IOException e) {
            this.f3898c = e;
            return -1;
        }
    }

    @Override // java.io.InputStream
    public synchronized void reset() throws IOException {
        this.f3897b.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j) {
        try {
            return this.f3897b.skip(j);
        } catch (IOException e) {
            this.f3898c = e;
            return 0L;
        }
    }

    @Override // java.io.InputStream
    public int read() {
        try {
            return this.f3897b.read();
        } catch (IOException e) {
            this.f3898c = e;
            return -1;
        }
    }

    public IOException a() {
        return this.f3898c;
    }

    public void b() {
        this.f3898c = null;
        this.f3897b = null;
        Queue<d> queue = f3896a;
        synchronized (queue) {
            queue.offer(this);
        }
    }
}
