package com.google.android.gms.f.l;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class mm extends com.google.android.gms.common.internal.a.a {
    public static final Parcelable.Creator<mm> CREATOR = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f6936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f6937b;

    public mm() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, this.f6936a, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 3, this.f6937b, false);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }

    public mm(String str, String str2) {
        this.f6936a = str;
        this.f6937b = str2;
    }
}
