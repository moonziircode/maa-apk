package com.google.android.libraries.places.internal;

import android.database.DataSetObserver;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
final class zzeu extends DataSetObserver {
    private final /* synthetic */ RecyclerView.c zza;

    zzeu(zzes zzesVar, RecyclerView.c cVar) {
        this.zza = cVar;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        try {
            this.zza.a();
        } catch (Error | RuntimeException e) {
            zzdc.zza(e);
            throw e;
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        try {
            this.zza.a();
        } catch (Error | RuntimeException e) {
            zzdc.zza(e);
            throw e;
        }
    }
}
