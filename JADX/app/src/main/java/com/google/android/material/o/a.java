package com.google.android.material.o;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.google.android.material.q.g;
import com.google.android.material.q.k;
import com.google.android.material.q.n;

/* JADX INFO: loaded from: classes.dex */
public class a extends Drawable implements androidx.core.graphics.drawable.b, n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private C0187a f8667a;

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    public a(k kVar) {
        this(new C0187a(new g(kVar)));
    }

    private a(C0187a c0187a) {
        this.f8667a = c0187a;
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.b
    public void setTint(int i) {
        this.f8667a.f8668a.setTint(i);
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.b
    public void setTintMode(PorterDuff.Mode mode) {
        this.f8667a.f8668a.setTintMode(mode);
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.b
    public void setTintList(ColorStateList colorStateList) {
        this.f8667a.f8668a.setTintList(colorStateList);
    }

    @Override // com.google.android.material.q.n
    public void setShapeAppearanceModel(k kVar) {
        this.f8667a.f8668a.setShapeAppearanceModel(kVar);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        boolean zOnStateChange = super.onStateChange(iArr);
        if (this.f8667a.f8668a.setState(iArr)) {
            zOnStateChange = true;
        }
        boolean zA = b.a(iArr);
        if (this.f8667a.f8669b == zA) {
            return zOnStateChange;
        }
        this.f8667a.f8669b = zA;
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f8667a.f8669b) {
            this.f8667a.f8668a.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f8667a.f8668a.setBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f8667a;
    }

    @Override // android.graphics.drawable.Drawable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public a mutate() {
        this.f8667a = new C0187a(this.f8667a);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f8667a.f8668a.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f8667a.f8668a.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f8667a.f8668a.getOpacity();
    }

    /* JADX INFO: renamed from: com.google.android.material.o.a$a, reason: collision with other inner class name */
    static final class C0187a extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        g f8668a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f8669b;

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        public C0187a(g gVar) {
            this.f8668a = gVar;
            this.f8669b = false;
        }

        public C0187a(C0187a c0187a) {
            this.f8668a = (g) c0187a.f8668a.getConstantState().newDrawable();
            this.f8669b = c0187a.f8669b;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a newDrawable() {
            return new a(new C0187a(this));
        }
    }
}
