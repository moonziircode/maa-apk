package com.google.android.gms.f.l;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class ij extends com.google.android.gms.common.internal.a.a {
    public static final Parcelable.Creator<ij> CREATOR = new mx();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f6808b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f6809c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f6810d;

    public ij() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, this.f6807a);
        com.google.android.gms.common.internal.a.c.a(parcel, 3, this.f6808b, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 4, this.f6809c, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 5, this.f6810d, false);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }

    public ij(int i, String str, String str2, String str3) {
        this.f6807a = i;
        this.f6808b = str;
        this.f6809c = str2;
        this.f6810d = str3;
    }
}
