package com.google.firebase.messaging.a;

import com.google.android.gms.f.g.ad;
import com.karumi.dexter.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final a f10195a = new C0226a().a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f10196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f10197c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f10198d;
    private final c e;
    private final d f;
    private final String g;
    private final String h;
    private final int i;
    private final int j;
    private final String k;
    private final long l;
    private final b m;
    private final String n;
    private final long o;
    private final String p;

    /* JADX INFO: renamed from: com.google.firebase.messaging.a.a$a, reason: collision with other inner class name */
    public static final class C0226a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f10199a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f10200b = BuildConfig.FLAVOR;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f10201c = BuildConfig.FLAVOR;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private c f10202d = c.UNKNOWN;
        private d e = d.UNKNOWN_OS;
        private String f = BuildConfig.FLAVOR;
        private String g = BuildConfig.FLAVOR;
        private int h = 0;
        private int i = 0;
        private String j = BuildConfig.FLAVOR;
        private long k = 0;
        private b l = b.UNKNOWN_EVENT;
        private String m = BuildConfig.FLAVOR;
        private long n = 0;
        private String o = BuildConfig.FLAVOR;

        C0226a() {
        }

        public C0226a a(int i) {
            this.i = i;
            return this;
        }

        public C0226a a(long j) {
            this.f10199a = j;
            return this;
        }

        public C0226a a(b bVar) {
            this.l = bVar;
            return this;
        }

        public C0226a a(c cVar) {
            this.f10202d = cVar;
            return this;
        }

        public C0226a a(d dVar) {
            this.e = dVar;
            return this;
        }

        public C0226a a(String str) {
            this.f10200b = str;
            return this;
        }

        public a a() {
            return new a(this.f10199a, this.f10200b, this.f10201c, this.f10202d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o);
        }

        public C0226a b(String str) {
            this.f10201c = str;
            return this;
        }

        public C0226a c(String str) {
            this.f = str;
            return this;
        }

        public C0226a d(String str) {
            this.g = str;
            return this;
        }

        public C0226a e(String str) {
            this.j = str;
            return this;
        }

        public C0226a f(String str) {
            this.m = str;
            return this;
        }

        public C0226a g(String str) {
            this.o = str;
            return this;
        }
    }

    public enum b implements ad {
        UNKNOWN_EVENT(0),
        MESSAGE_DELIVERED(1),
        MESSAGE_OPEN(2);


        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f10206d;

        b(int i) {
            this.f10206d = i;
        }

        @Override // com.google.android.gms.f.g.ad
        public int a() {
            return this.f10206d;
        }
    }

    public enum c implements ad {
        UNKNOWN(0),
        DATA_MESSAGE(1),
        TOPIC(2),
        DISPLAY_NOTIFICATION(3);

        private final int e;

        c(int i) {
            this.e = i;
        }

        @Override // com.google.android.gms.f.g.ad
        public int a() {
            return this.e;
        }
    }

    public enum d implements ad {
        UNKNOWN_OS(0),
        ANDROID(1),
        IOS(2),
        WEB(3);

        private final int e;

        d(int i) {
            this.e = i;
        }

        @Override // com.google.android.gms.f.g.ad
        public int a() {
            return this.e;
        }
    }

    a(long j, String str, String str2, c cVar, d dVar, String str3, String str4, int i, int i2, String str5, long j2, b bVar, String str6, long j3, String str7) {
        this.f10196b = j;
        this.f10197c = str;
        this.f10198d = str2;
        this.e = cVar;
        this.f = dVar;
        this.g = str3;
        this.h = str4;
        this.i = i;
        this.j = i2;
        this.k = str5;
        this.l = j2;
        this.m = bVar;
        this.n = str6;
        this.o = j3;
        this.p = str7;
    }

    public static C0226a a() {
        return new C0226a();
    }

    public long b() {
        return this.f10196b;
    }

    public String c() {
        return this.f10197c;
    }

    public String d() {
        return this.f10198d;
    }

    public c e() {
        return this.e;
    }

    public d f() {
        return this.f;
    }

    public String g() {
        return this.g;
    }

    public String h() {
        return this.h;
    }

    public int i() {
        return this.i;
    }

    public int j() {
        return this.j;
    }

    public String k() {
        return this.k;
    }

    public long l() {
        return this.l;
    }

    public b m() {
        return this.m;
    }

    public String n() {
        return this.n;
    }

    public long o() {
        return this.o;
    }

    public String p() {
        return this.p;
    }
}
