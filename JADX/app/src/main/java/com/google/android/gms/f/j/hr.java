package com.google.android.gms.f.j;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
class hr extends hq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final byte[] f6013a;

    hr(byte[] bArr) {
        Objects.requireNonNull(bArr);
        this.f6013a = bArr;
    }

    @Override // com.google.android.gms.f.j.hu
    public byte a(int i) {
        return this.f6013a[i];
    }

    protected int a() {
        return 0;
    }

    @Override // com.google.android.gms.f.j.hu
    protected final int a(int i, int i2, int i3) {
        return jf.a(i, this.f6013a, 0, i3);
    }

    @Override // com.google.android.gms.f.j.hu
    public final hu a(int i, int i2) {
        int iB = b(0, i2, b());
        return iB == 0 ? hu.f6015b : new ho(this.f6013a, 0, iB);
    }

    @Override // com.google.android.gms.f.j.hu
    protected final String a(Charset charset) {
        return new String(this.f6013a, 0, b(), charset);
    }

    @Override // com.google.android.gms.f.j.hu
    final void a(hj hjVar) throws IOException {
        ((ia) hjVar).a(this.f6013a, 0, b());
    }

    @Override // com.google.android.gms.f.j.hu
    byte b(int i) {
        return this.f6013a[i];
    }

    @Override // com.google.android.gms.f.j.hu
    public int b() {
        return this.f6013a.length;
    }

    @Override // com.google.android.gms.f.j.hu
    public final boolean c() {
        return lx.c(this.f6013a, 0, b());
    }

    @Override // com.google.android.gms.f.j.hu
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof hu) || b() != ((hu) obj).b()) {
            return false;
        }
        if (b() == 0) {
            return true;
        }
        if (!(obj instanceof hr)) {
            return obj.equals(this);
        }
        hr hrVar = (hr) obj;
        int iD = d();
        int iD2 = hrVar.d();
        if (iD != 0 && iD2 != 0 && iD != iD2) {
            return false;
        }
        int iB = b();
        if (iB > hrVar.b()) {
            int iB2 = b();
            StringBuilder sb = new StringBuilder(40);
            sb.append("Length too large: ");
            sb.append(iB);
            sb.append(iB2);
            throw new IllegalArgumentException(sb.toString());
        }
        if (iB > hrVar.b()) {
            int iB3 = hrVar.b();
            StringBuilder sb2 = new StringBuilder(59);
            sb2.append("Ran off end of other: 0, ");
            sb2.append(iB);
            sb2.append(", ");
            sb2.append(iB3);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (!(hrVar instanceof hr)) {
            return hrVar.a(0, iB).equals(a(0, iB));
        }
        byte[] bArr = this.f6013a;
        byte[] bArr2 = hrVar.f6013a;
        hrVar.a();
        int i = 0;
        int i2 = 0;
        while (i < iB) {
            if (bArr[i] != bArr2[i2]) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }
}
