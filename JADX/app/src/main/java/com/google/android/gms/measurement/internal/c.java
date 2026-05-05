package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class c extends com.google.android.gms.common.internal.a.a {
    public static final Parcelable.Creator<c> CREATOR = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f7643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f7644b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public jz f7645c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f7646d;
    public boolean e;
    public String f;
    public final u g;
    public long h;
    public u i;
    public final long j;
    public final u k;

    c(c cVar) {
        com.google.android.gms.common.internal.q.a(cVar);
        this.f7643a = cVar.f7643a;
        this.f7644b = cVar.f7644b;
        this.f7645c = cVar.f7645c;
        this.f7646d = cVar.f7646d;
        this.e = cVar.e;
        this.f = cVar.f;
        this.g = cVar.g;
        this.h = cVar.h;
        this.i = cVar.i;
        this.j = cVar.j;
        this.k = cVar.k;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, this.f7643a, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 3, this.f7644b, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 4, (Parcelable) this.f7645c, i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 5, this.f7646d);
        com.google.android.gms.common.internal.a.c.a(parcel, 6, this.e);
        com.google.android.gms.common.internal.a.c.a(parcel, 7, this.f, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 8, (Parcelable) this.g, i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 9, this.h);
        com.google.android.gms.common.internal.a.c.a(parcel, 10, (Parcelable) this.i, i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 11, this.j);
        com.google.android.gms.common.internal.a.c.a(parcel, 12, (Parcelable) this.k, i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }

    c(String str, String str2, jz jzVar, long j, boolean z, String str3, u uVar, long j2, u uVar2, long j3, u uVar3) {
        this.f7643a = str;
        this.f7644b = str2;
        this.f7645c = jzVar;
        this.f7646d = j;
        this.e = z;
        this.f = str3;
        this.g = uVar;
        this.h = j2;
        this.i = uVar2;
        this.j = j3;
        this.k = uVar3;
    }
}
