package com.esafirm.imagepicker.features;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class h implements Parcelable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4545b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f4546c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f4544a = new h("Camera", false);
    public static final Parcelable.Creator<h> CREATOR = new Parcelable.Creator<h>() { // from class: com.esafirm.imagepicker.features.h.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public h createFromParcel(Parcel parcel) {
            return new h(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public h[] newArray(int i) {
            return new h[i];
        }
    };

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public h(String str, boolean z) {
        this.f4545b = str;
        this.f4546c = z;
    }

    public String a() {
        return this.f4545b;
    }

    public boolean b() {
        return this.f4546c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f4545b);
        parcel.writeByte(this.f4546c ? (byte) 1 : (byte) 0);
    }

    protected h(Parcel parcel) {
        this.f4545b = parcel.readString();
        this.f4546c = parcel.readByte() != 0;
    }
}
