package com.google.android.libraries.places.api.model;

import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.libraries.places.internal.zzgg;
import com.google.android.libraries.places.internal.zzgv;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class OpeningHours implements Parcelable {

    public static abstract class Builder {
        public abstract Builder setPeriods(List<Period> list);

        public abstract Builder setWeekdayText(List<String> list);

        abstract OpeningHours zza();

        public OpeningHours build() {
            OpeningHours openingHoursZza = zza();
            Iterator<String> it = openingHoursZza.getWeekdayText().iterator();
            while (it.hasNext()) {
                zzgg.zzb(!TextUtils.isEmpty(it.next()), "WeekdayText must not contain null or empty values.");
            }
            setPeriods(zzgv.zza(openingHoursZza.getPeriods()));
            setWeekdayText(zzgv.zza(openingHoursZza.getWeekdayText()));
            return zza();
        }
    }

    public abstract List<Period> getPeriods();

    public abstract List<String> getWeekdayText();

    public static Builder builder() {
        return new zzk().setPeriods(new ArrayList()).setWeekdayText(new ArrayList());
    }
}
