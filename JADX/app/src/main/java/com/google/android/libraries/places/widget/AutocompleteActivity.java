package com.google.android.libraries.places.widget;

import android.os.Bundle;
import androidx.appcompat.app.d;
import com.google.android.libraries.places.api.Places;
import com.google.android.libraries.places.internal.zzdc;
import com.google.android.libraries.places.internal.zzdj;
import com.google.android.libraries.places.internal.zzfg;
import com.google.android.libraries.places.internal.zzfj;
import com.google.android.libraries.places.internal.zzgg;

/* JADX INFO: loaded from: classes.dex */
public class AutocompleteActivity extends d {
    public static final int RESULT_ERROR = 2;
    private zzdj zza;

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    public void onCreate(Bundle bundle) {
        try {
            zzgg.zzb(Places.isInitialized(), "Places must be initialized.");
            zzfg zzfgVarZza = zzfj.zza(this, bundle);
            if (this.zza == null) {
                this.zza = zzfgVarZza.zza();
            }
            super.onCreate(bundle);
            this.zza.zza();
        } catch (Error | RuntimeException e) {
            zzdc.zza(e);
            throw e;
        }
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, android.app.Activity
    protected void onStart() {
        try {
            super.onStart();
            this.zza.zzb();
        } catch (Error | RuntimeException e) {
            zzdc.zza(e);
            throw e;
        }
    }

    @Override // androidx.fragment.app.f, android.app.Activity
    protected void onResume() {
        try {
            super.onResume();
            this.zza.zzc();
        } catch (Error | RuntimeException e) {
            zzdc.zza(e);
            throw e;
        }
    }

    @Override // androidx.activity.b, android.app.Activity
    public void onBackPressed() {
        try {
            this.zza.zzd();
            super.onBackPressed();
        } catch (Error | RuntimeException e) {
            zzdc.zza(e);
            throw e;
        }
    }

    @Override // androidx.fragment.app.f, android.app.Activity
    protected void onPause() {
        try {
            this.zza.zze();
            super.onPause();
        } catch (Error | RuntimeException e) {
            zzdc.zza(e);
            throw e;
        }
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        try {
            super.onSaveInstanceState(bundle);
            this.zza.zza(bundle);
        } catch (Error | RuntimeException e) {
            zzdc.zza(e);
            throw e;
        }
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, android.app.Activity
    protected void onStop() {
        try {
            this.zza.zzf();
            super.onStop();
        } catch (Error | RuntimeException e) {
            zzdc.zza(e);
            throw e;
        }
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, android.app.Activity
    protected void onDestroy() {
        try {
            this.zza.zzg();
            super.onDestroy();
        } catch (Error | RuntimeException e) {
            zzdc.zza(e);
            throw e;
        }
    }
}
