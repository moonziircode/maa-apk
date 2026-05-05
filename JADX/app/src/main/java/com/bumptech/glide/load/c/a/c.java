package com.bumptech.glide.load.c.a;

import android.content.Context;
import android.net.Uri;
import com.bumptech.glide.load.c.n;
import com.bumptech.glide.load.c.o;
import com.bumptech.glide.load.c.r;
import com.bumptech.glide.load.i;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class c implements n<Uri, InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f4186a;

    public c(Context context) {
        this.f4186a = context.getApplicationContext();
    }

    @Override // com.bumptech.glide.load.c.n
    public n.a<InputStream> a(Uri uri, int i, int i2, i iVar) {
        if (com.bumptech.glide.load.a.a.b.a(i, i2)) {
            return new n.a<>(new com.bumptech.glide.g.d(uri), com.bumptech.glide.load.a.a.c.a(this.f4186a, uri));
        }
        return null;
    }

    @Override // com.bumptech.glide.load.c.n
    public boolean a(Uri uri) {
        return com.bumptech.glide.load.a.a.b.c(uri);
    }

    public static class a implements o<Uri, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f4187a;

        public a(Context context) {
            this.f4187a = context;
        }

        @Override // com.bumptech.glide.load.c.o
        public n<Uri, InputStream> a(r rVar) {
            return new c(this.f4187a);
        }
    }
}
