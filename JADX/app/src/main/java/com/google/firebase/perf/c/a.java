package com.google.firebase.perf.c;

import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile a f10370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f10371b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f10372c;

    public static a a() {
        if (f10370a == null) {
            synchronized (a.class) {
                if (f10370a == null) {
                    f10370a = new a();
                }
            }
        }
        return f10370a;
    }

    public a(c cVar) {
        this.f10372c = false;
        this.f10371b = cVar == null ? c.a() : cVar;
    }

    private a() {
        this(null);
    }

    public void a(boolean z) {
        this.f10372c = z;
    }

    public void a(String str) {
        if (this.f10372c) {
            this.f10371b.a(str);
        }
    }

    public void a(String str, Object... objArr) {
        if (this.f10372c) {
            this.f10371b.a(String.format(Locale.ENGLISH, str, objArr));
        }
    }

    public void b(String str) {
        if (this.f10372c) {
            this.f10371b.b(str);
        }
    }

    public void b(String str, Object... objArr) {
        if (this.f10372c) {
            this.f10371b.b(String.format(Locale.ENGLISH, str, objArr));
        }
    }

    public void c(String str) {
        if (this.f10372c) {
            this.f10371b.c(str);
        }
    }

    public void c(String str, Object... objArr) {
        if (this.f10372c) {
            this.f10371b.c(String.format(Locale.ENGLISH, str, objArr));
        }
    }

    public void d(String str) {
        if (this.f10372c) {
            this.f10371b.d(str);
        }
    }

    public void d(String str, Object... objArr) {
        if (this.f10372c) {
            this.f10371b.d(String.format(Locale.ENGLISH, str, objArr));
        }
    }
}
