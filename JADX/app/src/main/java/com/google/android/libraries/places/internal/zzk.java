package com.google.android.libraries.places.internal;

import android.location.Location;
import android.os.Build;
import android.os.Looper;
import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.j.a;
import com.google.android.gms.j.c;
import com.google.android.gms.j.f;
import com.google.android.gms.j.l;
import com.google.android.gms.j.m;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.b;
import com.google.android.gms.location.d;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class zzk {
    private static final long zza = TimeUnit.SECONDS.toMillis(10);
    private static final long zzb = TimeUnit.SECONDS.toNanos(24);
    private static final long zzc = TimeUnit.SECONDS.toMillis(59);
    private final b zzd;
    private final zzce zze;

    zzk(b bVar, zzce zzceVar) {
        this.zzd = bVar;
        this.zze = zzceVar;
    }

    public final l<Location> zza(final a aVar) {
        return this.zze.zza(this.zzd.a(), aVar, zza, "Location timeout.").b(new c(this, aVar) { // from class: com.google.android.libraries.places.internal.zzj
            private final zzk zza;
            private final a zzb;

            {
                this.zza = this;
                this.zzb = aVar;
            }

            @Override // com.google.android.gms.j.c
            public final Object then(l lVar) {
                return this.zza.zza(this.zzb, lVar);
            }
        });
    }

    final /* synthetic */ void zza(d dVar, m mVar, l lVar) {
        this.zzd.a(dVar);
        this.zze.zza(mVar);
    }

    static /* synthetic */ l zza(m mVar, l lVar) throws Exception {
        if (lVar.a()) {
            if (lVar.c()) {
                mVar.b((Exception) new com.google.android.gms.common.api.b(new Status(16, "Location request was cancelled. Please try again.")));
            } else if (!lVar.b()) {
                mVar.b((Exception) new com.google.android.gms.common.api.b(new Status(8, lVar.e().getMessage())));
            }
        }
        return lVar;
    }

    final /* synthetic */ l zza(a aVar, l lVar) throws Exception {
        final m mVar;
        if (lVar.b()) {
            Location location = (Location) lVar.d();
            boolean z = false;
            if (location != null && (Build.VERSION.SDK_INT < 17 || SystemClock.elapsedRealtimeNanos() - location.getElapsedRealtimeNanos() <= zzb)) {
                z = true;
            }
            if (z) {
                return lVar;
            }
        }
        if (aVar != null) {
            mVar = new m(aVar);
        } else {
            mVar = new m();
        }
        LocationRequest locationRequestA = LocationRequest.a().a(100);
        long j = zza;
        LocationRequest locationRequestB = locationRequestA.c(j).a(zzc).b(10L).b(1);
        final zzo zzoVar = new zzo(this, mVar);
        this.zzd.a(locationRequestB, zzoVar, Looper.getMainLooper()).b(new c(this, mVar) { // from class: com.google.android.libraries.places.internal.zzm
            private final zzk zza;
            private final m zzb;

            {
                this.zza = this;
                this.zzb = mVar;
            }

            @Override // com.google.android.gms.j.c
            public final Object then(l lVar2) {
                return zzk.zza(this.zzb, lVar2);
            }
        });
        this.zze.zza(mVar, j, "Location timeout.");
        mVar.a().a(new f(this, zzoVar, mVar) { // from class: com.google.android.libraries.places.internal.zzl
            private final zzk zza;
            private final d zzb;
            private final m zzc;

            {
                this.zza = this;
                this.zzb = zzoVar;
                this.zzc = mVar;
            }

            @Override // com.google.android.gms.j.f
            public final void onComplete(l lVar2) {
                this.zza.zza(this.zzb, this.zzc, lVar2);
            }
        });
        return mVar.a();
    }
}
