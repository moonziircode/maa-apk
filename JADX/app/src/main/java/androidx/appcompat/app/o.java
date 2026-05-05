package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.appcompat.a;
import androidx.appcompat.app.a;
import androidx.appcompat.view.b;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.ak;
import androidx.appcompat.widget.y;
import androidx.core.g.aa;
import androidx.core.g.ab;
import androidx.core.g.ac;
import androidx.core.g.v;
import androidx.core.g.z;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class o extends androidx.appcompat.app.a implements ActionBarOverlayLayout.a {
    private static final Interpolator s = new AccelerateInterpolator();
    private static final Interpolator t = new DecelerateInterpolator();
    private boolean B;
    private boolean D;
    private boolean F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Context f293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    ActionBarOverlayLayout f294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ActionBarContainer f295c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    y f296d;
    ActionBarContextView e;
    View f;
    ak g;
    a h;
    androidx.appcompat.view.b i;
    b.a j;
    boolean l;
    boolean m;
    androidx.appcompat.view.h n;
    boolean o;
    private Context u;
    private Activity v;
    private boolean y;
    private boolean z;
    private ArrayList<Object> w = new ArrayList<>();
    private int x = -1;
    private ArrayList<a.b> A = new ArrayList<>();
    private int C = 0;
    boolean k = true;
    private boolean E = true;
    final aa p = new ab() { // from class: androidx.appcompat.app.o.1
        @Override // androidx.core.g.ab, androidx.core.g.aa
        public void b(View view) {
            if (o.this.k && o.this.f != null) {
                o.this.f.setTranslationY(0.0f);
                o.this.f295c.setTranslationY(0.0f);
            }
            o.this.f295c.setVisibility(8);
            o.this.f295c.setTransitioning(false);
            o.this.n = null;
            o.this.h();
            if (o.this.f294b != null) {
                v.q(o.this.f294b);
            }
        }
    };
    final aa q = new ab() { // from class: androidx.appcompat.app.o.2
        @Override // androidx.core.g.ab, androidx.core.g.aa
        public void b(View view) {
            o.this.n = null;
            o.this.f295c.requestLayout();
        }
    };
    final ac r = new ac() { // from class: androidx.appcompat.app.o.3
        @Override // androidx.core.g.ac
        public void a(View view) {
            ((View) o.this.f295c.getParent()).invalidate();
        }
    };

    static boolean a(boolean z, boolean z2, boolean z3) {
        if (z3) {
            return true;
        }
        return (z || z2) ? false : true;
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.a
    public void m() {
    }

    public o(Activity activity, boolean z) {
        this.v = activity;
        View decorView = activity.getWindow().getDecorView();
        a(decorView);
        if (z) {
            return;
        }
        this.f = decorView.findViewById(R.id.content);
    }

    public o(Dialog dialog) {
        a(dialog.getWindow().getDecorView());
    }

    private void a(View view) {
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(a.f.p);
        this.f294b = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        this.f296d = b(view.findViewById(a.f.f158a));
        this.e = (ActionBarContextView) view.findViewById(a.f.f);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(a.f.f160c);
        this.f295c = actionBarContainer;
        y yVar = this.f296d;
        if (yVar == null || this.e == null || actionBarContainer == null) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with a compatible window decor layout");
        }
        this.f293a = yVar.b();
        boolean z = (this.f296d.o() & 4) != 0;
        if (z) {
            this.y = true;
        }
        androidx.appcompat.view.a aVarA = androidx.appcompat.view.a.a(this.f293a);
        c(aVarA.f() || z);
        l(aVarA.d());
        TypedArray typedArrayObtainStyledAttributes = this.f293a.obtainStyledAttributes(null, a.j.f174a, a.C0008a.f143c, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(a.j.k, false)) {
            d(true);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(a.j.i, 0);
        if (dimensionPixelSize != 0) {
            a(dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private y b(View view) {
        if (view instanceof y) {
            return (y) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Can't make a decor toolbar out of ");
        sb.append(view != 0 ? view.getClass().getSimpleName() : "null");
        throw new IllegalStateException(sb.toString());
    }

    @Override // androidx.appcompat.app.a
    public void a(float f) {
        v.b(this.f295c, f);
    }

    @Override // androidx.appcompat.app.a
    public void a(Configuration configuration) {
        l(androidx.appcompat.view.a.a(this.f293a).d());
    }

    private void l(boolean z) {
        this.B = z;
        if (!z) {
            this.f296d.a((ak) null);
            this.f295c.setTabContainer(this.g);
        } else {
            this.f295c.setTabContainer(null);
            this.f296d.a(this.g);
        }
        boolean z2 = i() == 2;
        ak akVar = this.g;
        if (akVar != null) {
            if (z2) {
                akVar.setVisibility(0);
                ActionBarOverlayLayout actionBarOverlayLayout = this.f294b;
                if (actionBarOverlayLayout != null) {
                    v.q(actionBarOverlayLayout);
                }
            } else {
                akVar.setVisibility(8);
            }
        }
        this.f296d.a(!this.B && z2);
        this.f294b.setHasNonEmbeddedTabs(!this.B && z2);
    }

    void h() {
        b.a aVar = this.j;
        if (aVar != null) {
            aVar.a(this.i);
            this.i = null;
            this.j = null;
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.a
    public void a(int i) {
        this.C = i;
    }

    @Override // androidx.appcompat.app.a
    public void f(boolean z) {
        androidx.appcompat.view.h hVar;
        this.F = z;
        if (z || (hVar = this.n) == null) {
            return;
        }
        hVar.c();
    }

    @Override // androidx.appcompat.app.a
    public void g(boolean z) {
        if (z == this.z) {
            return;
        }
        this.z = z;
        int size = this.A.size();
        for (int i = 0; i < size; i++) {
            this.A.get(i).a(z);
        }
    }

    @Override // androidx.appcompat.app.a
    public void a(boolean z) {
        a(z ? 4 : 0, 4);
    }

    @Override // androidx.appcompat.app.a
    public void b(boolean z) {
        a(z ? 8 : 0, 8);
    }

    @Override // androidx.appcompat.app.a
    public void c(boolean z) {
        this.f296d.b(z);
    }

    @Override // androidx.appcompat.app.a
    public void a(CharSequence charSequence) {
        this.f296d.b(charSequence);
    }

    @Override // androidx.appcompat.app.a
    public void b(CharSequence charSequence) {
        this.f296d.a(charSequence);
    }

    public void a(int i, int i2) {
        int iO = this.f296d.o();
        if ((i2 & 4) != 0) {
            this.y = true;
        }
        this.f296d.c((i & i2) | ((~i2) & iO));
    }

    public int i() {
        return this.f296d.p();
    }

    @Override // androidx.appcompat.app.a
    public int a() {
        return this.f296d.o();
    }

    @Override // androidx.appcompat.app.a
    public androidx.appcompat.view.b a(b.a aVar) {
        a aVar2 = this.h;
        if (aVar2 != null) {
            aVar2.c();
        }
        this.f294b.setHideOnContentScrollEnabled(false);
        this.e.c();
        a aVar3 = new a(this.e.getContext(), aVar);
        if (!aVar3.e()) {
            return null;
        }
        this.h = aVar3;
        aVar3.d();
        this.e.a(aVar3);
        k(true);
        this.e.sendAccessibilityEvent(32);
        return aVar3;
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.a
    public void h(boolean z) {
        this.k = z;
    }

    private void n() {
        if (this.D) {
            return;
        }
        this.D = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.f294b;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setShowingForActionMode(true);
        }
        m(false);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.a
    public void j() {
        if (this.m) {
            this.m = false;
            m(true);
        }
    }

    private void o() {
        if (this.D) {
            this.D = false;
            ActionBarOverlayLayout actionBarOverlayLayout = this.f294b;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(false);
            }
            m(false);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.a
    public void k() {
        if (this.m) {
            return;
        }
        this.m = true;
        m(true);
    }

    @Override // androidx.appcompat.app.a
    public void d(boolean z) {
        if (z && !this.f294b.a()) {
            throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
        }
        this.o = z;
        this.f294b.setHideOnContentScrollEnabled(z);
    }

    private void m(boolean z) {
        if (a(this.l, this.m, this.D)) {
            if (this.E) {
                return;
            }
            this.E = true;
            i(z);
            return;
        }
        if (this.E) {
            this.E = false;
            j(z);
        }
    }

    public void i(boolean z) {
        View view;
        View view2;
        androidx.appcompat.view.h hVar = this.n;
        if (hVar != null) {
            hVar.c();
        }
        this.f295c.setVisibility(0);
        if (this.C == 0 && (this.F || z)) {
            this.f295c.setTranslationY(0.0f);
            float f = -this.f295c.getHeight();
            if (z) {
                this.f295c.getLocationInWindow(new int[]{0, 0});
                f -= r5[1];
            }
            this.f295c.setTranslationY(f);
            androidx.appcompat.view.h hVar2 = new androidx.appcompat.view.h();
            z zVarB = v.m(this.f295c).b(0.0f);
            zVarB.a(this.r);
            hVar2.a(zVarB);
            if (this.k && (view2 = this.f) != null) {
                view2.setTranslationY(f);
                hVar2.a(v.m(this.f).b(0.0f));
            }
            hVar2.a(t);
            hVar2.a(250L);
            hVar2.a(this.q);
            this.n = hVar2;
            hVar2.a();
        } else {
            this.f295c.setAlpha(1.0f);
            this.f295c.setTranslationY(0.0f);
            if (this.k && (view = this.f) != null) {
                view.setTranslationY(0.0f);
            }
            this.q.b(null);
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f294b;
        if (actionBarOverlayLayout != null) {
            v.q(actionBarOverlayLayout);
        }
    }

    public void j(boolean z) {
        View view;
        androidx.appcompat.view.h hVar = this.n;
        if (hVar != null) {
            hVar.c();
        }
        if (this.C == 0 && (this.F || z)) {
            this.f295c.setAlpha(1.0f);
            this.f295c.setTransitioning(true);
            androidx.appcompat.view.h hVar2 = new androidx.appcompat.view.h();
            float f = -this.f295c.getHeight();
            if (z) {
                this.f295c.getLocationInWindow(new int[]{0, 0});
                f -= r5[1];
            }
            z zVarB = v.m(this.f295c).b(f);
            zVarB.a(this.r);
            hVar2.a(zVarB);
            if (this.k && (view = this.f) != null) {
                hVar2.a(v.m(view).b(f));
            }
            hVar2.a(s);
            hVar2.a(250L);
            hVar2.a(this.p);
            this.n = hVar2;
            hVar2.a();
            return;
        }
        this.p.b(null);
    }

    public void k(boolean z) {
        z zVarA;
        z zVarA2;
        if (z) {
            n();
        } else {
            o();
        }
        if (!p()) {
            if (z) {
                this.f296d.d(4);
                this.e.setVisibility(0);
                return;
            } else {
                this.f296d.d(0);
                this.e.setVisibility(8);
                return;
            }
        }
        if (z) {
            zVarA2 = this.f296d.a(4, 100L);
            zVarA = this.e.a(0, 200L);
        } else {
            zVarA = this.f296d.a(0, 200L);
            zVarA2 = this.e.a(8, 100L);
        }
        androidx.appcompat.view.h hVar = new androidx.appcompat.view.h();
        hVar.a(zVarA2, zVarA);
        hVar.a();
    }

    private boolean p() {
        return v.z(this.f295c);
    }

    @Override // androidx.appcompat.app.a
    public Context b() {
        if (this.u == null) {
            TypedValue typedValue = new TypedValue();
            this.f293a.getTheme().resolveAttribute(a.C0008a.g, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                this.u = new ContextThemeWrapper(this.f293a, i);
            } else {
                this.u = this.f293a;
            }
        }
        return this.u;
    }

    @Override // androidx.appcompat.app.a
    public void a(Drawable drawable) {
        this.f296d.b(drawable);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.a
    public void l() {
        androidx.appcompat.view.h hVar = this.n;
        if (hVar != null) {
            hVar.c();
            this.n = null;
        }
    }

    @Override // androidx.appcompat.app.a
    public boolean f() {
        y yVar = this.f296d;
        if (yVar == null || !yVar.c()) {
            return false;
        }
        this.f296d.d();
        return true;
    }

    public class a extends androidx.appcompat.view.b implements g.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Context f301b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final androidx.appcompat.view.menu.g f302c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private b.a f303d;
        private WeakReference<View> e;

        public a(Context context, b.a aVar) {
            this.f301b = context;
            this.f303d = aVar;
            androidx.appcompat.view.menu.g gVarA = new androidx.appcompat.view.menu.g(context).a(1);
            this.f302c = gVarA;
            gVarA.a(this);
        }

        @Override // androidx.appcompat.view.b
        public MenuInflater a() {
            return new androidx.appcompat.view.g(this.f301b);
        }

        @Override // androidx.appcompat.view.b
        public Menu b() {
            return this.f302c;
        }

        @Override // androidx.appcompat.view.b
        public void c() {
            if (o.this.h != this) {
                return;
            }
            if (!o.a(o.this.l, o.this.m, false)) {
                o.this.i = this;
                o.this.j = this.f303d;
            } else {
                this.f303d.a(this);
            }
            this.f303d = null;
            o.this.k(false);
            o.this.e.b();
            o.this.f296d.a().sendAccessibilityEvent(32);
            o.this.f294b.setHideOnContentScrollEnabled(o.this.o);
            o.this.h = null;
        }

        @Override // androidx.appcompat.view.b
        public void d() {
            if (o.this.h != this) {
                return;
            }
            this.f302c.h();
            try {
                this.f303d.b(this, this.f302c);
            } finally {
                this.f302c.i();
            }
        }

        public boolean e() {
            this.f302c.h();
            try {
                return this.f303d.a(this, this.f302c);
            } finally {
                this.f302c.i();
            }
        }

        @Override // androidx.appcompat.view.b
        public void a(View view) {
            o.this.e.setCustomView(view);
            this.e = new WeakReference<>(view);
        }

        @Override // androidx.appcompat.view.b
        public void a(CharSequence charSequence) {
            o.this.e.setSubtitle(charSequence);
        }

        @Override // androidx.appcompat.view.b
        public void b(CharSequence charSequence) {
            o.this.e.setTitle(charSequence);
        }

        @Override // androidx.appcompat.view.b
        public void a(int i) {
            b(o.this.f293a.getResources().getString(i));
        }

        @Override // androidx.appcompat.view.b
        public void b(int i) {
            a((CharSequence) o.this.f293a.getResources().getString(i));
        }

        @Override // androidx.appcompat.view.b
        public CharSequence f() {
            return o.this.e.getTitle();
        }

        @Override // androidx.appcompat.view.b
        public CharSequence g() {
            return o.this.e.getSubtitle();
        }

        @Override // androidx.appcompat.view.b
        public void a(boolean z) {
            super.a(z);
            o.this.e.setTitleOptional(z);
        }

        @Override // androidx.appcompat.view.b
        public boolean h() {
            return o.this.e.d();
        }

        @Override // androidx.appcompat.view.b
        public View i() {
            WeakReference<View> weakReference = this.e;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }

        @Override // androidx.appcompat.view.menu.g.a
        public boolean a(androidx.appcompat.view.menu.g gVar, MenuItem menuItem) {
            b.a aVar = this.f303d;
            if (aVar != null) {
                return aVar.a(this, menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.g.a
        public void a(androidx.appcompat.view.menu.g gVar) {
            if (this.f303d == null) {
                return;
            }
            d();
            o.this.e.a();
        }
    }

    @Override // androidx.appcompat.app.a
    public void e(boolean z) {
        if (this.y) {
            return;
        }
        a(z);
    }

    @Override // androidx.appcompat.app.a
    public boolean a(int i, KeyEvent keyEvent) {
        Menu menuB;
        a aVar = this.h;
        if (aVar == null || (menuB = aVar.b()) == null) {
            return false;
        }
        menuB.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuB.performShortcut(i, keyEvent, 0);
    }
}
