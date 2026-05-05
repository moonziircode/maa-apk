package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.Property;
import android.view.View;
import androidx.core.f.f;
import com.google.android.material.a;
import com.google.android.material.q.g;
import com.google.android.material.q.k;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
class c extends b {
    @Override // com.google.android.material.floatingactionbutton.b
    void j() {
    }

    @Override // com.google.android.material.floatingactionbutton.b
    boolean s() {
        return false;
    }

    @Override // com.google.android.material.floatingactionbutton.b
    void x() {
    }

    c(FloatingActionButton floatingActionButton, com.google.android.material.p.b bVar) {
        super(floatingActionButton, bVar);
    }

    @Override // com.google.android.material.floatingactionbutton.b
    void a(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i) {
        Drawable layerDrawable;
        this.f8562c = u();
        this.f8562c.setTintList(colorStateList);
        if (mode != null) {
            this.f8562c.setTintMode(mode);
        }
        this.f8562c.a(this.s.getContext());
        if (i > 0) {
            this.e = a(i, colorStateList);
            layerDrawable = new LayerDrawable(new Drawable[]{(Drawable) f.a(this.e), (Drawable) f.a(this.f8562c)});
        } else {
            this.e = null;
            layerDrawable = this.f8562c;
        }
        this.f8563d = new RippleDrawable(com.google.android.material.o.b.b(colorStateList2), layerDrawable, null);
        this.f = this.f8563d;
    }

    @Override // com.google.android.material.floatingactionbutton.b
    void b(ColorStateList colorStateList) {
        if (this.f8563d instanceof RippleDrawable) {
            ((RippleDrawable) this.f8563d).setColor(com.google.android.material.o.b.b(colorStateList));
        } else {
            super.b(colorStateList);
        }
    }

    @Override // com.google.android.material.floatingactionbutton.b
    void a(float f, float f2, float f3) {
        if (Build.VERSION.SDK_INT == 21) {
            this.s.refreshDrawableState();
        } else {
            StateListAnimator stateListAnimator = new StateListAnimator();
            stateListAnimator.addState(m, a(f, f3));
            stateListAnimator.addState(n, a(f, f2));
            stateListAnimator.addState(o, a(f, f2));
            stateListAnimator.addState(p, a(f, f2));
            AnimatorSet animatorSet = new AnimatorSet();
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(this.s, "elevation", f).setDuration(0L));
            if (Build.VERSION.SDK_INT >= 22 && Build.VERSION.SDK_INT <= 24) {
                arrayList.add(ObjectAnimator.ofFloat(this.s, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, this.s.getTranslationZ()).setDuration(100L));
            }
            arrayList.add(ObjectAnimator.ofFloat(this.s, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, 0.0f).setDuration(100L));
            animatorSet.playSequentially((Animator[]) arrayList.toArray(new Animator[0]));
            animatorSet.setInterpolator(f8560a);
            stateListAnimator.addState(q, animatorSet);
            stateListAnimator.addState(r, a(0.0f, 0.0f));
            this.s.setStateListAnimator(stateListAnimator);
        }
        if (p()) {
            o();
        }
    }

    private Animator a(float f, float f2) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(ObjectAnimator.ofFloat(this.s, "elevation", f).setDuration(0L)).with(ObjectAnimator.ofFloat(this.s, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, f2).setDuration(100L));
        animatorSet.setInterpolator(f8560a);
        return animatorSet;
    }

    @Override // com.google.android.material.floatingactionbutton.b
    public float a() {
        return this.s.getElevation();
    }

    @Override // com.google.android.material.floatingactionbutton.b
    void n() {
        o();
    }

    @Override // com.google.android.material.floatingactionbutton.b
    boolean p() {
        return this.t.a() || !h();
    }

    @Override // com.google.android.material.floatingactionbutton.b
    void a(int[] iArr) {
        if (Build.VERSION.SDK_INT == 21) {
            if (this.s.isEnabled()) {
                this.s.setElevation(this.i);
                if (this.s.isPressed()) {
                    this.s.setTranslationZ(this.k);
                    return;
                } else if (this.s.isFocused() || this.s.isHovered()) {
                    this.s.setTranslationZ(this.j);
                    return;
                } else {
                    this.s.setTranslationZ(0.0f);
                    return;
                }
            }
            this.s.setElevation(0.0f);
            this.s.setTranslationZ(0.0f);
        }
    }

    com.google.android.material.floatingactionbutton.a a(int i, ColorStateList colorStateList) {
        Context context = this.s.getContext();
        com.google.android.material.floatingactionbutton.a aVar = new com.google.android.material.floatingactionbutton.a((k) f.a(this.f8561b));
        aVar.a(androidx.core.content.a.c(context, a.c.f), androidx.core.content.a.c(context, a.c.e), androidx.core.content.a.c(context, a.c.f8203c), androidx.core.content.a.c(context, a.c.f8204d));
        aVar.a(i);
        aVar.a(colorStateList);
        return aVar;
    }

    @Override // com.google.android.material.floatingactionbutton.b
    g u() {
        return new a((k) f.a(this.f8561b));
    }

    @Override // com.google.android.material.floatingactionbutton.b
    void a(Rect rect) {
        if (this.t.a()) {
            super.a(rect);
        } else if (!h()) {
            int sizeDimension = (this.l - this.s.getSizeDimension()) / 2;
            rect.set(sizeDimension, sizeDimension, sizeDimension, sizeDimension);
        } else {
            rect.set(0, 0, 0, 0);
        }
    }

    static class a extends g {
        @Override // com.google.android.material.q.g, android.graphics.drawable.Drawable
        public boolean isStateful() {
            return true;
        }

        a(k kVar) {
            super(kVar);
        }
    }
}
