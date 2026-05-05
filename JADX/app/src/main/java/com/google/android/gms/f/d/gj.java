package com.google.android.gms.f.d;

import com.karumi.dexter.BuildConfig;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class gj extends fa<gj> implements Cloneable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile gj[] f5661c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f5662d = BuildConfig.FLAVOR;
    private String e = BuildConfig.FLAVOR;

    public gj() {
        this.f5573a = null;
        this.f5585b = -1;
    }

    public static gj[] e() {
        if (f5661c == null) {
            synchronized (fe.f5582a) {
                if (f5661c == null) {
                    f5661c = new gj[0];
                }
            }
        }
        return f5661c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.f.d.fa, com.google.android.gms.f.d.ff
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final gj clone() {
        try {
            return (gj) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    @Override // com.google.android.gms.f.d.fa, com.google.android.gms.f.d.ff
    protected final int a() {
        int iA = super.a();
        String str = this.f5662d;
        if (str != null && !str.equals(BuildConfig.FLAVOR)) {
            iA += ey.b(1, this.f5662d);
        }
        String str2 = this.e;
        return (str2 == null || str2.equals(BuildConfig.FLAVOR)) ? iA : iA + ey.b(2, this.e);
    }

    @Override // com.google.android.gms.f.d.fa, com.google.android.gms.f.d.ff
    public final void a(ey eyVar) throws IOException {
        String str = this.f5662d;
        if (str != null && !str.equals(BuildConfig.FLAVOR)) {
            eyVar.a(1, this.f5662d);
        }
        String str2 = this.e;
        if (str2 != null && !str2.equals(BuildConfig.FLAVOR)) {
            eyVar.a(2, this.e);
        }
        super.a(eyVar);
    }

    @Override // com.google.android.gms.f.d.fa
    /* JADX INFO: renamed from: b */
    public final /* synthetic */ fa clone() throws CloneNotSupportedException {
        return (gj) clone();
    }

    @Override // com.google.android.gms.f.d.fa, com.google.android.gms.f.d.ff
    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ff clone() throws CloneNotSupportedException {
        return (gj) clone();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof gj)) {
            return false;
        }
        gj gjVar = (gj) obj;
        String str = this.f5662d;
        if (str == null) {
            if (gjVar.f5662d != null) {
                return false;
            }
        } else if (!str.equals(gjVar.f5662d)) {
            return false;
        }
        String str2 = this.e;
        if (str2 == null) {
            if (gjVar.e != null) {
                return false;
            }
        } else if (!str2.equals(gjVar.e)) {
            return false;
        }
        return (this.f5573a == null || this.f5573a.b()) ? gjVar.f5573a == null || gjVar.f5573a.b() : this.f5573a.equals(gjVar.f5573a);
    }

    public final int hashCode() {
        int iHashCode = (getClass().getName().hashCode() + 527) * 31;
        String str = this.f5662d;
        int iHashCode2 = 0;
        int iHashCode3 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        if (this.f5573a != null && !this.f5573a.b()) {
            iHashCode2 = this.f5573a.hashCode();
        }
        return iHashCode4 + iHashCode2;
    }
}
