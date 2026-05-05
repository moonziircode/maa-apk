package com.google.android.gms.f.d;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.f.d.fl;

/* JADX INFO: loaded from: classes.dex */
public final class gt extends com.google.android.gms.common.internal.a.a {
    public static final Parcelable.Creator<gt> CREATOR = new gu();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5670b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f5671c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f5672d;
    private final String e;
    private final String f;
    private final boolean g;
    private final boolean h;
    private final int i;

    public gt(String str, int i, int i2, String str2, String str3, String str4, boolean z, fl.v.b bVar) {
        this.f5671c = (String) com.google.android.gms.common.internal.q.a(str);
        this.f5672d = i;
        this.f5669a = i2;
        this.f5670b = str2;
        this.e = str3;
        this.f = str4;
        this.g = !z;
        this.h = z;
        this.i = bVar.a();
    }

    public gt(String str, int i, int i2, String str2, String str3, boolean z, String str4, boolean z2, int i3) {
        this.f5671c = str;
        this.f5672d = i;
        this.f5669a = i2;
        this.e = str2;
        this.f = str3;
        this.g = z;
        this.f5670b = str4;
        this.h = z2;
        this.i = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof gt) {
            gt gtVar = (gt) obj;
            if (com.google.android.gms.common.internal.p.a(this.f5671c, gtVar.f5671c) && this.f5672d == gtVar.f5672d && this.f5669a == gtVar.f5669a && com.google.android.gms.common.internal.p.a(this.f5670b, gtVar.f5670b) && com.google.android.gms.common.internal.p.a(this.e, gtVar.e) && com.google.android.gms.common.internal.p.a(this.f, gtVar.f) && this.g == gtVar.g && this.h == gtVar.h && this.i == gtVar.i) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return com.google.android.gms.common.internal.p.a(this.f5671c, Integer.valueOf(this.f5672d), Integer.valueOf(this.f5669a), this.f5670b, this.e, this.f, Boolean.valueOf(this.g), Boolean.valueOf(this.h), Integer.valueOf(this.i));
    }

    public final String toString() {
        return "PlayLoggerContext[package=" + this.f5671c + ",packageVersionCode=" + this.f5672d + ",logSource=" + this.f5669a + ",logSourceName=" + this.f5670b + ",uploadAccount=" + this.e + ",loggingId=" + this.f + ",logAndroidId=" + this.g + ",isAnonymous=" + this.h + ",qosTier=" + this.i + "]";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, this.f5671c, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 3, this.f5672d);
        com.google.android.gms.common.internal.a.c.a(parcel, 4, this.f5669a);
        com.google.android.gms.common.internal.a.c.a(parcel, 5, this.e, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 6, this.f, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 7, this.g);
        com.google.android.gms.common.internal.a.c.a(parcel, 8, this.f5670b, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 9, this.h);
        com.google.android.gms.common.internal.a.c.a(parcel, 10, this.i);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }
}
