package com.google.android.gms.f.d;

import com.karumi.dexter.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public enum ew {
    INT(0),
    LONG(0L),
    FLOAT(Float.valueOf(0.0f)),
    DOUBLE(Double.valueOf(0.0d)),
    BOOLEAN(false),
    STRING(BuildConfig.FLAVOR),
    BYTE_STRING(ad.f5365a),
    ENUM(null),
    MESSAGE(null);

    private final Object j;

    ew(Object obj) {
        this.j = obj;
    }
}
