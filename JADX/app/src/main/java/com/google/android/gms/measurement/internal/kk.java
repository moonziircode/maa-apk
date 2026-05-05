package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class kk extends com.google.android.gms.common.internal.a.a {
    public static final Parcelable.Creator<kk> CREATOR = new kl();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8141b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f8142c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f8143d;
    public final long e;
    public final long f;
    public final String g;
    public final boolean h;
    public final boolean i;
    public final long j;
    public final String k;
    public final long l;
    public final long m;
    public final int n;
    public final boolean o;
    public final boolean p;
    public final String q;
    public final Boolean r;
    public final long s;
    public final List<String> t;
    public final String u;
    public final String v;

    kk(String str, String str2, String str3, long j, String str4, long j2, long j3, String str5, boolean z, boolean z2, String str6, long j4, long j5, int i, boolean z3, boolean z4, String str7, Boolean bool, long j6, List<String> list, String str8, String str9) {
        com.google.android.gms.common.internal.q.a(str);
        this.f8140a = str;
        this.f8141b = true != TextUtils.isEmpty(str2) ? str2 : null;
        this.f8142c = str3;
        this.j = j;
        this.f8143d = str4;
        this.e = j2;
        this.f = j3;
        this.g = str5;
        this.h = z;
        this.i = z2;
        this.k = str6;
        this.l = j4;
        this.m = j5;
        this.n = i;
        this.o = z3;
        this.p = z4;
        this.q = str7;
        this.r = bool;
        this.s = j6;
        this.t = list;
        this.u = str8;
        this.v = str9;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, this.f8140a, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 3, this.f8141b, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 4, this.f8142c, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 5, this.f8143d, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 6, this.e);
        com.google.android.gms.common.internal.a.c.a(parcel, 7, this.f);
        com.google.android.gms.common.internal.a.c.a(parcel, 8, this.g, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 9, this.h);
        com.google.android.gms.common.internal.a.c.a(parcel, 10, this.i);
        com.google.android.gms.common.internal.a.c.a(parcel, 11, this.j);
        com.google.android.gms.common.internal.a.c.a(parcel, 12, this.k, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 13, this.l);
        com.google.android.gms.common.internal.a.c.a(parcel, 14, this.m);
        com.google.android.gms.common.internal.a.c.a(parcel, 15, this.n);
        com.google.android.gms.common.internal.a.c.a(parcel, 16, this.o);
        com.google.android.gms.common.internal.a.c.a(parcel, 18, this.p);
        com.google.android.gms.common.internal.a.c.a(parcel, 19, this.q, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 21, this.r, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 22, this.s);
        com.google.android.gms.common.internal.a.c.a(parcel, 23, this.t, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 24, this.u, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 25, this.v, false);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }

    kk(String str, String str2, String str3, String str4, long j, long j2, String str5, boolean z, boolean z2, long j3, String str6, long j4, long j5, int i, boolean z3, boolean z4, String str7, Boolean bool, long j6, List<String> list, String str8, String str9) {
        this.f8140a = str;
        this.f8141b = str2;
        this.f8142c = str3;
        this.j = j3;
        this.f8143d = str4;
        this.e = j;
        this.f = j2;
        this.g = str5;
        this.h = z;
        this.i = z2;
        this.k = str6;
        this.l = j4;
        this.m = j5;
        this.n = i;
        this.o = z3;
        this.p = z4;
        this.q = str7;
        this.r = bool;
        this.s = j6;
        this.t = list;
        this.u = str8;
        this.v = str9;
    }
}
