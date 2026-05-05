package com.bumptech.glide.h.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    abstract void a(boolean z);

    public abstract void b();

    public static c a() {
        return new a();
    }

    private c() {
    }

    private static class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private volatile boolean f3893a;

        a() {
            super();
        }

        @Override // com.bumptech.glide.h.a.c
        public void b() {
            if (this.f3893a) {
                throw new IllegalStateException("Already released");
            }
        }

        @Override // com.bumptech.glide.h.a.c
        public void a(boolean z) {
            this.f3893a = z;
        }
    }
}
