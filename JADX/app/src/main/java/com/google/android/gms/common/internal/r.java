package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class r extends com.google.android.gms.common.internal.a.a {
    public static final Parcelable.Creator<r> CREATOR = new az();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f5191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f5192b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f5193c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f5194d;
    private final int e;

    public r(int i, boolean z, boolean z2, int i2, int i3) {
        this.f5191a = i;
        this.f5192b = z;
        this.f5193c = z2;
        this.f5194d = i2;
        this.e = i3;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 1, this.f5191a);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, this.f5192b);
        com.google.android.gms.common.internal.a.c.a(parcel, 3, this.f5193c);
        com.google.android.gms.common.internal.a.c.a(parcel, 4, this.f5194d);
        com.google.android.gms.common.internal.a.c.a(parcel, 5, this.e);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }
}
