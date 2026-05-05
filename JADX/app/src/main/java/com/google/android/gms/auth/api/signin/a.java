package com.google.android.gms.auth.api.signin;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.a.b;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Parcelable.Creator<GoogleSignInAccount> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ GoogleSignInAccount[] newArray(int i) {
        return new GoogleSignInAccount[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ GoogleSignInAccount createFromParcel(Parcel parcel) {
        int iB = b.b(parcel);
        String strN = null;
        String strN2 = null;
        String strN3 = null;
        String strN4 = null;
        Uri uri = null;
        String strN5 = null;
        String strN6 = null;
        ArrayList arrayListC = null;
        String strN7 = null;
        String strN8 = null;
        long jH = 0;
        int iF = 0;
        while (parcel.dataPosition() < iB) {
            int iA = b.a(parcel);
            switch (b.a(iA)) {
                case 1:
                    iF = b.f(parcel, iA);
                    break;
                case 2:
                    strN = b.n(parcel, iA);
                    break;
                case 3:
                    strN2 = b.n(parcel, iA);
                    break;
                case 4:
                    strN3 = b.n(parcel, iA);
                    break;
                case 5:
                    strN4 = b.n(parcel, iA);
                    break;
                case 6:
                    uri = (Uri) b.a(parcel, iA, Uri.CREATOR);
                    break;
                case 7:
                    strN5 = b.n(parcel, iA);
                    break;
                case 8:
                    jH = b.h(parcel, iA);
                    break;
                case 9:
                    strN6 = b.n(parcel, iA);
                    break;
                case 10:
                    arrayListC = b.c(parcel, iA, Scope.CREATOR);
                    break;
                case 11:
                    strN7 = b.n(parcel, iA);
                    break;
                case 12:
                    strN8 = b.n(parcel, iA);
                    break;
                default:
                    b.b(parcel, iA);
                    break;
            }
        }
        b.v(parcel, iB);
        return new GoogleSignInAccount(iF, strN, strN2, strN3, strN4, uri, strN5, jH, strN6, arrayListC, strN7, strN8);
    }
}
