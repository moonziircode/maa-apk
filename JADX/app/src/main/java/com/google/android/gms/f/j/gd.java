package com.google.android.gms.f.j;

import android.net.Uri;
import com.karumi.dexter.BuildConfig;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class gd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, Map<String, String>> f5972a;

    gd(Map<String, Map<String, String>> map) {
        this.f5972a = map;
    }

    public final String a(Uri uri, String str, String str2, String str3) {
        if (uri == null) {
            return null;
        }
        Map<String, String> map = this.f5972a.get(uri.toString());
        if (map == null) {
            return null;
        }
        String strValueOf = String.valueOf(str3);
        return map.get(strValueOf.length() != 0 ? BuildConfig.FLAVOR.concat(strValueOf) : new String(BuildConfig.FLAVOR));
    }
}
