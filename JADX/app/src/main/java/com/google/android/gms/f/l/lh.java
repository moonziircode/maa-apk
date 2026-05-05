package com.google.android.gms.f.l;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class lh extends com.google.android.gms.common.internal.a.a {
    public static final Parcelable.Creator<lh> CREATOR = new lx();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final lm f6902a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6903b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f6904c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ln[] f6905d;
    private final lj[] e;
    private final String[] f;
    private final le[] g;

    public lh(lm lmVar, String str, String str2, ln[] lnVarArr, lj[] ljVarArr, String[] strArr, le[] leVarArr) {
        this.f6902a = lmVar;
        this.f6903b = str;
        this.f6904c = str2;
        this.f6905d = lnVarArr;
        this.e = ljVarArr;
        this.f = strArr;
        this.g = leVarArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 1, (Parcelable) this.f6902a, i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, this.f6903b, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 3, this.f6904c, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 4, (Parcelable[]) this.f6905d, i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 5, (Parcelable[]) this.e, i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 6, this.f, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 7, (Parcelable[]) this.g, i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }
}
