package com.google.android.gms.h.a;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ab;

/* JADX INFO: loaded from: classes.dex */
public final class l extends com.google.android.gms.common.internal.a.a {
    public static final Parcelable.Creator<l> CREATOR = new k();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f7402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ab f7403b;

    l(int i, ab abVar) {
        this.f7402a = i;
        this.f7403b = abVar;
    }

    public l(ab abVar) {
        this(1, abVar);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 1, this.f7402a);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, (Parcelable) this.f7403b, i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }
}
