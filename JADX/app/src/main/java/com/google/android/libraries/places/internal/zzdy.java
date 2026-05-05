package com.google.android.libraries.places.internal;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
final class zzdy extends RecyclerView.n {
    private final /* synthetic */ zzdn zza;

    zzdy(zzdn zzdnVar) {
        this.zza = zzdnVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        if (i == 1) {
            try {
                this.zza.zzh();
            } catch (Error | RuntimeException e) {
                zzdc.zza(e);
                throw e;
            }
        }
    }
}
