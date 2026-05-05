package com.google.android.libraries.places.internal;

import android.location.Location;
import android.text.TextUtils;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.libraries.places.api.model.LocationBias;
import com.google.android.libraries.places.api.model.LocationRestriction;
import com.google.android.libraries.places.api.model.RectangularBounds;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class zzca {
    private static final zzha<zzp, String> zza = new zzgz().zza(zzp.NONE, "NONE").zza(zzp.PSK, "WPA_PSK").zza(zzp.EAP, "WPA_EAP").zza(zzp.OTHER, "SECURED_NONE").zza();

    public static String zza(zzgv<zzq> zzgvVar) {
        ArrayList arrayList = new ArrayList(zzgvVar.size());
        zzgv<zzq> zzgvVar2 = zzgvVar;
        int size = zzgvVar2.size();
        int i = 0;
        while (i < size) {
            zzq zzqVar = zzgvVar2.get(i);
            i++;
            zzq zzqVar2 = zzqVar;
            zzha zzhaVarZza = new zzgz().zza("mac", zzqVar2.zza()).zza("strength_dbm", Integer.valueOf(zzqVar2.zzb())).zza("wifi_auth_type", zza.get(zzqVar2.zzc())).zza("is_connected", Boolean.valueOf(zzqVar2.zzd())).zza("frequency_mhz", Integer.valueOf(zzqVar2.zze())).zza();
            arrayList.add(zzfz.zza(",").zzb("=").zza(new StringBuilder(), zzhaVarZza.entrySet().iterator()).toString());
        }
        return zzfz.zza("|").zza().zza((Iterable<?>) arrayList);
    }

    public static Integer zza(Location location) {
        if (location == null) {
            return null;
        }
        float accuracy = location.getAccuracy();
        if (!location.hasAccuracy() || accuracy <= 0.0f) {
            return null;
        }
        return Integer.valueOf(Math.round(accuracy * 100.0f));
    }

    public static String zzb(Location location) {
        if (location == null) {
            return null;
        }
        return String.format(Locale.US, "%.15f,%.15f", Double.valueOf(location.getLatitude()), Double.valueOf(location.getLongitude()));
    }

    public static String zza(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String strValueOf = String.valueOf(str);
        return strValueOf.length() != 0 ? "country:".concat(strValueOf) : new String("country:");
    }

    public static String zza(LocationBias locationBias) {
        if (locationBias == null) {
            return null;
        }
        if (locationBias instanceof RectangularBounds) {
            return zza((RectangularBounds) locationBias);
        }
        throw new AssertionError("Unknown LocationBias type.");
    }

    public static String zza(LocationRestriction locationRestriction) {
        if (locationRestriction == null) {
            return null;
        }
        if (locationRestriction instanceof RectangularBounds) {
            return zza((RectangularBounds) locationRestriction);
        }
        throw new AssertionError("Unknown LocationRestriction type.");
    }

    private static String zza(RectangularBounds rectangularBounds) {
        LatLng southwest = rectangularBounds.getSouthwest();
        double d2 = southwest.f7549a;
        double d3 = southwest.f7550b;
        LatLng northeast = rectangularBounds.getNortheast();
        return String.format(Locale.US, "rectangle:%.15f,%.15f|%.15f,%.15f", Double.valueOf(d2), Double.valueOf(d3), Double.valueOf(northeast.f7549a), Double.valueOf(northeast.f7550b));
    }
}
