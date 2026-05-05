package com.google.android.gms.f.l;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class lt extends com.google.android.gms.common.internal.a.a {
    public static final Parcelable.Creator<lt> CREATOR = new lu();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f6935a;

    public lt(int i) {
        this.f6935a = i;
    }

    public final int a() {
        return this.f6935a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 1, this.f6935a);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }
}
