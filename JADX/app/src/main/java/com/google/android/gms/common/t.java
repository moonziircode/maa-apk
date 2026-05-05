package com.google.android.gms.common;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
abstract class t extends r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final WeakReference<byte[]> f5224b = new WeakReference<>(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WeakReference<byte[]> f5225a;

    t(byte[] bArr) {
        super(bArr);
        this.f5225a = f5224b;
    }

    protected abstract byte[] d();

    @Override // com.google.android.gms.common.r
    final byte[] c() {
        byte[] bArrD;
        synchronized (this) {
            bArrD = this.f5225a.get();
            if (bArrD == null) {
                bArrD = d();
                this.f5225a = new WeakReference<>(bArrD);
            }
        }
        return bArrD;
    }
}
