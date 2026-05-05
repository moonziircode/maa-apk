package com.bumptech.glide.load.c;

import com.bumptech.glide.load.a.d;
import com.bumptech.glide.load.c.n;

/* JADX INFO: loaded from: classes.dex */
public class v<Model> implements n<Model, Model> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final v<?> f4269a = new v<>();

    @Override // com.bumptech.glide.load.c.n
    public boolean a(Model model) {
        return true;
    }

    public static <T> v<T> a() {
        return (v<T>) f4269a;
    }

    @Deprecated
    public v() {
    }

    @Override // com.bumptech.glide.load.c.n
    public n.a<Model> a(Model model, int i, int i2, com.bumptech.glide.load.i iVar) {
        return new n.a<>(new com.bumptech.glide.g.d(model), new b(model));
    }

    private static class b<Model> implements com.bumptech.glide.load.a.d<Model> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Model f4271a;

        @Override // com.bumptech.glide.load.a.d
        public void b() {
        }

        @Override // com.bumptech.glide.load.a.d
        public void c() {
        }

        b(Model model) {
            this.f4271a = model;
        }

        @Override // com.bumptech.glide.load.a.d
        public void a(com.bumptech.glide.f fVar, d.a<? super Model> aVar) {
            aVar.a(this.f4271a);
        }

        @Override // com.bumptech.glide.load.a.d
        public Class<Model> a() {
            return (Class<Model>) this.f4271a.getClass();
        }

        @Override // com.bumptech.glide.load.a.d
        public com.bumptech.glide.load.a d() {
            return com.bumptech.glide.load.a.LOCAL;
        }
    }

    public static class a<Model> implements o<Model, Model> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final a<?> f4270a = new a<>();

        public static <T> a<T> a() {
            return (a<T>) f4270a;
        }

        @Deprecated
        public a() {
        }

        @Override // com.bumptech.glide.load.c.o
        public n<Model, Model> a(r rVar) {
            return v.a();
        }
    }
}
