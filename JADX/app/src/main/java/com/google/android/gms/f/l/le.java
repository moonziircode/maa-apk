package com.google.android.gms.f.l;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class le extends com.google.android.gms.common.internal.a.a {
    public static final Parcelable.Creator<le> CREATOR = new ld();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f6892a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String[] f6893b;

    public le(int i, String[] strArr) {
        this.f6892a = i;
        this.f6893b = strArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 1, this.f6892a);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, this.f6893b, false);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }
}
