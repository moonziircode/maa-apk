package com.google.android.libraries.barhopper;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.libraries.barhopper.Barcode;

/* JADX INFO: loaded from: classes.dex */
final class b implements Parcelable.Creator<Barcode.BoardingPass> {
    b() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Barcode.BoardingPass createFromParcel(Parcel parcel) {
        return new Barcode.BoardingPass(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Barcode.BoardingPass[] newArray(int i) {
        return new Barcode.BoardingPass[i];
    }
}
