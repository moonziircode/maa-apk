package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class bb extends com.google.android.gms.common.internal.a.a {
    public static final Parcelable.Creator<bb> CREATOR = new ba();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f5135a;

    bb(int i) {
        this.f5135a = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 1, this.f5135a);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }
}
