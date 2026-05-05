package com.google.android.libraries.places.internal;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.a.a.o;
import com.a.a.p;
import com.a.a.u;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.b;
import com.google.android.gms.j.a;
import com.google.android.gms.j.l;
import com.google.android.gms.j.m;
import com.google.android.libraries.places.api.net.PlacesStatusCodes;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class zzae {
    private final o zza;

    zzae(o oVar) {
        this.zza = oVar;
    }

    public final <HttpPhotoResponseT extends zzaj<Object, ? extends Object>> l<HttpPhotoResponseT> zza(zzak<Object, ?> zzakVar, final zzao<HttpPhotoResponseT> zzaoVar) {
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
        zzai zzaiVar = new zzai(this, strZzd, new p.b(zzaoVar, mVar2) { // from class: com.google.android.libraries.places.internal.zzad
            private final zzao zza;
            private final m zzb;

            {
                this.zza = zzaoVar;
                this.zzb = mVar2;
            }

            @Override // com.a.a.p.b
            public final void onResponse(Object obj) {
                zzao zzaoVar2 = this.zza;
                m mVar3 = this.zzb;
                try {
                    zzaoVar2.zza((Bitmap) obj);
                    mVar3.b(zzaoVar2.zza());
                } catch (Error | RuntimeException e) {
                    zzdc.zza(e);
                    throw e;
                }
            }
        }, 0, 0, ImageView.ScaleType.CENTER, Bitmap.Config.ARGB_8888, new p.a(mVar2) { // from class: com.google.android.libraries.places.internal.zzag
            private final m zza;

            {
                this.zza = mVar2;
            }

            @Override // com.a.a.p.a
            public final void onErrorResponse(u uVar) {
                b bVarZza;
                m mVar3 = this.zza;
                try {
                    if (uVar.f3653a != null) {
                        int i = uVar.f3653a.f3634a;
                        bVarZza = i != 400 ? i != 403 ? zzw.zza(uVar) : new b(new Status(PlacesStatusCodes.REQUEST_DENIED, "The provided API key is invalid.")) : new b(new Status(PlacesStatusCodes.INVALID_REQUEST, "The provided parameters are invalid (did you include a max width or height?)."));
                    }
                    mVar3.b((Exception) bVarZza);
                } catch (Error | RuntimeException e) {
                    zzdc.zza(e);
                    throw e;
                }
            }
        }, mapZzc);
        if (aVarZzb != null) {
            aVarZzb.a(zzaf.zza(zzaiVar));
        }
        this.zza.a(zzaiVar);
        return mVar2.a();
    }
}
