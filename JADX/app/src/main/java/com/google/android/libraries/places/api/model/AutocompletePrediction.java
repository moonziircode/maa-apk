package com.google.android.libraries.places.api.model;

import android.os.Parcelable;
import android.text.SpannableString;
import android.text.style.CharacterStyle;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.internal.zzgv;
import com.karumi.dexter.BuildConfig;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class AutocompletePrediction implements Parcelable {

    public static abstract class Builder {
        public abstract Builder setFullText(String str);

        public abstract Builder setPlaceTypes(List<Place.Type> list);

        public abstract Builder setPrimaryText(String str);

        public abstract Builder setSecondaryText(String str);

        abstract Builder zza(String str);

        public abstract Builder zza(List<zza> list);

        abstract AutocompletePrediction zza();

        public abstract Builder zzb(List<zza> list);

        public abstract Builder zzc(List<zza> list);

        public AutocompletePrediction build() {
            AutocompletePrediction autocompletePredictionZza = zza();
            setPlaceTypes(zzgv.zza(autocompletePredictionZza.getPlaceTypes()));
            List<zza> listZzd = autocompletePredictionZza.zzd();
            if (listZzd != null) {
                zza(zzgv.zza(listZzd));
            }
            List<zza> listZze = autocompletePredictionZza.zze();
            if (listZze != null) {
                zzb(zzgv.zza(listZze));
            }
            List<zza> listZzf = autocompletePredictionZza.zzf();
            if (listZzf != null) {
                zzc(zzgv.zza(listZzf));
            }
            return zza();
        }
    }

    public static abstract class zza implements Parcelable {

        /* JADX INFO: renamed from: com.google.android.libraries.places.api.model.AutocompletePrediction$zza$zza, reason: collision with other inner class name */
        public static abstract class AbstractC0147zza {
            public abstract AbstractC0147zza zza(int i);

            public abstract zza zza();

            public abstract AbstractC0147zza zzb(int i);
        }

        abstract int zza();

        abstract int zzb();

        public static AbstractC0147zza zzc() {
            return new zzh();
        }
    }

    public abstract String getPlaceId();

    public abstract List<Place.Type> getPlaceTypes();

    abstract String zza();

    abstract String zzb();

    abstract String zzc();

    abstract List<zza> zzd();

    abstract List<zza> zze();

    abstract List<zza> zzf();

    public SpannableString getFullText(CharacterStyle characterStyle) {
        return zza(zza(), zzd(), characterStyle);
    }

    public SpannableString getPrimaryText(CharacterStyle characterStyle) {
        return zza(zzb(), zze(), characterStyle);
    }

    public SpannableString getSecondaryText(CharacterStyle characterStyle) {
        return zza(zzc(), zzf(), characterStyle);
    }

    public static Builder builder(String str) {
        return new zzf().zza(str).setPlaceTypes(new ArrayList()).setFullText(BuildConfig.FLAVOR).setPrimaryText(BuildConfig.FLAVOR).setSecondaryText(BuildConfig.FLAVOR);
    }

    private static SpannableString zza(String str, List<zza> list, CharacterStyle characterStyle) {
        SpannableString spannableString = new SpannableString(str);
        if (str.length() != 0 && characterStyle != null && list != null) {
            for (zza zzaVar : list) {
                spannableString.setSpan(CharacterStyle.wrap(characterStyle), zzaVar.zza(), zzaVar.zza() + zzaVar.zzb(), 0);
            }
        }
        return spannableString;
    }
}
