package com.google.android.gms.f.h;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class v implements Parcelable.Creator<u> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ u createFromParcel(Parcel parcel) {
        int iB = com.google.android.gms.common.internal.a.b.b(parcel);
        s sVar = null;
        IBinder iBinderO = null;
        PendingIntent pendingIntent = null;
        IBinder iBinderO2 = null;
        IBinder iBinderO3 = null;
        int iF = 1;
        while (parcel.dataPosition() < iB) {
            int iA = com.google.android.gms.common.internal.a.b.a(parcel);
            switch (com.google.android.gms.common.internal.a.b.a(iA)) {
                case 1:
                    iF = com.google.android.gms.common.internal.a.b.f(parcel, iA);
                    break;
                case 2:
                    sVar = (s) com.google.android.gms.common.internal.a.b.a(parcel, iA, s.CREATOR);
                    break;
                case 3:
                    iBinderO = com.google.android.gms.common.internal.a.b.o(parcel, iA);
                    break;
                case 4:
                    pendingIntent = (PendingIntent) com.google.android.gms.common.internal.a.b.a(parcel, iA, PendingIntent.CREATOR);
                    break;
                case 5:
                    iBinderO2 = com.google.android.gms.common.internal.a.b.o(parcel, iA);
                    break;
                case 6:
                    iBinderO3 = com.google.android.gms.common.internal.a.b.o(parcel, iA);
                    break;
                default:
                    com.google.android.gms.common.internal.a.b.b(parcel, iA);
                    break;
            }
        }
        com.google.android.gms.common.internal.a.b.v(parcel, iB);
        return new u(iF, sVar, iBinderO, pendingIntent, iBinderO2, iBinderO3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ u[] newArray(int i) {
        return new u[i];
    }
}
