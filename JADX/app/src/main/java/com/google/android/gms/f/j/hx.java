package com.google.android.gms.f.j;

import com.google.crypto.tink.shaded.protobuf.Reader;

/* JADX INFO: loaded from: classes.dex */
final class hx extends hz {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f6019b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6020c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f6021d;
    private int e;

    /* synthetic */ hx(byte[] bArr, int i, int i2, boolean z, hv hvVar) {
        super(null);
        this.e = Reader.READ_DONE;
        this.f6019b = bArr;
        this.f6020c = 0;
    }

    public final int a(int i) throws jh {
        int i2 = this.e;
        this.e = 0;
        int i3 = this.f6020c + this.f6021d;
        this.f6020c = i3;
        if (i3 > 0) {
            this.f6021d = i3;
            this.f6020c = 0;
        } else {
            this.f6021d = 0;
        }
        return i2;
    }
}
