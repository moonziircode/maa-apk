package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class dc extends com.google.android.gms.f.j.ap implements dd {
    public dc() {
        super("com.google.android.gms.measurement.internal.IMeasurementService");
    }

    @Override // com.google.android.gms.f.j.ap
    protected final boolean a(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        switch (i) {
            case 1:
                a((u) com.google.android.gms.f.j.aq.a(parcel, u.CREATOR), (kk) com.google.android.gms.f.j.aq.a(parcel, kk.CREATOR));
                parcel2.writeNoException();
                return true;
            case 2:
                a((jz) com.google.android.gms.f.j.aq.a(parcel, jz.CREATOR), (kk) com.google.android.gms.f.j.aq.a(parcel, kk.CREATOR));
                parcel2.writeNoException();
                return true;
            case 3:
            case 8:
            default:
                return false;
            case 4:
                b((kk) com.google.android.gms.f.j.aq.a(parcel, kk.CREATOR));
                parcel2.writeNoException();
                return true;
            case 5:
                a((u) com.google.android.gms.f.j.aq.a(parcel, u.CREATOR), parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                return true;
            case 6:
                e((kk) com.google.android.gms.f.j.aq.a(parcel, kk.CREATOR));
                parcel2.writeNoException();
                return true;
            case 7:
                List<jz> listA = a((kk) com.google.android.gms.f.j.aq.a(parcel, kk.CREATOR), com.google.android.gms.f.j.aq.b(parcel));
                parcel2.writeNoException();
                parcel2.writeTypedList(listA);
                return true;
            case 9:
                byte[] bArrA = a((u) com.google.android.gms.f.j.aq.a(parcel, u.CREATOR), parcel.readString());
                parcel2.writeNoException();
                parcel2.writeByteArray(bArrA);
                return true;
            case 10:
                a(parcel.readLong(), parcel.readString(), parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                return true;
            case 11:
                String strA = a((kk) com.google.android.gms.f.j.aq.a(parcel, kk.CREATOR));
                parcel2.writeNoException();
                parcel2.writeString(strA);
                return true;
            case 12:
                a((c) com.google.android.gms.f.j.aq.a(parcel, c.CREATOR), (kk) com.google.android.gms.f.j.aq.a(parcel, kk.CREATOR));
                parcel2.writeNoException();
                return true;
            case 13:
                a((c) com.google.android.gms.f.j.aq.a(parcel, c.CREATOR));
                parcel2.writeNoException();
                return true;
            case 14:
                List<jz> listA2 = a(parcel.readString(), parcel.readString(), com.google.android.gms.f.j.aq.b(parcel), (kk) com.google.android.gms.f.j.aq.a(parcel, kk.CREATOR));
                parcel2.writeNoException();
                parcel2.writeTypedList(listA2);
                return true;
            case 15:
                List<jz> listA3 = a(parcel.readString(), parcel.readString(), parcel.readString(), com.google.android.gms.f.j.aq.b(parcel));
                parcel2.writeNoException();
                parcel2.writeTypedList(listA3);
                return true;
            case 16:
                List<c> listA4 = a(parcel.readString(), parcel.readString(), (kk) com.google.android.gms.f.j.aq.a(parcel, kk.CREATOR));
                parcel2.writeNoException();
                parcel2.writeTypedList(listA4);
                return true;
            case 17:
                List<c> listA5 = a(parcel.readString(), parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                parcel2.writeTypedList(listA5);
                return true;
            case 18:
                c((kk) com.google.android.gms.f.j.aq.a(parcel, kk.CREATOR));
                parcel2.writeNoException();
                return true;
            case 19:
                a((Bundle) com.google.android.gms.f.j.aq.a(parcel, Bundle.CREATOR), (kk) com.google.android.gms.f.j.aq.a(parcel, kk.CREATOR));
                parcel2.writeNoException();
                return true;
            case 20:
                d((kk) com.google.android.gms.f.j.aq.a(parcel, kk.CREATOR));
                parcel2.writeNoException();
                return true;
        }
    }
}
