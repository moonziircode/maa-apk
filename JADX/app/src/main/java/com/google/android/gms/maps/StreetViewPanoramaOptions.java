package com.google.android.gms.maps;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.StreetViewPanoramaCamera;

/* JADX INFO: loaded from: classes.dex */
public final class StreetViewPanoramaOptions extends com.google.android.gms.common.internal.a.a implements ReflectedParcelable {
    public static final Parcelable.Creator<StreetViewPanoramaOptions> CREATOR = new l();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private StreetViewPanoramaCamera f7507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f7508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LatLng f7509c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Integer f7510d;
    private Boolean e;
    private Boolean f;
    private Boolean g;
    private Boolean h;
    private Boolean i;
    private com.google.android.gms.maps.model.g j;

    StreetViewPanoramaOptions(StreetViewPanoramaCamera streetViewPanoramaCamera, String str, LatLng latLng, Integer num, byte b2, byte b3, byte b4, byte b5, byte b6, com.google.android.gms.maps.model.g gVar) {
        this.e = true;
        this.f = true;
        this.g = true;
        this.h = true;
        this.j = com.google.android.gms.maps.model.g.f7568a;
        this.f7507a = streetViewPanoramaCamera;
        this.f7509c = latLng;
        this.f7510d = num;
        this.f7508b = str;
        this.e = com.google.android.gms.maps.a.i.a(b2);
        this.f = com.google.android.gms.maps.a.i.a(b3);
        this.g = com.google.android.gms.maps.a.i.a(b4);
        this.h = com.google.android.gms.maps.a.i.a(b5);
        this.i = com.google.android.gms.maps.a.i.a(b6);
        this.j = gVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, (Parcelable) a(), i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 3, e(), false);
        com.google.android.gms.common.internal.a.c.a(parcel, 4, (Parcelable) b(), i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 5, c(), false);
        com.google.android.gms.common.internal.a.c.a(parcel, 6, com.google.android.gms.maps.a.i.a(this.e));
        com.google.android.gms.common.internal.a.c.a(parcel, 7, com.google.android.gms.maps.a.i.a(this.f));
        com.google.android.gms.common.internal.a.c.a(parcel, 8, com.google.android.gms.maps.a.i.a(this.g));
        com.google.android.gms.common.internal.a.c.a(parcel, 9, com.google.android.gms.maps.a.i.a(this.h));
        com.google.android.gms.common.internal.a.c.a(parcel, 10, com.google.android.gms.maps.a.i.a(this.i));
        com.google.android.gms.common.internal.a.c.a(parcel, 11, (Parcelable) d(), i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }

    public StreetViewPanoramaOptions() {
        this.e = true;
        this.f = true;
        this.g = true;
        this.h = true;
        this.j = com.google.android.gms.maps.model.g.f7568a;
    }

    public final StreetViewPanoramaCamera a() {
        return this.f7507a;
    }

    public final LatLng b() {
        return this.f7509c;
    }

    public final Integer c() {
        return this.f7510d;
    }

    public final com.google.android.gms.maps.model.g d() {
        return this.j;
    }

    public final String e() {
        return this.f7508b;
    }

    public final String toString() {
        return p.a(this).a("PanoramaId", this.f7508b).a("Position", this.f7509c).a("Radius", this.f7510d).a("Source", this.j).a("StreetViewPanoramaCamera", this.f7507a).a("UserNavigationEnabled", this.e).a("ZoomGesturesEnabled", this.f).a("PanningGesturesEnabled", this.g).a("StreetNamesEnabled", this.h).a("UseViewLifecycleInFragment", this.i).toString();
    }
}
