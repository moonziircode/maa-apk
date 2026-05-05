package com.bumptech.glide.f.b;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public class a implements e<Drawable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f3848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f3849b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f3850c;

    protected a(int i, boolean z) {
        this.f3848a = i;
        this.f3849b = z;
    }

    @Override // com.bumptech.glide.f.b.e
    public d<Drawable> a(com.bumptech.glide.load.a aVar, boolean z) {
        if (aVar == com.bumptech.glide.load.a.MEMORY_CACHE) {
            return c.b();
        }
        return a();
    }

    private d<Drawable> a() {
        if (this.f3850c == null) {
            this.f3850c = new b(this.f3848a, this.f3849b);
        }
        return this.f3850c;
    }

    /* JADX INFO: renamed from: com.bumptech.glide.f.b.a$a, reason: collision with other inner class name */
    public static class C0095a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f3851a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f3852b;

        public C0095a() {
            this(300);
        }

        public C0095a(int i) {
            this.f3851a = i;
        }

        public a a() {
            return new a(this.f3851a, this.f3852b);
        }
    }
}
