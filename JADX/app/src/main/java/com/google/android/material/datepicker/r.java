package com.google.android.material.datepicker;

import java.util.Calendar;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes.dex */
class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final r f8507a = new r(null, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Long f8508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final TimeZone f8509c;

    private r(Long l, TimeZone timeZone) {
        this.f8508b = l;
        this.f8509c = timeZone;
    }

    static r a() {
        return f8507a;
    }

    Calendar b() {
        return a(this.f8509c);
    }

    Calendar a(TimeZone timeZone) {
        Calendar calendar = timeZone == null ? Calendar.getInstance() : Calendar.getInstance(timeZone);
        Long l = this.f8508b;
        if (l != null) {
            calendar.setTimeInMillis(l.longValue());
        }
        return calendar;
    }
}
