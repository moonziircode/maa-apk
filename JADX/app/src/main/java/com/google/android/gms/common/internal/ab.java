package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;

/* JADX INFO: loaded from: classes.dex */
public final class ab extends com.google.android.gms.common.internal.a.a {
    public static final Parcelable.Creator<ab> CREATOR = new ad();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f5105a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Account f5106b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f5107c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final GoogleSignInAccount f5108d;

    ab(int i, Account account, int i2, GoogleSignInAccount googleSignInAccount) {
        this.f5105a = i;
        this.f5106b = account;
        this.f5107c = i2;
        this.f5108d = googleSignInAccount;
    }

    public ab(Account account, int i, GoogleSignInAccount googleSignInAccount) {
        this(2, account, i, googleSignInAccount);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 1, this.f5105a);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, (Parcelable) this.f5106b, i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 3, this.f5107c);
        com.google.android.gms.common.internal.a.c.a(parcel, 4, (Parcelable) this.f5108d, i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }
}
