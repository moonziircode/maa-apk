package com.google.android.gms.f.d;

import com.google.android.gms.f.d.fl;
import com.karumi.dexter.BuildConfig;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class gi extends fa<gi> implements Cloneable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f5659c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f5660d = 0;
    private long j = 0;
    private String k = BuildConfig.FLAVOR;
    public int e = 0;
    private String l = BuildConfig.FLAVOR;
    private int m = 0;
    private boolean n = false;
    private gj[] o = gj.e();
    private byte[] p = fi.e;
    private fl.d q = null;
    public byte[] f = fi.e;
    private String r = BuildConfig.FLAVOR;
    private String s = BuildConfig.FLAVOR;
    private gf t = null;
    private String u = BuildConfig.FLAVOR;
    public long g = 180000;
    private gg v = null;
    public byte[] h = fi.e;
    private String w = BuildConfig.FLAVOR;
    private int x = 0;
    private int[] y = fi.f5586a;
    private long z = 0;
    private fl.s A = null;
    public boolean i = false;

    public gi() {
        this.f5573a = null;
        this.f5585b = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.f.d.fa, com.google.android.gms.f.d.ff
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final gi clone() {
        try {
            gi giVar = (gi) super.clone();
            gj[] gjVarArr = this.o;
            if (gjVarArr != null && gjVarArr.length > 0) {
                giVar.o = new gj[gjVarArr.length];
                int i = 0;
                while (true) {
                    gj[] gjVarArr2 = this.o;
                    if (i >= gjVarArr2.length) {
                        break;
                    }
                    if (gjVarArr2[i] != null) {
                        giVar.o[i] = (gj) gjVarArr2[i].clone();
                    }
                    i++;
                }
            }
            fl.d dVar = this.q;
            if (dVar != null) {
                giVar.q = dVar;
            }
            gf gfVar = this.t;
            if (gfVar != null) {
                giVar.t = (gf) gfVar.clone();
            }
            gg ggVar = this.v;
            if (ggVar != null) {
                giVar.v = (gg) ggVar.clone();
            }
            int[] iArr = this.y;
            if (iArr != null && iArr.length > 0) {
                giVar.y = (int[]) iArr.clone();
            }
            fl.s sVar = this.A;
            if (sVar != null) {
                giVar.A = sVar;
            }
            return giVar;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    @Override // com.google.android.gms.f.d.fa, com.google.android.gms.f.d.ff
    protected final int a() {
        int[] iArr;
        int iA = super.a();
        long j = this.f5659c;
        if (j != 0) {
            iA += ey.b(1, j);
        }
        String str = this.k;
        if (str != null && !str.equals(BuildConfig.FLAVOR)) {
            iA += ey.b(2, this.k);
        }
        gj[] gjVarArr = this.o;
        int i = 0;
        if (gjVarArr != null && gjVarArr.length > 0) {
            int i2 = 0;
            while (true) {
                gj[] gjVarArr2 = this.o;
                if (i2 >= gjVarArr2.length) {
                    break;
                }
                gj gjVar = gjVarArr2[i2];
                if (gjVar != null) {
                    iA += ey.b(3, gjVar);
                }
                i2++;
            }
        }
        if (!Arrays.equals(this.p, fi.e)) {
            iA += ey.b(4, this.p);
        }
        if (!Arrays.equals(this.f, fi.e)) {
            iA += ey.b(6, this.f);
        }
        gf gfVar = this.t;
        if (gfVar != null) {
            iA += ey.b(7, gfVar);
        }
        String str2 = this.r;
        if (str2 != null && !str2.equals(BuildConfig.FLAVOR)) {
            iA += ey.b(8, this.r);
        }
        fl.d dVar = this.q;
        if (dVar != null) {
            iA += ap.c(9, dVar);
        }
        int i3 = this.e;
        if (i3 != 0) {
            iA += ey.b(11) + ey.a(i3);
        }
        String str3 = this.s;
        if (str3 != null && !str3.equals(BuildConfig.FLAVOR)) {
            iA += ey.b(13, this.s);
        }
        String str4 = this.u;
        if (str4 != null && !str4.equals(BuildConfig.FLAVOR)) {
            iA += ey.b(14, this.u);
        }
        long j2 = this.g;
        if (j2 != 180000) {
            iA += ey.b(15) + ey.b(ey.c(j2));
        }
        gg ggVar = this.v;
        if (ggVar != null) {
            iA += ey.b(16, ggVar);
        }
        long j3 = this.f5660d;
        if (j3 != 0) {
            iA += ey.b(17, j3);
        }
        if (!Arrays.equals(this.h, fi.e)) {
            iA += ey.b(18, this.h);
        }
        int[] iArr2 = this.y;
        if (iArr2 != null && iArr2.length > 0) {
            int iA2 = 0;
            while (true) {
                iArr = this.y;
                if (i >= iArr.length) {
                    break;
                }
                iA2 += ey.a(iArr[i]);
                i++;
            }
            iA = iA + iA2 + (iArr.length * 2);
        }
        fl.s sVar = this.A;
        if (sVar != null) {
            iA += ap.c(23, sVar);
        }
        String str5 = this.w;
        if (str5 != null && !str5.equals(BuildConfig.FLAVOR)) {
            iA += ey.b(24, this.w);
        }
        if (this.i) {
            iA += ey.b(25) + 1;
        }
        String str6 = this.l;
        return (str6 == null || str6.equals(BuildConfig.FLAVOR)) ? iA : iA + ey.b(26, this.l);
    }

    @Override // com.google.android.gms.f.d.fa, com.google.android.gms.f.d.ff
    public final void a(ey eyVar) throws IOException {
        long j = this.f5659c;
        if (j != 0) {
            eyVar.a(1, j);
        }
        String str = this.k;
        if (str != null && !str.equals(BuildConfig.FLAVOR)) {
            eyVar.a(2, this.k);
        }
        gj[] gjVarArr = this.o;
        int i = 0;
        if (gjVarArr != null && gjVarArr.length > 0) {
            int i2 = 0;
            while (true) {
                gj[] gjVarArr2 = this.o;
                if (i2 >= gjVarArr2.length) {
                    break;
                }
                gj gjVar = gjVarArr2[i2];
                if (gjVar != null) {
                    eyVar.a(3, gjVar);
                }
                i2++;
            }
        }
        if (!Arrays.equals(this.p, fi.e)) {
            eyVar.a(4, this.p);
        }
        if (!Arrays.equals(this.f, fi.e)) {
            eyVar.a(6, this.f);
        }
        gf gfVar = this.t;
        if (gfVar != null) {
            eyVar.a(7, gfVar);
        }
        String str2 = this.r;
        if (str2 != null && !str2.equals(BuildConfig.FLAVOR)) {
            eyVar.a(8, this.r);
        }
        fl.d dVar = this.q;
        if (dVar != null) {
            eyVar.a(9, dVar);
        }
        int i3 = this.e;
        if (i3 != 0) {
            eyVar.a(11, i3);
        }
        String str3 = this.s;
        if (str3 != null && !str3.equals(BuildConfig.FLAVOR)) {
            eyVar.a(13, this.s);
        }
        String str4 = this.u;
        if (str4 != null && !str4.equals(BuildConfig.FLAVOR)) {
            eyVar.a(14, this.u);
        }
        long j2 = this.g;
        if (j2 != 180000) {
            eyVar.b(15, 0);
            eyVar.a(ey.c(j2));
        }
        gg ggVar = this.v;
        if (ggVar != null) {
            eyVar.a(16, ggVar);
        }
        long j3 = this.f5660d;
        if (j3 != 0) {
            eyVar.a(17, j3);
        }
        if (!Arrays.equals(this.h, fi.e)) {
            eyVar.a(18, this.h);
        }
        int[] iArr = this.y;
        if (iArr != null && iArr.length > 0) {
            while (true) {
                int[] iArr2 = this.y;
                if (i >= iArr2.length) {
                    break;
                }
                eyVar.a(20, iArr2[i]);
                i++;
            }
        }
        fl.s sVar = this.A;
        if (sVar != null) {
            eyVar.a(23, sVar);
        }
        String str5 = this.w;
        if (str5 != null && !str5.equals(BuildConfig.FLAVOR)) {
            eyVar.a(24, this.w);
        }
        boolean z = this.i;
        if (z) {
            eyVar.a(25, z);
        }
        String str6 = this.l;
        if (str6 != null && !str6.equals(BuildConfig.FLAVOR)) {
            eyVar.a(26, this.l);
        }
        super.a(eyVar);
    }

    @Override // com.google.android.gms.f.d.fa
    /* JADX INFO: renamed from: b */
    public final /* synthetic */ fa clone() throws CloneNotSupportedException {
        return (gi) clone();
    }

    @Override // com.google.android.gms.f.d.fa, com.google.android.gms.f.d.ff
    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ff clone() throws CloneNotSupportedException {
        return (gi) clone();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof gi)) {
            return false;
        }
        gi giVar = (gi) obj;
        if (this.f5659c != giVar.f5659c || this.f5660d != giVar.f5660d) {
            return false;
        }
        String str = this.k;
        if (str == null) {
            if (giVar.k != null) {
                return false;
            }
        } else if (!str.equals(giVar.k)) {
            return false;
        }
        if (this.e != giVar.e) {
            return false;
        }
        String str2 = this.l;
        if (str2 == null) {
            if (giVar.l != null) {
                return false;
            }
        } else if (!str2.equals(giVar.l)) {
            return false;
        }
        if (!fe.a(this.o, giVar.o) || !Arrays.equals(this.p, giVar.p)) {
            return false;
        }
        fl.d dVar = this.q;
        if (dVar == null) {
            if (giVar.q != null) {
                return false;
            }
        } else if (!dVar.equals(giVar.q)) {
            return false;
        }
        if (!Arrays.equals(this.f, giVar.f)) {
            return false;
        }
        String str3 = this.r;
        if (str3 == null) {
            if (giVar.r != null) {
                return false;
            }
        } else if (!str3.equals(giVar.r)) {
            return false;
        }
        String str4 = this.s;
        if (str4 == null) {
            if (giVar.s != null) {
                return false;
            }
        } else if (!str4.equals(giVar.s)) {
            return false;
        }
        gf gfVar = this.t;
        if (gfVar == null) {
            if (giVar.t != null) {
                return false;
            }
        } else if (!gfVar.equals(giVar.t)) {
            return false;
        }
        String str5 = this.u;
        if (str5 == null) {
            if (giVar.u != null) {
                return false;
            }
        } else if (!str5.equals(giVar.u)) {
            return false;
        }
        if (this.g != giVar.g) {
            return false;
        }
        gg ggVar = this.v;
        if (ggVar == null) {
            if (giVar.v != null) {
                return false;
            }
        } else if (!ggVar.equals(giVar.v)) {
            return false;
        }
        if (!Arrays.equals(this.h, giVar.h)) {
            return false;
        }
        String str6 = this.w;
        if (str6 == null) {
            if (giVar.w != null) {
                return false;
            }
        } else if (!str6.equals(giVar.w)) {
            return false;
        }
        if (!fe.a(this.y, giVar.y)) {
            return false;
        }
        fl.s sVar = this.A;
        if (sVar == null) {
            if (giVar.A != null) {
                return false;
            }
        } else if (!sVar.equals(giVar.A)) {
            return false;
        }
        if (this.i != giVar.i) {
            return false;
        }
        return (this.f5573a == null || this.f5573a.b()) ? giVar.f5573a == null || giVar.f5573a.b() : this.f5573a.equals(giVar.f5573a);
    }

    public final int hashCode() {
        int iHashCode = (getClass().getName().hashCode() + 527) * 31;
        long j = this.f5659c;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.f5660d;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31 * 31;
        String str = this.k;
        int iHashCode2 = 0;
        int iHashCode3 = (((i2 + (str == null ? 0 : str.hashCode())) * 31) + this.e) * 31;
        String str2 = this.l;
        int iHashCode4 = ((((((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31 * 31) + 1237) * 31) + fe.a(this.o)) * 31) + Arrays.hashCode(this.p);
        fl.d dVar = this.q;
        int iHashCode5 = ((((iHashCode4 * 31) + (dVar == null ? 0 : dVar.hashCode())) * 31) + Arrays.hashCode(this.f)) * 31;
        String str3 = this.r;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.s;
        int iHashCode7 = iHashCode6 + (str4 == null ? 0 : str4.hashCode());
        gf gfVar = this.t;
        int iHashCode8 = ((iHashCode7 * 31) + (gfVar == null ? 0 : gfVar.hashCode())) * 31;
        String str5 = this.u;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        long j3 = this.g;
        gg ggVar = this.v;
        int iHashCode10 = (((((iHashCode9 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (ggVar == null ? 0 : ggVar.hashCode())) * 31) + Arrays.hashCode(this.h)) * 31;
        String str6 = this.w;
        int iHashCode11 = (((iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31 * 31) + fe.a(this.y)) * 31;
        fl.s sVar = this.A;
        int iHashCode12 = ((((iHashCode11 * 31) + (sVar == null ? 0 : sVar.hashCode())) * 31) + (this.i ? 1231 : 1237)) * 31;
        if (this.f5573a != null && !this.f5573a.b()) {
            iHashCode2 = this.f5573a.hashCode();
        }
        return iHashCode12 + iHashCode2;
    }
}
