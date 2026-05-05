package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.internal.zzrb;

/* JADX INFO: loaded from: classes.dex */
final class zzsc implements zztc {
    private static final zzsj zzb = new zzsb();
    private final zzsj zza;

    public zzsc() {
        this(new zzse(zzrc.zza(), zza()));
    }

    private zzsc(zzsj zzsjVar) {
        this.zza = (zzsj) zzrd.zza(zzsjVar, "messageInfoFactory");
    }

    @Override // com.google.android.libraries.places.internal.zztc
    public final <T> zzsz<T> zza(Class<T> cls) {
        zztb.zza((Class<?>) cls);
        zzsk zzskVarZzb = this.zza.zzb(cls);
        if (zzskVarZzb.zzb()) {
            if (zzrb.class.isAssignableFrom(cls)) {
                return zzsp.zza(zztb.zzc(), zzqt.zza(), zzskVarZzb.zzc());
            }
            return zzsp.zza(zztb.zza(), zzqt.zzb(), zzskVarZzb.zzc());
        }
        if (zzrb.class.isAssignableFrom(cls)) {
            if (zza(zzskVarZzb)) {
                return zzsq.zza(cls, zzskVarZzb, zzst.zzb(), zzrv.zzb(), zztb.zzc(), zzqt.zza(), zzsh.zzb());
            }
            return zzsq.zza(cls, zzskVarZzb, zzst.zzb(), zzrv.zzb(), zztb.zzc(), null, zzsh.zzb());
        }
        if (zza(zzskVarZzb)) {
            return zzsq.zza(cls, zzskVarZzb, zzst.zza(), zzrv.zza(), zztb.zza(), zzqt.zzb(), zzsh.zza());
        }
        return zzsq.zza(cls, zzskVarZzb, zzst.zza(), zzrv.zza(), zztb.zzb(), null, zzsh.zza());
    }

    private static boolean zza(zzsk zzskVar) {
        return zzskVar.zza() == zzrb.zzc.zzh;
    }

    private static zzsj zza() {
        try {
            return (zzsj) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            return zzb;
        }
    }
}
