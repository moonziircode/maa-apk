package com.google.android.gms.f.h;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes.dex */
public final class b extends com.google.android.gms.common.internal.a.a implements com.google.android.gms.common.api.k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Status f5787b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final b f5786a = new b(Status.f4932a);
    public static final Parcelable.Creator<b> CREATOR = new c();

    public b(Status status) {
        this.f5787b = status;
    }

    @Override // com.google.android.gms.common.api.k
    public final Status a() {
        return this.f5787b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 1, (Parcelable) a(), i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }
}
