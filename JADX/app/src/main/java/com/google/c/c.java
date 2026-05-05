package com.google.c;

import com.karumi.dexter.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f9199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.google.c.c.b f9200b;

    public c(b bVar) {
        if (bVar == null) {
            throw new IllegalArgumentException("Binarizer must be non-null.");
        }
        this.f9199a = bVar;
    }

    public int a() {
        return this.f9199a.c();
    }

    public int b() {
        return this.f9199a.d();
    }

    public com.google.c.c.a a(int i, com.google.c.c.a aVar) throws k {
        return this.f9199a.a(i, aVar);
    }

    public com.google.c.c.b c() throws k {
        if (this.f9200b == null) {
            this.f9200b = this.f9199a.b();
        }
        return this.f9200b;
    }

    public boolean d() {
        return this.f9199a.a().b();
    }

    public c e() {
        return new c(this.f9199a.a(this.f9199a.a().d()));
    }

    public String toString() {
        try {
            return c().toString();
        } catch (k unused) {
            return BuildConfig.FLAVOR;
        }
    }
}
