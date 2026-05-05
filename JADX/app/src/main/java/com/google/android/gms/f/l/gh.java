package com.google.android.gms.f.l;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class gh extends com.google.android.gms.common.internal.a.a {
    public static final Parcelable.Creator<gh> CREATOR = new mv();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kl f6708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f6709b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f6710c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ll[] f6711d;
    public ij[] e;
    public String[] f;
    public de[] g;

    public gh() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, (Parcelable) this.f6708a, i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 3, this.f6709b, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 4, this.f6710c, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 5, (Parcelable[]) this.f6711d, i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 6, (Parcelable[]) this.e, i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 7, this.f, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 8, (Parcelable[]) this.g, i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }

    public gh(kl klVar, String str, String str2, ll[] llVarArr, ij[] ijVarArr, String[] strArr, de[] deVarArr) {
        this.f6708a = klVar;
        this.f6709b = str;
        this.f6710c = str2;
        this.f6711d = llVarArr;
        this.e = ijVarArr;
        this.f = strArr;
        this.g = deVarArr;
    }
}
