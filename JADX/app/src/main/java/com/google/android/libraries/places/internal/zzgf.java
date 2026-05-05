package com.google.android.libraries.places.internal;

import com.karumi.dexter.BuildConfig;
import java.util.logging.Logger;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
final class zzgf {
    private static final Logger zza = Logger.getLogger(zzgf.class.getName());
    private static final zzgc zzb = new zza();

    static final class zza {
        private zza() {
        }
    }

    private zzgf() {
    }

    static String zza(@NullableDecl String str) {
        return str == null ? BuildConfig.FLAVOR : str;
    }
}
