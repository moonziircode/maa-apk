package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.a;

/* JADX INFO: loaded from: classes.dex */
class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f691a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private aq f694d;
    private aq e;
    private aq f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f693c = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f692b = i.b();

    f(View view) {
        this.f691a = view;
    }

    void a(AttributeSet attributeSet, int i) {
        as asVarA = as.a(this.f691a.getContext(), attributeSet, a.j.dR, i, 0);
        View view = this.f691a;
        androidx.core.g.v.a(view, view.getContext(), a.j.dR, attributeSet, asVarA.a(), i, 0);
        try {
            if (asVarA.g(a.j.dS)) {
                this.f693c = asVarA.g(a.j.dS, -1);
                ColorStateList colorStateListB = this.f692b.b(this.f691a.getContext(), this.f693c);
                if (colorStateListB != null) {
                    b(colorStateListB);
                }
            }
            if (asVarA.g(a.j.dT)) {
                androidx.core.g.v.a(this.f691a, asVarA.e(a.j.dT));
            }
            if (asVarA.g(a.j.dU)) {
                androidx.core.g.v.a(this.f691a, z.a(asVarA.a(a.j.dU, -1), null));
            }
        } finally {
            asVarA.b();
        }
    }

    void a(int i) {
        this.f693c = i;
        i iVar = this.f692b;
        b(iVar != null ? iVar.b(this.f691a.getContext(), i) : null);
        c();
    }

    void a(Drawable drawable) {
        this.f693c = -1;
        b((ColorStateList) null);
        c();
    }

    void a(ColorStateList colorStateList) {
        if (this.e == null) {
            this.e = new aq();
        }
        this.e.f637a = colorStateList;
        this.e.f640d = true;
        c();
    }

    ColorStateList a() {
        aq aqVar = this.e;
        if (aqVar != null) {
            return aqVar.f637a;
        }
        return null;
    }

    void a(PorterDuff.Mode mode) {
        if (this.e == null) {
            this.e = new aq();
        }
        this.e.f638b = mode;
        this.e.f639c = true;
        c();
    }

    PorterDuff.Mode b() {
        aq aqVar = this.e;
        if (aqVar != null) {
            return aqVar.f638b;
        }
        return null;
    }

    void c() {
        Drawable background = this.f691a.getBackground();
        if (background != null) {
            if (d() && b(background)) {
                return;
            }
            aq aqVar = this.e;
            if (aqVar != null) {
                i.a(background, aqVar, this.f691a.getDrawableState());
                return;
            }
            aq aqVar2 = this.f694d;
            if (aqVar2 != null) {
                i.a(background, aqVar2, this.f691a.getDrawableState());
            }
        }
    }

    void b(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f694d == null) {
                this.f694d = new aq();
            }
            this.f694d.f637a = colorStateList;
            this.f694d.f640d = true;
        } else {
            this.f694d = null;
        }
        c();
    }

    private boolean d() {
        int i = Build.VERSION.SDK_INT;
        return i > 21 ? this.f694d != null : i == 21;
    }

    private boolean b(Drawable drawable) {
        if (this.f == null) {
            this.f = new aq();
        }
        aq aqVar = this.f;
        aqVar.a();
        ColorStateList colorStateListV = androidx.core.g.v.v(this.f691a);
        if (colorStateListV != null) {
            aqVar.f640d = true;
            aqVar.f637a = colorStateListV;
        }
        PorterDuff.Mode modeW = androidx.core.g.v.w(this.f691a);
        if (modeW != null) {
            aqVar.f639c = true;
            aqVar.f638b = modeW;
        }
        if (!aqVar.f640d && !aqVar.f639c) {
            return false;
        }
        i.a(drawable, aqVar, this.f691a.getDrawableState());
        return true;
    }
}
