package androidx.fragment.app;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
final class p implements Parcelable {
    public static final Parcelable.Creator<p> CREATOR = new Parcelable.Creator<p>() { // from class: androidx.fragment.app.p.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public p createFromParcel(Parcel parcel) {
            return new p(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public p[] newArray(int i) {
            return new p[i];
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ArrayList<v> f2475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    ArrayList<String> f2476b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    b[] f2477c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f2478d;
    String e;
    ArrayList<String> f;
    ArrayList<Bundle> g;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public p() {
        this.e = null;
        this.f = new ArrayList<>();
        this.g = new ArrayList<>();
    }

    public p(Parcel parcel) {
        this.e = null;
        this.f = new ArrayList<>();
        this.g = new ArrayList<>();
        this.f2475a = parcel.createTypedArrayList(v.CREATOR);
        this.f2476b = parcel.createStringArrayList();
        this.f2477c = (b[]) parcel.createTypedArray(b.CREATOR);
        this.f2478d = parcel.readInt();
        this.e = parcel.readString();
        this.f = parcel.createStringArrayList();
        this.g = parcel.createTypedArrayList(Bundle.CREATOR);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.f2475a);
        parcel.writeStringList(this.f2476b);
        parcel.writeTypedArray(this.f2477c, i);
        parcel.writeInt(this.f2478d);
        parcel.writeString(this.e);
        parcel.writeStringList(this.f);
        parcel.writeTypedList(this.g);
    }
}
