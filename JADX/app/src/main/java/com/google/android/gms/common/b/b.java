package com.google.android.gms.common.b;

import android.os.PowerManager;
import android.os.Process;
import android.text.TextUtils;
import com.karumi.dexter.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class b {
    public static String a(PowerManager.WakeLock wakeLock, String str) {
        String strValueOf = String.valueOf(String.valueOf((((long) Process.myPid()) << 32) | ((long) System.identityHashCode(wakeLock))));
        if (TextUtils.isEmpty(str)) {
            str = BuildConfig.FLAVOR;
        }
        String strValueOf2 = String.valueOf(str);
        return strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf);
    }
}
