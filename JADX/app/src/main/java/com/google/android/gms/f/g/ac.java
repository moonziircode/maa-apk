package com.google.android.gms.f.g;

import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
final class ac extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f5736a = 0;

    ac() {
    }

    final long a() {
        return this.f5736a;
    }

    @Override // java.io.OutputStream
    public final void write(int i) {
        this.f5736a++;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        this.f5736a += (long) bArr.length;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        int length;
        int i3;
        if (i < 0 || i > (length = bArr.length) || i2 < 0 || (i3 = i + i2) > length || i3 < 0) {
            throw new IndexOutOfBoundsException();
        }
        this.f5736a += (long) i2;
    }
}
