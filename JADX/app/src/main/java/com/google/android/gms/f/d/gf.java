package com.google.android.gms.f.d;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class gf extends fa<gf> implements Cloneable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String[] f5654c = fi.f5588c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String[] f5655d = fi.f5588c;
    private int[] e = fi.f5586a;
    private long[] f = fi.f5587b;
    private long[] g = fi.f5587b;

    public gf() {
        this.f5573a = null;
        this.f5585b = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.f.d.fa, com.google.android.gms.f.d.ff
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final gf clone() {
        try {
            gf gfVar = (gf) super.clone();
            String[] strArr = this.f5654c;
            if (strArr != null && strArr.length > 0) {
                gfVar.f5654c = (String[]) strArr.clone();
            }
            String[] strArr2 = this.f5655d;
            if (strArr2 != null && strArr2.length > 0) {
                gfVar.f5655d = (String[]) strArr2.clone();
            }
            int[] iArr = this.e;
            if (iArr != null && iArr.length > 0) {
                gfVar.e = (int[]) iArr.clone();
            }
            long[] jArr = this.f;
            if (jArr != null && jArr.length > 0) {
                gfVar.f = (long[]) jArr.clone();
            }
            long[] jArr2 = this.g;
            if (jArr2 != null && jArr2.length > 0) {
                gfVar.g = (long[]) jArr2.clone();
            }
            return gfVar;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    @Override // com.google.android.gms.f.d.fa, com.google.android.gms.f.d.ff
    protected final int a() {
        long[] jArr;
        int[] iArr;
        int iA = super.a();
        String[] strArr = this.f5654c;
        int i = 0;
        if (strArr != null && strArr.length > 0) {
            int i2 = 0;
            int iA2 = 0;
            int i3 = 0;
            while (true) {
                String[] strArr2 = this.f5654c;
                if (i2 >= strArr2.length) {
                    break;
                }
                String str = strArr2[i2];
                if (str != null) {
                    i3++;
                    iA2 += ey.a(str);
                }
                i2++;
            }
            iA = iA + iA2 + (i3 * 1);
        }
        String[] strArr3 = this.f5655d;
        if (strArr3 != null && strArr3.length > 0) {
            int i4 = 0;
            int iA3 = 0;
            int i5 = 0;
            while (true) {
                String[] strArr4 = this.f5655d;
                if (i4 >= strArr4.length) {
                    break;
                }
                String str2 = strArr4[i4];
                if (str2 != null) {
                    i5++;
                    iA3 += ey.a(str2);
                }
                i4++;
            }
            iA = iA + iA3 + (i5 * 1);
        }
        int[] iArr2 = this.e;
        if (iArr2 != null && iArr2.length > 0) {
            int i6 = 0;
            int iA4 = 0;
            while (true) {
                iArr = this.e;
                if (i6 >= iArr.length) {
                    break;
                }
                iA4 += ey.a(iArr[i6]);
                i6++;
            }
            iA = iA + iA4 + (iArr.length * 1);
        }
        long[] jArr2 = this.f;
        if (jArr2 != null && jArr2.length > 0) {
            int i7 = 0;
            int iB = 0;
            while (true) {
                jArr = this.f;
                if (i7 >= jArr.length) {
                    break;
                }
                iB += ey.b(jArr[i7]);
                i7++;
            }
            iA = iA + iB + (jArr.length * 1);
        }
        long[] jArr3 = this.g;
        if (jArr3 == null || jArr3.length <= 0) {
            return iA;
        }
        int iB2 = 0;
        while (true) {
            long[] jArr4 = this.g;
            if (i >= jArr4.length) {
                return iA + iB2 + (jArr4.length * 1);
            }
            iB2 += ey.b(jArr4[i]);
            i++;
        }
    }

    @Override // com.google.android.gms.f.d.fa, com.google.android.gms.f.d.ff
    public final void a(ey eyVar) throws IOException {
        String[] strArr = this.f5654c;
        int i = 0;
        if (strArr != null && strArr.length > 0) {
            int i2 = 0;
            while (true) {
                String[] strArr2 = this.f5654c;
                if (i2 >= strArr2.length) {
                    break;
                }
                String str = strArr2[i2];
                if (str != null) {
                    eyVar.a(1, str);
                }
                i2++;
            }
        }
        String[] strArr3 = this.f5655d;
        if (strArr3 != null && strArr3.length > 0) {
            int i3 = 0;
            while (true) {
                String[] strArr4 = this.f5655d;
                if (i3 >= strArr4.length) {
                    break;
                }
                String str2 = strArr4[i3];
                if (str2 != null) {
                    eyVar.a(2, str2);
                }
                i3++;
            }
        }
        int[] iArr = this.e;
        if (iArr != null && iArr.length > 0) {
            int i4 = 0;
            while (true) {
                int[] iArr2 = this.e;
                if (i4 >= iArr2.length) {
                    break;
                }
                eyVar.a(3, iArr2[i4]);
                i4++;
            }
        }
        long[] jArr = this.f;
        if (jArr != null && jArr.length > 0) {
            int i5 = 0;
            while (true) {
                long[] jArr2 = this.f;
                if (i5 >= jArr2.length) {
                    break;
                }
                eyVar.a(4, jArr2[i5]);
                i5++;
            }
        }
        long[] jArr3 = this.g;
        if (jArr3 != null && jArr3.length > 0) {
            while (true) {
                long[] jArr4 = this.g;
                if (i >= jArr4.length) {
                    break;
                }
                eyVar.a(5, jArr4[i]);
                i++;
            }
        }
        super.a(eyVar);
    }

    @Override // com.google.android.gms.f.d.fa
    /* JADX INFO: renamed from: b */
    public final /* synthetic */ fa clone() throws CloneNotSupportedException {
        return (gf) clone();
    }

    @Override // com.google.android.gms.f.d.fa, com.google.android.gms.f.d.ff
    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ff clone() throws CloneNotSupportedException {
        return (gf) clone();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof gf)) {
            return false;
        }
        gf gfVar = (gf) obj;
        if (fe.a(this.f5654c, gfVar.f5654c) && fe.a(this.f5655d, gfVar.f5655d) && fe.a(this.e, gfVar.e) && fe.a(this.f, gfVar.f) && fe.a(this.g, gfVar.g)) {
            return (this.f5573a == null || this.f5573a.b()) ? gfVar.f5573a == null || gfVar.f5573a.b() : this.f5573a.equals(gfVar.f5573a);
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((((((getClass().getName().hashCode() + 527) * 31) + fe.a(this.f5654c)) * 31) + fe.a(this.f5655d)) * 31) + fe.a(this.e)) * 31) + fe.a(this.f)) * 31) + fe.a(this.g)) * 31) + ((this.f5573a == null || this.f5573a.b()) ? 0 : this.f5573a.hashCode());
    }
}
