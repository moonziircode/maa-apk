package com.google.android.gms.maps;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.maps.g;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;

/* JADX INFO: loaded from: classes.dex */
public final class GoogleMapOptions extends com.google.android.gms.common.internal.a.a implements ReflectedParcelable {
    public static final Parcelable.Creator<GoogleMapOptions> CREATOR = new k();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Boolean f7503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Boolean f7504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f7505c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CameraPosition f7506d;
    private Boolean e;
    private Boolean f;
    private Boolean g;
    private Boolean h;
    private Boolean i;
    private Boolean j;
    private Boolean k;
    private Boolean l;
    private Boolean m;
    private Float n;
    private Float o;
    private LatLngBounds p;
    private Boolean q;

    GoogleMapOptions(byte b2, byte b3, int i, CameraPosition cameraPosition, byte b4, byte b5, byte b6, byte b7, byte b8, byte b9, byte b10, byte b11, byte b12, Float f, Float f2, LatLngBounds latLngBounds, byte b13) {
        this.f7505c = -1;
        this.n = null;
        this.o = null;
        this.p = null;
        this.f7503a = com.google.android.gms.maps.a.i.a(b2);
        this.f7504b = com.google.android.gms.maps.a.i.a(b3);
        this.f7505c = i;
        this.f7506d = cameraPosition;
        this.e = com.google.android.gms.maps.a.i.a(b4);
        this.f = com.google.android.gms.maps.a.i.a(b5);
        this.g = com.google.android.gms.maps.a.i.a(b6);
        this.h = com.google.android.gms.maps.a.i.a(b7);
        this.i = com.google.android.gms.maps.a.i.a(b8);
        this.j = com.google.android.gms.maps.a.i.a(b9);
        this.k = com.google.android.gms.maps.a.i.a(b10);
        this.l = com.google.android.gms.maps.a.i.a(b11);
        this.m = com.google.android.gms.maps.a.i.a(b12);
        this.n = f;
        this.o = f2;
        this.p = latLngBounds;
        this.q = com.google.android.gms.maps.a.i.a(b13);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, com.google.android.gms.maps.a.i.a(this.f7503a));
        com.google.android.gms.common.internal.a.c.a(parcel, 3, com.google.android.gms.maps.a.i.a(this.f7504b));
        com.google.android.gms.common.internal.a.c.a(parcel, 4, a());
        com.google.android.gms.common.internal.a.c.a(parcel, 5, (Parcelable) b(), i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 6, com.google.android.gms.maps.a.i.a(this.e));
        com.google.android.gms.common.internal.a.c.a(parcel, 7, com.google.android.gms.maps.a.i.a(this.f));
        com.google.android.gms.common.internal.a.c.a(parcel, 8, com.google.android.gms.maps.a.i.a(this.g));
        com.google.android.gms.common.internal.a.c.a(parcel, 9, com.google.android.gms.maps.a.i.a(this.h));
        com.google.android.gms.common.internal.a.c.a(parcel, 10, com.google.android.gms.maps.a.i.a(this.i));
        com.google.android.gms.common.internal.a.c.a(parcel, 11, com.google.android.gms.maps.a.i.a(this.j));
        com.google.android.gms.common.internal.a.c.a(parcel, 12, com.google.android.gms.maps.a.i.a(this.k));
        com.google.android.gms.common.internal.a.c.a(parcel, 14, com.google.android.gms.maps.a.i.a(this.l));
        com.google.android.gms.common.internal.a.c.a(parcel, 15, com.google.android.gms.maps.a.i.a(this.m));
        com.google.android.gms.common.internal.a.c.a(parcel, 16, c(), false);
        com.google.android.gms.common.internal.a.c.a(parcel, 17, d(), false);
        com.google.android.gms.common.internal.a.c.a(parcel, 18, (Parcelable) e(), i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 19, com.google.android.gms.maps.a.i.a(this.q));
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }

    public GoogleMapOptions() {
        this.f7505c = -1;
        this.n = null;
        this.o = null;
        this.p = null;
    }

    public final GoogleMapOptions a(boolean z) {
        this.f7503a = Boolean.valueOf(z);
        return this;
    }

    public final GoogleMapOptions b(boolean z) {
        this.f7504b = Boolean.valueOf(z);
        return this;
    }

    public final GoogleMapOptions a(int i) {
        this.f7505c = i;
        return this;
    }

    public final GoogleMapOptions a(CameraPosition cameraPosition) {
        this.f7506d = cameraPosition;
        return this;
    }

    public final GoogleMapOptions c(boolean z) {
        this.e = Boolean.valueOf(z);
        return this;
    }

    public final GoogleMapOptions d(boolean z) {
        this.f = Boolean.valueOf(z);
        return this;
    }

    public final GoogleMapOptions e(boolean z) {
        this.g = Boolean.valueOf(z);
        return this;
    }

    public final GoogleMapOptions f(boolean z) {
        this.h = Boolean.valueOf(z);
        return this;
    }

    public final GoogleMapOptions g(boolean z) {
        this.i = Boolean.valueOf(z);
        return this;
    }

    public final GoogleMapOptions h(boolean z) {
        this.j = Boolean.valueOf(z);
        return this;
    }

    public final GoogleMapOptions i(boolean z) {
        this.q = Boolean.valueOf(z);
        return this;
    }

    public final GoogleMapOptions j(boolean z) {
        this.k = Boolean.valueOf(z);
        return this;
    }

    public final GoogleMapOptions k(boolean z) {
        this.l = Boolean.valueOf(z);
        return this;
    }

    public final GoogleMapOptions l(boolean z) {
        this.m = Boolean.valueOf(z);
        return this;
    }

    public final GoogleMapOptions a(float f) {
        this.n = Float.valueOf(f);
        return this;
    }

    public final GoogleMapOptions b(float f) {
        this.o = Float.valueOf(f);
        return this;
    }

    public final GoogleMapOptions a(LatLngBounds latLngBounds) {
        this.p = latLngBounds;
        return this;
    }

    public final int a() {
        return this.f7505c;
    }

    public final CameraPosition b() {
        return this.f7506d;
    }

    public final Float c() {
        return this.n;
    }

    public final Float d() {
        return this.o;
    }

    public final LatLngBounds e() {
        return this.p;
    }

    public static GoogleMapOptions a(Context context, AttributeSet attributeSet) {
        if (context == null || attributeSet == null) {
            return null;
        }
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, g.a.f7527a);
        GoogleMapOptions googleMapOptions = new GoogleMapOptions();
        if (typedArrayObtainAttributes.hasValue(g.a.o)) {
            googleMapOptions.a(typedArrayObtainAttributes.getInt(g.a.o, -1));
        }
        if (typedArrayObtainAttributes.hasValue(g.a.y)) {
            googleMapOptions.a(typedArrayObtainAttributes.getBoolean(g.a.y, false));
        }
        if (typedArrayObtainAttributes.hasValue(g.a.x)) {
            googleMapOptions.b(typedArrayObtainAttributes.getBoolean(g.a.x, false));
        }
        if (typedArrayObtainAttributes.hasValue(g.a.p)) {
            googleMapOptions.d(typedArrayObtainAttributes.getBoolean(g.a.p, true));
        }
        if (typedArrayObtainAttributes.hasValue(g.a.r)) {
            googleMapOptions.h(typedArrayObtainAttributes.getBoolean(g.a.r, true));
        }
        if (typedArrayObtainAttributes.hasValue(g.a.t)) {
            googleMapOptions.i(typedArrayObtainAttributes.getBoolean(g.a.t, true));
        }
        if (typedArrayObtainAttributes.hasValue(g.a.s)) {
            googleMapOptions.e(typedArrayObtainAttributes.getBoolean(g.a.s, true));
        }
        if (typedArrayObtainAttributes.hasValue(g.a.u)) {
            googleMapOptions.g(typedArrayObtainAttributes.getBoolean(g.a.u, true));
        }
        if (typedArrayObtainAttributes.hasValue(g.a.w)) {
            googleMapOptions.f(typedArrayObtainAttributes.getBoolean(g.a.w, true));
        }
        if (typedArrayObtainAttributes.hasValue(g.a.v)) {
            googleMapOptions.c(typedArrayObtainAttributes.getBoolean(g.a.v, true));
        }
        if (typedArrayObtainAttributes.hasValue(g.a.n)) {
            googleMapOptions.j(typedArrayObtainAttributes.getBoolean(g.a.n, false));
        }
        if (typedArrayObtainAttributes.hasValue(g.a.q)) {
            googleMapOptions.k(typedArrayObtainAttributes.getBoolean(g.a.q, true));
        }
        if (typedArrayObtainAttributes.hasValue(g.a.f7528b)) {
            googleMapOptions.l(typedArrayObtainAttributes.getBoolean(g.a.f7528b, false));
        }
        if (typedArrayObtainAttributes.hasValue(g.a.e)) {
            googleMapOptions.a(typedArrayObtainAttributes.getFloat(g.a.e, Float.NEGATIVE_INFINITY));
        }
        if (typedArrayObtainAttributes.hasValue(g.a.e)) {
            googleMapOptions.b(typedArrayObtainAttributes.getFloat(g.a.f7530d, Float.POSITIVE_INFINITY));
        }
        googleMapOptions.a(b(context, attributeSet));
        googleMapOptions.a(c(context, attributeSet));
        typedArrayObtainAttributes.recycle();
        return googleMapOptions;
    }

    public static LatLngBounds b(Context context, AttributeSet attributeSet) {
        if (context == null || attributeSet == null) {
            return null;
        }
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, g.a.f7527a);
        Float fValueOf = typedArrayObtainAttributes.hasValue(g.a.l) ? Float.valueOf(typedArrayObtainAttributes.getFloat(g.a.l, 0.0f)) : null;
        Float fValueOf2 = typedArrayObtainAttributes.hasValue(g.a.m) ? Float.valueOf(typedArrayObtainAttributes.getFloat(g.a.m, 0.0f)) : null;
        Float fValueOf3 = typedArrayObtainAttributes.hasValue(g.a.j) ? Float.valueOf(typedArrayObtainAttributes.getFloat(g.a.j, 0.0f)) : null;
        Float fValueOf4 = typedArrayObtainAttributes.hasValue(g.a.k) ? Float.valueOf(typedArrayObtainAttributes.getFloat(g.a.k, 0.0f)) : null;
        typedArrayObtainAttributes.recycle();
        if (fValueOf == null || fValueOf2 == null || fValueOf3 == null || fValueOf4 == null) {
            return null;
        }
        return new LatLngBounds(new LatLng(fValueOf.floatValue(), fValueOf2.floatValue()), new LatLng(fValueOf3.floatValue(), fValueOf4.floatValue()));
    }

    public static CameraPosition c(Context context, AttributeSet attributeSet) {
        if (context == null || attributeSet == null) {
            return null;
        }
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, g.a.f7527a);
        LatLng latLng = new LatLng(typedArrayObtainAttributes.hasValue(g.a.f) ? typedArrayObtainAttributes.getFloat(g.a.f, 0.0f) : 0.0f, typedArrayObtainAttributes.hasValue(g.a.g) ? typedArrayObtainAttributes.getFloat(g.a.g, 0.0f) : 0.0f);
        CameraPosition.a aVarA = CameraPosition.a();
        aVarA.a(latLng);
        if (typedArrayObtainAttributes.hasValue(g.a.i)) {
            aVarA.a(typedArrayObtainAttributes.getFloat(g.a.i, 0.0f));
        }
        if (typedArrayObtainAttributes.hasValue(g.a.f7529c)) {
            aVarA.c(typedArrayObtainAttributes.getFloat(g.a.f7529c, 0.0f));
        }
        if (typedArrayObtainAttributes.hasValue(g.a.h)) {
            aVarA.b(typedArrayObtainAttributes.getFloat(g.a.h, 0.0f));
        }
        typedArrayObtainAttributes.recycle();
        return aVarA.a();
    }

    public final String toString() {
        return p.a(this).a("MapType", Integer.valueOf(this.f7505c)).a("LiteMode", this.k).a("Camera", this.f7506d).a("CompassEnabled", this.f).a("ZoomControlsEnabled", this.e).a("ScrollGesturesEnabled", this.g).a("ZoomGesturesEnabled", this.h).a("TiltGesturesEnabled", this.i).a("RotateGesturesEnabled", this.j).a("ScrollGesturesEnabledDuringRotateOrZoom", this.q).a("MapToolbarEnabled", this.l).a("AmbientEnabled", this.m).a("MinZoomPreference", this.n).a("MaxZoomPreference", this.o).a("LatLngBoundsForCameraTarget", this.p).a("ZOrderOnTop", this.f7503a).a("UseViewLifecycleInFragment", this.f7504b).toString();
    }
}
