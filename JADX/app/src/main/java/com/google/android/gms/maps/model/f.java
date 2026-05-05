package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.common.internal.q;

/* JADX INFO: loaded from: classes.dex */
public class f extends com.google.android.gms.common.internal.a.a {
    public static final Parcelable.Creator<f> CREATOR = new m();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f7564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f7565b;

    public f(float f, float f2) {
        boolean z = -90.0f <= f && f <= 90.0f;
        StringBuilder sb = new StringBuilder(62);
        sb.append("Tilt needs to be between -90 and 90 inclusive: ");
        sb.append(f);
        q.b(z, sb.toString());
        this.f7564a = f + 0.0f;
        this.f7565b = (((double) f2) <= 0.0d ? (f2 % 360.0f) + 360.0f : f2) % 360.0f;
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f7566a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f7567b;

        public final a a(float f) {
            this.f7567b = f;
            return this;
        }

        public final a b(float f) {
            this.f7566a = f;
            return this;
        }

        public final f a() {
            return new f(this.f7567b, this.f7566a);
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, this.f7564a);
        com.google.android.gms.common.internal.a.c.a(parcel, 3, this.f7565b);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }

    public int hashCode() {
        return p.a(Float.valueOf(this.f7564a), Float.valueOf(this.f7565b));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Float.floatToIntBits(this.f7564a) == Float.floatToIntBits(fVar.f7564a) && Float.floatToIntBits(this.f7565b) == Float.floatToIntBits(fVar.f7565b);
    }

    public String toString() {
        return p.a(this).a("tilt", Float.valueOf(this.f7564a)).a("bearing", Float.valueOf(this.f7565b)).toString();
    }
}
