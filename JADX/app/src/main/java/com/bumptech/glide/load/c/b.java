package com.bumptech.glide.load.c;

import com.bumptech.glide.load.a.d;
import com.bumptech.glide.load.c.n;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class b<Data> implements n<byte[], Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0104b<Data> f4201a;

    /* JADX INFO: renamed from: com.bumptech.glide.load.c.b$b, reason: collision with other inner class name */
    public interface InterfaceC0104b<Data> {
        Class<Data> a();

        Data b(byte[] bArr);
    }

    @Override // com.bumptech.glide.load.c.n
    public boolean a(byte[] bArr) {
        return true;
    }

    public b(InterfaceC0104b<Data> interfaceC0104b) {
        this.f4201a = interfaceC0104b;
    }

    @Override // com.bumptech.glide.load.c.n
    public n.a<Data> a(byte[] bArr, int i, int i2, com.bumptech.glide.load.i iVar) {
        return new n.a<>(new com.bumptech.glide.g.d(bArr), new c(bArr, this.f4201a));
    }

    private static class c<Data> implements com.bumptech.glide.load.a.d<Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte[] f4203a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final InterfaceC0104b<Data> f4204b;

        @Override // com.bumptech.glide.load.a.d
        public void b() {
        }

        @Override // com.bumptech.glide.load.a.d
        public void c() {
        }

        c(byte[] bArr, InterfaceC0104b<Data> interfaceC0104b) {
            this.f4203a = bArr;
            this.f4204b = interfaceC0104b;
        }

        @Override // com.bumptech.glide.load.a.d
        public void a(com.bumptech.glide.f fVar, d.a<? super Data> aVar) {
            aVar.a(this.f4204b.b(this.f4203a));
        }

        @Override // com.bumptech.glide.load.a.d
        public Class<Data> a() {
            return this.f4204b.a();
        }

        @Override // com.bumptech.glide.load.a.d
        public com.bumptech.glide.load.a d() {
            return com.bumptech.glide.load.a.LOCAL;
        }
    }

    public static class a implements o<byte[], ByteBuffer> {
        @Override // com.bumptech.glide.load.c.o
        public n<byte[], ByteBuffer> a(r rVar) {
            return new b(new InterfaceC0104b<ByteBuffer>() { // from class: com.bumptech.glide.load.c.b.a.1
                @Override // com.bumptech.glide.load.c.b.InterfaceC0104b
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public ByteBuffer b(byte[] bArr) {
                    return ByteBuffer.wrap(bArr);
                }

                @Override // com.bumptech.glide.load.c.b.InterfaceC0104b
                public Class<ByteBuffer> a() {
                    return ByteBuffer.class;
                }
            });
        }
    }

    public static class d implements o<byte[], InputStream> {
        @Override // com.bumptech.glide.load.c.o
        public n<byte[], InputStream> a(r rVar) {
            return new b(new InterfaceC0104b<InputStream>() { // from class: com.bumptech.glide.load.c.b.d.1
                @Override // com.bumptech.glide.load.c.b.InterfaceC0104b
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public InputStream b(byte[] bArr) {
                    return new ByteArrayInputStream(bArr);
                }

                @Override // com.bumptech.glide.load.c.b.InterfaceC0104b
                public Class<InputStream> a() {
                    return InputStream.class;
                }
            });
        }
    }
}
