package com.google.android.gms.f.l;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class mn extends com.google.android.gms.common.internal.a.a {
    public static final Parcelable.Creator<mn> CREATOR = new mo();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f6938a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f6939b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f6940c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f6941d;
    private final long e;

    public mn(int i, int i2, int i3, int i4, long j) {
        this.f6938a = i;
        this.f6939b = i2;
        this.f6940c = i3;
        this.f6941d = i4;
        this.e = j;
    }

    public final int a() {
        return this.f6938a;
    }

    public final int b() {
        return this.f6939b;
    }

    public final int c() {
        return this.f6940c;
    }

    public final int d() {
        return this.f6941d;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 1, this.f6938a);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, this.f6939b);
        com.google.android.gms.common.internal.a.c.a(parcel, 3, this.f6940c);
        com.google.android.gms.common.internal.a.c.a(parcel, 4, this.f6941d);
        com.google.android.gms.common.internal.a.c.a(parcel, 5, this.e);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }
}
