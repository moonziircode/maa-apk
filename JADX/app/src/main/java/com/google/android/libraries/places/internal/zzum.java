package com.google.android.libraries.places.internal;

import com.karumi.dexter.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public enum zzum {
    INT(0),
    LONG(0L),
    FLOAT(Float.valueOf(0.0f)),
    DOUBLE(Double.valueOf(0.0d)),
    BOOLEAN(false),
    STRING(BuildConfig.FLAVOR),
    BYTE_STRING(zzqa.zza),
    ENUM(null),
    MESSAGE(null);

    private final Object zzj;

    zzum(Object obj) {
        this.zzj = obj;
    }
}
