package com.google.android.gms.c;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.p;

/* JADX INFO: loaded from: classes.dex */
public final class d extends com.google.android.gms.common.internal.a.a {
    public static final Parcelable.Creator<d> CREATOR = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f4918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f4919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f4920c;

    public d(boolean z, long j, long j2) {
        this.f4918a = z;
        this.f4919b = j;
        this.f4920c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.f4918a == dVar.f4918a && this.f4919b == dVar.f4919b && this.f4920c == dVar.f4920c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return p.a(Boolean.valueOf(this.f4918a), Long.valueOf(this.f4919b), Long.valueOf(this.f4920c));
    }

    public final String toString() {
        return "CollectForDebugParcelable[skipPersistentStorage: " + this.f4918a + ",collectForDebugStartTimeMillis: " + this.f4919b + ",collectForDebugExpiryTimeMillis: " + this.f4920c + "]";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 1, this.f4918a);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, this.f4920c);
        com.google.android.gms.common.internal.a.c.a(parcel, 3, this.f4919b);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }
}
