package org.apache.b.a;

import java.util.zip.ZipException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f18219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f18220b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f18221c;

    protected a() {
    }

    private void g() {
        byte[] bArr = this.f18220b;
        if (bArr == null) {
            return;
        }
        byte[] bArr2 = new byte[bArr.length + 5];
        this.f18221c = bArr2;
        bArr2[0] = 1;
        System.arraycopy(x.a(this.f18219a), 0, this.f18221c, 1, 4);
        byte[] bArr3 = this.f18220b;
        System.arraycopy(bArr3, 0, this.f18221c, 5, bArr3.length);
    }

    public long af_() {
        return this.f18219a;
    }

    public byte[] b() {
        byte[] bArr = this.f18220b;
        if (bArr == null) {
            return null;
        }
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    @Override // org.apache.b.a.v
    public byte[] c() {
        if (this.f18221c == null) {
            g();
        }
        byte[] bArr = this.f18221c;
        if (bArr == null) {
            return null;
        }
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    @Override // org.apache.b.a.v
    public z d() {
        if (this.f18221c == null) {
            g();
        }
        return new z(this.f18221c.length);
    }

    @Override // org.apache.b.a.v
    public byte[] e() {
        return c();
    }

    @Override // org.apache.b.a.v
    public z f() {
        return d();
    }

    @Override // org.apache.b.a.v
    public void a(byte[] bArr, int i, int i2) throws ZipException {
        if (i2 < 5) {
            throw new ZipException("UniCode path extra data must have at least 5 bytes.");
        }
        byte b2 = bArr[i];
        if (b2 != 1) {
            throw new ZipException("Unsupported version [" + ((int) b2) + "] for UniCode path extra data.");
        }
        this.f18219a = x.b(bArr, i + 1);
        int i3 = i2 - 5;
        byte[] bArr2 = new byte[i3];
        this.f18220b = bArr2;
        System.arraycopy(bArr, i + 5, bArr2, 0, i3);
        this.f18221c = null;
    }
}
