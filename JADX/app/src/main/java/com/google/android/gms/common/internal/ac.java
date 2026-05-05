package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.k;

/* JADX INFO: loaded from: classes.dex */
public final class ac extends com.google.android.gms.common.internal.a.a {
    public static final Parcelable.Creator<ac> CREATOR = new ae();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f5109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private IBinder f5110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.google.android.gms.common.b f5111c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f5112d;
    private boolean e;

    ac(int i, IBinder iBinder, com.google.android.gms.common.b bVar, boolean z, boolean z2) {
        this.f5109a = i;
        this.f5110b = iBinder;
        this.f5111c = bVar;
        this.f5112d = z;
        this.e = z2;
    }

    public final k a() {
        IBinder iBinder = this.f5110b;
        if (iBinder == null) {
            return null;
        }
        return k.a.a(iBinder);
    }

    public final com.google.android.gms.common.b b() {
        return this.f5111c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 1, this.f5109a);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, this.f5110b, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 3, (Parcelable) this.f5111c, i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 4, this.f5112d);
        com.google.android.gms.common.internal.a.c.a(parcel, 5, this.e);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ac)) {
            return false;
        }
        ac acVar = (ac) obj;
        return this.f5111c.equals(acVar.f5111c) && p.a(a(), acVar.a());
    }
}
