package com.google.android.libraries.places.api.model;

import android.net.Uri;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.libraries.places.api.model.Place;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
abstract class zzr extends Place {
    private final String zza;
    private final AddressComponents zzb;
    private final List<String> zzc;
    private final String zzd;
    private final LatLng zze;
    private final String zzf;
    private final OpeningHours zzg;
    private final String zzh;
    private final List<PhotoMetadata> zzi;
    private final PlusCode zzj;
    private final Integer zzk;
    private final Double zzl;
    private final List<Place.Type> zzm;
    private final Integer zzn;
    private final Integer zzo;
    private final LatLngBounds zzp;
    private final Uri zzq;

    zzr(String str, AddressComponents addressComponents, List<String> list, String str2, LatLng latLng, String str3, OpeningHours openingHours, String str4, List<PhotoMetadata> list2, PlusCode plusCode, Integer num, Double d2, List<Place.Type> list3, Integer num2, Integer num3, LatLngBounds latLngBounds, Uri uri) {
        this.zza = str;
        this.zzb = addressComponents;
        this.zzc = list;
        this.zzd = str2;
        this.zze = latLng;
        this.zzf = str3;
        this.zzg = openingHours;
        this.zzh = str4;
        this.zzi = list2;
        this.zzj = plusCode;
        this.zzk = num;
        this.zzl = d2;
        this.zzm = list3;
        this.zzn = num2;
        this.zzo = num3;
        this.zzp = latLngBounds;
        this.zzq = uri;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public String getAddress() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public AddressComponents getAddressComponents() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public List<String> getAttributions() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public String getId() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public LatLng getLatLng() {
        return this.zze;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public String getName() {
        return this.zzf;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public OpeningHours getOpeningHours() {
        return this.zzg;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public String getPhoneNumber() {
        return this.zzh;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public List<PhotoMetadata> getPhotoMetadatas() {
        return this.zzi;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public PlusCode getPlusCode() {
        return this.zzj;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Integer getPriceLevel() {
        return this.zzk;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Double getRating() {
        return this.zzl;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public List<Place.Type> getTypes() {
        return this.zzm;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Integer getUserRatingsTotal() {
        return this.zzn;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Integer getUtcOffsetMinutes() {
        return this.zzo;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public LatLngBounds getViewport() {
        return this.zzp;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Uri getWebsiteUri() {
        return this.zzq;
    }

    public String toString() {
        String str = this.zza;
        String strValueOf = String.valueOf(this.zzb);
        String strValueOf2 = String.valueOf(this.zzc);
        String str2 = this.zzd;
        String strValueOf3 = String.valueOf(this.zze);
        String str3 = this.zzf;
        String strValueOf4 = String.valueOf(this.zzg);
        String str4 = this.zzh;
        String strValueOf5 = String.valueOf(this.zzi);
        String strValueOf6 = String.valueOf(this.zzj);
        String strValueOf7 = String.valueOf(this.zzk);
        String strValueOf8 = String.valueOf(this.zzl);
        String strValueOf9 = String.valueOf(this.zzm);
        String strValueOf10 = String.valueOf(this.zzn);
        String strValueOf11 = String.valueOf(this.zzo);
        String strValueOf12 = String.valueOf(this.zzp);
        String strValueOf13 = String.valueOf(this.zzq);
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 220 + String.valueOf(strValueOf).length() + String.valueOf(strValueOf2).length() + String.valueOf(str2).length() + String.valueOf(strValueOf3).length() + String.valueOf(str3).length() + String.valueOf(strValueOf4).length() + String.valueOf(str4).length() + String.valueOf(strValueOf5).length() + String.valueOf(strValueOf6).length() + String.valueOf(strValueOf7).length() + String.valueOf(strValueOf8).length() + String.valueOf(strValueOf9).length() + String.valueOf(strValueOf10).length() + String.valueOf(strValueOf11).length() + String.valueOf(strValueOf12).length() + String.valueOf(strValueOf13).length());
        sb.append("Place{address=");
        sb.append(str);
        sb.append(", addressComponents=");
        sb.append(strValueOf);
        sb.append(", attributions=");
        sb.append(strValueOf2);
        sb.append(", id=");
        sb.append(str2);
        sb.append(", latLng=");
        sb.append(strValueOf3);
        sb.append(", name=");
        sb.append(str3);
        sb.append(", openingHours=");
        sb.append(strValueOf4);
        sb.append(", phoneNumber=");
        sb.append(str4);
        sb.append(", photoMetadatas=");
        sb.append(strValueOf5);
        sb.append(", plusCode=");
        sb.append(strValueOf6);
        sb.append(", priceLevel=");
        sb.append(strValueOf7);
        sb.append(", rating=");
        sb.append(strValueOf8);
        sb.append(", types=");
        sb.append(strValueOf9);
        sb.append(", userRatingsTotal=");
        sb.append(strValueOf10);
        sb.append(", utcOffsetMinutes=");
        sb.append(strValueOf11);
        sb.append(", viewport=");
        sb.append(strValueOf12);
        sb.append(", websiteUri=");
        sb.append(strValueOf13);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Place) {
            Place place = (Place) obj;
            String str = this.zza;
            if (str != null ? str.equals(place.getAddress()) : place.getAddress() == null) {
                AddressComponents addressComponents = this.zzb;
                if (addressComponents != null ? addressComponents.equals(place.getAddressComponents()) : place.getAddressComponents() == null) {
                    List<String> list = this.zzc;
                    if (list != null ? list.equals(place.getAttributions()) : place.getAttributions() == null) {
                        String str2 = this.zzd;
                        if (str2 != null ? str2.equals(place.getId()) : place.getId() == null) {
                            LatLng latLng = this.zze;
                            if (latLng != null ? latLng.equals(place.getLatLng()) : place.getLatLng() == null) {
                                String str3 = this.zzf;
                                if (str3 != null ? str3.equals(place.getName()) : place.getName() == null) {
                                    OpeningHours openingHours = this.zzg;
                                    if (openingHours != null ? openingHours.equals(place.getOpeningHours()) : place.getOpeningHours() == null) {
                                        String str4 = this.zzh;
                                        if (str4 != null ? str4.equals(place.getPhoneNumber()) : place.getPhoneNumber() == null) {
                                            List<PhotoMetadata> list2 = this.zzi;
                                            if (list2 != null ? list2.equals(place.getPhotoMetadatas()) : place.getPhotoMetadatas() == null) {
                                                PlusCode plusCode = this.zzj;
                                                if (plusCode != null ? plusCode.equals(place.getPlusCode()) : place.getPlusCode() == null) {
                                                    Integer num = this.zzk;
                                                    if (num != null ? num.equals(place.getPriceLevel()) : place.getPriceLevel() == null) {
                                                        Double d2 = this.zzl;
                                                        if (d2 != null ? d2.equals(place.getRating()) : place.getRating() == null) {
                                                            List<Place.Type> list3 = this.zzm;
                                                            if (list3 != null ? list3.equals(place.getTypes()) : place.getTypes() == null) {
                                                                Integer num2 = this.zzn;
                                                                if (num2 != null ? num2.equals(place.getUserRatingsTotal()) : place.getUserRatingsTotal() == null) {
                                                                    Integer num3 = this.zzo;
                                                                    if (num3 != null ? num3.equals(place.getUtcOffsetMinutes()) : place.getUtcOffsetMinutes() == null) {
                                                                        LatLngBounds latLngBounds = this.zzp;
                                                                        if (latLngBounds != null ? latLngBounds.equals(place.getViewport()) : place.getViewport() == null) {
                                                                            Uri uri = this.zzq;
                                                                            if (uri != null ? uri.equals(place.getWebsiteUri()) : place.getWebsiteUri() == null) {
                                                                                return true;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.zza;
        int iHashCode = ((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003;
        AddressComponents addressComponents = this.zzb;
        int iHashCode2 = (iHashCode ^ (addressComponents == null ? 0 : addressComponents.hashCode())) * 1000003;
        List<String> list = this.zzc;
        int iHashCode3 = (iHashCode2 ^ (list == null ? 0 : list.hashCode())) * 1000003;
        String str2 = this.zzd;
        int iHashCode4 = (iHashCode3 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        LatLng latLng = this.zze;
        int iHashCode5 = (iHashCode4 ^ (latLng == null ? 0 : latLng.hashCode())) * 1000003;
        String str3 = this.zzf;
        int iHashCode6 = (iHashCode5 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        OpeningHours openingHours = this.zzg;
        int iHashCode7 = (iHashCode6 ^ (openingHours == null ? 0 : openingHours.hashCode())) * 1000003;
        String str4 = this.zzh;
        int iHashCode8 = (iHashCode7 ^ (str4 == null ? 0 : str4.hashCode())) * 1000003;
        List<PhotoMetadata> list2 = this.zzi;
        int iHashCode9 = (iHashCode8 ^ (list2 == null ? 0 : list2.hashCode())) * 1000003;
        PlusCode plusCode = this.zzj;
        int iHashCode10 = (iHashCode9 ^ (plusCode == null ? 0 : plusCode.hashCode())) * 1000003;
        Integer num = this.zzk;
        int iHashCode11 = (iHashCode10 ^ (num == null ? 0 : num.hashCode())) * 1000003;
        Double d2 = this.zzl;
        int iHashCode12 = (iHashCode11 ^ (d2 == null ? 0 : d2.hashCode())) * 1000003;
        List<Place.Type> list3 = this.zzm;
        int iHashCode13 = (iHashCode12 ^ (list3 == null ? 0 : list3.hashCode())) * 1000003;
        Integer num2 = this.zzn;
        int iHashCode14 = (iHashCode13 ^ (num2 == null ? 0 : num2.hashCode())) * 1000003;
        Integer num3 = this.zzo;
        int iHashCode15 = (iHashCode14 ^ (num3 == null ? 0 : num3.hashCode())) * 1000003;
        LatLngBounds latLngBounds = this.zzp;
        int iHashCode16 = (iHashCode15 ^ (latLngBounds == null ? 0 : latLngBounds.hashCode())) * 1000003;
        Uri uri = this.zzq;
        return iHashCode16 ^ (uri != null ? uri.hashCode() : 0);
    }
}
