package com.google.android.libraries.places.internal;

import android.os.Handler;
import android.os.HandlerThread;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.b;
import com.google.android.gms.j.a;
import com.google.android.gms.j.c;
import com.google.android.gms.j.f;
import com.google.android.gms.j.l;
import com.google.android.gms.j.m;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class zzce {
    private final zzcf zza;
    private final Map<m<?>, HandlerThread> zzb = new HashMap();

    public zzce(zzcf zzcfVar) {
        this.zza = zzcfVar;
    }

    public final <T> boolean zza(final m<T> mVar, long j, final String str) {
        if (this.zzb.containsKey(mVar)) {
            return false;
        }
        HandlerThread handlerThread = new HandlerThread("timeoutHandlerThread");
        handlerThread.start();
        this.zzb.put(mVar, handlerThread);
        return new Handler(handlerThread.getLooper()).postDelayed(new Runnable(mVar, str) { // from class: com.google.android.libraries.places.internal.zzch
            private final m zza;
            private final String zzb;

            {
                this.zza = mVar;
                this.zzb = str;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.zza.b((Exception) new b(new Status(15, this.zzb)));
            }
        }, j);
    }

    public final <T> l<T> zza(l<T> lVar, a aVar, long j, String str) {
        final m<T> mVar;
        if (aVar == null) {
            mVar = new m<>();
        } else {
            mVar = new m<>(aVar);
        }
        zza(mVar, j, str);
        lVar.b(new c(this, mVar) { // from class: com.google.android.libraries.places.internal.zzcg
            private final zzce zza;
            private final m zzb;

            {
                this.zza = this;
                this.zzb = mVar;
            }

            @Override // com.google.android.gms.j.c
            public final Object then(l lVar2) {
                m mVar2 = this.zzb;
                if (lVar2.b()) {
                    mVar2.a(lVar2.d());
                } else if (!lVar2.c() && lVar2.e() != null) {
                    mVar2.a(lVar2.e());
                }
                return mVar2.a();
            }
        });
        mVar.a().a(new f(this, mVar) { // from class: com.google.android.libraries.places.internal.zzcj
            private final zzce zza;
            private final m zzb;

            {
                this.zza = this;
                this.zzb = mVar;
            }

            @Override // com.google.android.gms.j.f
            public final void onComplete(l lVar2) {
                this.zza.zza(this.zzb, lVar2);
            }
        });
        return mVar.a();
    }

    public final boolean zza(m<?> mVar) {
        HandlerThread handlerThreadRemove = this.zzb.remove(mVar);
        if (handlerThreadRemove == null) {
            return false;
        }
        return handlerThreadRemove.quit();
    }

    final /* synthetic */ void zza(m mVar, l lVar) {
        zza(mVar);
    }
}
