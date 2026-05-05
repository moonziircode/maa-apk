package com.bumptech.glide.load.c;

import android.util.Base64;
import com.bumptech.glide.load.a.d;
import com.bumptech.glide.load.c.n;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class e<Model, Data> implements n<Model, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a<Data> f4207a;

    public interface a<Data> {
        Class<Data> a();

        Data a(String str) throws IllegalArgumentException;

        void a(Data data) throws IOException;
    }

    public e(a<Data> aVar) {
        this.f4207a = aVar;
    }

    @Override // com.bumptech.glide.load.c.n
    public n.a<Data> a(Model model, int i, int i2, com.bumptech.glide.load.i iVar) {
        return new n.a<>(new com.bumptech.glide.g.d(model), new b(model.toString(), this.f4207a));
    }

    @Override // com.bumptech.glide.load.c.n
    public boolean a(Model model) {
        return model.toString().startsWith("data:image");
    }

    private static final class b<Data> implements com.bumptech.glide.load.a.d<Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f4208a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a<Data> f4209b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Data f4210c;

        @Override // com.bumptech.glide.load.a.d
        public void c() {
        }

        b(String str, a<Data> aVar) {
            this.f4208a = str;
            this.f4209b = aVar;
        }

        /* JADX WARN: Type inference failed for: r2v3, types: [Data, java.lang.Object] */
        @Override // com.bumptech.glide.load.a.d
        public void a(com.bumptech.glide.f fVar, d.a<? super Data> aVar) {
            try {
                Data dataA = this.f4209b.a(this.f4208a);
                this.f4210c = dataA;
                aVar.a(dataA);
            } catch (IllegalArgumentException e) {
                aVar.a((Exception) e);
            }
        }

        @Override // com.bumptech.glide.load.a.d
        public void b() {
            try {
                this.f4209b.a(this.f4210c);
            } catch (IOException unused) {
            }
        }

        @Override // com.bumptech.glide.load.a.d
        public Class<Data> a() {
            return this.f4209b.a();
        }

        @Override // com.bumptech.glide.load.a.d
        public com.bumptech.glide.load.a d() {
            return com.bumptech.glide.load.a.LOCAL;
        }
    }

    public static final class c<Model> implements o<Model, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a<InputStream> f4211a = new a<InputStream>() { // from class: com.bumptech.glide.load.c.e.c.1
            @Override // com.bumptech.glide.load.c.e.a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public InputStream a(String str) {
                if (!str.startsWith("data:image")) {
                    throw new IllegalArgumentException("Not a valid image data URL.");
                }
                int iIndexOf = str.indexOf(44);
                if (iIndexOf == -1) {
                    throw new IllegalArgumentException("Missing comma in data URL.");
                }
                if (!str.substring(0, iIndexOf).endsWith(";base64")) {
                    throw new IllegalArgumentException("Not a base64 image data URL.");
                }
                return new ByteArrayInputStream(Base64.decode(str.substring(iIndexOf + 1), 0));
            }

            @Override // com.bumptech.glide.load.c.e.a
            public void a(InputStream inputStream) throws IOException {
                inputStream.close();
            }

            @Override // com.bumptech.glide.load.c.e.a
            public Class<InputStream> a() {
                return InputStream.class;
            }
        };

        @Override // com.bumptech.glide.load.c.o
        public n<Model, InputStream> a(r rVar) {
            return new e(this.f4211a);
        }
    }
}
