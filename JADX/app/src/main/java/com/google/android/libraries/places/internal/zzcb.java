package com.google.android.libraries.places.internal;

import android.text.TextUtils;
import com.google.android.libraries.places.api.net.PlacesStatusCodes;

/* JADX INFO: loaded from: classes.dex */
public final class zzcb {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static int zza(String str) {
        if (str == null) {
            return 13;
        }
        byte b2 = -1;
        switch (str.hashCode()) {
            case -1698126997:
                if (str.equals("REQUEST_DENIED")) {
                    b2 = 3;
                }
                break;
            case -1125000185:
                if (str.equals("INVALID_REQUEST")) {
                    b2 = 4;
                }
                break;
            case -813482689:
                if (str.equals("ZERO_RESULTS")) {
                    b2 = 1;
                }
                break;
            case 2524:
                if (str.equals("OK")) {
                    b2 = 0;
                }
                break;
            case 1023286998:
                if (str.equals("NOT_FOUND")) {
                    b2 = 5;
                }
                break;
            case 1776037267:
                if (str.equals("UNKNOWN_ERROR")) {
                    b2 = 6;
                }
                break;
            case 1831775833:
                if (str.equals("OVER_QUERY_LIMIT")) {
                    b2 = 2;
                }
                break;
        }
        if (b2 == 0 || b2 == 1) {
            return 0;
        }
        if (b2 == 2) {
            return PlacesStatusCodes.OVER_QUERY_LIMIT;
        }
        if (b2 == 3) {
            return PlacesStatusCodes.REQUEST_DENIED;
        }
        if (b2 == 4) {
            return PlacesStatusCodes.INVALID_REQUEST;
        }
        if (b2 != 5) {
            return 13;
        }
        return PlacesStatusCodes.NOT_FOUND;
    }

    public static String zza(String str, String str2) {
        return TextUtils.isEmpty(str2) ? str : str2;
    }
}
