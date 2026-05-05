package com.google.android.gms.f.d;

/* JADX INFO: loaded from: classes.dex */
final class ag extends ak {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f5371c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f5372d;

    ag(byte[] bArr, int i, int i2) {
        super(bArr);
        b(i, i + i2, bArr.length);
        this.f5371c = i;
        this.f5372d = i2;
    }

    @Override // com.google.android.gms.f.d.ak, com.google.android.gms.f.d.ad
    public final byte a(int i) {
        int iA = a();
        if (((iA - (i + 1)) | i) >= 0) {
            return this.f5375b[this.f5371c + i];
        }
        if (i < 0) {
            StringBuilder sb = new StringBuilder(22);
            sb.append("Index < 0: ");
            sb.append(i);
            throw new ArrayIndexOutOfBoundsException(sb.toString());
        }
        StringBuilder sb2 = new StringBuilder(40);
        sb2.append("Index > length: ");
        sb2.append(i);
        sb2.append(", ");
        sb2.append(iA);
        throw new ArrayIndexOutOfBoundsException(sb2.toString());
    }

    @Override // com.google.android.gms.f.d.ak, com.google.android.gms.f.d.ad
    public final int a() {
        return this.f5372d;
    }

    @Override // com.google.android.gms.f.d.ak
    protected final int e() {
        return this.f5371c;
    }
}
