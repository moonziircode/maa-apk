package com.google.android.gms.f.l;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class de extends com.google.android.gms.common.internal.a.a {
    public static final Parcelable.Creator<de> CREATOR = new cd();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6456a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String[] f6457b;

    public de() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, this.f6456a);
        com.google.android.gms.common.internal.a.c.a(parcel, 3, this.f6457b, false);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }

    public de(int i, String[] strArr) {
        this.f6456a = i;
        this.f6457b = strArr;
    }
}
