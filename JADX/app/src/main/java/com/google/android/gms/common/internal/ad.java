package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;

/* JADX INFO: loaded from: classes.dex */
public final class ad implements Parcelable.Creator<ab> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ ab[] newArray(int i) {
        return new ab[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ ab createFromParcel(Parcel parcel) {
        int iB = com.google.android.gms.common.internal.a.b.b(parcel);
        Account account = null;
        GoogleSignInAccount googleSignInAccount = null;
        int iF = 0;
        int iF2 = 0;
        while (parcel.dataPosition() < iB) {
            int iA = com.google.android.gms.common.internal.a.b.a(parcel);
            int iA2 = com.google.android.gms.common.internal.a.b.a(iA);
            if (iA2 == 1) {
                iF = com.google.android.gms.common.internal.a.b.f(parcel, iA);
            } else if (iA2 == 2) {
                account = (Account) com.google.android.gms.common.internal.a.b.a(parcel, iA, Account.CREATOR);
            } else if (iA2 == 3) {
                iF2 = com.google.android.gms.common.internal.a.b.f(parcel, iA);
            } else if (iA2 == 4) {
                googleSignInAccount = (GoogleSignInAccount) com.google.android.gms.common.internal.a.b.a(parcel, iA, GoogleSignInAccount.CREATOR);
            } else {
                com.google.android.gms.common.internal.a.b.b(parcel, iA);
            }
        }
        com.google.android.gms.common.internal.a.b.v(parcel, iB);
        return new ab(iF, account, iF2, googleSignInAccount);
    }
}
