package com.google.android.gms.f.l;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class lp extends com.google.android.gms.common.internal.a.a {
    public static final Parcelable.Creator<lp> CREATOR = new mk();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f6926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6927b;

    public lp(String str, String str2) {
        this.f6926a = str;
        this.f6927b = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 1, this.f6926a, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, this.f6927b, false);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }
}
