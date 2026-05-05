package com.google.android.material.datepicker;

import android.icu.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static AtomicReference<r> f8510a = new AtomicReference<>();

    static r a() {
        r rVar = f8510a.get();
        return rVar == null ? r.a() : rVar;
    }

    private static TimeZone e() {
        return TimeZone.getTimeZone("UTC");
    }

    private static android.icu.util.TimeZone f() {
        return android.icu.util.TimeZone.getTimeZone("UTC");
    }

    static Calendar b() {
        Calendar calendarB = a().b();
        calendarB.set(11, 0);
        calendarB.set(12, 0);
        calendarB.set(13, 0);
        calendarB.set(14, 0);
        calendarB.setTimeZone(e());
        return calendarB;
    }

    static Calendar c() {
        return a((Calendar) null);
    }

    static Calendar a(Calendar calendar) {
        Calendar calendar2 = Calendar.getInstance(e());
        if (calendar == null) {
            calendar2.clear();
        } else {
            calendar2.setTimeInMillis(calendar.getTimeInMillis());
        }
        return calendar2;
    }

    static Calendar b(Calendar calendar) {
        Calendar calendarA = a(calendar);
        Calendar calendarC = c();
        calendarC.set(calendarA.get(1), calendarA.get(2), calendarA.get(5));
        return calendarC;
    }

    static long a(long j) {
        Calendar calendarC = c();
        calendarC.setTimeInMillis(j);
        return b(calendarC).getTimeInMillis();
    }

    private static DateFormat a(String str, Locale locale) {
        DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton(str, locale);
        instanceForSkeleton.setTimeZone(f());
        return instanceForSkeleton;
    }

    private static java.text.DateFormat a(int i, Locale locale) {
        java.text.DateFormat dateInstance = java.text.DateFormat.getDateInstance(i, locale);
        dateInstance.setTimeZone(e());
        return dateInstance;
    }

    private static SimpleDateFormat b(String str, Locale locale) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, locale);
        simpleDateFormat.setTimeZone(e());
        return simpleDateFormat;
    }

    static DateFormat a(Locale locale) {
        return a("MMMEd", locale);
    }

    static DateFormat b(Locale locale) {
        return a("yMMMEd", locale);
    }

    static java.text.DateFormat c(Locale locale) {
        return a(0, locale);
    }

    static SimpleDateFormat d() {
        return d(Locale.getDefault());
    }

    private static SimpleDateFormat d(Locale locale) {
        return b("LLLL, yyyy", locale);
    }
}
