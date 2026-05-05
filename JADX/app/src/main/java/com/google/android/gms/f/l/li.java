package com.google.android.gms.f.l;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class li extends com.google.android.gms.common.internal.a.a {
    public static final Parcelable.Creator<li> CREATOR = new ly();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f6906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6907b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f6908c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f6909d;
    private final String e;
    private final String f;
    private final String g;
    private final String h;
    private final String i;
    private final String j;
    private final String k;
    private final String l;
    private final String m;
    private final String n;

    public li(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14) {
        this.f6906a = str;
        this.f6907b = str2;
        this.f6908c = str3;
        this.f6909d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str8;
        this.i = str9;
        this.j = str10;
        this.k = str11;
        this.l = str12;
        this.m = str13;
        this.n = str14;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 1, this.f6906a, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, this.f6907b, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 3, this.f6908c, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 4, this.f6909d, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 5, this.e, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 6, this.f, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 7, this.g, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 8, this.h, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 9, this.i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 10, this.j, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 11, this.k, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 12, this.l, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 13, this.m, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 14, this.n, false);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }
}
