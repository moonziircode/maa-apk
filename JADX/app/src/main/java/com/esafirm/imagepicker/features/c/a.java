package com.esafirm.imagepicker.features.c;

import android.os.Parcel;
import android.os.Parcelable;
import com.esafirm.imagepicker.features.h;
import com.esafirm.imagepicker.features.j;

/* JADX INFO: loaded from: classes.dex */
public class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new Parcelable.Creator<a>() { // from class: com.esafirm.imagepicker.features.c.a.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a createFromParcel(Parcel parcel) {
            return new a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a[] newArray(int i) {
            return new a[i];
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private h f4517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private j f4518b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f4519c;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public j p() {
        return this.f4518b;
    }

    public h q() {
        return this.f4517a;
    }

    public void a(h hVar) {
        this.f4517a = hVar;
    }

    public void a(j jVar) {
        this.f4518b = jVar;
    }

    public boolean r() {
        return this.f4519c;
    }

    public void c(boolean z) {
        this.f4519c = z;
    }

    public a() {
        this.f4519c = true;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f4517a, i);
        j jVar = this.f4518b;
        parcel.writeInt(jVar == null ? -1 : jVar.ordinal());
        parcel.writeByte(this.f4519c ? (byte) 1 : (byte) 0);
    }

    protected a(Parcel parcel) {
        this.f4519c = true;
        this.f4517a = (h) parcel.readParcelable(h.class.getClassLoader());
        int i = parcel.readInt();
        this.f4518b = i == -1 ? null : j.values()[i];
        this.f4519c = parcel.readByte() != 0;
    }
}
