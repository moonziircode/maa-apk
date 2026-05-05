package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class LocationAvailability extends com.google.android.gms.common.internal.a.a implements ReflectedParcelable {
    public static final Parcelable.Creator<LocationAvailability> CREATOR = new h();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Deprecated
    private int f7476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    private int f7477b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f7478c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f7479d;
    private l[] e;

    LocationAvailability(int i, int i2, int i3, long j, l[] lVarArr) {
        this.f7479d = i;
        this.f7476a = i2;
        this.f7477b = i3;
        this.f7478c = j;
        this.e = lVarArr;
    }

    public final boolean a() {
        return this.f7479d < 1000;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            LocationAvailability locationAvailability = (LocationAvailability) obj;
            if (this.f7476a == locationAvailability.f7476a && this.f7477b == locationAvailability.f7477b && this.f7478c == locationAvailability.f7478c && this.f7479d == locationAvailability.f7479d && Arrays.equals(this.e, locationAvailability.e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return com.google.android.gms.common.internal.p.a(Integer.valueOf(this.f7479d), Integer.valueOf(this.f7476a), Integer.valueOf(this.f7477b), Long.valueOf(this.f7478c), this.e);
    }

    public final String toString() {
        boolean zA = a();
        StringBuilder sb = new StringBuilder(48);
        sb.append("LocationAvailability[isLocationAvailable: ");
        sb.append(zA);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 1, this.f7476a);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, this.f7477b);
        com.google.android.gms.common.internal.a.c.a(parcel, 3, this.f7478c);
        com.google.android.gms.common.internal.a.c.a(parcel, 4, this.f7479d);
        com.google.android.gms.common.internal.a.c.a(parcel, 5, (Parcelable[]) this.e, i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }
}
