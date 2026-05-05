package com.google.android.gms.f.l;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class mq extends com.google.android.gms.common.internal.a.a {
    public static final Parcelable.Creator<mq> CREATOR = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f6944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f6945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6946c;

    public mq() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, this.f6944a, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 3, this.f6945b, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 4, this.f6946c);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }

    public mq(String str, String str2, int i) {
        this.f6944a = str;
        this.f6945b = str2;
        this.f6946c = i;
    }
}
