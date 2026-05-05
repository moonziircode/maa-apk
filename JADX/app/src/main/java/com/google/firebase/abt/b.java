package com.google.firebase.abt;

import android.text.TextUtils;
import com.google.firebase.analytics.connector.a;
import com.karumi.dexter.BuildConfig;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f9523c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f9524d;
    private final String e;
    private final Date f;
    private final long g;
    private final long h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f9522b = {"experimentId", "experimentStartTime", "timeToLiveMillis", "triggerTimeoutMillis", "variantId"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final DateFormat f9521a = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US);

    public b(String str, String str2, String str3, Date date, long j, long j2) {
        this.f9523c = str;
        this.f9524d = str2;
        this.e = str3;
        this.f = date;
        this.g = j;
        this.h = j2;
    }

    static b a(Map<String, String> map) throws a {
        b(map);
        try {
            return new b(map.get("experimentId"), map.get("variantId"), map.containsKey("triggerEvent") ? map.get("triggerEvent") : BuildConfig.FLAVOR, f9521a.parse(map.get("experimentStartTime")), Long.parseLong(map.get("triggerTimeoutMillis")), Long.parseLong(map.get("timeToLiveMillis")));
        } catch (NumberFormatException e) {
            throw new a("Could not process experiment: one of the durations could not be converted into a long.", e);
        } catch (ParseException e2) {
            throw new a("Could not process experiment: parsing experiment start time failed.", e2);
        }
    }

    String a() {
        return this.f9523c;
    }

    long b() {
        return this.f.getTime();
    }

    private static void b(Map<String, String> map) throws a {
        ArrayList arrayList = new ArrayList();
        for (String str : f9522b) {
            if (!map.containsKey(str)) {
                arrayList.add(str);
            }
        }
        if (!arrayList.isEmpty()) {
            throw new a(String.format("The following keys are missing from the experiment info map: %s", arrayList));
        }
    }

    a.c a(String str) {
        a.c cVar = new a.c();
        cVar.f9534a = str;
        cVar.m = b();
        cVar.f9535b = this.f9523c;
        cVar.f9536c = this.f9524d;
        cVar.f9537d = TextUtils.isEmpty(this.e) ? null : this.e;
        cVar.e = this.g;
        cVar.j = this.h;
        return cVar;
    }
}
