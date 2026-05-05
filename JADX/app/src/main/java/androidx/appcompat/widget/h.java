package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import androidx.appcompat.a;

/* JADX INFO: loaded from: classes.dex */
class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CompoundButton f697a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ColorStateList f698b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PorterDuff.Mode f699c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f700d = false;
    private boolean e = false;
    private boolean f;

    h(CompoundButton compoundButton) {
        this.f697a = compoundButton;
    }

    void a(AttributeSet attributeSet, int i) {
        boolean z;
        int iG;
        int iG2;
        as asVarA = as.a(this.f697a.getContext(), attributeSet, a.j.aR, i, 0);
        CompoundButton compoundButton = this.f697a;
        androidx.core.g.v.a(compoundButton, compoundButton.getContext(), a.j.aR, attributeSet, asVarA.a(), i, 0);
        try {
            if (!asVarA.g(a.j.aT) || (iG2 = asVarA.g(a.j.aT, 0)) == 0) {
                z = false;
            } else {
                try {
                    CompoundButton compoundButton2 = this.f697a;
                    compoundButton2.setButtonDrawable(androidx.appcompat.a.a.a.b(compoundButton2.getContext(), iG2));
                    z = true;
                } catch (Resources.NotFoundException unused) {
                    z = false;
                }
            }
            if (!z && asVarA.g(a.j.aS) && (iG = asVarA.g(a.j.aS, 0)) != 0) {
                CompoundButton compoundButton3 = this.f697a;
                compoundButton3.setButtonDrawable(androidx.appcompat.a.a.a.b(compoundButton3.getContext(), iG));
            }
            if (asVarA.g(a.j.aU)) {
                androidx.core.widget.c.a(this.f697a, asVarA.e(a.j.aU));
            }
            if (asVarA.g(a.j.aV)) {
                androidx.core.widget.c.a(this.f697a, z.a(asVarA.a(a.j.aV, -1), null));
            }
        } finally {
            asVarA.b();
        }
    }

    void a(ColorStateList colorStateList) {
        this.f698b = colorStateList;
        this.f700d = true;
        d();
    }

    ColorStateList a() {
        return this.f698b;
    }

    void a(PorterDuff.Mode mode) {
        this.f699c = mode;
        this.e = true;
        d();
    }

    PorterDuff.Mode b() {
        return this.f699c;
    }

    void c() {
        if (this.f) {
            this.f = false;
        } else {
            this.f = true;
            d();
        }
    }

    void d() {
        Drawable drawableB = androidx.core.widget.c.b(this.f697a);
        if (drawableB != null) {
            if (this.f700d || this.e) {
                Drawable drawableMutate = androidx.core.graphics.drawable.a.g(drawableB).mutate();
                if (this.f700d) {
                    androidx.core.graphics.drawable.a.a(drawableMutate, this.f698b);
                }
                if (this.e) {
                    androidx.core.graphics.drawable.a.a(drawableMutate, this.f699c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.f697a.getDrawableState());
                }
                this.f697a.setButtonDrawable(drawableMutate);
            }
        }
    }

    int a(int i) {
        Drawable drawableB;
        return (Build.VERSION.SDK_INT >= 17 || (drawableB = androidx.core.widget.c.b(this.f697a)) == null) ? i : i + drawableB.getIntrinsicWidth();
    }
}
