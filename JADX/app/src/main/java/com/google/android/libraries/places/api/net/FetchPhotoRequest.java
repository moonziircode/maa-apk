package com.google.android.libraries.places.api.net;

import com.google.android.gms.j.a;
import com.google.android.libraries.places.api.model.PhotoMetadata;
import com.google.android.libraries.places.internal.zzcq;

/* JADX INFO: loaded from: classes.dex */
public abstract class FetchPhotoRequest implements zzcq {

    public static abstract class Builder {
        public abstract Builder setCancellationToken(a aVar);

        public abstract Builder setMaxHeight(Integer num);

        public abstract Builder setMaxWidth(Integer num);

        abstract Builder zza(PhotoMetadata photoMetadata);

        abstract Integer zza();

        abstract Integer zzb();

        abstract PhotoMetadata zzc();

        abstract FetchPhotoRequest zzd();

        public FetchPhotoRequest build() {
            PhotoMetadata photoMetadataZzc = zzc();
            if (zza() == null && zzb() == null && photoMetadataZzc != null) {
                int width = photoMetadataZzc.getWidth();
                if (width > 0) {
                    setMaxWidth(Integer.valueOf(width));
                }
                int height = photoMetadataZzc.getHeight();
                if (height > 0) {
                    setMaxHeight(Integer.valueOf(height));
                }
            }
            return zzd();
        }
    }

    @Override // com.google.android.libraries.places.internal.zzcq
    public abstract a getCancellationToken();

    public abstract Integer getMaxHeight();

    public abstract Integer getMaxWidth();

    public abstract PhotoMetadata getPhotoMetadata();

    public static FetchPhotoRequest newInstance(PhotoMetadata photoMetadata) {
        return builder(photoMetadata).build();
    }

    public static Builder builder(PhotoMetadata photoMetadata) {
        return new zzb().zza(photoMetadata);
    }
}
