package com.google.android.libraries.places.api;

import android.content.Context;
import com.google.android.libraries.places.api.net.PlacesClient;
import com.google.android.libraries.places.internal.zzci;
import com.google.android.libraries.places.internal.zzco;
import com.google.android.libraries.places.internal.zzdb;
import com.google.android.libraries.places.internal.zzdc;
import com.google.android.libraries.places.internal.zzgg;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class Places {
    private static final zzco zza = new zzco();

    private Places() {
    }

    public static void initialize(Context context, String str) {
        try {
            zza(context, str, null, false);
        } catch (Error | RuntimeException e) {
            zzdc.zza(e);
            throw e;
        }
    }

    public static synchronized void initialize(Context context, String str, Locale locale) {
        try {
            zza(context, str, locale, false);
        } catch (Error | RuntimeException e) {
            zzdc.zza(e);
            throw e;
        }
    }

    private static synchronized void zza(Context context, String str, Locale locale, boolean z) {
        try {
            zzgg.zza(context, "Application context must not be null.");
            zzgg.zza(str, "API Key must not be null.");
            zzgg.zza(!str.isEmpty(), "API Key must not be empty.");
            zzdc.zza(context.getApplicationContext(), false);
            zza.zza(str, locale, false);
        } catch (Error | RuntimeException e) {
            zzdc.zza(e);
            throw e;
        }
    }

    public static synchronized boolean isInitialized() {
        try {
        } catch (Error | RuntimeException e) {
            zzdc.zza(e);
            throw e;
        }
        return zza.zza();
    }

    public static synchronized PlacesClient createClient(Context context) {
        try {
            zzgg.zza(context, "Context must not be null.");
        } catch (Error | RuntimeException e) {
            zzdc.zza(e);
            throw e;
        }
        return zza(context, zzdb.zza(context).zzb());
    }

    public static synchronized PlacesClient zza(Context context, zzdb zzdbVar) {
        try {
            zzgg.zza(context, "Context must not be null.");
            zzgg.zza(zzdbVar, "ClientProfile must not be null.");
            zzgg.zzb(isInitialized(), "Places must be initialized first.");
        } catch (Error | RuntimeException e) {
            zzdc.zza(e);
            throw e;
        }
        return zzci.zza().zza(context).zza(zza).zza(zzdbVar).zza().zzb();
    }
}
