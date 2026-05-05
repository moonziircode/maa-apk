package com.google.android.libraries.places.api.model;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
abstract class zzw extends TimeOfWeek {
    private final DayOfWeek zza;
    private final LocalTime zzb;

    zzw(DayOfWeek dayOfWeek, LocalTime localTime) {
        Objects.requireNonNull(dayOfWeek, "Null day");
        this.zza = dayOfWeek;
        Objects.requireNonNull(localTime, "Null time");
        this.zzb = localTime;
    }

    @Override // com.google.android.libraries.places.api.model.TimeOfWeek
    public DayOfWeek getDay() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.api.model.TimeOfWeek
    public LocalTime getTime() {
        return this.zzb;
    }

    public String toString() {
        String strValueOf = String.valueOf(this.zza);
        String strValueOf2 = String.valueOf(this.zzb);
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 23 + String.valueOf(strValueOf2).length());
        sb.append("TimeOfWeek{day=");
        sb.append(strValueOf);
        sb.append(", time=");
        sb.append(strValueOf2);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof TimeOfWeek) {
            TimeOfWeek timeOfWeek = (TimeOfWeek) obj;
            if (this.zza.equals(timeOfWeek.getDay()) && this.zzb.equals(timeOfWeek.getTime())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.zza.hashCode() ^ 1000003) * 1000003) ^ this.zzb.hashCode();
    }
}
