package com.google.android.gms.f.l;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class lq extends com.google.android.gms.common.internal.a.a {
    public static final Parcelable.Creator<lq> CREATOR = new ml();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f6928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6929b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f6930c;

    public lq(String str, String str2, int i) {
        this.f6928a = str;
        this.f6929b = str2;
        this.f6930c = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 1, this.f6928a, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, this.f6929b, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 3, this.f6930c);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }
}
