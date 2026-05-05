package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class l extends com.google.android.gms.common.internal.a.a {
    public static final Parcelable.Creator<l> CREATOR = new m();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f7491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f7492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f7493c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f7494d;

    l(int i, int i2, long j, long j2) {
        this.f7491a = i;
        this.f7492b = i2;
        this.f7493c = j;
        this.f7494d = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            l lVar = (l) obj;
            if (this.f7491a == lVar.f7491a && this.f7492b == lVar.f7492b && this.f7493c == lVar.f7493c && this.f7494d == lVar.f7494d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return com.google.android.gms.common.internal.p.a(Integer.valueOf(this.f7492b), Integer.valueOf(this.f7491a), Long.valueOf(this.f7494d), Long.valueOf(this.f7493c));
    }

    public final String toString() {
        return "NetworkLocationStatus: Wifi status: " + this.f7491a + " Cell status: " + this.f7492b + " elapsed time NS: " + this.f7494d + " system time ms: " + this.f7493c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 1, this.f7491a);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, this.f7492b);
        com.google.android.gms.common.internal.a.c.a(parcel, 3, this.f7493c);
        com.google.android.gms.common.internal.a.c.a(parcel, 4, this.f7494d);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }
}
