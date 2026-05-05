package com.bumptech.glide.load.c;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bumptech.glide.load.a.d;
import com.bumptech.glide.load.c.n;
import java.io.File;
import java.io.FileNotFoundException;

/* JADX INFO: loaded from: classes.dex */
public final class k implements n<Uri, File> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f4230a;

    public k(Context context) {
        this.f4230a = context;
    }

    @Override // com.bumptech.glide.load.c.n
    public n.a<File> a(Uri uri, int i, int i2, com.bumptech.glide.load.i iVar) {
        return new n.a<>(new com.bumptech.glide.g.d(uri), new b(this.f4230a, uri));
    }

    @Override // com.bumptech.glide.load.c.n
    public boolean a(Uri uri) {
        return com.bumptech.glide.load.a.a.b.a(uri);
    }

    private static class b implements com.bumptech.glide.load.a.d<File> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final String[] f4232a = {"_data"};

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Context f4233b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Uri f4234c;

        @Override // com.bumptech.glide.load.a.d
        public void b() {
        }

        @Override // com.bumptech.glide.load.a.d
        public void c() {
        }

        b(Context context, Uri uri) {
            this.f4233b = context;
            this.f4234c = uri;
        }

        @Override // com.bumptech.glide.load.a.d
        public void a(com.bumptech.glide.f fVar, d.a<? super File> aVar) {
            Cursor cursorQuery = this.f4233b.getContentResolver().query(this.f4234c, f4232a, null, null, null);
            if (cursorQuery != null) {
                try {
                    string = cursorQuery.moveToFirst() ? cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data")) : null;
                } finally {
                    cursorQuery.close();
                }
            }
            if (TextUtils.isEmpty(string)) {
                aVar.a((Exception) new FileNotFoundException("Failed to find file path for: " + this.f4234c));
                return;
            }
            aVar.a(new File(string));
        }

        @Override // com.bumptech.glide.load.a.d
        public Class<File> a() {
            return File.class;
        }

        @Override // com.bumptech.glide.load.a.d
        public com.bumptech.glide.load.a d() {
            return com.bumptech.glide.load.a.LOCAL;
        }
    }

    public static final class a implements o<Uri, File> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f4231a;

        public a(Context context) {
            this.f4231a = context;
        }

        @Override // com.bumptech.glide.load.c.o
        public n<Uri, File> a(r rVar) {
            return new k(this.f4231a);
        }
    }
}
