package com.bumptech.glide.load.c.a;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.bumptech.glide.load.a.d;
import com.bumptech.glide.load.c.n;
import com.bumptech.glide.load.c.o;
import com.bumptech.glide.load.c.r;
import com.bumptech.glide.load.i;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class e<DataT> implements n<Uri, DataT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f4190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n<File, DataT> f4191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n<Uri, DataT> f4192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Class<DataT> f4193d;

    e(Context context, n<File, DataT> nVar, n<Uri, DataT> nVar2, Class<DataT> cls) {
        this.f4190a = context.getApplicationContext();
        this.f4191b = nVar;
        this.f4192c = nVar2;
        this.f4193d = cls;
    }

    @Override // com.bumptech.glide.load.c.n
    public n.a<DataT> a(Uri uri, int i, int i2, i iVar) {
        return new n.a<>(new com.bumptech.glide.g.d(uri), new d(this.f4190a, this.f4191b, this.f4192c, uri, i, i2, iVar, this.f4193d));
    }

    @Override // com.bumptech.glide.load.c.n
    public boolean a(Uri uri) {
        return Build.VERSION.SDK_INT >= 29 && com.bumptech.glide.load.a.a.b.a(uri);
    }

    private static final class d<DataT> implements com.bumptech.glide.load.a.d<DataT> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final String[] f4196a = {"_data"};

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Context f4197b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final n<File, DataT> f4198c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final n<Uri, DataT> f4199d;
        private final Uri e;
        private final int f;
        private final int g;
        private final i h;
        private final Class<DataT> i;
        private volatile boolean j;
        private volatile com.bumptech.glide.load.a.d<DataT> k;

        d(Context context, n<File, DataT> nVar, n<Uri, DataT> nVar2, Uri uri, int i, int i2, i iVar, Class<DataT> cls) {
            this.f4197b = context.getApplicationContext();
            this.f4198c = nVar;
            this.f4199d = nVar2;
            this.e = uri;
            this.f = i;
            this.g = i2;
            this.h = iVar;
            this.i = cls;
        }

        @Override // com.bumptech.glide.load.a.d
        public void a(com.bumptech.glide.f fVar, d.a<? super DataT> aVar) {
            try {
                com.bumptech.glide.load.a.d<DataT> dVarE = e();
                if (dVarE == null) {
                    aVar.a((Exception) new IllegalArgumentException("Failed to build fetcher for: " + this.e));
                    return;
                }
                this.k = dVarE;
                if (this.j) {
                    c();
                } else {
                    dVarE.a(fVar, aVar);
                }
            } catch (FileNotFoundException e) {
                aVar.a((Exception) e);
            }
        }

        private com.bumptech.glide.load.a.d<DataT> e() throws FileNotFoundException {
            n.a<DataT> aVarF = f();
            if (aVarF != null) {
                return aVarF.f4243c;
            }
            return null;
        }

        private n.a<DataT> f() throws FileNotFoundException {
            if (Environment.isExternalStorageLegacy()) {
                return this.f4198c.a(a(this.e), this.f, this.g, this.h);
            }
            return this.f4199d.a(g() ? MediaStore.setRequireOriginal(this.e) : this.e, this.f, this.g, this.h);
        }

        @Override // com.bumptech.glide.load.a.d
        public void b() {
            com.bumptech.glide.load.a.d<DataT> dVar = this.k;
            if (dVar != null) {
                dVar.b();
            }
        }

        @Override // com.bumptech.glide.load.a.d
        public void c() {
            this.j = true;
            com.bumptech.glide.load.a.d<DataT> dVar = this.k;
            if (dVar != null) {
                dVar.c();
            }
        }

        @Override // com.bumptech.glide.load.a.d
        public Class<DataT> a() {
            return this.i;
        }

        @Override // com.bumptech.glide.load.a.d
        public com.bumptech.glide.load.a d() {
            return com.bumptech.glide.load.a.LOCAL;
        }

        private File a(Uri uri) throws FileNotFoundException {
            Cursor cursor = null;
            try {
                Cursor cursorQuery = this.f4197b.getContentResolver().query(uri, f4196a, null, null, null);
                if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                    throw new FileNotFoundException("Failed to media store entry for: " + uri);
                }
                String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                if (TextUtils.isEmpty(string)) {
                    throw new FileNotFoundException("File path was empty in media store for: " + uri);
                }
                File file = new File(string);
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return file;
            } catch (Throwable th) {
                if (0 != 0) {
                    cursor.close();
                }
                throw th;
            }
        }

        private boolean g() {
            return this.f4197b.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0;
        }
    }

    public static final class c extends a<InputStream> {
        public c(Context context) {
            super(context, InputStream.class);
        }
    }

    public static final class b extends a<ParcelFileDescriptor> {
        public b(Context context) {
            super(context, ParcelFileDescriptor.class);
        }
    }

    private static abstract class a<DataT> implements o<Uri, DataT> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f4194a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class<DataT> f4195b;

        a(Context context, Class<DataT> cls) {
            this.f4194a = context;
            this.f4195b = cls;
        }

        @Override // com.bumptech.glide.load.c.o
        public final n<Uri, DataT> a(r rVar) {
            return new e(this.f4194a, rVar.a(File.class, this.f4195b), rVar.a(Uri.class, this.f4195b), this.f4195b);
        }
    }
}
