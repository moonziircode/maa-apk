package com.google.android.gms.h.a;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes.dex */
public abstract class g extends com.google.android.gms.f.c.a implements d {
    public g() {
        super("com.google.android.gms.signin.internal.ISignInCallbacks");
    }

    @Override // com.google.android.gms.f.c.a
    protected final boolean a(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        switch (i) {
            case 3:
                a((com.google.android.gms.common.b) com.google.android.gms.f.c.d.a(parcel, com.google.android.gms.common.b.CREATOR), (c) com.google.android.gms.f.c.d.a(parcel, c.CREATOR));
                break;
            case 4:
                a((Status) com.google.android.gms.f.c.d.a(parcel, Status.CREATOR));
                break;
            case 5:
            default:
                return false;
            case 6:
                b((Status) com.google.android.gms.f.c.d.a(parcel, Status.CREATOR));
                break;
            case 7:
                a((Status) com.google.android.gms.f.c.d.a(parcel, Status.CREATOR), (GoogleSignInAccount) com.google.android.gms.f.c.d.a(parcel, GoogleSignInAccount.CREATOR));
                break;
            case 8:
                a((n) com.google.android.gms.f.c.d.a(parcel, n.CREATOR));
                break;
            case 9:
                a((h) com.google.android.gms.f.c.d.a(parcel, h.CREATOR));
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
