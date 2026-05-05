package com.google.android.libraries.places.internal;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class zzea implements Parcelable {
    public static final Parcelable.Creator<zzea> CREATOR = new zzec();
    private zza zza;
    private String zzb;
    private String zzc;
    private boolean zzd;

    public zzea(zza zzaVar, String str, String str2, boolean z) {
        this.zza = zzaVar;
        this.zzb = str;
        this.zzc = str2;
        this.zzd = z;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public enum zza implements Parcelable {
        NO_ERROR,
        SHOW_ERROR_CAN_RETRY_NOT_LOADING,
        SHOW_ERROR_CANNOT_RETRY_NOT_LOADING,
        SHOW_ERROR_WHILE_LOADING;

        public static final Parcelable.Creator<zza> CREATOR = new zzee();

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(name());
        }
    }

    public final zza zza() {
        return this.zza;
    }

    public final boolean zzb() {
        return this.zza != zza.NO_ERROR;
    }

    public final void zza(zza zzaVar) {
        this.zza = zzaVar;
    }

    public final String zzc() {
        return this.zzb;
    }

    public final void zza(CharSequence charSequence) {
        this.zzb = charSequence == null ? null : charSequence.toString();
    }

    public final String zzd() {
        return this.zzc;
    }

    public final void zza(String str) {
        this.zzc = str;
    }

    public final boolean zze() {
        return this.zzd;
    }

    public final void zza(boolean z) {
        this.zzd = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.zza, i);
        parcel.writeString(this.zzb);
        parcel.writeString(this.zzc);
        parcel.writeInt(this.zzd ? 1 : 0);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzea) {
            zzea zzeaVar = (zzea) obj;
            if (zzgd.zza(this.zza, zzeaVar.zza) && zzgd.zza(this.zzb, zzeaVar.zzb) && zzgd.zza(this.zzc, zzeaVar.zzc) && zzgd.zza(Boolean.valueOf(this.zzd), Boolean.valueOf(zzeaVar.zzd))) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.zza, this.zzb, this.zzc, Boolean.valueOf(this.zzd)});
    }
}
