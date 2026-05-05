package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class d extends com.google.android.gms.common.internal.a.a {
    public static final Parcelable.Creator<d> CREATOR = new p();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f5083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    private final int f5084b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f5085c;

    public d(String str, long j) {
        this.f5083a = str;
        this.f5085c = j;
        this.f5084b = -1;
    }

    public d(String str, int i, long j) {
        this.f5083a = str;
        this.f5084b = i;
        this.f5085c = j;
    }

    public String a() {
        return this.f5083a;
    }

    public long b() {
        long j = this.f5085c;
        return j == -1 ? this.f5084b : j;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 1, a(), false);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, this.f5084b);
        com.google.android.gms.common.internal.a.c.a(parcel, 3, b());
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }

    public boolean equals(Object obj) {
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (((a() != null && a().equals(dVar.a())) || (a() == null && dVar.a() == null)) && b() == dVar.b()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return com.google.android.gms.common.internal.p.a(a(), Long.valueOf(b()));
    }

    public String toString() {
        return com.google.android.gms.common.internal.p.a(this).a("name", a()).a("version", Long.valueOf(b())).toString();
    }
}
