package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class ag extends com.google.android.gms.common.internal.a.a {
    public static final Parcelable.Creator<ag> CREATOR = new af();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Bundle f5113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    com.google.android.gms.common.d[] f5114b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f5115c;

    ag(Bundle bundle, com.google.android.gms.common.d[] dVarArr, int i, f fVar) {
        this.f5113a = bundle;
        this.f5114b = dVarArr;
        this.f5115c = i;
    }

    public ag() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 1, this.f5113a, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, (Parcelable[]) this.f5114b, i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 3, this.f5115c);
        com.google.android.gms.common.internal.a.c.a(parcel, 4, (Parcelable) null, i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }
}
