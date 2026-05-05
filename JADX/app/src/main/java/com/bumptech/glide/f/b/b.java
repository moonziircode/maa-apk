package com.bumptech.glide.f.b;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import com.bumptech.glide.f.b.d;

/* JADX INFO: loaded from: classes.dex */
public class b implements d<Drawable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f3853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f3854b;

    public b(int i, boolean z) {
        this.f3853a = i;
        this.f3854b = z;
    }

    @Override // com.bumptech.glide.f.b.d
    public boolean a(Drawable drawable, d.a aVar) {
        Drawable drawableB = aVar.b();
        if (drawableB == null) {
            drawableB = new ColorDrawable(0);
        }
        TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{drawableB, drawable});
        transitionDrawable.setCrossFadeEnabled(this.f3854b);
        transitionDrawable.startTransition(this.f3853a);
        aVar.e(transitionDrawable);
        return true;
    }
}
