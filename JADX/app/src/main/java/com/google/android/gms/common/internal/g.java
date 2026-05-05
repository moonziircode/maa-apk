package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.k;

/* JADX INFO: loaded from: classes.dex */
public class g extends com.google.android.gms.common.internal.a.a {
    public static final Parcelable.Creator<g> CREATOR = new ai();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f5170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    IBinder f5171b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Scope[] f5172c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    Bundle f5173d;
    Account e;
    com.google.android.gms.common.d[] f;
    com.google.android.gms.common.d[] g;
    boolean h;
    private final int i;
    private final int j;
    private int k;
    private boolean l;
    private int m;

    public g(int i) {
        this.i = 5;
        this.k = com.google.android.gms.common.f.f5100b;
        this.j = i;
        this.l = true;
    }

    g(int i, int i2, int i3, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, com.google.android.gms.common.d[] dVarArr, com.google.android.gms.common.d[] dVarArr2, boolean z, int i4, boolean z2) {
        this.i = i;
        this.j = i2;
        this.k = i3;
        if ("com.google.android.gms".equals(str)) {
            this.f5170a = "com.google.android.gms";
        } else {
            this.f5170a = str;
        }
        if (i < 2) {
            this.e = iBinder != null ? a.a(k.a.a(iBinder)) : null;
        } else {
            this.f5171b = iBinder;
            this.e = account;
        }
        this.f5172c = scopeArr;
        this.f5173d = bundle;
        this.f = dVarArr;
        this.g = dVarArr2;
        this.l = z;
        this.m = i4;
        this.h = z2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 1, this.i);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, this.j);
        com.google.android.gms.common.internal.a.c.a(parcel, 3, this.k);
        com.google.android.gms.common.internal.a.c.a(parcel, 4, this.f5170a, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 5, this.f5171b, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 6, (Parcelable[]) this.f5172c, i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 7, this.f5173d, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 8, (Parcelable) this.e, i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 10, (Parcelable[]) this.f, i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 11, (Parcelable[]) this.g, i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 12, this.l);
        com.google.android.gms.common.internal.a.c.a(parcel, 13, this.m);
        com.google.android.gms.common.internal.a.c.a(parcel, 14, this.h);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }
}
