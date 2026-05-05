package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;

/* JADX INFO: loaded from: classes.dex */
public final class ai implements Parcelable.Creator<g> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ g[] newArray(int i) {
        return new g[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ g createFromParcel(Parcel parcel) {
        int iB = com.google.android.gms.common.internal.a.b.b(parcel);
        String strN = null;
        IBinder iBinderO = null;
        Scope[] scopeArr = null;
        Bundle bundleP = null;
        Account account = null;
        com.google.android.gms.common.d[] dVarArr = null;
        com.google.android.gms.common.d[] dVarArr2 = null;
        int iF = 0;
        int iF2 = 0;
        int iF3 = 0;
        boolean zC = false;
        int iF4 = 0;
        boolean zC2 = false;
        while (parcel.dataPosition() < iB) {
            int iA = com.google.android.gms.common.internal.a.b.a(parcel);
            switch (com.google.android.gms.common.internal.a.b.a(iA)) {
                case 1:
                    iF = com.google.android.gms.common.internal.a.b.f(parcel, iA);
                    break;
                case 2:
                    iF2 = com.google.android.gms.common.internal.a.b.f(parcel, iA);
                    break;
                case 3:
                    iF3 = com.google.android.gms.common.internal.a.b.f(parcel, iA);
                    break;
                case 4:
                    strN = com.google.android.gms.common.internal.a.b.n(parcel, iA);
                    break;
                case 5:
                    iBinderO = com.google.android.gms.common.internal.a.b.o(parcel, iA);
                    break;
                case 6:
                    scopeArr = (Scope[]) com.google.android.gms.common.internal.a.b.b(parcel, iA, Scope.CREATOR);
                    break;
                case 7:
                    bundleP = com.google.android.gms.common.internal.a.b.p(parcel, iA);
                    break;
                case 8:
                    account = (Account) com.google.android.gms.common.internal.a.b.a(parcel, iA, Account.CREATOR);
                    break;
                case 9:
                default:
                    com.google.android.gms.common.internal.a.b.b(parcel, iA);
                    break;
                case 10:
                    dVarArr = (com.google.android.gms.common.d[]) com.google.android.gms.common.internal.a.b.b(parcel, iA, com.google.android.gms.common.d.CREATOR);
                    break;
                case 11:
                    dVarArr2 = (com.google.android.gms.common.d[]) com.google.android.gms.common.internal.a.b.b(parcel, iA, com.google.android.gms.common.d.CREATOR);
                    break;
                case 12:
                    zC = com.google.android.gms.common.internal.a.b.c(parcel, iA);
                    break;
                case 13:
                    iF4 = com.google.android.gms.common.internal.a.b.f(parcel, iA);
                    break;
                case 14:
                    zC2 = com.google.android.gms.common.internal.a.b.c(parcel, iA);
                    break;
            }
        }
        com.google.android.gms.common.internal.a.b.v(parcel, iB);
        return new g(iF, iF2, iF3, strN, iBinderO, scopeArr, bundleP, account, dVarArr, dVarArr2, zC, iF4, zC2);
    }
}
