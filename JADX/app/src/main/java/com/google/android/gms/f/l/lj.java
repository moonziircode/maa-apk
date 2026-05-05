package com.google.android.gms.f.l;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class lj extends com.google.android.gms.common.internal.a.a {
    public static final Parcelable.Creator<lj> CREATOR = new lz();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f6910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6911b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f6912c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f6913d;

    public lj(int i, String str, String str2, String str3) {
        this.f6910a = i;
        this.f6911b = str;
        this.f6912c = str2;
        this.f6913d = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 1, this.f6910a);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, this.f6911b, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 3, this.f6912c, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 4, this.f6913d, false);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }
}
