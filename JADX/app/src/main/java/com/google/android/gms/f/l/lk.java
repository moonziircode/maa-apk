package com.google.android.gms.f.l;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class lk extends com.google.android.gms.common.internal.a.a {
    public static final Parcelable.Creator<lk> CREATOR = new ma();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final double f6914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final double f6915b;

    public lk(double d2, double d3) {
        this.f6914a = d2;
        this.f6915b = d3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 1, this.f6914a);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, this.f6915b);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }
}
