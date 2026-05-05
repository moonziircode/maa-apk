package com.google.android.libraries.places.internal;

import android.content.Context;
import android.os.Build;
import android.os.DropBoxManager;
import android.util.Log;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zzdc {
    private static DropBoxManager zza;
    private static final LinkedHashMap<Long, Integer> zzb = new zzde(16, 0.75f, true);
    private static String zzc;

    public static synchronized void zza(Context context, boolean z) {
        if (zza == null) {
            zza = (DropBoxManager) context.getApplicationContext().getSystemService("dropbox");
            zzc = "com.google.android.libraries.places";
        }
    }

    public static synchronized void zza(Throwable th) {
        long id2 = Thread.currentThread().getId();
        int iHashCode = th.hashCode();
        LinkedHashMap<Long, Integer> linkedHashMap = zzb;
        Integer num = linkedHashMap.get(Long.valueOf(id2));
        if (num == null || num.intValue() != iHashCode) {
            DropBoxManager dropBoxManager = zza;
            if (dropBoxManager != null && dropBoxManager.isTagEnabled("system_app_crash")) {
                zza.addText("system_app_crash", String.format("Package: %s v%d (%s)\n", zzc, Long.valueOf(zza("2.0.0")), "2.0.0") + String.format("Build: %s\n", Build.FINGERPRINT) + "\n" + Log.getStackTraceString(th));
                linkedHashMap.put(Long.valueOf(id2), Integer.valueOf(iHashCode));
            }
        }
    }

    private static long zza(String str) {
        List<String> listZza = zzgi.zza(zzft.zza('.')).zza(str);
        if (listZza.size() != 3) {
            return -1L;
        }
        long j = 0;
        for (int i = 0; i < listZza.size(); i++) {
            try {
                j = (j * 100) + ((long) Integer.parseInt(listZza.get(i)));
            } catch (NumberFormatException unused) {
                return -1L;
            }
        }
        return j;
    }
}
