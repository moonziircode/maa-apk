package androidx.activity.result;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new Parcelable.Creator<a>() { // from class: androidx.activity.result.a.1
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
    private final int f127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Intent f128b;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public a(int i, Intent intent) {
        this.f127a = i;
        this.f128b = intent;
    }

    a(Parcel parcel) {
        this.f127a = parcel.readInt();
        this.f128b = parcel.readInt() == 0 ? null : (Intent) Intent.CREATOR.createFromParcel(parcel);
    }

    public int a() {
        return this.f127a;
    }

    public Intent b() {
        return this.f128b;
    }

    public String toString() {
        return "ActivityResult{resultCode=" + a(this.f127a) + ", data=" + this.f128b + '}';
    }

    public static String a(int i) {
        return i != -1 ? i != 0 ? String.valueOf(i) : "RESULT_CANCELED" : "RESULT_OK";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f127a);
        parcel.writeInt(this.f128b == null ? 0 : 1);
        Intent intent = this.f128b;
        if (intent != null) {
            intent.writeToParcel(parcel, i);
        }
    }
}
