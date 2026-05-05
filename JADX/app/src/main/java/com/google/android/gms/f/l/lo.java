package com.google.android.gms.f.l;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class lo extends com.google.android.gms.common.internal.a.a {
    public static final Parcelable.Creator<lo> CREATOR = new mj();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f6924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6925b;

    public lo(String str, String str2) {
        this.f6924a = str;
        this.f6925b = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 1, this.f6924a, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, this.f6925b, false);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }
}
