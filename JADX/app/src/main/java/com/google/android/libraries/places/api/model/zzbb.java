package com.google.android.libraries.places.api.model;

import android.util.Log;
import com.google.android.libraries.places.internal.zzgz;
import com.google.android.libraries.places.internal.zzha;
import com.google.android.libraries.places.internal.zzhb;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
final class zzbb {
    private static final zzha<Integer, DayOfWeek> zza = new zzgz().zza(1, DayOfWeek.SUNDAY).zza(2, DayOfWeek.MONDAY).zza(3, DayOfWeek.TUESDAY).zza(4, DayOfWeek.WEDNESDAY).zza(5, DayOfWeek.THURSDAY).zza(6, DayOfWeek.FRIDAY).zza(7, DayOfWeek.SATURDAY).zza();
    private static final LocalTime zzb = LocalTime.newInstance(23, 59);

    static Boolean zza(Place place, long j) {
        TimeZone timeZone;
        if (place.getOpeningHours() == null || place.getUtcOffsetMinutes() == null) {
            return null;
        }
        List<Period> periods = place.getOpeningHours().getPeriods();
        if (periods.isEmpty()) {
            return false;
        }
        if (periods.size() == 1 && periods.get(0).getClose() == null && periods.get(0).getOpen().getDay() == DayOfWeek.SUNDAY && periods.get(0).getOpen().getTime().getHours() == 0 && periods.get(0).getOpen().getTime().getMinutes() == 0) {
            return true;
        }
        for (Period period : periods) {
            if (period.getOpen() == null || period.getClose() == null) {
                return null;
            }
        }
        int iIntValue = place.getUtcOffsetMinutes().intValue();
        String[] availableIDs = TimeZone.getAvailableIDs((int) TimeUnit.MINUTES.toMillis(iIntValue));
        if (availableIDs == null || availableIDs.length <= 0) {
            Log.w("Places", String.format("Cannot find timezone that associates with utcOffsetMinutes %d from Place object.", Integer.valueOf(iIntValue)));
            timeZone = null;
        } else {
            timeZone = TimeZone.getTimeZone(availableIDs[0]);
        }
        if (timeZone == null) {
            return null;
        }
        Calendar calendar = Calendar.getInstance(timeZone);
        calendar.setTimeInMillis(j);
        DayOfWeek dayOfWeek = zza.get(Integer.valueOf(calendar.get(7)));
        LocalTime localTimeNewInstance = LocalTime.newInstance(calendar.get(11), calendar.get(12));
        EnumMap enumMap = new EnumMap(DayOfWeek.class);
        if (!periods.isEmpty()) {
            Period periodBuild = periods.get(0);
            int i = 0;
            while (periodBuild != null) {
                TimeOfWeek open = periodBuild.getOpen();
                TimeOfWeek close = periodBuild.getClose();
                DayOfWeek day = open.getDay();
                LocalTime time = open.getTime();
                if (open.getDay() != close.getDay()) {
                    LocalTime localTime = zzb;
                    List list = (List) zza(enumMap, day, new ArrayList());
                    list.add(zzhb.zza(time, localTime));
                    enumMap.put(day, list);
                    periodBuild = Period.builder().setOpen(TimeOfWeek.newInstance(DayOfWeek.values()[(day.ordinal() + 1) % 7], LocalTime.newInstance(0, 0))).setClose(periodBuild.getClose()).build();
                } else {
                    LocalTime time2 = close.getTime();
                    List list2 = (List) zza(enumMap, day, new ArrayList());
                    list2.add(zzhb.zzb(time, time2));
                    enumMap.put(day, list2);
                    i++;
                    periodBuild = i >= periods.size() ? null : periods.get(i);
                }
            }
        }
        List list3 = (List) enumMap.get(dayOfWeek);
        if (list3 == null) {
            return false;
        }
        Iterator it = list3.iterator();
        while (it.hasNext()) {
            if (((zzhb) it.next()).zzb(localTimeNewInstance)) {
                return true;
            }
        }
        return false;
    }

    private static <K, V> V zza(Map<K, V> map, K k, V v) {
        return map.containsKey(k) ? map.get(k) : v;
    }
}
