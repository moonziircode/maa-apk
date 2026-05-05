package com.google.android.gms.f.l;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class lm extends com.google.android.gms.common.internal.a.a {
    public static final Parcelable.Creator<lm> CREATOR = new mh();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f6918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f6920c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f6921d;
    private final String e;
    private final String f;
    private final String g;

    public lm(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.f6918a = str;
        this.f6919b = str2;
        this.f6920c = str3;
        this.f6921d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 1, this.f6918a, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, this.f6919b, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 3, this.f6920c, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 4, this.f6921d, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 5, this.e, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 6, this.f, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 7, this.g, false);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }
}
