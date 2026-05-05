package com.google.android.gms.common;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.as;

/* JADX INFO: loaded from: classes.dex */
public final class x extends com.google.android.gms.common.internal.a.a {
    public static final Parcelable.Creator<x> CREATOR = new aa();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f5254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r f5255b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f5256c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f5257d;

    x(String str, IBinder iBinder, boolean z, boolean z2) {
        this.f5254a = str;
        this.f5255b = a(iBinder);
        this.f5256c = z;
        this.f5257d = z2;
    }

    x(String str, r rVar, boolean z, boolean z2) {
        this.f5254a = str;
        this.f5255b = rVar;
        this.f5256c = z;
        this.f5257d = z2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        IBinder iBinderAsBinder;
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 1, this.f5254a, false);
        r rVar = this.f5255b;
        if (rVar == null) {
            Log.w("GoogleCertificatesQuery", "certificate binder is null");
            iBinderAsBinder = null;
        } else {
            iBinderAsBinder = rVar.asBinder();
        }
        com.google.android.gms.common.internal.a.c.a(parcel, 2, iBinderAsBinder, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 3, this.f5256c);
        com.google.android.gms.common.internal.a.c.a(parcel, 4, this.f5257d);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }

    private static r a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        try {
            com.google.android.gms.e.b bVarA = as.a(iBinder).a();
            byte[] bArr = bVarA == null ? null : (byte[]) com.google.android.gms.e.d.a(bVarA);
            if (bArr != null) {
                return new u(bArr);
            }
            Log.e("GoogleCertificatesQuery", "Could not unwrap certificate");
            return null;
        } catch (RemoteException e) {
            Log.e("GoogleCertificatesQuery", "Could not unwrap certificate", e);
            return null;
        }
    }
}
