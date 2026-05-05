package com.bumptech.glide.load.b.a;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes.dex */
class c implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f3984a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h<a, Bitmap> f3985b = new h<>();

    c() {
    }

    @Override // com.bumptech.glide.load.b.a.l
    public void a(Bitmap bitmap) {
        this.f3985b.a(this.f3984a.a(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig()), bitmap);
    }

    @Override // com.bumptech.glide.load.b.a.l
    public Bitmap a(int i, int i2, Bitmap.Config config) {
        return this.f3985b.a(this.f3984a.a(i, i2, config));
    }

    @Override // com.bumptech.glide.load.b.a.l
    public Bitmap a() {
        return this.f3985b.a();
    }

    @Override // com.bumptech.glide.load.b.a.l
    public String b(Bitmap bitmap) {
        return d(bitmap);
    }

    @Override // com.bumptech.glide.load.b.a.l
    public String b(int i, int i2, Bitmap.Config config) {
        return c(i, i2, config);
    }

    @Override // com.bumptech.glide.load.b.a.l
    public int c(Bitmap bitmap) {
        return com.bumptech.glide.h.k.a(bitmap);
    }

    public String toString() {
        return "AttributeStrategy:\n  " + this.f3985b;
    }

    private static String d(Bitmap bitmap) {
        return c(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig());
    }

    static String c(int i, int i2, Bitmap.Config config) {
        return "[" + i + "x" + i2 + "], " + config;
    }

    static class b extends d<a> {
        b() {
        }

        a a(int i, int i2, Bitmap.Config config) {
            a aVarC = c();
            aVarC.a(i, i2, config);
            return aVarC;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.bumptech.glide.load.b.a.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a b() {
            return new a(this);
        }
    }

    static class a implements m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b f3986a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f3987b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f3988c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Bitmap.Config f3989d;

        public a(b bVar) {
            this.f3986a = bVar;
        }

        public void a(int i, int i2, Bitmap.Config config) {
            this.f3987b = i;
            this.f3988c = i2;
            this.f3989d = config;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f3987b == aVar.f3987b && this.f3988c == aVar.f3988c && this.f3989d == aVar.f3989d;
        }

        public int hashCode() {
            int i = ((this.f3987b * 31) + this.f3988c) * 31;
            Bitmap.Config config = this.f3989d;
            return i + (config != null ? config.hashCode() : 0);
        }

        public String toString() {
            return c.c(this.f3987b, this.f3988c, this.f3989d);
        }

        @Override // com.bumptech.glide.load.b.a.m
        public void a() {
            this.f3986a.a(this);
        }
    }
}
