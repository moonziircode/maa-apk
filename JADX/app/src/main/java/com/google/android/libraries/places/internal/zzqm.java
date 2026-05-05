package com.google.android.libraries.places.internal;

import com.google.crypto.tink.shaded.protobuf.Reader;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzqm {
    private int zza;
    private int zzb;
    private boolean zzc;

    static zzqm zza(byte[] bArr, int i, int i2, boolean z) {
        zzqo zzqoVar = new zzqo(bArr, 0, i2, false);
        try {
            zzqoVar.zza(i2);
            return zzqoVar;
        } catch (zzrl e) {
            throw new IllegalArgumentException(e);
        }
    }

    public abstract int zza();

    public abstract int zza(int i) throws zzrl;

    private zzqm() {
        this.zza = 100;
        this.zzb = Reader.READ_DONE;
        this.zzc = false;
    }
}
