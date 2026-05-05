package com.google.android.gms.f.d;

import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
class ak extends aj {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final byte[] f5375b;

    ak(byte[] bArr) {
        this.f5375b = bArr;
    }

    @Override // com.google.android.gms.f.d.ad
    public byte a(int i) {
        return this.f5375b[i];
    }

    @Override // com.google.android.gms.f.d.ad
    public int a() {
        return this.f5375b.length;
    }

    @Override // com.google.android.gms.f.d.ad
    protected final int a(int i, int i2, int i3) {
        return bl.a(i, this.f5375b, e(), i3);
    }

    @Override // com.google.android.gms.f.d.ad
    public final ad a(int i, int i2) {
        int iB = b(0, i2, a());
        return iB == 0 ? ad.f5365a : new ag(this.f5375b, e(), iB);
    }

    @Override // com.google.android.gms.f.d.ad
    protected final String a(Charset charset) {
        return new String(this.f5375b, e(), a(), charset);
    }

    @Override // com.google.android.gms.f.d.ad
    final void a(ac acVar) throws IOException {
        acVar.a(this.f5375b, e(), a());
    }

    @Override // com.google.android.gms.f.d.aj
    final boolean a(ad adVar, int i, int i2) {
        if (i2 > adVar.a()) {
            int iA = a();
            StringBuilder sb = new StringBuilder(40);
            sb.append("Length too large: ");
            sb.append(i2);
            sb.append(iA);
            throw new IllegalArgumentException(sb.toString());
        }
        if (i2 > adVar.a()) {
            int iA2 = adVar.a();
            StringBuilder sb2 = new StringBuilder(59);
            sb2.append("Ran off end of other: 0, ");
            sb2.append(i2);
            sb2.append(", ");
            sb2.append(iA2);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (!(adVar instanceof ak)) {
            return adVar.a(0, i2).equals(a(0, i2));
        }
        ak akVar = (ak) adVar;
        byte[] bArr = this.f5375b;
        byte[] bArr2 = akVar.f5375b;
        int iE = e() + i2;
        int iE2 = e();
        int iE3 = akVar.e();
        while (iE2 < iE) {
            if (bArr[iE2] != bArr2[iE3]) {
                return false;
            }
            iE2++;
            iE3++;
        }
        return true;
    }

    @Override // com.google.android.gms.f.d.ad
    public final boolean c() {
        int iE = e();
        return el.a(this.f5375b, iE, a() + iE);
    }

    protected int e() {
        return 0;
    }

    @Override // com.google.android.gms.f.d.ad
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ad) || a() != ((ad) obj).a()) {
            return false;
        }
        if (a() == 0) {
            return true;
        }
        if (!(obj instanceof ak)) {
            return obj.equals(this);
        }
        ak akVar = (ak) obj;
        int iD = d();
        int iD2 = akVar.d();
        if (iD == 0 || iD2 == 0 || iD == iD2) {
            return a(akVar, 0, a());
        }
        return false;
    }
}
