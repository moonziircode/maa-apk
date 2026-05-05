package com.google.firebase.crashlytics.a.c;

import com.karumi.dexter.BuildConfig;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, String> f9761a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f9762b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f9763c;

    public w(int i, int i2) {
        this.f9762b = i;
        this.f9763c = i2;
    }

    public synchronized Map<String, String> a() {
        return Collections.unmodifiableMap(new HashMap(this.f9761a));
    }

    public synchronized void a(String str, String str2) {
        String strB = b(str);
        if (this.f9761a.size() < this.f9762b || this.f9761a.containsKey(strB)) {
            this.f9761a.put(strB, str2 == null ? BuildConfig.FLAVOR : a(str2));
        } else {
            com.google.firebase.crashlytics.a.c.a().d("Ignored entry \"" + str + "\" when adding custom keys. Maximum allowable: " + this.f9762b);
        }
    }

    public synchronized void a(Map<String, String> map) {
        int i = 0;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String strB = b(entry.getKey());
            if (this.f9761a.size() < this.f9762b || this.f9761a.containsKey(strB)) {
                String value = entry.getValue();
                this.f9761a.put(strB, value == null ? BuildConfig.FLAVOR : a(value));
            } else {
                i++;
            }
        }
        if (i > 0) {
            com.google.firebase.crashlytics.a.c.a().d("Ignored " + i + " entries when adding custom keys. Maximum allowable: " + this.f9762b);
        }
    }

    private String b(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Custom attribute key must not be null.");
        }
        return a(str);
    }

    public String a(String str) {
        if (str == null) {
            return str;
        }
        String strTrim = str.trim();
        int length = strTrim.length();
        int i = this.f9763c;
        return length > i ? strTrim.substring(0, i) : strTrim;
    }
}
