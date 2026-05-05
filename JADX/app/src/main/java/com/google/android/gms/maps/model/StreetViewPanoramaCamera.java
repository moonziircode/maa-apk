package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.common.internal.q;
import com.google.android.gms.maps.model.f;

/* JADX INFO: loaded from: classes.dex */
public class StreetViewPanoramaCamera extends com.google.android.gms.common.internal.a.a implements ReflectedParcelable {
    public static final Parcelable.Creator<StreetViewPanoramaCamera> CREATOR = new l();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f7553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f7554b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f7555c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f7556d;

    public StreetViewPanoramaCamera(float f, float f2, float f3) {
        boolean z = -90.0f <= f2 && f2 <= 90.0f;
        StringBuilder sb = new StringBuilder(62);
        sb.append("Tilt needs to be between -90 and 90 inclusive: ");
        sb.append(f2);
        q.b(z, sb.toString());
        this.f7553a = ((double) f) <= 0.0d ? 0.0f : f;
        this.f7554b = 0.0f + f2;
        this.f7555c = (((double) f3) <= 0.0d ? (f3 % 360.0f) + 360.0f : f3) % 360.0f;
        this.f7556d = new f.a().a(f2).b(f3).a();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, this.f7553a);
        com.google.android.gms.common.internal.a.c.a(parcel, 3, this.f7554b);
        com.google.android.gms.common.internal.a.c.a(parcel, 4, this.f7555c);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }

    public int hashCode() {
        return p.a(Float.valueOf(this.f7553a), Float.valueOf(this.f7554b), Float.valueOf(this.f7555c));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StreetViewPanoramaCamera)) {
            return false;
        }
        StreetViewPanoramaCamera streetViewPanoramaCamera = (StreetViewPanoramaCamera) obj;
        return Float.floatToIntBits(this.f7553a) == Float.floatToIntBits(streetViewPanoramaCamera.f7553a) && Float.floatToIntBits(this.f7554b) == Float.floatToIntBits(streetViewPanoramaCamera.f7554b) && Float.floatToIntBits(this.f7555c) == Float.floatToIntBits(streetViewPanoramaCamera.f7555c);
    }

    public String toString() {
        return p.a(this).a("zoom", Float.valueOf(this.f7553a)).a("tilt", Float.valueOf(this.f7554b)).a("bearing", Float.valueOf(this.f7555c)).toString();
    }
}
