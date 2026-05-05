package com.google.android.gms.f.d;

import com.google.crypto.tink.shaded.protobuf.Reader;

/* JADX INFO: loaded from: classes.dex */
final class ao extends am {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f5380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f5381b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f5382c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f5383d;
    private int e;
    private int f;
    private int g;

    private ao(byte[] bArr, int i, int i2, boolean z) {
        super();
        this.g = Reader.READ_DONE;
        this.f5380a = bArr;
        this.f5382c = i2 + i;
        this.e = i;
        this.f = i;
        this.f5381b = z;
    }

    @Override // com.google.android.gms.f.d.am
    public final int a() {
        return this.e - this.f;
    }

    @Override // com.google.android.gms.f.d.am
    public final int a(int i) throws br {
        if (i < 0) {
            throw new br("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int iA = i + a();
        int i2 = this.g;
        if (iA > i2) {
            throw br.a();
        }
        this.g = iA;
        int i3 = this.f5382c + this.f5383d;
        this.f5382c = i3;
        int i4 = i3 - this.f;
        if (i4 > iA) {
            int i5 = i4 - iA;
            this.f5383d = i5;
            this.f5382c = i3 - i5;
        } else {
            this.f5383d = 0;
        }
        return i2;
    }
}
