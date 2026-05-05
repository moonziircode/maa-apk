package com.bumptech.glide.load.c.a;

import com.bumptech.glide.load.c.g;
import com.bumptech.glide.load.c.n;
import com.bumptech.glide.load.c.o;
import com.bumptech.glide.load.c.r;
import com.bumptech.glide.load.i;
import java.io.InputStream;
import java.net.URL;

/* JADX INFO: loaded from: classes.dex */
public class f implements n<URL, InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n<g, InputStream> f4200a;

    @Override // com.bumptech.glide.load.c.n
    public boolean a(URL url) {
        return true;
    }

    public f(n<g, InputStream> nVar) {
        this.f4200a = nVar;
    }

    @Override // com.bumptech.glide.load.c.n
    public n.a<InputStream> a(URL url, int i, int i2, i iVar) {
        return this.f4200a.a(new g(url), i, i2, iVar);
    }

    public static class a implements o<URL, InputStream> {
        @Override // com.bumptech.glide.load.c.o
        public n<URL, InputStream> a(r rVar) {
            return new f(rVar.a(g.class, InputStream.class));
        }
    }
}
