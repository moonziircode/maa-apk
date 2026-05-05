package com.bumptech.glide.load.c;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.c.n;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class w<Data> implements n<Uri, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set<String> f4272a = Collections.unmodifiableSet(new HashSet(Arrays.asList("file", "android.resource", "content")));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c<Data> f4273b;

    public interface c<Data> {
        com.bumptech.glide.load.a.d<Data> a(Uri uri);
    }

    public w(c<Data> cVar) {
        this.f4273b = cVar;
    }

    @Override // com.bumptech.glide.load.c.n
    public n.a<Data> a(Uri uri, int i, int i2, com.bumptech.glide.load.i iVar) {
        return new n.a<>(new com.bumptech.glide.g.d(uri), this.f4273b.a(uri));
    }

    @Override // com.bumptech.glide.load.c.n
    public boolean a(Uri uri) {
        return f4272a.contains(uri.getScheme());
    }

    public static class d implements o<Uri, InputStream>, c<InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentResolver f4276a;

        public d(ContentResolver contentResolver) {
            this.f4276a = contentResolver;
        }

        @Override // com.bumptech.glide.load.c.w.c
        public com.bumptech.glide.load.a.d<InputStream> a(Uri uri) {
            return new com.bumptech.glide.load.a.o(this.f4276a, uri);
        }

        @Override // com.bumptech.glide.load.c.o
        public n<Uri, InputStream> a(r rVar) {
            return new w(this);
        }
    }

    public static class b implements o<Uri, ParcelFileDescriptor>, c<ParcelFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentResolver f4275a;

        public b(ContentResolver contentResolver) {
            this.f4275a = contentResolver;
        }

        @Override // com.bumptech.glide.load.c.w.c
        public com.bumptech.glide.load.a.d<ParcelFileDescriptor> a(Uri uri) {
            return new com.bumptech.glide.load.a.i(this.f4275a, uri);
        }

        @Override // com.bumptech.glide.load.c.o
        public n<Uri, ParcelFileDescriptor> a(r rVar) {
            return new w(this);
        }
    }

    public static final class a implements o<Uri, AssetFileDescriptor>, c<AssetFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentResolver f4274a;

        public a(ContentResolver contentResolver) {
            this.f4274a = contentResolver;
        }

        @Override // com.bumptech.glide.load.c.o
        public n<Uri, AssetFileDescriptor> a(r rVar) {
            return new w(this);
        }

        @Override // com.bumptech.glide.load.c.w.c
        public com.bumptech.glide.load.a.d<AssetFileDescriptor> a(Uri uri) {
            return new com.bumptech.glide.load.a.a(this.f4274a, uri);
        }
    }
}
