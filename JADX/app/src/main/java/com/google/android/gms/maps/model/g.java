package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.p;

/* JADX INFO: loaded from: classes.dex */
public final class g extends com.google.android.gms.common.internal.a.a {
    public static final Parcelable.Creator<g> CREATOR = new n();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f7568a = new g(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g f7569b = new g(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f7570c = "g";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f7571d;

    public g(int i) {
        this.f7571d = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, this.f7571d);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }

    public final int hashCode() {
        return p.a(Integer.valueOf(this.f7571d));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && this.f7571d == ((g) obj).f7571d;
    }

    public final String toString() {
        int i = this.f7571d;
        return String.format("StreetViewSource:%s", i != 0 ? i != 1 ? String.format("UNKNOWN(%s)", Integer.valueOf(i)) : "OUTDOOR" : "DEFAULT");
    }
}
