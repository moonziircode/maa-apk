package com.google.android.gms.f.l;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class lr extends com.google.android.gms.common.internal.a.a {
    public static final Parcelable.Creator<lr> CREATOR = new ls();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f6931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f6933c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f6934d;
    private final Point[] e;
    private final int f;
    private final lj g;
    private final ln h;
    private final lo i;
    private final lq j;
    private final lp k;
    private final lk l;
    private final lg m;
    private final lh n;
    private final li o;

    public lr(int i, String str, String str2, byte[] bArr, Point[] pointArr, int i2, lj ljVar, ln lnVar, lo loVar, lq lqVar, lp lpVar, lk lkVar, lg lgVar, lh lhVar, li liVar) {
        this.f6931a = i;
        this.f6932b = str;
        this.f6933c = str2;
        this.f6934d = bArr;
        this.e = pointArr;
        this.f = i2;
        this.g = ljVar;
        this.h = lnVar;
        this.i = loVar;
        this.j = lqVar;
        this.k = lpVar;
        this.l = lkVar;
        this.m = lgVar;
        this.n = lhVar;
        this.o = liVar;
    }

    public final int a() {
        return this.f6931a;
    }

    public final String b() {
        return this.f6933c;
    }

    public final int c() {
        return this.f;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 1, this.f6931a);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, this.f6932b, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 3, this.f6933c, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 4, this.f6934d, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 5, (Parcelable[]) this.e, i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 6, this.f);
        com.google.android.gms.common.internal.a.c.a(parcel, 7, (Parcelable) this.g, i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 8, (Parcelable) this.h, i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 9, (Parcelable) this.i, i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 10, (Parcelable) this.j, i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 11, (Parcelable) this.k, i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 12, (Parcelable) this.l, i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 13, (Parcelable) this.m, i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 14, (Parcelable) this.n, i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 15, (Parcelable) this.o, i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }
}
