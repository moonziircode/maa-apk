package com.google.android.gms.f.l;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class ef extends com.google.android.gms.common.internal.a.a {
    public static final Parcelable.Creator<ef> CREATOR = new mt();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6505c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6506d;
    public int e;
    public int f;
    public boolean g;
    public String h;

    public ef() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, this.f6503a);
        com.google.android.gms.common.internal.a.c.a(parcel, 3, this.f6504b);
        com.google.android.gms.common.internal.a.c.a(parcel, 4, this.f6505c);
        com.google.android.gms.common.internal.a.c.a(parcel, 5, this.f6506d);
        com.google.android.gms.common.internal.a.c.a(parcel, 6, this.e);
        com.google.android.gms.common.internal.a.c.a(parcel, 7, this.f);
        com.google.android.gms.common.internal.a.c.a(parcel, 8, this.g);
        com.google.android.gms.common.internal.a.c.a(parcel, 9, this.h, false);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }

    public ef(int i, int i2, int i3, int i4, int i5, int i6, boolean z, String str) {
        this.f6503a = i;
        this.f6504b = i2;
        this.f6505c = i3;
        this.f6506d = i4;
        this.e = i5;
        this.f = i6;
        this.g = z;
        this.h = str;
    }
}
