package com.bumptech.glide.load.d.a;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
interface s {
    Bitmap a(BitmapFactory.Options options) throws IOException;

    ImageHeaderParser.ImageType a() throws IOException;

    int b() throws IOException;

    void c();

    public static final class a implements s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.bumptech.glide.load.a.k f4332a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.bumptech.glide.load.b.a.b f4333b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List<ImageHeaderParser> f4334c;

        a(InputStream inputStream, List<ImageHeaderParser> list, com.bumptech.glide.load.b.a.b bVar) {
            this.f4333b = (com.bumptech.glide.load.b.a.b) com.bumptech.glide.h.j.a(bVar);
            this.f4334c = (List) com.bumptech.glide.h.j.a(list);
            this.f4332a = new com.bumptech.glide.load.a.k(inputStream, bVar);
        }

        @Override // com.bumptech.glide.load.d.a.s
        public Bitmap a(BitmapFactory.Options options) throws IOException {
            return BitmapFactory.decodeStream(this.f4332a.a(), null, options);
        }

        @Override // com.bumptech.glide.load.d.a.s
        public ImageHeaderParser.ImageType a() throws IOException {
            return com.bumptech.glide.load.f.a(this.f4334c, this.f4332a.a(), this.f4333b);
        }

        @Override // com.bumptech.glide.load.d.a.s
        public int b() throws IOException {
            return com.bumptech.glide.load.f.b(this.f4334c, this.f4332a.a(), this.f4333b);
        }

        @Override // com.bumptech.glide.load.d.a.s
        public void c() {
            this.f4332a.d();
        }
    }

    public static final class b implements s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.bumptech.glide.load.b.a.b f4335a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<ImageHeaderParser> f4336b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final com.bumptech.glide.load.a.m f4337c;

        @Override // com.bumptech.glide.load.d.a.s
        public void c() {
        }

        b(ParcelFileDescriptor parcelFileDescriptor, List<ImageHeaderParser> list, com.bumptech.glide.load.b.a.b bVar) {
            this.f4335a = (com.bumptech.glide.load.b.a.b) com.bumptech.glide.h.j.a(bVar);
            this.f4336b = (List) com.bumptech.glide.h.j.a(list);
            this.f4337c = new com.bumptech.glide.load.a.m(parcelFileDescriptor);
        }

        @Override // com.bumptech.glide.load.d.a.s
        public Bitmap a(BitmapFactory.Options options) throws IOException {
            return BitmapFactory.decodeFileDescriptor(this.f4337c.a().getFileDescriptor(), null, options);
        }

        @Override // com.bumptech.glide.load.d.a.s
        public ImageHeaderParser.ImageType a() throws IOException {
            return com.bumptech.glide.load.f.a(this.f4336b, this.f4337c, this.f4335a);
        }

        @Override // com.bumptech.glide.load.d.a.s
        public int b() throws IOException {
            return com.bumptech.glide.load.f.b(this.f4336b, this.f4337c, this.f4335a);
        }
    }
}
