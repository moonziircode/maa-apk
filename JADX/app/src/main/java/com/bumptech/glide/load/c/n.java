package com.bumptech.glide.load.c;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface n<Model, Data> {
    a<Data> a(Model model, int i, int i2, com.bumptech.glide.load.i iVar);

    boolean a(Model model);

    public static class a<Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.bumptech.glide.load.g f4241a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List<com.bumptech.glide.load.g> f4242b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final com.bumptech.glide.load.a.d<Data> f4243c;

        public a(com.bumptech.glide.load.g gVar, com.bumptech.glide.load.a.d<Data> dVar) {
            this(gVar, Collections.emptyList(), dVar);
        }

        public a(com.bumptech.glide.load.g gVar, List<com.bumptech.glide.load.g> list, com.bumptech.glide.load.a.d<Data> dVar) {
            this.f4241a = (com.bumptech.glide.load.g) com.bumptech.glide.h.j.a(gVar);
            this.f4242b = (List) com.bumptech.glide.h.j.a(list);
            this.f4243c = (com.bumptech.glide.load.a.d) com.bumptech.glide.h.j.a(dVar);
        }
    }
}
