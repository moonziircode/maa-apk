package com.bumptech.glide.load.d;

import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.os.Build;
import android.util.Log;
import android.util.Size;
import com.bumptech.glide.load.b.v;
import com.bumptech.glide.load.d.a.l;
import com.bumptech.glide.load.d.a.m;
import com.bumptech.glide.load.d.a.r;
import com.bumptech.glide.load.i;
import com.bumptech.glide.load.j;
import com.bumptech.glide.load.k;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class a<T> implements k<ImageDecoder.Source, T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final r f4279a = r.a();

    protected abstract v<T> a(ImageDecoder.Source source, int i, int i2, ImageDecoder.OnHeaderDecodedListener onHeaderDecodedListener) throws IOException;

    @Override // com.bumptech.glide.load.k
    public final boolean a(ImageDecoder.Source source, i iVar) {
        return true;
    }

    @Override // com.bumptech.glide.load.k
    public final v<T> a(ImageDecoder.Source source, final int i, final int i2, i iVar) throws IOException {
        final com.bumptech.glide.load.b bVar = (com.bumptech.glide.load.b) iVar.a(m.f4320a);
        final l lVar = (l) iVar.a(l.h);
        final boolean z = iVar.a(m.e) != null && ((Boolean) iVar.a(m.e)).booleanValue();
        final j jVar = (j) iVar.a(m.f4321b);
        return a(source, i, i2, new ImageDecoder.OnHeaderDecodedListener() { // from class: com.bumptech.glide.load.d.a.1
            @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
            public void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source2) {
                boolean z2 = false;
                if (a.this.f4279a.a(i, i2, z, false)) {
                    imageDecoder.setAllocator(3);
                } else {
                    imageDecoder.setAllocator(1);
                }
                if (bVar == com.bumptech.glide.load.b.PREFER_RGB_565) {
                    imageDecoder.setMemorySizePolicy(0);
                }
                imageDecoder.setOnPartialImageListener(new ImageDecoder.OnPartialImageListener() { // from class: com.bumptech.glide.load.d.a.1.1
                    @Override // android.graphics.ImageDecoder.OnPartialImageListener
                    public boolean onPartialImage(ImageDecoder.DecodeException decodeException) {
                        return false;
                    }
                });
                Size size = imageInfo.getSize();
                int width = i;
                if (width == Integer.MIN_VALUE) {
                    width = size.getWidth();
                }
                int height = i2;
                if (height == Integer.MIN_VALUE) {
                    height = size.getHeight();
                }
                float fA = lVar.a(size.getWidth(), size.getHeight(), width, height);
                int iRound = Math.round(size.getWidth() * fA);
                int iRound2 = Math.round(size.getHeight() * fA);
                if (Log.isLoggable("ImageDecoder", 2)) {
                    Log.v("ImageDecoder", "Resizing from [" + size.getWidth() + "x" + size.getHeight() + "] to [" + iRound + "x" + iRound2 + "] scaleFactor: " + fA);
                }
                imageDecoder.setTargetSize(iRound, iRound2);
                if (Build.VERSION.SDK_INT >= 28) {
                    if (jVar == j.DISPLAY_P3 && imageInfo.getColorSpace() != null && imageInfo.getColorSpace().isWideGamut()) {
                        z2 = true;
                    }
                    imageDecoder.setTargetColorSpace(ColorSpace.get(z2 ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB));
                    return;
                }
                if (Build.VERSION.SDK_INT >= 26) {
                    imageDecoder.setTargetColorSpace(ColorSpace.get(ColorSpace.Named.SRGB));
                }
            }
        });
    }
}
