package com.google.firebase.perf.metrics;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes2.dex */
public class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new Parcelable.Creator<a>() { // from class: com.google.firebase.perf.metrics.a.1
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
    private final String f10497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicLong f10498b;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public a(String str) {
        this.f10497a = str;
        this.f10498b = new AtomicLong(0L);
    }

    private a(Parcel parcel) {
        this.f10497a = parcel.readString();
        this.f10498b = new AtomicLong(parcel.readLong());
    }

    public void a(long j) {
        this.f10498b.addAndGet(j);
    }

    String a() {
        return this.f10497a;
    }

    long b() {
        return this.f10498b.get();
    }

    void b(long j) {
        this.f10498b.set(j);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f10497a);
        parcel.writeLong(this.f10498b.get());
    }
}
