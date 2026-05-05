package com.bumptech.glide.load.d.b;

import com.bumptech.glide.load.a.e;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class a implements e<ByteBuffer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteBuffer f4357a;

    @Override // com.bumptech.glide.load.a.e
    public void b() {
    }

    public a(ByteBuffer byteBuffer) {
        this.f4357a = byteBuffer;
    }

    @Override // com.bumptech.glide.load.a.e
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public ByteBuffer a() {
        this.f4357a.position(0);
        return this.f4357a;
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.d.b.a$a, reason: collision with other inner class name */
    public static class C0107a implements e.a<ByteBuffer> {
        @Override // com.bumptech.glide.load.a.e.a
        public e<ByteBuffer> a(ByteBuffer byteBuffer) {
            return new a(byteBuffer);
        }

        @Override // com.bumptech.glide.load.a.e.a
        public Class<ByteBuffer> a() {
            return ByteBuffer.class;
        }
    }
}
