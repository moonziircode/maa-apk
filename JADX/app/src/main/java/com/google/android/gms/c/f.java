package com.google.android.gms.c;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.c.a;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.f.d.gi;
import com.google.android.gms.f.d.gt;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class f extends com.google.android.gms.common.internal.a.a {
    public static final Parcelable.Creator<f> CREATOR = new g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public gt f4921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f4922b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final gi f4923c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a.c f4924d;
    public final a.c e;
    private int[] f;
    private String[] g;
    private int[] h;
    private byte[][] i;
    private com.google.android.gms.g.a[] j;
    private boolean k;

    public f(gt gtVar, gi giVar, a.c cVar, a.c cVar2, int[] iArr, String[] strArr, int[] iArr2, byte[][] bArr, com.google.android.gms.g.a[] aVarArr, boolean z) {
        this.f4921a = gtVar;
        this.f4923c = giVar;
        this.f4924d = cVar;
        this.e = null;
        this.f = iArr;
        this.g = null;
        this.h = iArr2;
        this.i = null;
        this.j = null;
        this.k = z;
    }

    f(gt gtVar, byte[] bArr, int[] iArr, String[] strArr, int[] iArr2, byte[][] bArr2, boolean z, com.google.android.gms.g.a[] aVarArr) {
        this.f4921a = gtVar;
        this.f4922b = bArr;
        this.f = iArr;
        this.g = strArr;
        this.f4923c = null;
        this.f4924d = null;
        this.e = null;
        this.h = iArr2;
        this.i = bArr2;
        this.j = aVarArr;
        this.k = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (p.a(this.f4921a, fVar.f4921a) && Arrays.equals(this.f4922b, fVar.f4922b) && Arrays.equals(this.f, fVar.f) && Arrays.equals(this.g, fVar.g) && p.a(this.f4923c, fVar.f4923c) && p.a(this.f4924d, fVar.f4924d) && p.a(this.e, fVar.e) && Arrays.equals(this.h, fVar.h) && Arrays.deepEquals(this.i, fVar.i) && Arrays.equals(this.j, fVar.j) && this.k == fVar.k) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return p.a(this.f4921a, this.f4922b, this.f, this.g, this.f4923c, this.f4924d, this.e, this.h, this.i, this.j, Boolean.valueOf(this.k));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LogEventParcelable[");
        sb.append(this.f4921a);
        sb.append(", LogEventBytes: ");
        sb.append(this.f4922b == null ? null : new String(this.f4922b));
        sb.append(", TestCodes: ");
        sb.append(Arrays.toString(this.f));
        sb.append(", MendelPackages: ");
        sb.append(Arrays.toString(this.g));
        sb.append(", LogEvent: ");
        sb.append(this.f4923c);
        sb.append(", ExtensionProducer: ");
        sb.append(this.f4924d);
        sb.append(", VeProducer: ");
        sb.append(this.e);
        sb.append(", ExperimentIDs: ");
        sb.append(Arrays.toString(this.h));
        sb.append(", ExperimentTokens: ");
        sb.append(Arrays.toString(this.i));
        sb.append(", ExperimentTokensParcelables: ");
        sb.append(Arrays.toString(this.j));
        sb.append(", AddPhenotypeExperimentTokens: ");
        sb.append(this.k);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, (Parcelable) this.f4921a, i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 3, this.f4922b, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 4, this.f, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 5, this.g, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 6, this.h, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 7, this.i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 8, this.k);
        com.google.android.gms.common.internal.a.c.a(parcel, 9, (Parcelable[]) this.j, i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }
}
