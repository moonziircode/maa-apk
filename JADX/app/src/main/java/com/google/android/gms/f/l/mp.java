package com.google.android.gms.f.l;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class mp extends com.google.android.gms.common.internal.a.a {
    public static final Parcelable.Creator<mp> CREATOR = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f6942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f6943b;

    public mp() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, this.f6942a, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 3, this.f6943b, false);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }

    public mp(String str, String str2) {
        this.f6942a = str;
        this.f6943b = str2;
    }
}
