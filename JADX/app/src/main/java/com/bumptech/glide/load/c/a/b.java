package com.bumptech.glide.load.c.a;

import android.net.Uri;
import com.bumptech.glide.load.c.g;
import com.bumptech.glide.load.c.n;
import com.bumptech.glide.load.c.o;
import com.bumptech.glide.load.c.r;
import com.bumptech.glide.load.i;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class b implements n<Uri, InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set<String> f4184a = Collections.unmodifiableSet(new HashSet(Arrays.asList("http", "https")));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n<g, InputStream> f4185b;

    public b(n<g, InputStream> nVar) {
        this.f4185b = nVar;
    }

    @Override // com.bumptech.glide.load.c.n
    public n.a<InputStream> a(Uri uri, int i, int i2, i iVar) {
        return this.f4185b.a(new g(uri.toString()), i, i2, iVar);
    }

    @Override // com.bumptech.glide.load.c.n
    public boolean a(Uri uri) {
        return f4184a.contains(uri.getScheme());
    }

    public static class a implements o<Uri, InputStream> {
        @Override // com.bumptech.glide.load.c.o
        public n<Uri, InputStream> a(r rVar) {
            return new b(rVar.a(g.class, InputStream.class));
        }
    }
}
