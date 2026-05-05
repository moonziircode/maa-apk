package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class LatLng extends com.google.android.gms.common.internal.a.a implements ReflectedParcelable {
    public static final Parcelable.Creator<LatLng> CREATOR = new j();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f7549a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f7550b;

    public LatLng(double d2, double d3) {
        if (-180.0d > d3 || d3 >= 180.0d) {
            this.f7550b = ((((d3 - 180.0d) % 360.0d) + 360.0d) % 360.0d) - 180.0d;
        } else {
            this.f7550b = d3;
        }
        this.f7549a = Math.max(-90.0d, Math.min(90.0d, d2));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, this.f7549a);
        com.google.android.gms.common.internal.a.c.a(parcel, 3, this.f7550b);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }

    public final int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.f7549a);
        int i = ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32))) + 31;
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.f7550b);
        return (i * 31) + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LatLng)) {
            return false;
        }
        LatLng latLng = (LatLng) obj;
        return Double.doubleToLongBits(this.f7549a) == Double.doubleToLongBits(latLng.f7549a) && Double.doubleToLongBits(this.f7550b) == Double.doubleToLongBits(latLng.f7550b);
    }

    public final String toString() {
        double d2 = this.f7549a;
        double d3 = this.f7550b;
        StringBuilder sb = new StringBuilder(60);
        sb.append("lat/lng: (");
        sb.append(d2);
        sb.append(",");
        sb.append(d3);
        sb.append(")");
        return sb.toString();
    }
}
