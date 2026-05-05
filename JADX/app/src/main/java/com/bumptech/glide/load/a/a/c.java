package com.bumptech.glide.load.a.a;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.Log;
import com.bumptech.glide.f;
import com.bumptech.glide.load.a.d;
import com.bumptech.glide.load.a.g;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class c implements com.bumptech.glide.load.a.d<InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Uri f3933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f3934b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InputStream f3935c;

    @Override // com.bumptech.glide.load.a.d
    public void c() {
    }

    public static c a(Context context, Uri uri) {
        return a(context, uri, new a(context.getContentResolver()));
    }

    public static c b(Context context, Uri uri) {
        return a(context, uri, new b(context.getContentResolver()));
    }

    private static c a(Context context, Uri uri, d dVar) {
        return new c(uri, new e(com.bumptech.glide.b.a(context).h().a(), dVar, com.bumptech.glide.b.a(context).b(), context.getContentResolver()));
    }

    c(Uri uri, e eVar) {
        this.f3933a = uri;
        this.f3934b = eVar;
    }

    @Override // com.bumptech.glide.load.a.d
    public void a(f fVar, d.a<? super InputStream> aVar) throws Throwable {
        try {
            InputStream inputStreamE = e();
            this.f3935c = inputStreamE;
            aVar.a(inputStreamE);
        } catch (FileNotFoundException e) {
            if (Log.isLoggable("MediaStoreThumbFetcher", 3)) {
                Log.d("MediaStoreThumbFetcher", "Failed to find thumbnail file", e);
            }
            aVar.a((Exception) e);
        }
    }

    private InputStream e() throws Throwable {
        InputStream inputStreamB = this.f3934b.b(this.f3933a);
        int iA = inputStreamB != null ? this.f3934b.a(this.f3933a) : -1;
        return iA != -1 ? new g(inputStreamB, iA) : inputStreamB;
    }

    @Override // com.bumptech.glide.load.a.d
    public void b() {
        InputStream inputStream = this.f3935c;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    @Override // com.bumptech.glide.load.a.d
    public Class<InputStream> a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.a.d
    public com.bumptech.glide.load.a d() {
        return com.bumptech.glide.load.a.LOCAL;
    }

    static class b implements d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final String[] f3938b = {"_data"};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentResolver f3939a;

        b(ContentResolver contentResolver) {
            this.f3939a = contentResolver;
        }

        @Override // com.bumptech.glide.load.a.a.d
        public Cursor a(Uri uri) {
            return this.f3939a.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, f3938b, "kind = 1 AND video_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    static class a implements d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final String[] f3936b = {"_data"};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentResolver f3937a;

        a(ContentResolver contentResolver) {
            this.f3937a = contentResolver;
        }

        @Override // com.bumptech.glide.load.a.a.d
        public Cursor a(Uri uri) {
            return this.f3937a.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, f3936b, "kind = 1 AND image_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }
}
