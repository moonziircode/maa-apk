package com.google.android.libraries.places.internal;

import android.net.wifi.WifiManager;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class zzs {
    private static final long zza = TimeUnit.MINUTES.toMicros(1);
    private final WifiManager zzb;
    private final zzb zzc;

    zzs(WifiManager wifiManager, zzb zzbVar) {
        this.zzb = wifiManager;
        this.zzc = zzbVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.google.android.libraries.places.internal.zzgv<com.google.android.libraries.places.internal.zzq> zza() {
        /*
            r12 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 17
            if (r0 >= r1) goto Lb
            com.google.android.libraries.places.internal.zzgv r0 = com.google.android.libraries.places.internal.zzgv.zza()
            return r0
        Lb:
            android.net.wifi.WifiManager r0 = r12.zzb
            if (r0 == 0) goto La9
            boolean r0 = r0.isWifiEnabled()
            if (r0 != 0) goto L17
            goto La9
        L17:
            android.net.wifi.WifiManager r0 = r12.zzb
            java.util.List r0 = r0.getScanResults()
            if (r0 != 0) goto L24
            com.google.android.libraries.places.internal.zzgv r0 = com.google.android.libraries.places.internal.zzgv.zza()
            return r0
        L24:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            android.net.wifi.WifiManager r3 = r12.zzb
            android.net.wifi.WifiInfo r3 = r3.getConnectionInfo()
            java.util.Iterator r0 = r0.iterator()
        L33:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto La4
            java.lang.Object r4 = r0.next()
            android.net.wifi.ScanResult r4 = (android.net.wifi.ScanResult) r4
            int r5 = android.os.Build.VERSION.SDK_INT
            r6 = 1
            r7 = 0
            if (r5 < r1) goto L98
            if (r4 == 0) goto L98
            java.lang.String r5 = r4.SSID
            boolean r5 = android.text.TextUtils.isEmpty(r5)
            if (r5 == 0) goto L50
            goto L98
        L50:
            r8 = 1000(0x3e8, double:4.94E-321)
            com.google.android.libraries.places.internal.zzb r5 = r12.zzc
            long r10 = r5.zza()
            long r10 = r10 * r8
            long r8 = r4.timestamp
            long r10 = r10 - r8
            long r8 = com.google.android.libraries.places.internal.zzs.zza
            int r5 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r5 <= 0) goto L65
            r5 = 1
            goto L66
        L65:
            r5 = 0
        L66:
            java.lang.String r8 = r4.SSID
            if (r8 == 0) goto L90
            r9 = 95
            int r9 = r8.indexOf(r9)
            if (r9 < 0) goto L8a
            java.util.Locale r9 = java.util.Locale.ENGLISH
            java.lang.String r8 = r8.toLowerCase(r9)
            java.lang.String r9 = "_nomap"
            boolean r9 = r8.contains(r9)
            if (r9 != 0) goto L88
            java.lang.String r9 = "_optout"
            boolean r8 = r8.contains(r9)
            if (r8 == 0) goto L8a
        L88:
            r8 = 1
            goto L8b
        L8a:
            r8 = 0
        L8b:
            if (r5 != 0) goto L98
            if (r8 != 0) goto L98
            goto L99
        L90:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Null SSID."
            r0.<init>(r1)
            throw r0
        L98:
            r6 = 0
        L99:
            if (r6 == 0) goto L33
            com.google.android.libraries.places.internal.zzq r5 = new com.google.android.libraries.places.internal.zzq
            r5.<init>(r3, r4)
            r2.add(r5)
            goto L33
        La4:
            com.google.android.libraries.places.internal.zzgv r0 = com.google.android.libraries.places.internal.zzgv.zza(r2)
            return r0
        La9:
            com.google.android.libraries.places.internal.zzgv r0 = com.google.android.libraries.places.internal.zzgv.zza()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.places.internal.zzs.zza():com.google.android.libraries.places.internal.zzgv");
    }
}
