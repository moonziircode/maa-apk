package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import androidx.appcompat.a;

/* JADX INFO: loaded from: classes.dex */
class r extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SeekBar f725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Drawable f726b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ColorStateList f727c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private PorterDuff.Mode f728d;
    private boolean e;
    private boolean f;

    r(SeekBar seekBar) {
        super(seekBar);
        this.f727c = null;
        this.f728d = null;
        this.e = false;
        this.f = false;
        this.f725a = seekBar;
    }

    @Override // androidx.appcompat.widget.n
    void a(AttributeSet attributeSet, int i) {
        super.a(attributeSet, i);
        as asVarA = as.a(this.f725a.getContext(), attributeSet, a.j.V, i, 0);
        SeekBar seekBar = this.f725a;
        androidx.core.g.v.a(seekBar, seekBar.getContext(), a.j.V, attributeSet, asVarA.a(), i, 0);
        Drawable drawableB = asVarA.b(a.j.W);
        if (drawableB != null) {
            this.f725a.setThumb(drawableB);
        }
        a(asVarA.a(a.j.X));
        if (asVarA.g(a.j.Z)) {
            this.f728d = z.a(asVarA.a(a.j.Z, -1), this.f728d);
            this.f = true;
        }
        if (asVarA.g(a.j.Y)) {
            this.f727c = asVarA.e(a.j.Y);
            this.e = true;
        }
        asVarA.b();
        d();
    }

    void a(Drawable drawable) {
        Drawable drawable2 = this.f726b;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f726b = drawable;
        if (drawable != null) {
            drawable.setCallback(this.f725a);
            androidx.core.graphics.drawable.a.b(drawable, androidx.core.g.v.g(this.f725a));
            if (drawable.isStateful()) {
                drawable.setState(this.f725a.getDrawableState());
            }
            d();
        }
        this.f725a.invalidate();
    }

    private void d() {
        Drawable drawable = this.f726b;
        if (drawable != null) {
            if (this.e || this.f) {
                Drawable drawableG = androidx.core.graphics.drawable.a.g(drawable.mutate());
                this.f726b = drawableG;
                if (this.e) {
                    androidx.core.graphics.drawable.a.a(drawableG, this.f727c);
                }
                if (this.f) {
                    androidx.core.graphics.drawable.a.a(this.f726b, this.f728d);
                }
                if (this.f726b.isStateful()) {
                    this.f726b.setState(this.f725a.getDrawableState());
                }
            }
        }
    }

    void b() {
        Drawable drawable = this.f726b;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    void c() {
        Drawable drawable = this.f726b;
        if (drawable != null && drawable.isStateful() && drawable.setState(this.f725a.getDrawableState())) {
            this.f725a.invalidateDrawable(drawable);
        }
    }

    void a(Canvas canvas) {
        if (this.f726b != null) {
            int max = this.f725a.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f726b.getIntrinsicWidth();
                int intrinsicHeight = this.f726b.getIntrinsicHeight();
                int i = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i2 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f726b.setBounds(-i, -i2, i, i2);
                float width = ((this.f725a.getWidth() - this.f725a.getPaddingLeft()) - this.f725a.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(this.f725a.getPaddingLeft(), this.f725a.getHeight() / 2);
                for (int i3 = 0; i3 <= max; i3++) {
                    this.f726b.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }
}
