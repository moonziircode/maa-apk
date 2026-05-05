package com.google.android.gms.f.d;

import com.google.crypto.tink.shaded.protobuf.Reader;

/* JADX INFO: loaded from: classes.dex */
public abstract class am {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile boolean f5376d = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f5377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5378b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f5379c;

    private am() {
        this.f5377a = 100;
        this.f5378b = Reader.READ_DONE;
        this.f5379c = false;
    }

    public static long a(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    static am a(byte[] bArr, int i, int i2, boolean z) {
        ao aoVar = new ao(bArr, 0, i2, false);
        try {
            aoVar.a(i2);
            return aoVar;
        } catch (br e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static int b(int i) {
        return (-(i & 1)) ^ (i >>> 1);
    }

    public abstract int a();

    public abstract int a(int i) throws br;
}
