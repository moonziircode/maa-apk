package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class d extends com.google.android.gms.common.internal.a.a {
    public static final Parcelable.Creator<d> CREATOR = new t();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f5155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f5156b;

    public d(int i, String str) {
        this.f5155a = i;
        this.f5156b = str;
    }

    public int hashCode() {
        return this.f5155a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return dVar.f5155a == this.f5155a && p.a(dVar.f5156b, this.f5156b);
    }

    public String toString() {
        int i = this.f5155a;
        String str = this.f5156b;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 12);
        sb.append(i);
        sb.append(":");
        sb.append(str);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 1, this.f5155a);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, this.f5156b, false);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }
}
