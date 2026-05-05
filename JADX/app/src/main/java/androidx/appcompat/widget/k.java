package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.appcompat.a;

/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ImageView f708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private aq f709b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private aq f710c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private aq f711d;

    public k(ImageView imageView) {
        this.f708a = imageView;
    }

    public void a(AttributeSet attributeSet, int i) {
        int iG;
        as asVarA = as.a(this.f708a.getContext(), attributeSet, a.j.R, i, 0);
        ImageView imageView = this.f708a;
        androidx.core.g.v.a(imageView, imageView.getContext(), a.j.R, attributeSet, asVarA.a(), i, 0);
        try {
            Drawable drawable = this.f708a.getDrawable();
            if (drawable == null && (iG = asVarA.g(a.j.S, -1)) != -1 && (drawable = androidx.appcompat.a.a.a.b(this.f708a.getContext(), iG)) != null) {
                this.f708a.setImageDrawable(drawable);
            }
            if (drawable != null) {
                z.b(drawable);
            }
            if (asVarA.g(a.j.T)) {
                androidx.core.widget.e.a(this.f708a, asVarA.e(a.j.T));
            }
            if (asVarA.g(a.j.U)) {
                androidx.core.widget.e.a(this.f708a, z.a(asVarA.a(a.j.U, -1), null));
            }
        } finally {
            asVarA.b();
        }
    }

    public void a(int i) {
        if (i != 0) {
            Drawable drawableB = androidx.appcompat.a.a.a.b(this.f708a.getContext(), i);
            if (drawableB != null) {
                z.b(drawableB);
            }
            this.f708a.setImageDrawable(drawableB);
        } else {
            this.f708a.setImageDrawable(null);
        }
        d();
    }

    boolean a() {
        return Build.VERSION.SDK_INT < 21 || !(this.f708a.getBackground() instanceof RippleDrawable);
    }

    void a(ColorStateList colorStateList) {
        if (this.f710c == null) {
            this.f710c = new aq();
        }
        this.f710c.f637a = colorStateList;
        this.f710c.f640d = true;
        d();
    }

    ColorStateList b() {
        aq aqVar = this.f710c;
        if (aqVar != null) {
            return aqVar.f637a;
        }
        return null;
    }

    void a(PorterDuff.Mode mode) {
        if (this.f710c == null) {
            this.f710c = new aq();
        }
        this.f710c.f638b = mode;
        this.f710c.f639c = true;
        d();
    }

    PorterDuff.Mode c() {
        aq aqVar = this.f710c;
        if (aqVar != null) {
            return aqVar.f638b;
        }
        return null;
    }

    void d() {
        Drawable drawable = this.f708a.getDrawable();
        if (drawable != null) {
            z.b(drawable);
        }
        if (drawable != null) {
            if (e() && a(drawable)) {
                return;
            }
            aq aqVar = this.f710c;
            if (aqVar != null) {
                i.a(drawable, aqVar, this.f708a.getDrawableState());
                return;
            }
            aq aqVar2 = this.f709b;
            if (aqVar2 != null) {
                i.a(drawable, aqVar2, this.f708a.getDrawableState());
            }
        }
    }

    private boolean e() {
        int i = Build.VERSION.SDK_INT;
        return i > 21 ? this.f709b != null : i == 21;
    }

    private boolean a(Drawable drawable) {
        if (this.f711d == null) {
            this.f711d = new aq();
        }
        aq aqVar = this.f711d;
        aqVar.a();
        ColorStateList colorStateListA = androidx.core.widget.e.a(this.f708a);
        if (colorStateListA != null) {
            aqVar.f640d = true;
            aqVar.f637a = colorStateListA;
        }
        PorterDuff.Mode modeB = androidx.core.widget.e.b(this.f708a);
        if (modeB != null) {
            aqVar.f639c = true;
            aqVar.f638b = modeB;
        }
        if (!aqVar.f640d && !aqVar.f639c) {
            return false;
        }
        i.a(drawable, aqVar, this.f708a.getDrawableState());
        return true;
    }
}
