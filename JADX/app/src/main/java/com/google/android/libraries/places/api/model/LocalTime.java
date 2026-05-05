package com.google.android.libraries.places.api.model;

import android.os.Parcelable;
import com.google.android.libraries.places.internal.zzgg;
import com.google.android.libraries.places.internal.zzhb;

/* JADX INFO: loaded from: classes.dex */
public abstract class LocalTime implements Parcelable, Comparable<LocalTime> {

    static abstract class zza {
        zza() {
        }

        abstract zza zza(int i);

        abstract LocalTime zza();

        abstract zza zzb(int i);
    }

    public abstract int getHours();

    public abstract int getMinutes();

    public static LocalTime newInstance(int i, int i2) {
        try {
            LocalTime localTimeZza = new zzi().zza(i).zzb(i2).zza();
            int hours = localTimeZza.getHours();
            zzgg.zza(zzhb.zza(0, 23).zzb(Integer.valueOf(hours)), "Hours must not be out-of-range: 0 to 23, but was: %s.", hours);
            int minutes = localTimeZza.getMinutes();
            zzgg.zza(zzhb.zza(0, 59).zzb(Integer.valueOf(minutes)), "Minutes must not be out-of-range: 0 to 59, but was: %s.", minutes);
            return localTimeZza;
        } catch (IllegalStateException e) {
            throw new IllegalArgumentException(e);
        }
    }

    @Override // java.lang.Comparable
    public int compareTo(LocalTime localTime) {
        int hours;
        int hours2;
        if (this == localTime) {
            return 0;
        }
        if (getHours() == localTime.getHours()) {
            hours = getMinutes();
            hours2 = localTime.getMinutes();
        } else {
            hours = getHours();
            hours2 = localTime.getHours();
        }
        return hours - hours2;
    }
}
