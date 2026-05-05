package com.google.android.material.datepicker;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new Parcelable.Creator<a>() { // from class: com.google.android.material.datepicker.a.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a createFromParcel(Parcel parcel) {
            return new a((l) parcel.readParcelable(l.class.getClassLoader()), (l) parcel.readParcelable(l.class.getClassLoader()), (l) parcel.readParcelable(l.class.getClassLoader()), (b) parcel.readParcelable(b.class.getClassLoader()));
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a[] newArray(int i) {
            return new a[i];
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f8434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l f8435b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l f8436c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f8437d;
    private final int e;
    private final int f;

    public interface b extends Parcelable {
        boolean a(long j);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    private a(l lVar, l lVar2, l lVar3, b bVar) {
        this.f8434a = lVar;
        this.f8435b = lVar2;
        this.f8436c = lVar3;
        this.f8437d = bVar;
        if (lVar.compareTo(lVar3) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if (lVar3.compareTo(lVar2) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        this.f = lVar.b(lVar2) + 1;
        this.e = (lVar2.f8492b - lVar.f8492b) + 1;
    }

    public b a() {
        return this.f8437d;
    }

    l b() {
        return this.f8434a;
    }

    l c() {
        return this.f8435b;
    }

    l d() {
        return this.f8436c;
    }

    int e() {
        return this.f;
    }

    int f() {
        return this.e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f8434a.equals(aVar.f8434a) && this.f8435b.equals(aVar.f8435b) && this.f8436c.equals(aVar.f8436c) && this.f8437d.equals(aVar.f8437d);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f8434a, this.f8435b, this.f8436c, this.f8437d});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f8434a, 0);
        parcel.writeParcelable(this.f8435b, 0);
        parcel.writeParcelable(this.f8436c, 0);
        parcel.writeParcelable(this.f8437d, 0);
    }

    l a(l lVar) {
        if (lVar.compareTo(this.f8434a) < 0) {
            return this.f8434a;
        }
        return lVar.compareTo(this.f8435b) > 0 ? this.f8435b : lVar;
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.a$a, reason: collision with other inner class name */
    public static final class C0182a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final long f8438a = s.a(l.a(1900, 0).e);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final long f8439b = s.a(l.a(2100, 11).e);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f8440c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f8441d;
        private Long e;
        private b f;

        public C0182a() {
            this.f8440c = f8438a;
            this.f8441d = f8439b;
            this.f = f.b(Long.MIN_VALUE);
        }

        C0182a(a aVar) {
            this.f8440c = f8438a;
            this.f8441d = f8439b;
            this.f = f.b(Long.MIN_VALUE);
            this.f8440c = aVar.f8434a.e;
            this.f8441d = aVar.f8435b.e;
            this.e = Long.valueOf(aVar.f8436c.e);
            this.f = aVar.f8437d;
        }

        public C0182a a(long j) {
            this.e = Long.valueOf(j);
            return this;
        }

        public a a() {
            if (this.e == null) {
                long jG = i.g();
                long j = this.f8440c;
                if (j > jG || jG > this.f8441d) {
                    jG = j;
                }
                this.e = Long.valueOf(jG);
            }
            Bundle bundle = new Bundle();
            bundle.putParcelable("DEEP_COPY_VALIDATOR_KEY", this.f);
            return new a(l.a(this.f8440c), l.a(this.f8441d), l.a(this.e.longValue()), (b) bundle.getParcelable("DEEP_COPY_VALIDATOR_KEY"));
        }
    }
}
