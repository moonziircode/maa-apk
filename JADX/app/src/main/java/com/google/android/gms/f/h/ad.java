package com.google.android.gms.f.h;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ad extends com.google.android.gms.common.internal.a.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.google.android.gms.location.n f5780c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<com.google.android.gms.common.internal.d> f5781d;
    private String e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final List<com.google.android.gms.common.internal.d> f5778a = Collections.emptyList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final com.google.android.gms.location.n f5779b = new com.google.android.gms.location.n();
    public static final Parcelable.Creator<ad> CREATOR = new ae();

    ad(com.google.android.gms.location.n nVar, List<com.google.android.gms.common.internal.d> list, String str) {
        this.f5780c = nVar;
        this.f5781d = list;
        this.e = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ad)) {
            return false;
        }
        ad adVar = (ad) obj;
        return com.google.android.gms.common.internal.p.a(this.f5780c, adVar.f5780c) && com.google.android.gms.common.internal.p.a(this.f5781d, adVar.f5781d) && com.google.android.gms.common.internal.p.a(this.e, adVar.e);
    }

    public final int hashCode() {
        return this.f5780c.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 1, (Parcelable) this.f5780c, i, false);
        com.google.android.gms.common.internal.a.c.b(parcel, 2, this.f5781d, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 3, this.e, false);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }
}
