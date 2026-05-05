package com.google.android.libraries.places.api.model;

import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public abstract class TimeOfWeek implements Parcelable {
    public abstract DayOfWeek getDay();

    public abstract LocalTime getTime();

    public static TimeOfWeek newInstance(DayOfWeek dayOfWeek, LocalTime localTime) {
        return new zzax(dayOfWeek, localTime);
    }
}
