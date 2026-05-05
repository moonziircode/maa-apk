package com.bumptech.glide.f.a;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.bumptech.glide.f.b.d;

/* JADX INFO: loaded from: classes.dex */
public abstract class e<Z> extends i<ImageView, Z> implements d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Animatable f3834b;

    protected abstract void a(Z z);

    public e(ImageView imageView) {
        super(imageView);
    }

    @Override // com.bumptech.glide.f.b.d.a
    public Drawable b() {
        return ((ImageView) this.f3837a).getDrawable();
    }

    @Override // com.bumptech.glide.f.b.d.a
    public void e(Drawable drawable) {
        ((ImageView) this.f3837a).setImageDrawable(drawable);
    }

    @Override // com.bumptech.glide.f.a.i, com.bumptech.glide.f.a.a, com.bumptech.glide.f.a.h
    public void b(Drawable drawable) {
        super.b(drawable);
        b((Object) null);
        e(drawable);
    }

    @Override // com.bumptech.glide.f.a.a, com.bumptech.glide.f.a.h
    public void c(Drawable drawable) {
        super.c(drawable);
        b((Object) null);
        e(drawable);
    }

    @Override // com.bumptech.glide.f.a.i, com.bumptech.glide.f.a.a, com.bumptech.glide.f.a.h
    public void a(Drawable drawable) {
        super.a(drawable);
        Animatable animatable = this.f3834b;
        if (animatable != null) {
            animatable.stop();
        }
        b((Object) null);
        e(drawable);
    }

    @Override // com.bumptech.glide.f.a.h
    public void a(Z z, com.bumptech.glide.f.b.d<? super Z> dVar) {
        if (dVar == null || !dVar.a(z, this)) {
            b(z);
        } else {
            c(z);
        }
    }

    @Override // com.bumptech.glide.f.a.a, com.bumptech.glide.c.i
    public void e() {
        Animatable animatable = this.f3834b;
        if (animatable != null) {
            animatable.start();
        }
    }

    @Override // com.bumptech.glide.f.a.a, com.bumptech.glide.c.i
    public void f() {
        Animatable animatable = this.f3834b;
        if (animatable != null) {
            animatable.stop();
        }
    }

    private void b(Z z) {
        a(z);
        c(z);
    }

    private void c(Z z) {
        if (z instanceof Animatable) {
            Animatable animatable = (Animatable) z;
            this.f3834b = animatable;
            animatable.start();
            return;
        }
        this.f3834b = null;
    }
}
