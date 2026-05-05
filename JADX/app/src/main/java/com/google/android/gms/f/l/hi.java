package com.google.android.gms.f.l;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class hi extends com.google.android.gms.common.internal.a.a {
    public static final Parcelable.Creator<hi> CREATOR = new mw();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f6770a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f6771b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f6772c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f6773d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    public String j;
    public String k;
    public String l;
    public String m;
    public String n;

    public hi() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, this.f6770a, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 3, this.f6771b, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 4, this.f6772c, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 5, this.f6773d, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 6, this.e, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 7, this.f, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 8, this.g, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 9, this.h, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 10, this.i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 11, this.j, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 12, this.k, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 13, this.l, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 14, this.m, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 15, this.n, false);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }

    public hi(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14) {
        this.f6770a = str;
        this.f6771b = str2;
        this.f6772c = str3;
        this.f6773d = str4;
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
}
