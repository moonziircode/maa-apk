package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class u extends com.google.android.gms.common.internal.a.a {
    public static final Parcelable.Creator<u> CREATOR = new v();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f8184b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f8185c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f8186d;

    u(u uVar, long j) {
        com.google.android.gms.common.internal.q.a(uVar);
        this.f8183a = uVar.f8183a;
        this.f8184b = uVar.f8184b;
        this.f8185c = uVar.f8185c;
        this.f8186d = j;
    }

    public final String toString() {
        String str = this.f8185c;
        String str2 = this.f8183a;
        String strValueOf = String.valueOf(this.f8184b);
        int length = String.valueOf(str).length();
        StringBuilder sb = new StringBuilder(length + 21 + String.valueOf(str2).length() + String.valueOf(strValueOf).length());
        sb.append("origin=");
        sb.append(str);
        sb.append(",name=");
        sb.append(str2);
        sb.append(",params=");
        sb.append(strValueOf);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        v.a(this, parcel, i);
    }

    public u(String str, s sVar, String str2, long j) {
        this.f8183a = str;
        this.f8184b = sVar;
        this.f8185c = str2;
        this.f8186d = j;
    }
}
