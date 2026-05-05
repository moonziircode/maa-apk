package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import com.google.crypto.tink.shaded.protobuf.Reader;

/* JADX INFO: loaded from: classes.dex */
public final class n extends com.google.android.gms.common.internal.a.a {
    public static final Parcelable.Creator<n> CREATOR = new o();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f7495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f7496b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f7497c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f7498d;
    private int e;

    public n() {
        this(true, 50L, 0.0f, Long.MAX_VALUE, Reader.READ_DONE);
    }

    n(boolean z, long j, float f, long j2, int i) {
        this.f7495a = z;
        this.f7496b = j;
        this.f7497c = f;
        this.f7498d = j2;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f7495a == nVar.f7495a && this.f7496b == nVar.f7496b && Float.compare(this.f7497c, nVar.f7497c) == 0 && this.f7498d == nVar.f7498d && this.e == nVar.e;
    }

    public final int hashCode() {
        return com.google.android.gms.common.internal.p.a(Boolean.valueOf(this.f7495a), Long.valueOf(this.f7496b), Float.valueOf(this.f7497c), Long.valueOf(this.f7498d), Integer.valueOf(this.e));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("DeviceOrientationRequest[mShouldUseMag=");
        sb.append(this.f7495a);
        sb.append(" mMinimumSamplingPeriodMs=");
        sb.append(this.f7496b);
        sb.append(" mSmallestAngleChangeRadians=");
        sb.append(this.f7497c);
        long j = this.f7498d;
        if (j != Long.MAX_VALUE) {
            long jElapsedRealtime = j - SystemClock.elapsedRealtime();
            sb.append(" expireIn=");
            sb.append(jElapsedRealtime);
            sb.append("ms");
        }
        if (this.e != Integer.MAX_VALUE) {
            sb.append(" num=");
            sb.append(this.e);
        }
        sb.append(']');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 1, this.f7495a);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, this.f7496b);
        com.google.android.gms.common.internal.a.c.a(parcel, 3, this.f7497c);
        com.google.android.gms.common.internal.a.c.a(parcel, 4, this.f7498d);
        com.google.android.gms.common.internal.a.c.a(parcel, 5, this.e);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }
}
