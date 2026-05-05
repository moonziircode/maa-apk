package com.google.android.gms.common;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class u extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f5226a;

    u(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.f5226a = bArr;
    }

    @Override // com.google.android.gms.common.r
    final byte[] c() {
        return this.f5226a;
    }
}
