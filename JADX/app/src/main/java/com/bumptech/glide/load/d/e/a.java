package com.bumptech.glide.load.d.e;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import com.bumptech.glide.b.a;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.k;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
public class a implements k<ByteBuffer, c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final C0108a f4363a = new C0108a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final b f4364b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f4365c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<ImageHeaderParser> f4366d;
    private final b e;
    private final C0108a f;
    private final com.bumptech.glide.load.d.e.b g;

    public a(Context context, List<ImageHeaderParser> list, com.bumptech.glide.load.b.a.e eVar, com.bumptech.glide.load.b.a.b bVar) {
        this(context, list, eVar, bVar, f4364b, f4363a);
    }

    a(Context context, List<ImageHeaderParser> list, com.bumptech.glide.load.b.a.e eVar, com.bumptech.glide.load.b.a.b bVar, b bVar2, C0108a c0108a) {
        this.f4365c = context.getApplicationContext();
        this.f4366d = list;
        this.f = c0108a;
        this.g = new com.bumptech.glide.load.d.e.b(eVar, bVar);
        this.e = bVar2;
    }

    @Override // com.bumptech.glide.load.k
    public boolean a(ByteBuffer byteBuffer, com.bumptech.glide.load.i iVar) throws IOException {
        return !((Boolean) iVar.a(i.f4387b)).booleanValue() && com.bumptech.glide.load.f.a(this.f4366d, byteBuffer) == ImageHeaderParser.ImageType.GIF;
    }

    @Override // com.bumptech.glide.load.k
    public e a(ByteBuffer byteBuffer, int i, int i2, com.bumptech.glide.load.i iVar) {
        com.bumptech.glide.b.d dVarA = this.e.a(byteBuffer);
        try {
            return a(byteBuffer, i, i2, dVarA, iVar);
        } finally {
            this.e.a(dVarA);
        }
    }

    private e a(ByteBuffer byteBuffer, int i, int i2, com.bumptech.glide.b.d dVar, com.bumptech.glide.load.i iVar) {
        long jA = com.bumptech.glide.h.f.a();
        try {
            com.bumptech.glide.b.c cVarB = dVar.b();
            if (cVarB.c() > 0 && cVarB.d() == 0) {
                Bitmap.Config config = iVar.a(i.f4386a) == com.bumptech.glide.load.b.PREFER_RGB_565 ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                com.bumptech.glide.b.a aVarA = this.f.a(this.g, cVarB, byteBuffer, a(cVarB, i, i2));
                aVarA.a(config);
                aVarA.b();
                Bitmap bitmapH = aVarA.h();
                if (bitmapH == null) {
                    return null;
                }
                e eVar = new e(new c(this.f4365c, aVarA, com.bumptech.glide.load.d.c.a(), i, i2, bitmapH));
                if (Log.isLoggable("BufferGifDecoder", 2)) {
                    Log.v("BufferGifDecoder", "Decoded GIF from stream in " + com.bumptech.glide.h.f.a(jA));
                }
                return eVar;
            }
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                Log.v("BufferGifDecoder", "Decoded GIF from stream in " + com.bumptech.glide.h.f.a(jA));
            }
            return null;
        } finally {
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                Log.v("BufferGifDecoder", "Decoded GIF from stream in " + com.bumptech.glide.h.f.a(jA));
            }
        }
    }

    private static int a(com.bumptech.glide.b.c cVar, int i, int i2) {
        int iMin = Math.min(cVar.a() / i2, cVar.b() / i);
        int iMax = Math.max(1, iMin == 0 ? 0 : Integer.highestOneBit(iMin));
        if (Log.isLoggable("BufferGifDecoder", 2) && iMax > 1) {
            Log.v("BufferGifDecoder", "Downsampling GIF, sampleSize: " + iMax + ", target dimens: [" + i + "x" + i2 + "], actual dimens: [" + cVar.b() + "x" + cVar.a() + "]");
        }
        return iMax;
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.d.e.a$a, reason: collision with other inner class name */
    static class C0108a {
        C0108a() {
        }

        com.bumptech.glide.b.a a(a.InterfaceC0092a interfaceC0092a, com.bumptech.glide.b.c cVar, ByteBuffer byteBuffer, int i) {
            return new com.bumptech.glide.b.e(interfaceC0092a, cVar, byteBuffer, i);
        }
    }

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Queue<com.bumptech.glide.b.d> f4367a = com.bumptech.glide.h.k.a(0);

        b() {
        }

        synchronized com.bumptech.glide.b.d a(ByteBuffer byteBuffer) {
            com.bumptech.glide.b.d dVarPoll;
            dVarPoll = this.f4367a.poll();
            if (dVarPoll == null) {
                dVarPoll = new com.bumptech.glide.b.d();
            }
            return dVarPoll.a(byteBuffer);
        }

        synchronized void a(com.bumptech.glide.b.d dVar) {
            dVar.a();
            this.f4367a.offer(dVar);
        }
    }
}
