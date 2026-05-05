package com.bumptech.glide.f;

/* JADX INFO: loaded from: classes.dex */
public interface d {
    boolean b(c cVar);

    boolean c(c cVar);

    boolean d(c cVar);

    void e(c cVar);

    void f(c cVar);

    boolean g();

    d h();

    public enum a {
        RUNNING(false),
        PAUSED(false),
        CLEARED(false),
        SUCCESS(true),
        FAILED(true);

        private final boolean f;

        a(boolean z) {
            this.f = z;
        }

        boolean a() {
            return this.f;
        }
    }
}
