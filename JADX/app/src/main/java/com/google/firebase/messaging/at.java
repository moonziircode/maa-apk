package com.google.firebase.messaging;

import android.text.TextUtils;
import android.util.Log;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
final class at {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f10266a = Pattern.compile("[a-zA-Z0-9-_.~%]{1,900}");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f10267b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f10268c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f10269d;

    private at(String str, String str2) {
        this.f10267b = a(str2, str);
        this.f10268c = str;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(str2).length());
        sb.append(str);
        sb.append("!");
        sb.append(str2);
        this.f10269d = sb.toString();
    }

    public static at a(String str) {
        return new at("S", str);
    }

    private static String a(String str, String str2) {
        if (str != null && str.startsWith("/topics/")) {
            Log.w("FirebaseMessaging", String.format("Format /topics/topic-name is deprecated. Only 'topic-name' should be used in %s.", str2));
            str = str.substring(8);
        }
        if (str == null || !f10266a.matcher(str).matches()) {
            throw new IllegalArgumentException(String.format("Invalid topic name: %s does not match the allowed format %s.", str, "[a-zA-Z0-9-_.~%]{1,900}"));
        }
        return str;
    }

    static at b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split("!", -1);
        if (strArrSplit.length != 2) {
            return null;
        }
        return new at(strArrSplit[0], strArrSplit[1]);
    }

    public String a() {
        return this.f10267b;
    }

    public String b() {
        return this.f10268c;
    }

    public String c() {
        return this.f10269d;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof at)) {
            return false;
        }
        at atVar = (at) obj;
        return this.f10267b.equals(atVar.f10267b) && this.f10268c.equals(atVar.f10268c);
    }

    public int hashCode() {
        return com.google.android.gms.common.internal.p.a(this.f10268c, this.f10267b);
    }
}
