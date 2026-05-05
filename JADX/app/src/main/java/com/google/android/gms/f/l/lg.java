package com.google.android.gms.f.l;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class lg extends com.google.android.gms.common.internal.a.a {
    public static final Parcelable.Creator<lg> CREATOR = new lw();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f6898a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6899b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f6900c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f6901d;
    private final String e;
    private final lf f;
    private final lf g;

    public lg(String str, String str2, String str3, String str4, String str5, lf lfVar, lf lfVar2) {
        this.f6898a = str;
        this.f6899b = str2;
        this.f6900c = str3;
        this.f6901d = str4;
        this.e = str5;
        this.f = lfVar;
        this.g = lfVar2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 1, this.f6898a, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, this.f6899b, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 3, this.f6900c, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 4, this.f6901d, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 5, this.e, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 6, (Parcelable) this.f, i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 7, (Parcelable) this.g, i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }
}
