package com.bumptech.glide.load.d.a;

import android.graphics.Bitmap;
import com.bumptech.glide.load.d.a.m;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class y implements com.bumptech.glide.load.k<InputStream, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m f4348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.bumptech.glide.load.b.a.b f4349b;

    public y(m mVar, com.bumptech.glide.load.b.a.b bVar) {
        this.f4348a = mVar;
        this.f4349b = bVar;
    }

    @Override // com.bumptech.glide.load.k
    public boolean a(InputStream inputStream, com.bumptech.glide.load.i iVar) {
        return this.f4348a.a(inputStream);
    }

    @Override // com.bumptech.glide.load.k
    public com.bumptech.glide.load.b.v<Bitmap> a(InputStream inputStream, int i, int i2, com.bumptech.glide.load.i iVar) throws IOException {
        w wVar;
        boolean z;
        if (inputStream instanceof w) {
            wVar = (w) inputStream;
            z = false;
        } else {
            wVar = new w(inputStream, this.f4349b);
            z = true;
        }
        com.bumptech.glide.h.d dVarA = com.bumptech.glide.h.d.a(wVar);
        try {
            return this.f4348a.a(new com.bumptech.glide.h.h(dVarA), i, i2, iVar, new a(wVar, dVarA));
        } finally {
            dVarA.b();
            if (z) {
                wVar.b();
            }
        }
    }

    static class a implements m.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final w f4350a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.bumptech.glide.h.d f4351b;

        a(w wVar, com.bumptech.glide.h.d dVar) {
            this.f4350a = wVar;
            this.f4351b = dVar;
        }

        @Override // com.bumptech.glide.load.d.a.m.a
        public void a() {
            this.f4350a.a();
        }

        @Override // com.bumptech.glide.load.d.a.m.a
        public void a(com.bumptech.glide.load.b.a.e eVar, Bitmap bitmap) throws IOException {
            IOException iOExceptionA = this.f4351b.a();
            if (iOExceptionA != null) {
                if (bitmap != null) {
                    eVar.a(bitmap);
                    throw iOExceptionA;
                }
                throw iOExceptionA;
            }
        }
    }
}
