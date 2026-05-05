package com.google.android.gms.f.h;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class af extends com.google.android.gms.common.internal.a.a {
    public static final Parcelable.Creator<af> CREATOR = new ag();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f5782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ad f5783b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.google.android.gms.location.t f5784c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private e f5785d;

    af(int i, ad adVar, IBinder iBinder, IBinder iBinder2) {
        this.f5782a = i;
        this.f5783b = adVar;
        e gVar = null;
        this.f5784c = iBinder == null ? null : com.google.android.gms.location.u.a(iBinder);
        if (iBinder2 != null && iBinder2 != null) {
            IInterface iInterfaceQueryLocalInterface = iBinder2.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
            gVar = iInterfaceQueryLocalInterface instanceof e ? (e) iInterfaceQueryLocalInterface : new g(iBinder2);
        }
        this.f5785d = gVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 1, this.f5782a);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, (Parcelable) this.f5783b, i, false);
        com.google.android.gms.location.t tVar = this.f5784c;
        com.google.android.gms.common.internal.a.c.a(parcel, 3, tVar == null ? null : tVar.asBinder(), false);
        e eVar = this.f5785d;
        com.google.android.gms.common.internal.a.c.a(parcel, 4, eVar != null ? eVar.asBinder() : null, false);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }
}
