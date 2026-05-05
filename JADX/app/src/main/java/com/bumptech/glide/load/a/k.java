package com.bumptech.glide.load.a;

import com.bumptech.glide.load.a.e;
import com.bumptech.glide.load.d.a.w;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class k implements e<InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w f3962a;

    public k(InputStream inputStream, com.bumptech.glide.load.b.a.b bVar) {
        w wVar = new w(inputStream, bVar);
        this.f3962a = wVar;
        wVar.mark(5242880);
    }

    @Override // com.bumptech.glide.load.a.e
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InputStream a() throws IOException {
        this.f3962a.reset();
        return this.f3962a;
    }

    @Override // com.bumptech.glide.load.a.e
    public void b() {
        this.f3962a.b();
    }

    public void d() {
        this.f3962a.a();
    }

    public static final class a implements e.a<InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.bumptech.glide.load.b.a.b f3963a;

        public a(com.bumptech.glide.load.b.a.b bVar) {
            this.f3963a = bVar;
        }

        @Override // com.bumptech.glide.load.a.e.a
        public e<InputStream> a(InputStream inputStream) {
            return new k(inputStream, this.f3963a);
        }

        @Override // com.bumptech.glide.load.a.e.a
        public Class<InputStream> a() {
            return InputStream.class;
        }
    }
}
