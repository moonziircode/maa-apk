package com.google.android.libraries.places.internal;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class zzrl extends IOException {
    private zzsm zza;

    public zzrl(String str) {
        super(str);
        this.zza = null;
    }

    static zzro zza() {
        return new zzro("Protocol message tag had invalid wire type.");
    }
}
