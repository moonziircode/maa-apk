package com.google.android.libraries.places.internal;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes.dex */
final class zzsy {
    private static final zzsy zza = new zzsy();
    private final ConcurrentMap<Class<?>, zzsz<?>> zzc = new ConcurrentHashMap();
    private final zztc zzb = new zzsc();

    public static zzsy zza() {
        return zza;
    }

    public final <T> zzsz<T> zza(Class<T> cls) {
        zzrd.zza(cls, "messageType");
        zzsz<T> zzszVar = (zzsz) this.zzc.get(cls);
        if (zzszVar != null) {
            return zzszVar;
        }
        zzsz<T> zzszVarZza = this.zzb.zza(cls);
        zzrd.zza(cls, "messageType");
        zzrd.zza(zzszVarZza, "schema");
        zzsz<T> zzszVar2 = (zzsz) this.zzc.putIfAbsent(cls, zzszVarZza);
        return zzszVar2 != null ? zzszVar2 : zzszVarZza;
    }

    public final <T> zzsz<T> zza(T t) {
        return zza((Class) t.getClass());
    }

    private zzsy() {
    }
}
