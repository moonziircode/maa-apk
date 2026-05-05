package org.apache.b.a;

/* JADX INFO: loaded from: classes2.dex */
public class m implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private z f18251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f18252b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f18253c;

    public void a(z zVar) {
        this.f18251a = zVar;
    }

    @Override // org.apache.b.a.v
    public z a() {
        return this.f18251a;
    }

    public void a(byte[] bArr) {
        this.f18252b = aa.a(bArr);
    }

    @Override // org.apache.b.a.v
    public z f() {
        return new z(this.f18252b.length);
    }

    @Override // org.apache.b.a.v
    public byte[] e() {
        return aa.a(this.f18252b);
    }

    public void b(byte[] bArr) {
        this.f18253c = aa.a(bArr);
    }

    @Override // org.apache.b.a.v
    public z d() {
        byte[] bArr = this.f18253c;
        if (bArr != null) {
            return new z(bArr.length);
        }
        return f();
    }

    @Override // org.apache.b.a.v
    public byte[] c() {
        byte[] bArr = this.f18253c;
        if (bArr != null) {
            return aa.a(bArr);
        }
        return e();
    }

    @Override // org.apache.b.a.v
    public void a(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        a(bArr2);
    }

    @Override // org.apache.b.a.c
    public void b(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        b(bArr2);
        if (this.f18252b == null) {
            a(bArr2);
        }
    }
}
