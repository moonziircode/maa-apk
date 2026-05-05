package com.google.android.libraries.places.internal;

import android.graphics.Color;

/* JADX INFO: loaded from: classes.dex */
public final class zzfe {
    public static int zza(int i, int i2, int i3) {
        double dZza = zza(i);
        double dZza2 = zza(zza(i2), dZza);
        return (dZza2 <= 3.0d && dZza2 <= zza(zza(i3), dZza)) ? i3 : i2;
    }

    private static double zza(double d2, double d3) {
        return Math.round(((Math.max(d2, d3) + 0.05d) / (Math.min(d2, d3) + 0.05d)) * 100.0d) / 100.0d;
    }

    private static double zza(int i) {
        return (zza(((double) Color.red(i)) / 255.0d) * 0.2126d) + (zza(((double) Color.green(i)) / 255.0d) * 0.7152d) + (zza(((double) Color.blue(i)) / 255.0d) * 0.0722d);
    }

    private static double zza(double d2) {
        return d2 <= 0.03928d ? d2 / 12.92d : Math.pow((d2 + 0.055d) / 1.055d, 2.4d);
    }
}
