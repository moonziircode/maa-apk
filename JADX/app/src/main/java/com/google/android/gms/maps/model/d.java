package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.e.b;

/* JADX INFO: loaded from: classes.dex */
public final class d extends com.google.android.gms.common.internal.a.a {
    public static final Parcelable.Creator<d> CREATOR = new k();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LatLng f7560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f7561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f7562c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f7563d;
    private float e;
    private float f;
    private boolean g;
    private boolean h;
    private boolean i;
    private float j;
    private float k;
    private float l;
    private float m;
    private float n;

    public d() {
        this.e = 0.5f;
        this.f = 1.0f;
        this.h = true;
        this.i = false;
        this.j = 0.0f;
        this.k = 0.5f;
        this.l = 0.0f;
        this.m = 1.0f;
    }

    d(LatLng latLng, String str, String str2, IBinder iBinder, float f, float f2, boolean z, boolean z2, boolean z3, float f3, float f4, float f5, float f6, float f7) {
        this.e = 0.5f;
        this.f = 1.0f;
        this.h = true;
        this.i = false;
        this.j = 0.0f;
        this.k = 0.5f;
        this.l = 0.0f;
        this.m = 1.0f;
        this.f7560a = latLng;
        this.f7561b = str;
        this.f7562c = str2;
        if (iBinder == null) {
            this.f7563d = null;
        } else {
            this.f7563d = new a(b.a.a(iBinder));
        }
        this.e = f;
        this.f = f2;
        this.g = z;
        this.h = z2;
        this.i = z3;
        this.j = f3;
        this.k = f4;
        this.l = f5;
        this.m = f6;
        this.n = f7;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, (Parcelable) a(), i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 3, b(), false);
        com.google.android.gms.common.internal.a.c.a(parcel, 4, c(), false);
        a aVar = this.f7563d;
        com.google.android.gms.common.internal.a.c.a(parcel, 5, aVar == null ? null : aVar.a().asBinder(), false);
        com.google.android.gms.common.internal.a.c.a(parcel, 6, d());
        com.google.android.gms.common.internal.a.c.a(parcel, 7, e());
        com.google.android.gms.common.internal.a.c.a(parcel, 8, f());
        com.google.android.gms.common.internal.a.c.a(parcel, 9, g());
        com.google.android.gms.common.internal.a.c.a(parcel, 10, h());
        com.google.android.gms.common.internal.a.c.a(parcel, 11, i());
        com.google.android.gms.common.internal.a.c.a(parcel, 12, j());
        com.google.android.gms.common.internal.a.c.a(parcel, 13, k());
        com.google.android.gms.common.internal.a.c.a(parcel, 14, l());
        com.google.android.gms.common.internal.a.c.a(parcel, 15, m());
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }

    public final d a(LatLng latLng) {
        if (latLng == null) {
            throw new IllegalArgumentException("latlng cannot be null - a position is required.");
        }
        this.f7560a = latLng;
        return this;
    }

    public final d a(String str) {
        this.f7561b = str;
        return this;
    }

    public final LatLng a() {
        return this.f7560a;
    }

    public final String b() {
        return this.f7561b;
    }

    public final String c() {
        return this.f7562c;
    }

    public final float d() {
        return this.e;
    }

    public final float e() {
        return this.f;
    }

    public final boolean f() {
        return this.g;
    }

    public final boolean g() {
        return this.h;
    }

    public final boolean h() {
        return this.i;
    }

    public final float i() {
        return this.j;
    }

    public final float j() {
        return this.k;
    }

    public final float k() {
        return this.l;
    }

    public final float l() {
        return this.m;
    }

    public final float m() {
        return this.n;
    }
}
