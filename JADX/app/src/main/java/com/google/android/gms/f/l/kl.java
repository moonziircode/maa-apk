package com.google.android.gms.f.l;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class kl extends com.google.android.gms.common.internal.a.a {
    public static final Parcelable.Creator<kl> CREATOR = new mz();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f6869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f6870b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f6871c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f6872d;
    public String e;
    public String f;
    public String g;

    public kl() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, this.f6869a, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 3, this.f6870b, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 4, this.f6871c, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 5, this.f6872d, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 6, this.e, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 7, this.f, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 8, this.g, false);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }

    public kl(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.f6869a = str;
        this.f6870b = str2;
        this.f6871c = str3;
        this.f6872d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
    }
}
