package com.esafirm.imagepicker.features.e;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.bumptech.glide.f.f;
import com.bumptech.glide.k;
import com.esafirm.imagepicker.a;
import com.esafirm.imagepicker.model.Image;

/* JADX INFO: loaded from: classes.dex */
public class a implements b {
    @Override // com.esafirm.imagepicker.features.e.b
    public void a(Image image, ImageView imageView, c cVar) {
        com.bumptech.glide.b.b(imageView.getContext()).a(image.a()).a((com.bumptech.glide.f.a<?>) f.d(cVar == c.FOLDER ? a.b.f4444a : a.b.e).b(cVar == c.FOLDER ? a.b.f4444a : a.b.e)).a((k<?, ? super Drawable>) com.bumptech.glide.load.d.c.c.c()).a(imageView);
    }
}
