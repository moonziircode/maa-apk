package com.google.android.gms.f.j;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class bo extends com.google.android.gms.common.internal.a.a {
    public static final Parcelable.Creator<bo> CREATOR = new bp();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f5842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5843b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f5844c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f5845d;
    public final String e;
    public final String f;
    public final Bundle g;
    public final String h;

    public bo(long j, long j2, boolean z, String str, String str2, String str3, Bundle bundle, String str4) {
        this.f5842a = j;
        this.f5843b = j2;
        this.f5844c = z;
        this.f5845d = str;
        this.e = str2;
        this.f = str3;
        this.g = bundle;
        this.h = str4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 1, this.f5842a);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, this.f5843b);
        com.google.android.gms.common.internal.a.c.a(parcel, 3, this.f5844c);
        com.google.android.gms.common.internal.a.c.a(parcel, 4, this.f5845d, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 5, this.e, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 6, this.f, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 7, this.g, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 8, this.h, false);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }
}
