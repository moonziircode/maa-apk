package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.common.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class CameraPosition extends com.google.android.gms.common.internal.a.a implements ReflectedParcelable {
    public static final Parcelable.Creator<CameraPosition> CREATOR = new h();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LatLng f7541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f7542b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f7543c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f7544d;

    public CameraPosition(LatLng latLng, float f, float f2, float f3) {
        q.a(latLng, "null camera target");
        q.a(0.0f <= f2 && f2 <= 90.0f, "Tilt needs to be between 0 and 90 inclusive: %s", Float.valueOf(f2));
        this.f7541a = latLng;
        this.f7542b = f;
        this.f7543c = f2 + 0.0f;
        this.f7544d = (((double) f3) <= 0.0d ? (f3 % 360.0f) + 360.0f : f3) % 360.0f;
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private LatLng f7545a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f7546b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f7547c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f7548d;

        public final a a(LatLng latLng) {
            this.f7545a = latLng;
            return this;
        }

        public final a a(float f) {
            this.f7546b = f;
            return this;
        }

        public final a b(float f) {
            this.f7547c = f;
            return this;
        }

        public final a c(float f) {
            this.f7548d = f;
            return this;
        }

        public final CameraPosition a() {
            return new CameraPosition(this.f7545a, this.f7546b, this.f7547c, this.f7548d);
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, (Parcelable) this.f7541a, i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 3, this.f7542b);
        com.google.android.gms.common.internal.a.c.a(parcel, 4, this.f7543c);
        com.google.android.gms.common.internal.a.c.a(parcel, 5, this.f7544d);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }

    public final int hashCode() {
        return p.a(this.f7541a, Float.valueOf(this.f7542b), Float.valueOf(this.f7543c), Float.valueOf(this.f7544d));
    }

    public static a a() {
        return new a();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CameraPosition)) {
            return false;
        }
        CameraPosition cameraPosition = (CameraPosition) obj;
        return this.f7541a.equals(cameraPosition.f7541a) && Float.floatToIntBits(this.f7542b) == Float.floatToIntBits(cameraPosition.f7542b) && Float.floatToIntBits(this.f7543c) == Float.floatToIntBits(cameraPosition.f7543c) && Float.floatToIntBits(this.f7544d) == Float.floatToIntBits(cameraPosition.f7544d);
    }

    public final String toString() {
        return p.a(this).a("target", this.f7541a).a("zoom", Float.valueOf(this.f7542b)).a("tilt", Float.valueOf(this.f7543c)).a("bearing", Float.valueOf(this.f7544d)).toString();
    }
}
