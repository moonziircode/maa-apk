package com.google.android.libraries.places.api.model;

import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.libraries.places.internal.zzgg;
import com.karumi.dexter.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public abstract class PhotoMetadata implements Parcelable {

    public static abstract class Builder {
        public abstract Builder setAttributions(String str);

        public abstract Builder setHeight(int i);

        public abstract Builder setWidth(int i);

        abstract Builder zza(String str);

        abstract PhotoMetadata zza();

        public PhotoMetadata build() {
            PhotoMetadata photoMetadataZza = zza();
            int width = photoMetadataZza.getWidth();
            zzgg.zza(width >= 0, "Width must not be < 0, but was: %s.", width);
            int height = photoMetadataZza.getHeight();
            zzgg.zza(height >= 0, "Height must not be < 0, but was: %s.", height);
            zzgg.zzb(!TextUtils.isEmpty(photoMetadataZza.zza()), "PhotoReference must not be null or empty.");
            return photoMetadataZza;
        }
    }

    public abstract String getAttributions();

    public abstract int getHeight();

    public abstract int getWidth();

    public abstract String zza();

    public static Builder builder(String str) {
        return new zzo().zza(str).setWidth(0).setHeight(0).setAttributions(BuildConfig.FLAVOR);
    }
}
