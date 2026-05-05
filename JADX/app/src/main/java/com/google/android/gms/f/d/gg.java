package com.google.android.gms.f.d;

import com.karumi.dexter.BuildConfig;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class gg extends fa<gg> implements Cloneable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f5656c = fi.e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f5657d = BuildConfig.FLAVOR;
    private byte[][] e = fi.f5589d;
    private boolean f = false;

    public gg() {
        this.f5573a = null;
        this.f5585b = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.f.d.fa, com.google.android.gms.f.d.ff
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final gg clone() {
        try {
            gg ggVar = (gg) super.clone();
            byte[][] bArr = this.e;
            if (bArr != null && bArr.length > 0) {
                ggVar.e = (byte[][]) bArr.clone();
            }
            return ggVar;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    @Override // com.google.android.gms.f.d.fa, com.google.android.gms.f.d.ff
    protected final int a() {
        int iA = super.a();
        if (!Arrays.equals(this.f5656c, fi.e)) {
            iA += ey.b(1, this.f5656c);
        }
        byte[][] bArr = this.e;
        if (bArr != null && bArr.length > 0) {
            int i = 0;
            int iB = 0;
            int i2 = 0;
            while (true) {
                byte[][] bArr2 = this.e;
                if (i >= bArr2.length) {
                    break;
                }
                byte[] bArr3 = bArr2[i];
                if (bArr3 != null) {
                    i2++;
                    iB += ey.b(bArr3);
                }
                i++;
            }
            iA = iA + iB + (i2 * 1);
        }
        String str = this.f5657d;
        return (str == null || str.equals(BuildConfig.FLAVOR)) ? iA : iA + ey.b(4, this.f5657d);
    }

    @Override // com.google.android.gms.f.d.fa, com.google.android.gms.f.d.ff
    public final void a(ey eyVar) throws IOException {
        if (!Arrays.equals(this.f5656c, fi.e)) {
            eyVar.a(1, this.f5656c);
        }
        byte[][] bArr = this.e;
        if (bArr != null && bArr.length > 0) {
            int i = 0;
            while (true) {
                byte[][] bArr2 = this.e;
                if (i >= bArr2.length) {
                    break;
                }
                byte[] bArr3 = bArr2[i];
                if (bArr3 != null) {
                    eyVar.a(2, bArr3);
                }
                i++;
            }
        }
        String str = this.f5657d;
        if (str != null && !str.equals(BuildConfig.FLAVOR)) {
            eyVar.a(4, this.f5657d);
        }
        super.a(eyVar);
    }

    @Override // com.google.android.gms.f.d.fa
    /* JADX INFO: renamed from: b */
    public final /* synthetic */ fa clone() throws CloneNotSupportedException {
        return (gg) clone();
    }

    @Override // com.google.android.gms.f.d.fa, com.google.android.gms.f.d.ff
    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ff clone() throws CloneNotSupportedException {
        return (gg) clone();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof gg)) {
            return false;
        }
        gg ggVar = (gg) obj;
        if (!Arrays.equals(this.f5656c, ggVar.f5656c)) {
            return false;
        }
        String str = this.f5657d;
        if (str == null) {
            if (ggVar.f5657d != null) {
                return false;
            }
        } else if (!str.equals(ggVar.f5657d)) {
            return false;
        }
        if (fe.a(this.e, ggVar.e)) {
            return (this.f5573a == null || this.f5573a.b()) ? ggVar.f5573a == null || ggVar.f5573a.b() : this.f5573a.equals(ggVar.f5573a);
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((getClass().getName().hashCode() + 527) * 31) + Arrays.hashCode(this.f5656c)) * 31;
        String str = this.f5657d;
        int iHashCode2 = 0;
        int iHashCode3 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + fe.a(this.e)) * 31) + 1237) * 31;
        if (this.f5573a != null && !this.f5573a.b()) {
            iHashCode2 = this.f5573a.hashCode();
        }
        return iHashCode3 + iHashCode2;
    }
}
