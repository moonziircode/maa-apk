package com.google.android.gms.f.l;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class mr extends com.google.android.gms.common.internal.a.a {
    public static final Parcelable.Creator<mr> CREATOR = new ms();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f6948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f6949c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6950d;
    public Point[] e;
    public ij f;
    public ll g;
    public mm h;
    public mq i;
    public mp j;
    public jk k;
    public fg l;
    public gh m;
    public hi n;
    public byte[] o;
    public boolean p;

    public mr() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, this.f6947a);
        com.google.android.gms.common.internal.a.c.a(parcel, 3, this.f6948b, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 4, this.f6949c, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 5, this.f6950d);
        com.google.android.gms.common.internal.a.c.a(parcel, 6, (Parcelable[]) this.e, i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 7, (Parcelable) this.f, i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 8, (Parcelable) this.g, i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 9, (Parcelable) this.h, i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 10, (Parcelable) this.i, i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 11, (Parcelable) this.j, i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 12, (Parcelable) this.k, i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 13, (Parcelable) this.l, i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 14, (Parcelable) this.m, i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 15, (Parcelable) this.n, i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 16, this.o, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 17, this.p);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }

    public mr(int i, String str, String str2, int i2, Point[] pointArr, ij ijVar, ll llVar, mm mmVar, mq mqVar, mp mpVar, jk jkVar, fg fgVar, gh ghVar, hi hiVar, byte[] bArr, boolean z) {
        this.f6947a = i;
        this.f6948b = str;
        this.o = bArr;
        this.f6949c = str2;
        this.f6950d = i2;
        this.e = pointArr;
        this.p = z;
        this.f = ijVar;
        this.g = llVar;
        this.h = mmVar;
        this.i = mqVar;
        this.j = mpVar;
        this.k = jkVar;
        this.l = fgVar;
        this.m = ghVar;
        this.n = hiVar;
    }
}
