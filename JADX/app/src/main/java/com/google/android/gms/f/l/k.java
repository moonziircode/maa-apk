package com.google.android.gms.f.l;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class k extends com.google.android.gms.common.internal.a.a {
    public static final Parcelable.Creator<k> CREATOR = new l();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6851b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6852c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f6853d;
    public int e;

    public k() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, this.f6850a);
        com.google.android.gms.common.internal.a.c.a(parcel, 3, this.f6851b);
        com.google.android.gms.common.internal.a.c.a(parcel, 4, this.f6852c);
        com.google.android.gms.common.internal.a.c.a(parcel, 5, this.f6853d);
        com.google.android.gms.common.internal.a.c.a(parcel, 6, this.e);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }

    public k(int i, int i2, int i3, long j, int i4) {
        this.f6850a = i;
        this.f6851b = i2;
        this.f6852c = i3;
        this.f6853d = j;
        this.e = i4;
    }
}
