package com.google.android.gms.f.d;

/* JADX INFO: loaded from: classes.dex */
final class ai {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ap f5373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f5374b;

    private ai(int i) {
        byte[] bArr = new byte[i];
        this.f5374b = bArr;
        this.f5373a = ap.a(bArr);
    }

    /* synthetic */ ai(int i, ae aeVar) {
        this(i);
    }

    public final ad a() {
        if (this.f5373a.b() == 0) {
            return new ak(this.f5374b);
        }
        throw new IllegalStateException("Did not write as much data as expected.");
    }

    public final ap b() {
        return this.f5373a;
    }
}
