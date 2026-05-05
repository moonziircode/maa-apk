package com.bumptech.glide.load.c.a;

import android.content.Context;
import android.net.Uri;
import com.bumptech.glide.load.c.n;
import com.bumptech.glide.load.c.o;
import com.bumptech.glide.load.c.r;
import com.bumptech.glide.load.d.a.ab;
import com.bumptech.glide.load.i;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class d implements n<Uri, InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f4188a;

    public d(Context context) {
        this.f4188a = context.getApplicationContext();
    }

    @Override // com.bumptech.glide.load.c.n
    public n.a<InputStream> a(Uri uri, int i, int i2, i iVar) {
        if (com.bumptech.glide.load.a.a.b.a(i, i2) && a(iVar)) {
            return new n.a<>(new com.bumptech.glide.g.d(uri), com.bumptech.glide.load.a.a.c.b(this.f4188a, uri));
        }
        return null;
    }

    private boolean a(i iVar) {
        Long l = (Long) iVar.a(ab.f4288a);
        return l != null && l.longValue() == -1;
    }

    @Override // com.bumptech.glide.load.c.n
    public boolean a(Uri uri) {
        return com.bumptech.glide.load.a.a.b.b(uri);
    }

    public static class a implements o<Uri, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f4189a;

        public a(Context context) {
            this.f4189a = context;
        }

        @Override // com.bumptech.glide.load.c.o
        public n<Uri, InputStream> a(r rVar) {
            return new d(this.f4189a);
        }
    }
}
