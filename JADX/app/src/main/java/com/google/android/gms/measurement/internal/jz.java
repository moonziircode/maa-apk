package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class jz extends com.google.android.gms.common.internal.a.a {
    public static final Parcelable.Creator<jz> CREATOR = new ka();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8113b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f8114c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Long f8115d;
    public final String e;
    public final String f;
    public final Double g;

    jz(int i, String str, long j, Long l, Float f, String str2, String str3, Double d2) {
        this.f8112a = i;
        this.f8113b = str;
        this.f8114c = j;
        this.f8115d = l;
        if (i == 1) {
            this.g = f != null ? Double.valueOf(f.doubleValue()) : null;
        } else {
            this.g = d2;
        }
        this.e = str2;
        this.f = str3;
    }

    public final Object a() {
        Long l = this.f8115d;
        if (l != null) {
            return l;
        }
        Double d2 = this.g;
        if (d2 != null) {
            return d2;
        }
        String str = this.e;
        if (str != null) {
            return str;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        ka.a(this, parcel, i);
    }

    jz(kb kbVar) {
        this(kbVar.f8122c, kbVar.f8123d, kbVar.e, kbVar.f8121b);
    }

    jz(String str, long j, Object obj, String str2) {
        com.google.android.gms.common.internal.q.a(str);
        this.f8112a = 2;
        this.f8113b = str;
        this.f8114c = j;
        this.f = str2;
        if (obj == null) {
            this.f8115d = null;
            this.g = null;
            this.e = null;
            return;
        }
        if (obj instanceof Long) {
            this.f8115d = (Long) obj;
            this.g = null;
            this.e = null;
        } else if (obj instanceof String) {
            this.f8115d = null;
            this.g = null;
            this.e = (String) obj;
        } else {
            if (obj instanceof Double) {
                this.f8115d = null;
                this.g = (Double) obj;
                this.e = null;
                return;
            }
            throw new IllegalArgumentException("User attribute given of un-supported type");
        }
    }
}
