package com.google.android.gms.f.l;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class fg extends com.google.android.gms.common.internal.a.a {
    public static final Parcelable.Creator<fg> CREATOR = new mu();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f6604a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f6605b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f6606c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f6607d;
    public String e;
    public ef f;
    public ef g;

    public fg() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, this.f6604a, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 3, this.f6605b, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 4, this.f6606c, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 5, this.f6607d, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 6, this.e, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 7, (Parcelable) this.f, i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 8, (Parcelable) this.g, i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }

    public fg(String str, String str2, String str3, String str4, String str5, ef efVar, ef efVar2) {
        this.f6604a = str;
        this.f6605b = str2;
        this.f6606c = str3;
        this.f6607d = str4;
        this.e = str5;
        this.f = efVar;
        this.g = efVar2;
    }
}
