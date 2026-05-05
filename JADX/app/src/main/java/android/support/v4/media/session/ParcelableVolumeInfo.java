package android.support.v4.media.session;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class ParcelableVolumeInfo implements Parcelable {
    public static final Parcelable.Creator<ParcelableVolumeInfo> CREATOR = new Parcelable.Creator<ParcelableVolumeInfo>() { // from class: android.support.v4.media.session.ParcelableVolumeInfo.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ParcelableVolumeInfo createFromParcel(Parcel parcel) {
            return new ParcelableVolumeInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ParcelableVolumeInfo[] newArray(int i) {
            return new ParcelableVolumeInfo[i];
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f63a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f64b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f65c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f66d;
    public int e;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ParcelableVolumeInfo(Parcel parcel) {
        this.f63a = parcel.readInt();
        this.f65c = parcel.readInt();
        this.f66d = parcel.readInt();
        this.e = parcel.readInt();
        this.f64b = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f63a);
        parcel.writeInt(this.f65c);
        parcel.writeInt(this.f66d);
        parcel.writeInt(this.e);
        parcel.writeInt(this.f64b);
    }
}
