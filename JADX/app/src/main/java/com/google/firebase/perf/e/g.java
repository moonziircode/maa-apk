package com.google.firebase.perf.e;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class g implements Parcelable {
    public static final Parcelable.Creator<g> CREATOR = new Parcelable.Creator<g>() { // from class: com.google.firebase.perf.e.g.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public g createFromParcel(Parcel parcel) {
            return new g(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public g[] newArray(int i) {
            return new g[i];
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f10443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f10444b;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public g() {
        this.f10443a = TimeUnit.MILLISECONDS.toMicros(System.currentTimeMillis());
        this.f10444b = System.nanoTime();
    }

    public g(long j) {
        this.f10443a = j;
        this.f10444b = TimeUnit.MICROSECONDS.toNanos(j);
    }

    private g(Parcel parcel) {
        this.f10443a = parcel.readLong();
        this.f10444b = parcel.readLong();
    }

    public void a() {
        this.f10443a = TimeUnit.MILLISECONDS.toMicros(System.currentTimeMillis());
        this.f10444b = System.nanoTime();
    }

    public long b() {
        return this.f10443a;
    }

    public long c() {
        return TimeUnit.NANOSECONDS.toMicros(System.nanoTime() - this.f10444b);
    }

    public long a(g gVar) {
        return TimeUnit.NANOSECONDS.toMicros(gVar.f10444b - this.f10444b);
    }

    public long d() {
        return this.f10443a + c();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f10443a);
        parcel.writeLong(this.f10444b);
    }
}
