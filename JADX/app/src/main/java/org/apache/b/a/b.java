package org.apache.b.a;

import com.karumi.dexter.BuildConfig;
import java.util.zip.CRC32;
import java.util.zip.ZipException;

/* JADX INFO: loaded from: classes2.dex */
public class b implements Cloneable, v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final z f18223a = new z(30062);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f18224b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f18225c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f18226d = 0;
    private String e = BuildConfig.FLAVOR;
    private boolean f = false;
    private CRC32 g = new CRC32();

    @Override // org.apache.b.a.v
    public z a() {
        return f18223a;
    }

    @Override // org.apache.b.a.v
    public z f() {
        return new z(h().getBytes().length + 14);
    }

    @Override // org.apache.b.a.v
    public z d() {
        return f();
    }

    @Override // org.apache.b.a.v
    public byte[] e() {
        int iB = f().b() - 4;
        byte[] bArr = new byte[iB];
        System.arraycopy(z.a(j()), 0, bArr, 0, 2);
        byte[] bytes = h().getBytes();
        System.arraycopy(x.a(bytes.length), 0, bArr, 2, 4);
        System.arraycopy(z.a(b()), 0, bArr, 6, 2);
        System.arraycopy(z.a(g()), 0, bArr, 8, 2);
        System.arraycopy(bytes, 0, bArr, 10, bytes.length);
        this.g.reset();
        this.g.update(bArr);
        byte[] bArr2 = new byte[iB + 4];
        System.arraycopy(x.a(this.g.getValue()), 0, bArr2, 0, 4);
        System.arraycopy(bArr, 0, bArr2, 4, iB);
        return bArr2;
    }

    @Override // org.apache.b.a.v
    public byte[] c() {
        return e();
    }

    public int b() {
        return this.f18225c;
    }

    public int g() {
        return this.f18226d;
    }

    public String h() {
        return this.e;
    }

    public boolean i() {
        return h().length() != 0;
    }

    public void a(int i) {
        this.f18224b = b(i);
    }

    public int j() {
        return this.f18224b;
    }

    public void a(boolean z) {
        this.f = z;
        this.f18224b = b(this.f18224b);
    }

    public boolean k() {
        return this.f && !i();
    }

    @Override // org.apache.b.a.v
    public void a(byte[] bArr, int i, int i2) throws ZipException {
        long jB = x.b(bArr, i);
        int i3 = i2 - 4;
        byte[] bArr2 = new byte[i3];
        System.arraycopy(bArr, i + 4, bArr2, 0, i3);
        this.g.reset();
        this.g.update(bArr2);
        long value = this.g.getValue();
        if (jB != value) {
            throw new ZipException("bad CRC checksum " + Long.toHexString(jB) + " instead of " + Long.toHexString(value));
        }
        int iA = z.a(bArr2, 0);
        int iB = (int) x.b(bArr2, 2);
        byte[] bArr3 = new byte[iB];
        this.f18225c = z.a(bArr2, 6);
        this.f18226d = z.a(bArr2, 8);
        if (iB == 0) {
            this.e = BuildConfig.FLAVOR;
        } else {
            System.arraycopy(bArr2, 10, bArr3, 0, iB);
            this.e = new String(bArr3);
        }
        a((iA & 16384) != 0);
        a(iA);
    }

    protected int b(int i) {
        int i2;
        if (i()) {
            i2 = 40960;
        } else {
            i2 = k() ? 16384 : 32768;
        }
        return (i & 4095) | i2;
    }

    public Object clone() {
        try {
            b bVar = (b) super.clone();
            bVar.g = new CRC32();
            return bVar;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }
}
