package android.support.v4.a;

import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.a.a;

/* JADX INFO: loaded from: classes.dex */
public class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new Parcelable.Creator<b>() { // from class: android.support.v4.a.b.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b createFromParcel(Parcel parcel) {
            return new b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b[] newArray(int i) {
            return new b[i];
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final boolean f13a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Handler f14b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    android.support.v4.a.a f15c;

    protected void a(int i, Bundle bundle) {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: android.support.v4.a.b$b, reason: collision with other inner class name */
    class RunnableC0002b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f17a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Bundle f18b;

        RunnableC0002b(int i, Bundle bundle) {
            this.f17a = i;
            this.f18b = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.a(this.f17a, this.f18b);
        }
    }

    class a extends a.AbstractBinderC0000a {
        a() {
        }

        @Override // android.support.v4.a.a
        public void a(int i, Bundle bundle) {
            if (b.this.f14b != null) {
                b.this.f14b.post(b.this.new RunnableC0002b(i, bundle));
            } else {
                b.this.a(i, bundle);
            }
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            if (this.f15c == null) {
                this.f15c = new a();
            }
            parcel.writeStrongBinder(this.f15c.asBinder());
        }
    }

    b(Parcel parcel) {
        this.f15c = a.AbstractBinderC0000a.a(parcel.readStrongBinder());
    }
}
