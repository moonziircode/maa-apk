package com.google.android.libraries.places.internal;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.b;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.libraries.places.api.model.AddressComponent;
import com.google.android.libraries.places.api.model.DayOfWeek;
import com.google.android.libraries.places.api.model.LocalTime;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.api.model.TimeOfWeek;
import com.google.android.libraries.places.internal.zzbx;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class zzbz {
    private static final zzha<String, Place.Type> zza = new zzgz().zza("accounting", Place.Type.ACCOUNTING).zza("administrative_area_level_1", Place.Type.ADMINISTRATIVE_AREA_LEVEL_1).zza("administrative_area_level_2", Place.Type.ADMINISTRATIVE_AREA_LEVEL_2).zza("administrative_area_level_3", Place.Type.ADMINISTRATIVE_AREA_LEVEL_3).zza("administrative_area_level_4", Place.Type.ADMINISTRATIVE_AREA_LEVEL_4).zza("administrative_area_level_5", Place.Type.ADMINISTRATIVE_AREA_LEVEL_5).zza("airport", Place.Type.AIRPORT).zza("amusement_park", Place.Type.AMUSEMENT_PARK).zza("aquarium", Place.Type.AQUARIUM).zza("art_gallery", Place.Type.ART_GALLERY).zza("atm", Place.Type.ATM).zza("bakery", Place.Type.BAKERY).zza("bank", Place.Type.BANK).zza("bar", Place.Type.BAR).zza("beauty_salon", Place.Type.BEAUTY_SALON).zza("bicycle_store", Place.Type.BICYCLE_STORE).zza("book_store", Place.Type.BOOK_STORE).zza("bowling_alley", Place.Type.BOWLING_ALLEY).zza("bus_station", Place.Type.BUS_STATION).zza("cafe", Place.Type.CAFE).zza("campground", Place.Type.CAMPGROUND).zza("car_dealer", Place.Type.CAR_DEALER).zza("car_rental", Place.Type.CAR_RENTAL).zza("car_repair", Place.Type.CAR_REPAIR).zza("car_wash", Place.Type.CAR_WASH).zza("casino", Place.Type.CASINO).zza("cemetery", Place.Type.CEMETERY).zza("church", Place.Type.CHURCH).zza("city_hall", Place.Type.CITY_HALL).zza("clothing_store", Place.Type.CLOTHING_STORE).zza("colloquial_area", Place.Type.COLLOQUIAL_AREA).zza("convenience_store", Place.Type.CONVENIENCE_STORE).zza("country", Place.Type.COUNTRY).zza("courthouse", Place.Type.COURTHOUSE).zza("dentist", Place.Type.DENTIST).zza("department_store", Place.Type.DEPARTMENT_STORE).zza("doctor", Place.Type.DOCTOR).zza("electrician", Place.Type.ELECTRICIAN).zza("electronics_store", Place.Type.ELECTRONICS_STORE).zza("embassy", Place.Type.EMBASSY).zza("establishment", Place.Type.ESTABLISHMENT).zza("finance", Place.Type.FINANCE).zza("fire_station", Place.Type.FIRE_STATION).zza("floor", Place.Type.FLOOR).zza("florist", Place.Type.FLORIST).zza("food", Place.Type.FOOD).zza("funeral_home", Place.Type.FUNERAL_HOME).zza("furniture_store", Place.Type.FURNITURE_STORE).zza("gas_station", Place.Type.GAS_STATION).zza("general_contractor", Place.Type.GENERAL_CONTRACTOR).zza("geocode", Place.Type.GEOCODE).zza("grocery_or_supermarket", Place.Type.GROCERY_OR_SUPERMARKET).zza("gym", Place.Type.GYM).zza("hair_care", Place.Type.HAIR_CARE).zza("hardware_store", Place.Type.HARDWARE_STORE).zza("health", Place.Type.HEALTH).zza("hindu_temple", Place.Type.HINDU_TEMPLE).zza("home_goods_store", Place.Type.HOME_GOODS_STORE).zza("hospital", Place.Type.HOSPITAL).zza("insurance_agency", Place.Type.INSURANCE_AGENCY).zza("intersection", Place.Type.INTERSECTION).zza("jewelry_store", Place.Type.JEWELRY_STORE).zza("laundry", Place.Type.LAUNDRY).zza("lawyer", Place.Type.LAWYER).zza("library", Place.Type.LIBRARY).zza("liquor_store", Place.Type.LIQUOR_STORE).zza("local_government_office", Place.Type.LOCAL_GOVERNMENT_OFFICE).zza("locality", Place.Type.LOCALITY).zza("locksmith", Place.Type.LOCKSMITH).zza("lodging", Place.Type.LODGING).zza("meal_delivery", Place.Type.MEAL_DELIVERY).zza("meal_takeaway", Place.Type.MEAL_TAKEAWAY).zza("mosque", Place.Type.MOSQUE).zza("movie_rental", Place.Type.MOVIE_RENTAL).zza("movie_theater", Place.Type.MOVIE_THEATER).zza("moving_company", Place.Type.MOVING_COMPANY).zza("museum", Place.Type.MUSEUM).zza("natural_feature", Place.Type.NATURAL_FEATURE).zza("neighborhood", Place.Type.NEIGHBORHOOD).zza("night_club", Place.Type.NIGHT_CLUB).zza("painter", Place.Type.PAINTER).zza("park", Place.Type.PARK).zza("parking", Place.Type.PARKING).zza("pet_store", Place.Type.PET_STORE).zza("pharmacy", Place.Type.PHARMACY).zza("physiotherapist", Place.Type.PHYSIOTHERAPIST).zza("place_of_worship", Place.Type.PLACE_OF_WORSHIP).zza("plumber", Place.Type.PLUMBER).zza("point_of_interest", Place.Type.POINT_OF_INTEREST).zza("police", Place.Type.POLICE).zza("political", Place.Type.POLITICAL).zza("post_box", Place.Type.POST_BOX).zza("post_office", Place.Type.POST_OFFICE).zza("postal_code", Place.Type.POSTAL_CODE).zza("postal_code_prefix", Place.Type.POSTAL_CODE_PREFIX).zza("postal_code_suffix", Place.Type.POSTAL_CODE_SUFFIX).zza("postal_town", Place.Type.POSTAL_TOWN).zza("premise", Place.Type.PREMISE).zza("real_estate_agency", Place.Type.REAL_ESTATE_AGENCY).zza("restaurant", Place.Type.RESTAURANT).zza("roofing_contractor", Place.Type.ROOFING_CONTRACTOR).zza("room", Place.Type.ROOM).zza("route", Place.Type.ROUTE).zza("rv_park", Place.Type.RV_PARK).zza("school", Place.Type.SCHOOL).zza("shoe_store", Place.Type.SHOE_STORE).zza("shopping_mall", Place.Type.SHOPPING_MALL).zza("spa", Place.Type.SPA).zza("stadium", Place.Type.STADIUM).zza("street_address", Place.Type.STREET_ADDRESS).zza("storage", Place.Type.STORAGE).zza("store", Place.Type.STORE).zza("sublocality", Place.Type.SUBLOCALITY).zza("sublocality_level_1", Place.Type.SUBLOCALITY_LEVEL_1).zza("sublocality_level_2", Place.Type.SUBLOCALITY_LEVEL_2).zza("sublocality_level_3", Place.Type.SUBLOCALITY_LEVEL_3).zza("sublocality_level_4", Place.Type.SUBLOCALITY_LEVEL_4).zza("sublocality_level_5", Place.Type.SUBLOCALITY_LEVEL_5).zza("subpremise", Place.Type.SUBPREMISE).zza("subway_station", Place.Type.SUBWAY_STATION).zza("supermarket", Place.Type.SUPERMARKET).zza("synagogue", Place.Type.SYNAGOGUE).zza("taxi_stand", Place.Type.TAXI_STAND).zza("train_station", Place.Type.TRAIN_STATION).zza("transit_station", Place.Type.TRANSIT_STATION).zza("travel_agency", Place.Type.TRAVEL_AGENCY).zza("university", Place.Type.UNIVERSITY).zza("veterinary_care", Place.Type.VETERINARY_CARE).zza("zoo", Place.Type.ZOO).zza();

    /* JADX WARN: Removed duplicated region for block: B:15:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static com.google.android.libraries.places.api.model.Place zza(com.google.android.libraries.places.internal.zzbx r14, java.util.List<java.lang.String> r15) throws com.google.android.gms.common.api.b {
        /*
            Method dump skipped, instruction units count: 491
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.places.internal.zzbz.zza(com.google.android.libraries.places.internal.zzbx, java.util.List):com.google.android.libraries.places.api.model.Place");
    }

    private static AddressComponent zza(zzbx.zzb zzbVar) throws b {
        if (zzbVar == null) {
            return null;
        }
        try {
            return AddressComponent.builder(zzbVar.zza(), zzbVar.zzc()).setShortName(zzbVar.zzb()).build();
        } catch (IllegalStateException | NullPointerException e) {
            throw zzb(String.format("AddressComponent not properly defined (%s).", e.getMessage()));
        }
    }

    private static TimeOfWeek zza(zzbx.zzc.zzb zzbVar) {
        DayOfWeek dayOfWeek;
        if (zzbVar == null) {
            return null;
        }
        zzgg.zza(zzbVar.zza() != null, "Unable to convert Pablo response to TimeOfWeek: The \"day\" field is missing.");
        zzgg.zza(zzbVar.zzb() != null, "Unable to convert Pablo response to TimeOfWeek: The \"time\" field is missing.");
        switch (zzbVar.zza().intValue()) {
            case 0:
                dayOfWeek = DayOfWeek.SUNDAY;
                break;
            case 1:
                dayOfWeek = DayOfWeek.MONDAY;
                break;
            case 2:
                dayOfWeek = DayOfWeek.TUESDAY;
                break;
            case 3:
                dayOfWeek = DayOfWeek.WEDNESDAY;
                break;
            case 4:
                dayOfWeek = DayOfWeek.THURSDAY;
                break;
            case 5:
                dayOfWeek = DayOfWeek.FRIDAY;
                break;
            case 6:
                dayOfWeek = DayOfWeek.SATURDAY;
                break;
            default:
                throw new IllegalArgumentException("pabloDayOfWeek can only be an integer between 0 and 6");
        }
        return TimeOfWeek.newInstance(dayOfWeek, zza(zzbVar.zzb()));
    }

    private static LocalTime zza(String str) {
        if (str == null) {
            return null;
        }
        String str2 = String.format("Unable to convert %s to LocalTime, must be of format \"hhmm\".", str);
        zzgg.zza(str.length() == 4, str2);
        try {
            return LocalTime.newInstance(Integer.parseInt(str.substring(0, 2)), Integer.parseInt(str.substring(2, 4)));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(str2, e);
        }
    }

    static List<Place.Type> zza(List<String> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (String str : list) {
            zzha<String, Place.Type> zzhaVar = zza;
            if (zzhaVar.containsKey(str)) {
                arrayList.add(zzhaVar.get(str));
            } else {
                z = true;
            }
        }
        if (z) {
            arrayList.add(Place.Type.OTHER);
        }
        return arrayList;
    }

    private static LatLng zza(zzbx.zza.zzb zzbVar) {
        if (zzbVar == null || zzbVar.zza() == null || zzbVar.zzb() == null) {
            return null;
        }
        return new LatLng(zzbVar.zza().doubleValue(), zzbVar.zzb().doubleValue());
    }

    private static b zzb(String str) {
        String strValueOf = String.valueOf(str);
        return new b(new Status(8, strValueOf.length() != 0 ? "Unexpected server error: ".concat(strValueOf) : new String("Unexpected server error: ")));
    }

    static <T> List<T> zzb(List<T> list) {
        return list != null ? list : new ArrayList();
    }

    private static <T> boolean zza(Collection<T> collection, T t) {
        if (t != null) {
            return collection.add(t);
        }
        return false;
    }
}
