package com.google.android.libraries.places.internal;

import com.a.a.o;
import com.a.a.p;
import com.a.a.u;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.b;
import com.google.android.gms.j.a;
import com.google.android.gms.j.l;
import com.google.android.gms.j.m;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class zzy {
    private final o zza;
    private final zzam zzb;

    zzy(o oVar, zzam zzamVar) {
        this.zza = oVar;
        this.zzb = zzamVar;
    }

    public final <HttpJsonResponseT extends zzaj<Object, ? extends Object>> l<HttpJsonResponseT> zza(zzak<Object, ? extends zzcq> zzakVar, final Class<HttpJsonResponseT> cls) {
        m mVar;
        String strZzd = zzakVar.zzd();
        Map<String, String> mapZzc = zzakVar.zzc();
        a aVarZzb = zzakVar.zzb();
        if (aVarZzb != null) {
            mVar = new m(aVarZzb);
        } else {
            mVar = new m();
        }
        final m mVar2 = mVar;
        zzac zzacVar = new zzac(this, 0, strZzd, null, new p.b(this, cls, mVar2) { // from class: com.google.android.libraries.places.internal.zzx
            private final zzy zza;
            private final Class zzb;
            private final m zzc;

            {
                this.zza = this;
                this.zzb = cls;
                this.zzc = mVar2;
            }

            @Override // com.a.a.p.b
            public final void onResponse(Object obj) {
                this.zza.zza(this.zzb, this.zzc, (JSONObject) obj);
            }
        }, new p.a(mVar2) { // from class: com.google.android.libraries.places.internal.zzaa
            private final m zza;

            {
                this.zza = mVar2;
            }

            @Override // com.a.a.p.a
            public final void onErrorResponse(u uVar) {
                try {
                    this.zza.b((Exception) zzw.zza(uVar));
                } catch (Error | RuntimeException e) {
                    zzdc.zza(e);
                    throw e;
                }
            }
        }, mapZzc);
        if (aVarZzb != null) {
            aVarZzb.a(zzz.zza(zzacVar));
        }
        this.zza.a(zzacVar);
        return mVar2.a();
    }

    final /* synthetic */ void zza(Class cls, m mVar, JSONObject jSONObject) {
        try {
            try {
                mVar.b((zzaj) this.zzb.zza(jSONObject.toString(), cls));
            } catch (zzal e) {
                mVar.b((Exception) new b(new Status(8, e.getMessage())));
            }
        } catch (Error | RuntimeException e2) {
            zzdc.zza(e2);
            throw e2;
        }
    }
}
