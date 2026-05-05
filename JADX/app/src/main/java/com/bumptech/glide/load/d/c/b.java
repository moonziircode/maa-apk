package com.bumptech.glide.load.d.c;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.h.j;
import com.bumptech.glide.load.b.r;
import com.bumptech.glide.load.b.v;

/* JADX INFO: loaded from: classes.dex */
public abstract class b<T extends Drawable> implements r, v<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final T f4361a;

    public b(T t) {
        this.f4361a = (T) j.a(t);
    }

    @Override // com.bumptech.glide.load.b.v
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final T d() {
        Drawable.ConstantState constantState = this.f4361a.getConstantState();
        if (constantState == null) {
            return this.f4361a;
        }
        return (T) constantState.newDrawable();
    }

    @Override // com.bumptech.glide.load.b.r
    public void a() {
        T t = this.f4361a;
        if (t instanceof BitmapDrawable) {
            ((BitmapDrawable) t).getBitmap().prepareToDraw();
        } else if (t instanceof com.bumptech.glide.load.d.e.c) {
            ((com.bumptech.glide.load.d.e.c) t).b().prepareToDraw();
        }
    }
}
