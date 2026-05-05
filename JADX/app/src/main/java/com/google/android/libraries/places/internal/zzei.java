package com.google.android.libraries.places.internal;

import android.text.TextUtils;
import android.widget.Filter;
import com.google.android.gms.j.b;
import com.google.android.gms.j.g;
import com.google.android.gms.j.h;
import com.google.android.libraries.places.api.model.AutocompletePrediction;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsResponse;

/* JADX INFO: loaded from: classes.dex */
public final class zzei extends Filter {
    final /* synthetic */ zzed zza;
    private Runnable zzb;

    public zzei(zzed zzedVar) {
        this.zza = zzedVar;
    }

    @Override // android.widget.Filter
    protected final Filter.FilterResults performFiltering(final CharSequence charSequence) {
        this.zzb = null;
        if (TextUtils.isEmpty(charSequence)) {
            return zza(zzel.zzg);
        }
        this.zzb = new Runnable(this, charSequence) { // from class: com.google.android.libraries.places.internal.zzeh
            private final zzei zza;
            private final CharSequence zzb;

            {
                this.zza = this;
                this.zzb = charSequence;
            }

            @Override // java.lang.Runnable
            public final void run() {
                final zzei zzeiVar = this.zza;
                CharSequence charSequence2 = this.zzb;
                try {
                    if (zzeiVar.zza.zzd()) {
                        return;
                    }
                    zzeiVar.zza.zza = new b();
                    zzeiVar.zza.zzc.findAutocompletePredictions(FindAutocompletePredictionsRequest.builder().setQuery(charSequence2.toString()).setLocationBias(zzeiVar.zza.zzd.zzb()).setLocationRestriction(zzeiVar.zza.zzd.zzc()).setCountry(zzeiVar.zza.zzd.zzd()).setTypeFilter(zzeiVar.zza.zzd.zze()).setSessionToken(zzeiVar.zza.zzk).setCancellationToken(zzeiVar.zza.zza.a()).build()).a(new h(zzeiVar) { // from class: com.google.android.libraries.places.internal.zzek
                        private final zzei zza;

                        {
                            this.zza = zzeiVar;
                        }

                        @Override // com.google.android.gms.j.h
                        public final void onSuccess(Object obj) {
                            zzei zzeiVar2 = this.zza;
                            zzeiVar2.zza.zza = null;
                            zzeiVar2.zza.zza(zzel.zza(((FindAutocompletePredictionsResponse) obj).getAutocompletePredictions()));
                        }
                    }).a(new g(zzeiVar) { // from class: com.google.android.libraries.places.internal.zzej
                        private final zzei zza;

                        {
                            this.zza = zzeiVar;
                        }

                        @Override // com.google.android.gms.j.g
                        public final void onFailure(Exception exc) {
                            zzei zzeiVar2 = this.zza;
                            zzeiVar2.zza.zza = null;
                            zzed zzedVar = zzeiVar2.zza;
                            zzed zzedVar2 = zzeiVar2.zza;
                            zzedVar.zza(new zzel(3, zzed.zzb(exc), zzgv.zza(), -1, null));
                        }
                    });
                } catch (Error | RuntimeException e) {
                    zzdc.zza(e);
                    throw e;
                }
            }
        };
        return zza(new zzel(2, null, this.zza.zzh.zzc, -1, null));
    }

    @Override // android.widget.Filter
    protected final void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        this.zza.zza((zzel) filterResults.values);
        Runnable runnable = this.zzb;
        if (runnable != null) {
            runnable.run();
            this.zzb = null;
        }
    }

    @Override // android.widget.Filter
    public final CharSequence convertResultToString(Object obj) {
        if (!(obj instanceof AutocompletePrediction)) {
            return super.convertResultToString(obj);
        }
        return ((AutocompletePrediction) obj).getPrimaryText(null);
    }

    private static Filter.FilterResults zza(zzel zzelVar) {
        Filter.FilterResults filterResults = new Filter.FilterResults();
        filterResults.values = zzelVar;
        filterResults.count = zzelVar.zzc.size();
        return filterResults;
    }
}
