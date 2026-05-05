package com.google.firebase.d;

import android.content.Context;
import android.content.SharedPreferences;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static d f10092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final SimpleDateFormat f10093b = new SimpleDateFormat("dd/MM/yyyy z");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SharedPreferences f10094c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SharedPreferences f10095d;

    private d(Context context) {
        this.f10094c = context.getSharedPreferences("FirebaseAppHeartBeat", 0);
        this.f10095d = context.getSharedPreferences("FirebaseAppHeartBeatStorage", 0);
    }

    static synchronized d a(Context context) {
        if (f10092a == null) {
            f10092a = new d(context);
        }
        return f10092a;
    }

    static boolean a(long j, long j2) {
        Date date = new Date(j);
        Date date2 = new Date(j2);
        SimpleDateFormat simpleDateFormat = f10093b;
        return !simpleDateFormat.format(date).equals(simpleDateFormat.format(date2));
    }

    synchronized boolean a(String str, long j) {
        if (this.f10094c.contains(str)) {
            if (!a(this.f10094c.getLong(str, -1L), j)) {
                return false;
            }
            this.f10094c.edit().putLong(str, j).apply();
            return true;
        }
        this.f10094c.edit().putLong(str, j).apply();
        return true;
    }

    synchronized boolean a(long j) {
        return a("fire-global", j);
    }
}
