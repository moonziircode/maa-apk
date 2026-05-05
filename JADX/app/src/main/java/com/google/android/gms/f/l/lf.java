package com.google.android.gms.f.l;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class lf extends com.google.android.gms.common.internal.a.a {
    public static final Parcelable.Creator<lf> CREATOR = new lv();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f6894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f6895b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f6896c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f6897d;
    private final int e;
    private final int f;
    private final boolean g;
    private final String h;

    public lf(int i, int i2, int i3, int i4, int i5, int i6, boolean z, String str) {
        this.f6894a = i;
        this.f6895b = i2;
        this.f6896c = i3;
        this.f6897d = i4;
        this.e = i5;
        this.f = i6;
        this.g = z;
        this.h = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 1, this.f6894a);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, this.f6895b);
        com.google.android.gms.common.internal.a.c.a(parcel, 3, this.f6896c);
        com.google.android.gms.common.internal.a.c.a(parcel, 4, this.f6897d);
        com.google.android.gms.common.internal.a.c.a(parcel, 5, this.e);
        com.google.android.gms.common.internal.a.c.a(parcel, 6, this.f);
        com.google.android.gms.common.internal.a.c.a(parcel, 7, this.g);
        com.google.android.gms.common.internal.a.c.a(parcel, 8, this.h, false);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }
}
