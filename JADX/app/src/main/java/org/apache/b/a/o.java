package org.apache.b.a;

import java.util.zip.ZipException;

/* JADX INFO: loaded from: classes2.dex */
public class o implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final z f18260a = new z(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f18261b = new byte[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private r f18262c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private r f18263d;
    private r e;
    private x f;
    private byte[] g;

    @Override // org.apache.b.a.v
    public z a() {
        return f18260a;
    }

    @Override // org.apache.b.a.v
    public z f() {
        return new z(this.f18262c != null ? 16 : 0);
    }

    @Override // org.apache.b.a.v
    public z d() {
        return new z((this.f18262c != null ? 8 : 0) + (this.f18263d != null ? 8 : 0) + (this.e == null ? 0 : 8) + (this.f != null ? 4 : 0));
    }

    @Override // org.apache.b.a.v
    public byte[] e() {
        r rVar = this.f18262c;
        if (rVar != null || this.f18263d != null) {
            if (rVar == null || this.f18263d == null) {
                throw new IllegalArgumentException("Zip64 extended information must contain both size values in the local file header.");
            }
            byte[] bArr = new byte[16];
            a(bArr);
            return bArr;
        }
        return f18261b;
    }

    @Override // org.apache.b.a.v
    public byte[] c() {
        byte[] bArr = new byte[d().b()];
        int iA = a(bArr);
        r rVar = this.e;
        if (rVar != null) {
            System.arraycopy(rVar.a(), 0, bArr, iA, 8);
            iA += 8;
        }
        x xVar = this.f;
        if (xVar != null) {
            System.arraycopy(xVar.a(), 0, bArr, iA, 4);
        }
        return bArr;
    }

    @Override // org.apache.b.a.v
    public void a(byte[] bArr, int i, int i2) throws ZipException {
        if (i2 == 0) {
            return;
        }
        if (i2 < 16) {
            throw new ZipException("Zip64 extended information must contain both size values in the local file header.");
        }
        this.f18262c = new r(bArr, i);
        int i3 = i + 8;
        this.f18263d = new r(bArr, i3);
        int i4 = i3 + 8;
        int i5 = i2 - 16;
        if (i5 >= 8) {
            this.e = new r(bArr, i4);
            i4 += 8;
            i5 -= 8;
        }
        if (i5 >= 4) {
            this.f = new x(bArr, i4);
        }
    }

    @Override // org.apache.b.a.c
    public void b(byte[] bArr, int i, int i2) throws ZipException {
        byte[] bArr2 = new byte[i2];
        this.g = bArr2;
        System.arraycopy(bArr, i, bArr2, 0, i2);
        if (i2 >= 28) {
            a(bArr, i, i2);
            return;
        }
        if (i2 == 24) {
            this.f18262c = new r(bArr, i);
            int i3 = i + 8;
            this.f18263d = new r(bArr, i3);
            this.e = new r(bArr, i3 + 8);
            return;
        }
        if (i2 % 8 == 4) {
            this.f = new x(bArr, (i + i2) - 4);
        }
    }

    public void a(boolean z, boolean z2, boolean z3, boolean z4) throws ZipException {
        byte[] bArr = this.g;
        if (bArr != null) {
            int i = 0;
            int i2 = (z ? 8 : 0) + (z2 ? 8 : 0) + (z3 ? 8 : 0) + (z4 ? 4 : 0);
            if (bArr.length < i2) {
                throw new ZipException("central directory zip64 extended information extra field's length doesn't match central directory data.  Expected length " + i2 + " but is " + this.g.length);
            }
            if (z) {
                this.f18262c = new r(this.g, 0);
                i = 8;
            }
            if (z2) {
                this.f18263d = new r(this.g, i);
                i += 8;
            }
            if (z3) {
                this.e = new r(this.g, i);
                i += 8;
            }
            if (z4) {
                this.f = new x(this.g, i);
            }
        }
    }

    public r b() {
        return this.f18262c;
    }

    public void a(r rVar) {
        this.f18262c = rVar;
    }

    public r g() {
        return this.f18263d;
    }

    public void b(r rVar) {
        this.f18263d = rVar;
    }

    public r h() {
        return this.e;
    }

    public void c(r rVar) {
        this.e = rVar;
    }

    private int a(byte[] bArr) {
        int i;
        r rVar = this.f18262c;
        if (rVar != null) {
            System.arraycopy(rVar.a(), 0, bArr, 0, 8);
            i = 8;
        } else {
            i = 0;
        }
        r rVar2 = this.f18263d;
        if (rVar2 == null) {
            return i;
        }
        System.arraycopy(rVar2.a(), 0, bArr, i, 8);
        return i + 8;
    }
}
