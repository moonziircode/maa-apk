package org.apache.b.a;

/* JADX INFO: loaded from: classes2.dex */
public final class l implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final z f18248a = new z(44225);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f18249b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f18250c;

    @Override // org.apache.b.a.v
    public z a() {
        return f18248a;
    }

    @Override // org.apache.b.a.v
    public z f() {
        byte[] bArr = this.f18249b;
        return new z(bArr == null ? 0 : bArr.length);
    }

    @Override // org.apache.b.a.v
    public z d() {
        byte[] bArr = this.f18250c;
        return bArr == null ? f() : new z(bArr.length);
    }

    @Override // org.apache.b.a.v
    public byte[] e() {
        return aa.a(this.f18249b);
    }

    @Override // org.apache.b.a.v
    public byte[] c() {
        byte[] bArr = this.f18250c;
        return bArr == null ? e() : aa.a(bArr);
    }

    @Override // org.apache.b.a.v
    public void a(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i2];
        this.f18249b = bArr2;
        System.arraycopy(bArr, i, bArr2, 0, i2);
    }

    @Override // org.apache.b.a.c
    public void b(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i2];
        this.f18250c = bArr2;
        System.arraycopy(bArr, i, bArr2, 0, i2);
        if (this.f18249b == null) {
            a(bArr, i, i2);
        }
    }
}
