package com.google.android.libraries.places.internal;

import android.content.Context;
import android.net.wifi.WifiManager;
import com.a.a.a.q;
import com.a.a.o;
import com.google.android.gms.location.b;
import com.google.android.gms.location.f;
import com.google.android.libraries.places.api.net.PlacesClient;

/* JADX INFO: loaded from: classes.dex */
public final class zzci implements zzcn {
    private final zzco zza;
    private final Context zzb;
    private final zzdb zzc;

    private zzci(Context context, zzco zzcoVar, zzdb zzdbVar) {
        this.zza = zzcoVar;
        this.zzb = context;
        this.zzc = zzdbVar;
    }

    public static zzcm zza() {
        return new zzck();
    }

    private final o zzc() {
        return (o) zzun.zza(q.a(zzcw.zza(this.zzb)), "Cannot return null from a non-@Nullable @Provides method");
    }

    private final zzu zzd() {
        return zzt.zza(zzct.zza(zzcw.zza(this.zzb)), this.zzc, this.zza);
    }

    @Override // com.google.android.libraries.places.internal.zzcn
    public final PlacesClient zzb() {
        return zzax.zza(zzbv.zza(this.zza, new zzcu(this.zzb), zzab.zza(zzc(), new zzbj()), zzah.zza(zzc()), zzd(), zza.zza()), zzn.zza((b) zzun.zza(f.a(zzcw.zza(this.zzb)), "Cannot return null from a non-@Nullable @Provides method"), new zzce(new zzcf())), zzr.zza((WifiManager) zzcw.zza(this.zzb).getSystemService("wifi"), zza.zza()), zzd(), zza.zza());
    }
}
