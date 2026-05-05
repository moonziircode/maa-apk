package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.appcompat.a;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.widget.Toolbar;

/* JADX INFO: loaded from: classes.dex */
public class at implements y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Toolbar f645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    CharSequence f646b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Window.Callback f647c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f648d;
    private int e;
    private View f;
    private View g;
    private Drawable h;
    private Drawable i;
    private Drawable j;
    private boolean k;
    private CharSequence l;
    private CharSequence m;
    private c n;
    private int o;
    private int p;
    private Drawable q;

    @Override // androidx.appcompat.widget.y
    public void b(boolean z) {
    }

    public at(Toolbar toolbar, boolean z) {
        this(toolbar, z, a.h.f166a, a.e.n);
    }

    public at(Toolbar toolbar, boolean z, int i, int i2) {
        Drawable drawable;
        this.o = 0;
        this.p = 0;
        this.f645a = toolbar;
        this.f646b = toolbar.getTitle();
        this.l = toolbar.getSubtitle();
        this.k = this.f646b != null;
        this.j = toolbar.getNavigationIcon();
        as asVarA = as.a(toolbar.getContext(), null, a.j.f174a, a.C0008a.f143c, 0);
        this.q = asVarA.a(a.j.l);
        if (z) {
            CharSequence charSequenceC = asVarA.c(a.j.r);
            if (!TextUtils.isEmpty(charSequenceC)) {
                b(charSequenceC);
            }
            CharSequence charSequenceC2 = asVarA.c(a.j.p);
            if (!TextUtils.isEmpty(charSequenceC2)) {
                c(charSequenceC2);
            }
            Drawable drawableA = asVarA.a(a.j.n);
            if (drawableA != null) {
                c(drawableA);
            }
            Drawable drawableA2 = asVarA.a(a.j.m);
            if (drawableA2 != null) {
                a(drawableA2);
            }
            if (this.j == null && (drawable = this.q) != null) {
                b(drawable);
            }
            c(asVarA.a(a.j.h, 0));
            int iG = asVarA.g(a.j.g, 0);
            if (iG != 0) {
                a(LayoutInflater.from(this.f645a.getContext()).inflate(iG, (ViewGroup) this.f645a, false));
                c(this.e | 16);
            }
            int iF = asVarA.f(a.j.j, 0);
            if (iF > 0) {
                ViewGroup.LayoutParams layoutParams = this.f645a.getLayoutParams();
                layoutParams.height = iF;
                this.f645a.setLayoutParams(layoutParams);
            }
            int iD = asVarA.d(a.j.f, -1);
            int iD2 = asVarA.d(a.j.e, -1);
            if (iD >= 0 || iD2 >= 0) {
                this.f645a.a(Math.max(iD, 0), Math.max(iD2, 0));
            }
            int iG2 = asVarA.g(a.j.s, 0);
            if (iG2 != 0) {
                Toolbar toolbar2 = this.f645a;
                toolbar2.a(toolbar2.getContext(), iG2);
            }
            int iG3 = asVarA.g(a.j.q, 0);
            if (iG3 != 0) {
                Toolbar toolbar3 = this.f645a;
                toolbar3.b(toolbar3.getContext(), iG3);
            }
            int iG4 = asVarA.g(a.j.o, 0);
            if (iG4 != 0) {
                this.f645a.setPopupTheme(iG4);
            }
        } else {
            this.e = r();
        }
        asVarA.b();
        e(i);
        this.m = this.f645a.getNavigationContentDescription();
        this.f645a.setNavigationOnClickListener(new View.OnClickListener() { // from class: androidx.appcompat.widget.at.1

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final androidx.appcompat.view.menu.a f649a;

            {
                this.f649a = new androidx.appcompat.view.menu.a(at.this.f645a.getContext(), 0, R.id.home, 0, 0, at.this.f646b);
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (at.this.f647c == null || !at.this.f648d) {
                    return;
                }
                at.this.f647c.onMenuItemSelected(0, this.f649a);
            }
        });
    }

    public void e(int i) {
        if (i == this.p) {
            return;
        }
        this.p = i;
        if (TextUtils.isEmpty(this.f645a.getNavigationContentDescription())) {
            f(this.p);
        }
    }

    private int r() {
        if (this.f645a.getNavigationIcon() == null) {
            return 11;
        }
        this.q = this.f645a.getNavigationIcon();
        return 15;
    }

    @Override // androidx.appcompat.widget.y
    public ViewGroup a() {
        return this.f645a;
    }

    @Override // androidx.appcompat.widget.y
    public Context b() {
        return this.f645a.getContext();
    }

    @Override // androidx.appcompat.widget.y
    public boolean c() {
        return this.f645a.g();
    }

    @Override // androidx.appcompat.widget.y
    public void d() {
        this.f645a.h();
    }

    @Override // androidx.appcompat.widget.y
    public void a(Window.Callback callback) {
        this.f647c = callback;
    }

    @Override // androidx.appcompat.widget.y
    public void a(CharSequence charSequence) {
        if (this.k) {
            return;
        }
        e(charSequence);
    }

    @Override // androidx.appcompat.widget.y
    public CharSequence e() {
        return this.f645a.getTitle();
    }

    @Override // androidx.appcompat.widget.y
    public void b(CharSequence charSequence) {
        this.k = true;
        e(charSequence);
    }

    private void e(CharSequence charSequence) {
        this.f646b = charSequence;
        if ((this.e & 8) != 0) {
            this.f645a.setTitle(charSequence);
        }
    }

    public void c(CharSequence charSequence) {
        this.l = charSequence;
        if ((this.e & 8) != 0) {
            this.f645a.setSubtitle(charSequence);
        }
    }

    @Override // androidx.appcompat.widget.y
    public void f() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.y
    public void g() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.y
    public void a(int i) {
        a(i != 0 ? androidx.appcompat.a.a.a.b(b(), i) : null);
    }

    @Override // androidx.appcompat.widget.y
    public void a(Drawable drawable) {
        this.h = drawable;
        s();
    }

    @Override // androidx.appcompat.widget.y
    public void b(int i) {
        c(i != 0 ? androidx.appcompat.a.a.a.b(b(), i) : null);
    }

    public void c(Drawable drawable) {
        this.i = drawable;
        s();
    }

    private void s() {
        Drawable drawable;
        int i = this.e;
        if ((i & 2) == 0) {
            drawable = null;
        } else if ((i & 1) == 0 || (drawable = this.i) == null) {
            drawable = this.h;
        }
        this.f645a.setLogo(drawable);
    }

    @Override // androidx.appcompat.widget.y
    public boolean h() {
        return this.f645a.a();
    }

    @Override // androidx.appcompat.widget.y
    public boolean i() {
        return this.f645a.b();
    }

    @Override // androidx.appcompat.widget.y
    public boolean j() {
        return this.f645a.c();
    }

    @Override // androidx.appcompat.widget.y
    public boolean k() {
        return this.f645a.d();
    }

    @Override // androidx.appcompat.widget.y
    public boolean l() {
        return this.f645a.e();
    }

    @Override // androidx.appcompat.widget.y
    public void m() {
        this.f648d = true;
    }

    @Override // androidx.appcompat.widget.y
    public void a(Menu menu, m.a aVar) {
        if (this.n == null) {
            c cVar = new c(this.f645a.getContext());
            this.n = cVar;
            cVar.a(a.f.g);
        }
        this.n.a(aVar);
        this.f645a.a((androidx.appcompat.view.menu.g) menu, this.n);
    }

    @Override // androidx.appcompat.widget.y
    public void n() {
        this.f645a.f();
    }

    @Override // androidx.appcompat.widget.y
    public int o() {
        return this.e;
    }

    @Override // androidx.appcompat.widget.y
    public void c(int i) {
        View view;
        int i2 = this.e ^ i;
        this.e = i;
        if (i2 != 0) {
            if ((i2 & 4) != 0) {
                if ((i & 4) != 0) {
                    u();
                }
                t();
            }
            if ((i2 & 3) != 0) {
                s();
            }
            if ((i2 & 8) != 0) {
                if ((i & 8) != 0) {
                    this.f645a.setTitle(this.f646b);
                    this.f645a.setSubtitle(this.l);
                } else {
                    this.f645a.setTitle((CharSequence) null);
                    this.f645a.setSubtitle((CharSequence) null);
                }
            }
            if ((i2 & 16) == 0 || (view = this.g) == null) {
                return;
            }
            if ((i & 16) != 0) {
                this.f645a.addView(view);
            } else {
                this.f645a.removeView(view);
            }
        }
    }

    @Override // androidx.appcompat.widget.y
    public void a(ak akVar) {
        View view = this.f;
        if (view != null) {
            ViewParent parent = view.getParent();
            Toolbar toolbar = this.f645a;
            if (parent == toolbar) {
                toolbar.removeView(this.f);
            }
        }
        this.f = akVar;
        if (akVar == null || this.o != 2) {
            return;
        }
        this.f645a.addView(akVar, 0);
        Toolbar.b bVar = (Toolbar.b) this.f.getLayoutParams();
        bVar.width = -2;
        bVar.height = -2;
        bVar.f218a = 8388691;
        akVar.setAllowCollapse(true);
    }

    @Override // androidx.appcompat.widget.y
    public void a(boolean z) {
        this.f645a.setCollapsible(z);
    }

    @Override // androidx.appcompat.widget.y
    public int p() {
        return this.o;
    }

    public void a(View view) {
        View view2 = this.g;
        if (view2 != null && (this.e & 16) != 0) {
            this.f645a.removeView(view2);
        }
        this.g = view;
        if (view == null || (this.e & 16) == 0) {
            return;
        }
        this.f645a.addView(view);
    }

    @Override // androidx.appcompat.widget.y
    public androidx.core.g.z a(final int i, long j) {
        return androidx.core.g.v.m(this.f645a).a(i == 0 ? 1.0f : 0.0f).a(j).a(new androidx.core.g.ab() { // from class: androidx.appcompat.widget.at.2

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private boolean f653c = false;

            @Override // androidx.core.g.ab, androidx.core.g.aa
            public void a(View view) {
                at.this.f645a.setVisibility(0);
            }

            @Override // androidx.core.g.ab, androidx.core.g.aa
            public void b(View view) {
                if (this.f653c) {
                    return;
                }
                at.this.f645a.setVisibility(i);
            }

            @Override // androidx.core.g.ab, androidx.core.g.aa
            public void c(View view) {
                this.f653c = true;
            }
        });
    }

    @Override // androidx.appcompat.widget.y
    public void b(Drawable drawable) {
        this.j = drawable;
        t();
    }

    private void t() {
        if ((this.e & 4) != 0) {
            Toolbar toolbar = this.f645a;
            Drawable drawable = this.j;
            if (drawable == null) {
                drawable = this.q;
            }
            toolbar.setNavigationIcon(drawable);
            return;
        }
        this.f645a.setNavigationIcon((Drawable) null);
    }

    public void d(CharSequence charSequence) {
        this.m = charSequence;
        u();
    }

    public void f(int i) {
        d(i == 0 ? null : b().getString(i));
    }

    private void u() {
        if ((this.e & 4) != 0) {
            if (TextUtils.isEmpty(this.m)) {
                this.f645a.setNavigationContentDescription(this.p);
            } else {
                this.f645a.setNavigationContentDescription(this.m);
            }
        }
    }

    @Override // androidx.appcompat.widget.y
    public void d(int i) {
        this.f645a.setVisibility(i);
    }

    @Override // androidx.appcompat.widget.y
    public void a(m.a aVar, g.a aVar2) {
        this.f645a.a(aVar, aVar2);
    }

    @Override // androidx.appcompat.widget.y
    public Menu q() {
        return this.f645a.getMenu();
    }
}
