package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.common.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class LatLngBounds extends com.google.android.gms.common.internal.a.a implements ReflectedParcelable {
    public static final Parcelable.Creator<LatLngBounds> CREATOR = new i();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LatLng f7551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LatLng f7552b;

    public LatLngBounds(LatLng latLng, LatLng latLng2) {
        q.a(latLng, "null southwest");
        q.a(latLng2, "null northeast");
        q.a(latLng2.f7549a >= latLng.f7549a, "southern latitude exceeds northern latitude (%s > %s)", Double.valueOf(latLng.f7549a), Double.valueOf(latLng2.f7549a));
        this.f7551a = latLng;
        this.f7552b = latLng2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, (Parcelable) this.f7551a, i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 3, (Parcelable) this.f7552b, i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }

    public final int hashCode() {
        return p.a(this.f7551a, this.f7552b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LatLngBounds)) {
            return false;
        }
        LatLngBounds latLngBounds = (LatLngBounds) obj;
        return this.f7551a.equals(latLngBounds.f7551a) && this.f7552b.equals(latLngBounds.f7552b);
    }

    public final String toString() {
        return p.a(this).a("southwest", this.f7551a).a("northeast", this.f7552b).toString();
    }
}
