package com.google.android.gms.f.l;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class jk extends com.google.android.gms.common.internal.a.a {
    public static final Parcelable.Creator<jk> CREATOR = new my();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f6835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f6836b;

    public jk() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, this.f6835a);
        com.google.android.gms.common.internal.a.c.a(parcel, 3, this.f6836b);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }

    public jk(double d2, double d3) {
        this.f6835a = d2;
        this.f6836b = d3;
    }
}
