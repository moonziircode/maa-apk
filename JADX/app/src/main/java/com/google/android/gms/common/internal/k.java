package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public interface k extends IInterface {

    public static abstract class a extends com.google.android.gms.f.f.a implements k {

        /* JADX INFO: renamed from: com.google.android.gms.common.internal.k$a$a, reason: collision with other inner class name */
        public static class C0131a extends com.google.android.gms.f.f.b implements k {
            C0131a(IBinder iBinder) {
                super(iBinder, "com.google.android.gms.common.internal.IAccountAccessor");
            }

            @Override // com.google.android.gms.common.internal.k
            public final Account a() throws RemoteException {
                Parcel parcelA = a(2, c());
                Account account = (Account) com.google.android.gms.f.f.d.a(parcelA, Account.CREATOR);
                parcelA.recycle();
                return account;
            }
        }

        public static k a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            if (iInterfaceQueryLocalInterface instanceof k) {
                return (k) iInterfaceQueryLocalInterface;
            }
            return new C0131a(iBinder);
        }

        @Override // com.google.android.gms.f.f.a
        protected final boolean a(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i != 2) {
                return false;
            }
            Account accountA = a();
            parcel2.writeNoException();
            com.google.android.gms.f.f.d.b(parcel2, accountA);
            return true;
        }
    }

    Account a() throws RemoteException;
}
