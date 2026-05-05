package com.google.android.gms.location;

import android.location.Location;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class LocationResult extends com.google.android.gms.common.internal.a.a implements ReflectedParcelable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<Location> f7485b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final List<Location> f7484a = Collections.emptyList();
    public static final Parcelable.Creator<LocationResult> CREATOR = new j();

    LocationResult(List<Location> list) {
        this.f7485b = list;
    }

    public final Location a() {
        int size = this.f7485b.size();
        if (size == 0) {
            return null;
        }
        return this.f7485b.get(size - 1);
    }

    public final List<Location> b() {
        return this.f7485b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof LocationResult)) {
            return false;
        }
        LocationResult locationResult = (LocationResult) obj;
        if (locationResult.f7485b.size() != this.f7485b.size()) {
            return false;
        }
        Iterator<Location> it = locationResult.f7485b.iterator();
        Iterator<Location> it2 = this.f7485b.iterator();
        while (it.hasNext()) {
            if (it2.next().getTime() != it.next().getTime()) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        Iterator<Location> it = this.f7485b.iterator();
        int i = 17;
        while (it.hasNext()) {
            long time = it.next().getTime();
            i = (i * 31) + ((int) (time ^ (time >>> 32)));
        }
        return i;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f7485b);
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 27);
        sb.append("LocationResult[locations: ");
        sb.append(strValueOf);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.b(parcel, 1, b(), false);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }
}
