package com.google.android.gms.f.h;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class u extends com.google.android.gms.common.internal.a.a {
    public static final Parcelable.Creator<u> CREATOR = new v();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f5802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private s f5803b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.google.android.gms.location.z f5804c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private PendingIntent f5805d;
    private com.google.android.gms.location.w e;
    private e f;

    u(int i, s sVar, IBinder iBinder, PendingIntent pendingIntent, IBinder iBinder2, IBinder iBinder3) {
        this.f5802a = i;
        this.f5803b = sVar;
        e gVar = null;
        this.f5804c = iBinder == null ? null : com.google.android.gms.location.aa.a(iBinder);
        this.f5805d = pendingIntent;
        this.e = iBinder2 == null ? null : com.google.android.gms.location.x.a(iBinder2);
        if (iBinder3 != null && iBinder3 != null) {
            IInterface iInterfaceQueryLocalInterface = iBinder3.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
            gVar = iInterfaceQueryLocalInterface instanceof e ? (e) iInterfaceQueryLocalInterface : new g(iBinder3);
        }
        this.f = gVar;
    }

    public static u a(com.google.android.gms.location.w wVar, e eVar) {
        return new u(2, null, null, null, wVar.asBinder(), eVar != null ? eVar.asBinder() : null);
    }

    public static u a(com.google.android.gms.location.z zVar, e eVar) {
        return new u(2, null, zVar.asBinder(), null, null, eVar != null ? eVar.asBinder() : null);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 1, this.f5802a);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, (Parcelable) this.f5803b, i, false);
        com.google.android.gms.location.z zVar = this.f5804c;
        com.google.android.gms.common.internal.a.c.a(parcel, 3, zVar == null ? null : zVar.asBinder(), false);
        com.google.android.gms.common.internal.a.c.a(parcel, 4, (Parcelable) this.f5805d, i, false);
        com.google.android.gms.location.w wVar = this.e;
        com.google.android.gms.common.internal.a.c.a(parcel, 5, wVar == null ? null : wVar.asBinder(), false);
        e eVar = this.f;
        com.google.android.gms.common.internal.a.c.a(parcel, 6, eVar != null ? eVar.asBinder() : null, false);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }
}
