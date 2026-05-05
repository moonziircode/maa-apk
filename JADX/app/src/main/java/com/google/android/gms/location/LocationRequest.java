package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.crypto.tink.shaded.protobuf.Reader;
import com.karumi.dexter.R;

/* JADX INFO: loaded from: classes.dex */
public final class LocationRequest extends com.google.android.gms.common.internal.a.a implements ReflectedParcelable {
    public static final Parcelable.Creator<LocationRequest> CREATOR = new i();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f7480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f7481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f7482c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f7483d;
    private long e;
    private int f;
    private float g;
    private long h;

    public LocationRequest() {
        this.f7480a = R.styleable.AppCompatTheme_textAppearanceListItemSecondary;
        this.f7481b = 3600000L;
        this.f7482c = 600000L;
        this.f7483d = false;
        this.e = Long.MAX_VALUE;
        this.f = Reader.READ_DONE;
        this.g = 0.0f;
        this.h = 0L;
    }

    LocationRequest(int i, long j, long j2, boolean z, long j3, int i2, float f, long j4) {
        this.f7480a = i;
        this.f7481b = j;
        this.f7482c = j2;
        this.f7483d = z;
        this.e = j3;
        this.f = i2;
        this.g = f;
        this.h = j4;
    }

    public static LocationRequest a() {
        return new LocationRequest();
    }

    private static void d(long j) {
        if (j >= 0) {
            return;
        }
        StringBuilder sb = new StringBuilder(38);
        sb.append("invalid interval: ");
        sb.append(j);
        throw new IllegalArgumentException(sb.toString());
    }

    public final LocationRequest a(int i) {
        if (i == 100 || i == 102 || i == 104 || i == 105) {
            this.f7480a = i;
            return this;
        }
        StringBuilder sb = new StringBuilder(28);
        sb.append("invalid quality: ");
        sb.append(i);
        throw new IllegalArgumentException(sb.toString());
    }

    public final LocationRequest a(long j) {
        d(j);
        this.f7481b = j;
        if (!this.f7483d) {
            this.f7482c = (long) (j / 6.0d);
        }
        return this;
    }

    public final long b() {
        long j = this.h;
        long j2 = this.f7481b;
        return j < j2 ? j2 : j;
    }

    public final LocationRequest b(int i) {
        if (i > 0) {
            this.f = i;
            return this;
        }
        StringBuilder sb = new StringBuilder(31);
        sb.append("invalid numUpdates: ");
        sb.append(i);
        throw new IllegalArgumentException(sb.toString());
    }

    public final LocationRequest b(long j) {
        d(j);
        this.f7483d = true;
        this.f7482c = j;
        return this;
    }

    public final LocationRequest c(long j) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (j > Long.MAX_VALUE - jElapsedRealtime) {
            this.e = Long.MAX_VALUE;
        } else {
            this.e = j + jElapsedRealtime;
        }
        if (this.e < 0) {
            this.e = 0L;
        }
        return this;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocationRequest)) {
            return false;
        }
        LocationRequest locationRequest = (LocationRequest) obj;
        return this.f7480a == locationRequest.f7480a && this.f7481b == locationRequest.f7481b && this.f7482c == locationRequest.f7482c && this.f7483d == locationRequest.f7483d && this.e == locationRequest.e && this.f == locationRequest.f && this.g == locationRequest.g && b() == locationRequest.b();
    }

    public final int hashCode() {
        return com.google.android.gms.common.internal.p.a(Integer.valueOf(this.f7480a), Long.valueOf(this.f7481b), Float.valueOf(this.g), Long.valueOf(this.h));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Request[");
        int i = this.f7480a;
        sb.append(i != 100 ? i != 102 ? i != 104 ? i != 105 ? "???" : "PRIORITY_NO_POWER" : "PRIORITY_LOW_POWER" : "PRIORITY_BALANCED_POWER_ACCURACY" : "PRIORITY_HIGH_ACCURACY");
        if (this.f7480a != 105) {
            sb.append(" requested=");
            sb.append(this.f7481b);
            sb.append("ms");
        }
        sb.append(" fastest=");
        sb.append(this.f7482c);
        sb.append("ms");
        if (this.h > this.f7481b) {
            sb.append(" maxWait=");
            sb.append(this.h);
            sb.append("ms");
        }
        if (this.g > 0.0f) {
            sb.append(" smallestDisplacement=");
            sb.append(this.g);
            sb.append("m");
        }
        long j = this.e;
        if (j != Long.MAX_VALUE) {
            long jElapsedRealtime = j - SystemClock.elapsedRealtime();
            sb.append(" expireIn=");
            sb.append(jElapsedRealtime);
            sb.append("ms");
        }
        if (this.f != Integer.MAX_VALUE) {
            sb.append(" num=");
            sb.append(this.f);
        }
        sb.append(']');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 1, this.f7480a);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, this.f7481b);
        com.google.android.gms.common.internal.a.c.a(parcel, 3, this.f7482c);
        com.google.android.gms.common.internal.a.c.a(parcel, 4, this.f7483d);
        com.google.android.gms.common.internal.a.c.a(parcel, 5, this.e);
        com.google.android.gms.common.internal.a.c.a(parcel, 6, this.f);
        com.google.android.gms.common.internal.a.c.a(parcel, 7, this.g);
        com.google.android.gms.common.internal.a.c.a(parcel, 8, this.h);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }
}
