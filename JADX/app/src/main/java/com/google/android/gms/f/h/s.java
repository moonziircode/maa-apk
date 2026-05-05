package com.google.android.gms.f.h;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.location.LocationRequest;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class s extends com.google.android.gms.common.internal.a.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LocationRequest f5799b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<com.google.android.gms.common.internal.d> f5800c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f5801d;
    private boolean e;
    private boolean f;
    private boolean g;
    private String h;
    private boolean i = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final List<com.google.android.gms.common.internal.d> f5798a = Collections.emptyList();
    public static final Parcelable.Creator<s> CREATOR = new t();

    s(LocationRequest locationRequest, List<com.google.android.gms.common.internal.d> list, String str, boolean z, boolean z2, boolean z3, String str2) {
        this.f5799b = locationRequest;
        this.f5800c = list;
        this.f5801d = str;
        this.e = z;
        this.f = z2;
        this.g = z3;
        this.h = str2;
    }

    @Deprecated
    public static s a(LocationRequest locationRequest) {
        return new s(locationRequest, f5798a, null, false, false, false, null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return com.google.android.gms.common.internal.p.a(this.f5799b, sVar.f5799b) && com.google.android.gms.common.internal.p.a(this.f5800c, sVar.f5800c) && com.google.android.gms.common.internal.p.a(this.f5801d, sVar.f5801d) && this.e == sVar.e && this.f == sVar.f && this.g == sVar.g && com.google.android.gms.common.internal.p.a(this.h, sVar.h);
    }

    public final int hashCode() {
        return this.f5799b.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f5799b);
        if (this.f5801d != null) {
            sb.append(" tag=");
            sb.append(this.f5801d);
        }
        if (this.h != null) {
            sb.append(" moduleId=");
            sb.append(this.h);
        }
        sb.append(" hideAppOps=");
        sb.append(this.e);
        sb.append(" clients=");
        sb.append(this.f5800c);
        sb.append(" forceCoarseLocation=");
        sb.append(this.f);
        if (this.g) {
            sb.append(" exemptFromBackgroundThrottle");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 1, (Parcelable) this.f5799b, i, false);
        com.google.android.gms.common.internal.a.c.b(parcel, 5, this.f5800c, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 6, this.f5801d, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 7, this.e);
        com.google.android.gms.common.internal.a.c.a(parcel, 8, this.f);
        com.google.android.gms.common.internal.a.c.a(parcel, 9, this.g);
        com.google.android.gms.common.internal.a.c.a(parcel, 10, this.h, false);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }
}
