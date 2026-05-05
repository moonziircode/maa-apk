package com.google.android.gms.f.l;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class ln extends com.google.android.gms.common.internal.a.a {
    public static final Parcelable.Creator<ln> CREATOR = new mi();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f6922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6923b;

    public ln(int i, String str) {
        this.f6922a = i;
        this.f6923b = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 1, this.f6922a);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, this.f6923b, false);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }
}
