package com.google.android.libraries.places.internal;

import android.text.Editable;
import android.text.TextWatcher;

/* JADX INFO: loaded from: classes.dex */
final class zzdw implements TextWatcher {
    private final /* synthetic */ zzdn zza;

    zzdw(zzdn zzdnVar) {
        this.zza = zzdnVar;
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        try {
            String string = editable.toString();
            this.zza.zzo.zza((CharSequence) string);
            this.zza.zza.zza(string);
            this.zza.zzj();
            this.zza.zzi();
        } catch (Error | RuntimeException e) {
            zzdc.zza(e);
            throw e;
        }
    }
}
