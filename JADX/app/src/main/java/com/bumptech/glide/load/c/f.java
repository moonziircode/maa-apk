package com.bumptech.glide.load.c;

import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.bumptech.glide.load.a.d;
import com.bumptech.glide.load.c.n;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import net.sqlcipher.database.SQLiteDatabase;

/* JADX INFO: loaded from: classes.dex */
public class f<Data> implements n<File, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d<Data> f4213a;

    public interface d<Data> {
        Class<Data> a();

        void a(Data data) throws IOException;

        Data b(File file) throws FileNotFoundException;
    }

    @Override // com.bumptech.glide.load.c.n
    public boolean a(File file) {
        return true;
    }

    public f(d<Data> dVar) {
        this.f4213a = dVar;
    }

    @Override // com.bumptech.glide.load.c.n
    public n.a<Data> a(File file, int i, int i2, com.bumptech.glide.load.i iVar) {
        return new n.a<>(new com.bumptech.glide.g.d(file), new c(file, this.f4213a));
    }

    private static final class c<Data> implements com.bumptech.glide.load.a.d<Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final File f4215a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final d<Data> f4216b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Data f4217c;

        @Override // com.bumptech.glide.load.a.d
        public void c() {
        }

        c(File file, d<Data> dVar) {
            this.f4215a = file;
            this.f4216b = dVar;
        }

        /* JADX WARN: Type inference failed for: r3v3, types: [Data, java.lang.Object] */
        @Override // com.bumptech.glide.load.a.d
        public void a(com.bumptech.glide.f fVar, d.a<? super Data> aVar) {
            try {
                Data dataB = this.f4216b.b(this.f4215a);
                this.f4217c = dataB;
                aVar.a(dataB);
            } catch (FileNotFoundException e) {
                if (Log.isLoggable("FileLoader", 3)) {
                    Log.d("FileLoader", "Failed to open file", e);
                }
                aVar.a((Exception) e);
            }
        }

        @Override // com.bumptech.glide.load.a.d
        public void b() {
            Data data = this.f4217c;
            if (data != null) {
                try {
                    this.f4216b.a(data);
                } catch (IOException unused) {
                }
            }
        }

        @Override // com.bumptech.glide.load.a.d
        public Class<Data> a() {
            return this.f4216b.a();
        }

        @Override // com.bumptech.glide.load.a.d
        public com.bumptech.glide.load.a d() {
            return com.bumptech.glide.load.a.LOCAL;
        }
    }

    public static class a<Data> implements o<File, Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d<Data> f4214a;

        public a(d<Data> dVar) {
            this.f4214a = dVar;
        }

        @Override // com.bumptech.glide.load.c.o
        public final n<File, Data> a(r rVar) {
            return new f(this.f4214a);
        }
    }

    public static class e extends a<InputStream> {
        public e() {
            super(new d<InputStream>() { // from class: com.bumptech.glide.load.c.f.e.1
                @Override // com.bumptech.glide.load.c.f.d
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public InputStream b(File file) throws FileNotFoundException {
                    return new FileInputStream(file);
                }

                @Override // com.bumptech.glide.load.c.f.d
                public void a(InputStream inputStream) throws IOException {
                    inputStream.close();
                }

                @Override // com.bumptech.glide.load.c.f.d
                public Class<InputStream> a() {
                    return InputStream.class;
                }
            });
        }
    }

    public static class b extends a<ParcelFileDescriptor> {
        public b() {
            super(new d<ParcelFileDescriptor>() { // from class: com.bumptech.glide.load.c.f.b.1
                @Override // com.bumptech.glide.load.c.f.d
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public ParcelFileDescriptor b(File file) throws FileNotFoundException {
                    return ParcelFileDescriptor.open(file, SQLiteDatabase.CREATE_IF_NECESSARY);
                }

                @Override // com.bumptech.glide.load.c.f.d
                public void a(ParcelFileDescriptor parcelFileDescriptor) throws IOException {
                    parcelFileDescriptor.close();
                }

                @Override // com.bumptech.glide.load.c.f.d
                public Class<ParcelFileDescriptor> a() {
                    return ParcelFileDescriptor.class;
                }
            });
        }
    }
}
