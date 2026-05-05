package androidx.fragment.app;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
final class v implements Parcelable {
    public static final Parcelable.Creator<v> CREATOR = new Parcelable.Creator<v>() { // from class: androidx.fragment.app.v.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public v createFromParcel(Parcel parcel) {
            return new v(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public v[] newArray(int i) {
            return new v[i];
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f2484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f2485b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f2486c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f2487d;
    final int e;
    final String f;
    final boolean g;
    final boolean h;
    final boolean i;
    final Bundle j;
    final boolean k;
    final int l;
    Bundle m;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    v(e eVar) {
        this.f2484a = eVar.getClass().getName();
        this.f2485b = eVar.mWho;
        this.f2486c = eVar.mFromLayout;
        this.f2487d = eVar.mFragmentId;
        this.e = eVar.mContainerId;
        this.f = eVar.mTag;
        this.g = eVar.mRetainInstance;
        this.h = eVar.mRemoving;
        this.i = eVar.mDetached;
        this.j = eVar.mArguments;
        this.k = eVar.mHidden;
        this.l = eVar.mMaxState.ordinal();
    }

    v(Parcel parcel) {
        this.f2484a = parcel.readString();
        this.f2485b = parcel.readString();
        this.f2486c = parcel.readInt() != 0;
        this.f2487d = parcel.readInt();
        this.e = parcel.readInt();
        this.f = parcel.readString();
        this.g = parcel.readInt() != 0;
        this.h = parcel.readInt() != 0;
        this.i = parcel.readInt() != 0;
        this.j = parcel.readBundle();
        this.k = parcel.readInt() != 0;
        this.m = parcel.readBundle();
        this.l = parcel.readInt();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentState{");
        sb.append(this.f2484a);
        sb.append(" (");
        sb.append(this.f2485b);
        sb.append(")}:");
        if (this.f2486c) {
            sb.append(" fromLayout");
        }
        if (this.e != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.e));
        }
        String str = this.f;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(this.f);
        }
        if (this.g) {
            sb.append(" retainInstance");
        }
        if (this.h) {
            sb.append(" removing");
        }
        if (this.i) {
            sb.append(" detached");
        }
        if (this.k) {
            sb.append(" hidden");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f2484a);
        parcel.writeString(this.f2485b);
        parcel.writeInt(this.f2486c ? 1 : 0);
        parcel.writeInt(this.f2487d);
        parcel.writeInt(this.e);
        parcel.writeString(this.f);
        parcel.writeInt(this.g ? 1 : 0);
        parcel.writeInt(this.h ? 1 : 0);
        parcel.writeInt(this.i ? 1 : 0);
        parcel.writeBundle(this.j);
        parcel.writeInt(this.k ? 1 : 0);
        parcel.writeBundle(this.m);
        parcel.writeInt(this.l);
    }
}
