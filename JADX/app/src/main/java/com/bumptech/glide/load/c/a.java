package com.bumptech.glide.load.c;

import android.content.res.AssetManager;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.c.n;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class a<Data> implements n<Uri, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f4176a = 22;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AssetManager f4177b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC0102a<Data> f4178c;

    /* JADX INFO: renamed from: com.bumptech.glide.load.c.a$a, reason: collision with other inner class name */
    public interface InterfaceC0102a<Data> {
        com.bumptech.glide.load.a.d<Data> a(AssetManager assetManager, String str);
    }

    public a(AssetManager assetManager, InterfaceC0102a<Data> interfaceC0102a) {
        this.f4177b = assetManager;
        this.f4178c = interfaceC0102a;
    }

    @Override // com.bumptech.glide.load.c.n
    public n.a<Data> a(Uri uri, int i, int i2, com.bumptech.glide.load.i iVar) {
        return new n.a<>(new com.bumptech.glide.g.d(uri), this.f4178c.a(this.f4177b, uri.toString().substring(f4176a)));
    }

    @Override // com.bumptech.glide.load.c.n
    public boolean a(Uri uri) {
        return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && "android_asset".equals(uri.getPathSegments().get(0));
    }

    public static class c implements InterfaceC0102a<InputStream>, o<Uri, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AssetManager f4180a;

        public c(AssetManager assetManager) {
            this.f4180a = assetManager;
        }

        @Override // com.bumptech.glide.load.c.o
        public n<Uri, InputStream> a(r rVar) {
            return new a(this.f4180a, this);
        }

        @Override // com.bumptech.glide.load.c.a.InterfaceC0102a
        public com.bumptech.glide.load.a.d<InputStream> a(AssetManager assetManager, String str) {
            return new com.bumptech.glide.load.a.n(assetManager, str);
        }
    }

    public static class b implements InterfaceC0102a<ParcelFileDescriptor>, o<Uri, ParcelFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AssetManager f4179a;

        public b(AssetManager assetManager) {
            this.f4179a = assetManager;
        }

        @Override // com.bumptech.glide.load.c.o
        public n<Uri, ParcelFileDescriptor> a(r rVar) {
            return new a(this.f4179a, this);
        }

        @Override // com.bumptech.glide.load.c.a.InterfaceC0102a
        public com.bumptech.glide.load.a.d<ParcelFileDescriptor> a(AssetManager assetManager, String str) {
            return new com.bumptech.glide.load.a.h(assetManager, str);
        }
    }
}
