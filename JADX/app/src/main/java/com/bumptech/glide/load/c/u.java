package com.bumptech.glide.load.c;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import com.bumptech.glide.load.c.n;
import java.io.File;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class u<Data> implements n<String, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n<Uri, Data> f4268a;

    @Override // com.bumptech.glide.load.c.n
    public boolean a(String str) {
        return true;
    }

    public u(n<Uri, Data> nVar) {
        this.f4268a = nVar;
    }

    @Override // com.bumptech.glide.load.c.n
    public n.a<Data> a(String str, int i, int i2, com.bumptech.glide.load.i iVar) {
        Uri uriB = b(str);
        if (uriB == null || !this.f4268a.a(uriB)) {
            return null;
        }
        return this.f4268a.a(uriB, i, i2, iVar);
    }

    private static Uri b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.charAt(0) == '/') {
            return c(str);
        }
        Uri uri = Uri.parse(str);
        return uri.getScheme() == null ? c(str) : uri;
    }

    private static Uri c(String str) {
        return Uri.fromFile(new File(str));
    }

    public static class c implements o<String, InputStream> {
        @Override // com.bumptech.glide.load.c.o
        public n<String, InputStream> a(r rVar) {
            return new u(rVar.a(Uri.class, InputStream.class));
        }
    }

    public static class b implements o<String, ParcelFileDescriptor> {
        @Override // com.bumptech.glide.load.c.o
        public n<String, ParcelFileDescriptor> a(r rVar) {
            return new u(rVar.a(Uri.class, ParcelFileDescriptor.class));
        }
    }

    public static final class a implements o<String, AssetFileDescriptor> {
        @Override // com.bumptech.glide.load.c.o
        public n<String, AssetFileDescriptor> a(r rVar) {
            return new u(rVar.a(Uri.class, AssetFileDescriptor.class));
        }
    }
}
