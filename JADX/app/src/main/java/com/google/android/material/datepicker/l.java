package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;

/* JADX INFO: loaded from: classes.dex */
final class l implements Parcelable, Comparable<l> {
    public static final Parcelable.Creator<l> CREATOR = new Parcelable.Creator<l>() { // from class: com.google.android.material.datepicker.l.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public l createFromParcel(Parcel parcel) {
            return l.a(parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public l[] newArray(int i) {
            return new l[i];
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f8491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f8492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f8493c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f8494d;
    final long e;
    private final Calendar f;
    private final String g;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    private l(Calendar calendar) {
        calendar.set(5, 1);
        Calendar calendarB = s.b(calendar);
        this.f = calendarB;
        this.f8491a = calendarB.get(2);
        this.f8492b = calendarB.get(1);
        this.f8493c = calendarB.getMaximum(7);
        this.f8494d = calendarB.getActualMaximum(5);
        this.g = s.d().format(calendarB.getTime());
        this.e = calendarB.getTimeInMillis();
    }

    static l a(long j) {
        Calendar calendarC = s.c();
        calendarC.setTimeInMillis(j);
        return new l(calendarC);
    }

    static l a(int i, int i2) {
        Calendar calendarC = s.c();
        calendarC.set(1, i);
        calendarC.set(2, i2);
        return new l(calendarC);
    }

    static l a() {
        return new l(s.b());
    }

    int b() {
        int firstDayOfWeek = this.f.get(7) - this.f.getFirstDayOfWeek();
        return firstDayOfWeek < 0 ? firstDayOfWeek + this.f8493c : firstDayOfWeek;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f8491a == lVar.f8491a && this.f8492b == lVar.f8492b;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f8491a), Integer.valueOf(this.f8492b)});
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(l lVar) {
        return this.f.compareTo(lVar.f);
    }

    int b(l lVar) {
        if (this.f instanceof GregorianCalendar) {
            return ((lVar.f8492b - this.f8492b) * 12) + (lVar.f8491a - this.f8491a);
        }
        throw new IllegalArgumentException("Only Gregorian calendars are supported.");
    }

    long c() {
        return this.f.getTimeInMillis();
    }

    long a(int i) {
        Calendar calendarB = s.b(this.f);
        calendarB.set(5, i);
        return calendarB.getTimeInMillis();
    }

    l b(int i) {
        Calendar calendarB = s.b(this.f);
        calendarB.add(2, i);
        return new l(calendarB);
    }

    String d() {
        return this.g;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f8492b);
        parcel.writeInt(this.f8491a);
    }
}
