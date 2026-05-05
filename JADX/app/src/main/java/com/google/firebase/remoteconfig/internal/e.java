package com.google.firebase.remoteconfig.internal;

import android.content.SharedPreferences;
import com.google.firebase.remoteconfig.g;
import java.util.Date;

/* JADX INFO: loaded from: classes2.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Date f10594a = new Date(-1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Date f10595b = new Date(-1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SharedPreferences f10596c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f10597d = new Object();
    private final Object e = new Object();

    public e(SharedPreferences sharedPreferences) {
        this.f10596c = sharedPreferences;
    }

    public long a() {
        return this.f10596c.getLong("fetch_timeout_in_seconds", 60L);
    }

    public long b() {
        return this.f10596c.getLong("minimum_fetch_interval_in_seconds", c.f10582a);
    }

    Date c() {
        return new Date(this.f10596c.getLong("last_fetch_time_in_millis", -1L));
    }

    String d() {
        return this.f10596c.getString("last_fetch_etag", null);
    }

    public com.google.firebase.remoteconfig.e e() {
        g gVarA;
        synchronized (this.f10597d) {
            long j = this.f10596c.getLong("last_fetch_time_in_millis", -1L);
            int i = this.f10596c.getInt("last_fetch_status", 0);
            gVarA = g.b().a(i).a(j).a(new g.a().a(this.f10596c.getLong("fetch_timeout_in_seconds", 60L)).b(this.f10596c.getLong("minimum_fetch_interval_in_seconds", c.f10582a)).a()).a();
        }
        return gVarA;
    }

    void a(Date date) {
        synchronized (this.f10597d) {
            this.f10596c.edit().putInt("last_fetch_status", -1).putLong("last_fetch_time_in_millis", date.getTime()).apply();
        }
    }

    void f() {
        synchronized (this.f10597d) {
            this.f10596c.edit().putInt("last_fetch_status", 1).apply();
        }
    }

    void g() {
        synchronized (this.f10597d) {
            this.f10596c.edit().putInt("last_fetch_status", 2).apply();
        }
    }

    void a(String str) {
        synchronized (this.f10597d) {
            this.f10596c.edit().putString("last_fetch_etag", str).apply();
        }
    }

    a h() {
        a aVar;
        synchronized (this.e) {
            aVar = new a(this.f10596c.getInt("num_failed_fetches", 0), new Date(this.f10596c.getLong("backoff_end_time_in_millis", -1L)));
        }
        return aVar;
    }

    void a(int i, Date date) {
        synchronized (this.e) {
            this.f10596c.edit().putInt("num_failed_fetches", i).putLong("backoff_end_time_in_millis", date.getTime()).apply();
        }
    }

    void i() {
        a(0, f10595b);
    }

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f10598a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Date f10599b;

        a(int i, Date date) {
            this.f10598a = i;
            this.f10599b = date;
        }

        int a() {
            return this.f10598a;
        }

        Date b() {
            return this.f10599b;
        }
    }
}
