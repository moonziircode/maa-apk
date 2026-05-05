package com.google.android.gms.f.j;

/* JADX INFO: loaded from: classes.dex */
final class ho extends hr {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f6012c;

    ho(byte[] bArr, int i, int i2) {
        super(bArr);
        b(0, i2, bArr.length);
        this.f6012c = i2;
    }

    @Override // com.google.android.gms.f.j.hr
    protected final int a() {
        return 0;
    }

    @Override // com.google.android.gms.f.j.hr, com.google.android.gms.f.j.hu
    final byte b(int i) {
        return this.f6013a[i];
    }

    @Override // com.google.android.gms.f.j.hr, com.google.android.gms.f.j.hu
    public final int b() {
        return this.f6012c;
    }

    @Override // com.google.android.gms.f.j.hr, com.google.android.gms.f.j.hu
    public final byte a(int i) {
        int i2 = this.f6012c;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.f6013a[i];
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
        sb2.append(i2);
        throw new ArrayIndexOutOfBoundsException(sb2.toString());
    }
}
