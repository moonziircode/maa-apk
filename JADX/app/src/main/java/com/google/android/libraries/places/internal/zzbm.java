package com.google.android.libraries.places.internal;

import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.google.android.libraries.places.internal.zzcq;
import com.karumi.dexter.BuildConfig;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
abstract class zzbm<TypeT, RequestT extends zzcq> extends zzak<TypeT, RequestT> {
    private final Locale zza;
    private final String zzb;
    private final boolean zzc;
    private final zzcu zzd;

    protected zzbm(RequestT requestt, Locale locale, String str, boolean z, zzcu zzcuVar) {
        super(requestt);
        this.zza = locale;
        this.zzb = str;
        this.zzc = z;
        this.zzd = zzcuVar;
    }

    protected abstract Map<String, String> zze();

    protected abstract String zzf();

    protected static void zza(Map<String, String> map, String str, Object obj, Object obj2) {
        String string = obj != null ? obj.toString() : null;
        if (TextUtils.isEmpty(string)) {
            return;
        }
        map.put(str, string);
    }

    @Override // com.google.android.libraries.places.internal.zzak
    protected final Map<String, String> zzc() {
        HashMap map = new HashMap();
        map.put("X-Android-Package", this.zzd.zzb());
        map.put("X-Android-Cert", this.zzd.zza());
        String strValueOf = String.valueOf(this.zzc ? ".compat" : BuildConfig.FLAVOR);
        map.put("X-Places-Android-Sdk", strValueOf.length() != 0 ? "2.0.0".concat(strValueOf) : new String("2.0.0"));
        return map;
    }

    @Override // com.google.android.libraries.places.internal.zzak
    protected final String zzd() {
        String languageTag;
        Uri.Builder builderBuildUpon = Uri.parse("https://maps.googleapis.com/").buildUpon();
        builderBuildUpon.appendEncodedPath("maps/api/place/");
        builderBuildUpon.appendEncodedPath(zzf());
        builderBuildUpon.appendQueryParameter("key", this.zzb);
        Locale locale = this.zza;
        if (locale != null) {
            if (Build.VERSION.SDK_INT < 21) {
                StringBuilder sb = new StringBuilder();
                String language = locale.getLanguage();
                if (!TextUtils.isEmpty(language)) {
                    sb.append(language);
                    String country = locale.getCountry();
                    if (!TextUtils.isEmpty(country)) {
                        sb.append("-");
                        sb.append(country);
                    }
                }
                languageTag = sb.toString();
            } else {
                languageTag = locale.toLanguageTag();
            }
            if (!TextUtils.isEmpty(languageTag)) {
                builderBuildUpon.appendQueryParameter("language", languageTag);
            }
        }
        for (Map.Entry<String, String> entry : zze().entrySet()) {
            builderBuildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
        }
        return builderBuildUpon.build().toString();
    }
}
