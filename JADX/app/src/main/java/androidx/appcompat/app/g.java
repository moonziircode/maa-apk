package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.KeyboardShortcutGroup;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.a;
import androidx.appcompat.app.b;
import androidx.appcompat.view.b;
import androidx.appcompat.view.f;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.appcompat.widget.ab;
import androidx.appcompat.widget.as;
import androidx.appcompat.widget.ax;
import androidx.appcompat.widget.ay;
import androidx.appcompat.widget.x;
import androidx.core.content.b.f;
import androidx.core.g.aa;
import androidx.core.g.ad;
import androidx.core.g.e;
import androidx.core.g.r;
import androidx.core.g.v;
import androidx.core.g.z;
import androidx.lifecycle.i;
import androidx.lifecycle.p;
import java.lang.Thread;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes.dex */
class g extends androidx.appcompat.app.f implements LayoutInflater.Factory2, g.a {
    private static final androidx.b.g<String, Integer> u = new androidx.b.g<>();
    private static final boolean v;
    private static final int[] w;
    private static final boolean x;
    private static final boolean y;
    private static boolean z;
    private d A;
    private CharSequence B;
    private x C;
    private b D;
    private n E;
    private boolean F;
    private boolean G;
    private TextView H;
    private View I;
    private boolean J;
    private boolean K;
    private boolean L;
    private m[] M;
    private m N;
    private boolean O;
    private boolean P;
    private boolean Q;
    private boolean R;
    private int S;
    private int T;
    private boolean U;
    private boolean V;
    private f W;
    private f X;
    private final Runnable Y;
    private boolean Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f225a;
    private Rect aa;
    private Rect ab;
    private androidx.appcompat.app.j ac;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Context f226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Window f227c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final androidx.appcompat.app.e f228d;
    androidx.appcompat.app.a e;
    MenuInflater f;
    androidx.appcompat.view.b g;
    ActionBarContextView h;
    PopupWindow i;
    Runnable j;
    z k;
    ViewGroup l;
    boolean m;
    boolean n;
    boolean o;
    boolean p;
    boolean q;
    boolean r;
    boolean s;
    int t;

    void a(ViewGroup viewGroup) {
    }

    @Override // androidx.appcompat.app.f
    public void c(Bundle bundle) {
    }

    static {
        boolean z2 = Build.VERSION.SDK_INT < 21;
        v = z2;
        w = new int[]{R.attr.windowBackground};
        x = !"robolectric".equals(Build.FINGERPRINT);
        y = Build.VERSION.SDK_INT >= 17;
        if (!z2 || z) {
            return;
        }
        final Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: androidx.appcompat.app.g.1
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(Thread thread, Throwable th) {
                if (a(th)) {
                    Resources.NotFoundException notFoundException = new Resources.NotFoundException(th.getMessage() + ". If the resource you are trying to use is a vector resource, you may be referencing it in an unsupported way. See AppCompatDelegate.setCompatVectorFromResourcesEnabled() for more info.");
                    notFoundException.initCause(th.getCause());
                    notFoundException.setStackTrace(th.getStackTrace());
                    defaultUncaughtExceptionHandler.uncaughtException(thread, notFoundException);
                    return;
                }
                defaultUncaughtExceptionHandler.uncaughtException(thread, th);
            }

            private boolean a(Throwable th) {
                String message;
                if (!(th instanceof Resources.NotFoundException) || (message = th.getMessage()) == null) {
                    return false;
                }
                return message.contains("drawable") || message.contains("Drawable");
            }
        });
        z = true;
    }

    g(Activity activity, androidx.appcompat.app.e eVar) {
        this(activity, null, eVar, activity);
    }

    g(Dialog dialog, androidx.appcompat.app.e eVar) {
        this(dialog.getContext(), dialog.getWindow(), eVar, dialog);
    }

    private g(Context context, Window window, androidx.appcompat.app.e eVar, Object obj) {
        androidx.b.g<String, Integer> gVar;
        Integer num;
        androidx.appcompat.app.d dVarB;
        this.k = null;
        this.F = true;
        this.S = -100;
        this.Y = new Runnable() { // from class: androidx.appcompat.app.g.2
            @Override // java.lang.Runnable
            public void run() {
                if ((g.this.t & 1) != 0) {
                    g.this.h(0);
                }
                if ((g.this.t & 4096) != 0) {
                    g.this.h(com.karumi.dexter.R.styleable.AppCompatTheme_textColorAlertDialogListItem);
                }
                g.this.s = false;
                g.this.t = 0;
            }
        };
        this.f226b = context;
        this.f228d = eVar;
        this.f225a = obj;
        if (this.S == -100 && (obj instanceof Dialog) && (dVarB = B()) != null) {
            this.S = dVarB.getDelegate().j();
        }
        if (this.S == -100 && (num = (gVar = u).get(obj.getClass().getName())) != null) {
            this.S = num.intValue();
            gVar.remove(obj.getClass().getName());
        }
        if (window != null) {
            a(window);
        }
        androidx.appcompat.widget.i.a();
    }

    @Override // androidx.appcompat.app.f
    public Context b(Context context) {
        this.P = true;
        int iA = a(context, D());
        if (y && (context instanceof ContextThemeWrapper)) {
            try {
                k.a((ContextThemeWrapper) context, a(context, iA, (Configuration) null));
                return context;
            } catch (IllegalStateException unused) {
            }
        }
        if (context instanceof androidx.appcompat.view.d) {
            try {
                ((androidx.appcompat.view.d) context).a(a(context, iA, (Configuration) null));
                return context;
            } catch (IllegalStateException unused2) {
            }
        }
        if (!x) {
            return super.b(context);
        }
        try {
            Configuration configuration = context.getPackageManager().getResourcesForApplication(context.getApplicationInfo()).getConfiguration();
            Configuration configuration2 = context.getResources().getConfiguration();
            Configuration configurationA = a(context, iA, configuration.equals(configuration2) ? null : a(configuration, configuration2));
            androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context, a.i.f172c);
            dVar.a(configurationA);
            boolean z2 = false;
            try {
                z2 = context.getTheme() != null;
            } catch (NullPointerException unused3) {
            }
            if (z2) {
                f.b.a(dVar.getTheme());
            }
            return super.b(dVar);
        } catch (PackageManager.NameNotFoundException e2) {
            throw new RuntimeException("Application failed to obtain resources from itself", e2);
        }
    }

    private static class k {
        static void a(ContextThemeWrapper contextThemeWrapper, Configuration configuration) {
            contextThemeWrapper.applyOverrideConfiguration(configuration);
        }
    }

    @Override // androidx.appcompat.app.f
    public void a(Bundle bundle) {
        this.P = true;
        b(false);
        x();
        Object obj = this.f225a;
        if (obj instanceof Activity) {
            String strB = null;
            try {
                strB = androidx.core.app.i.b((Activity) obj);
            } catch (IllegalArgumentException unused) {
            }
            if (strB != null) {
                androidx.appcompat.app.a aVarL = l();
                if (aVarL == null) {
                    this.Z = true;
                } else {
                    aVarL.e(true);
                }
            }
            a(this);
        }
        this.Q = true;
    }

    @Override // androidx.appcompat.app.f
    public void b(Bundle bundle) {
        y();
    }

    @Override // androidx.appcompat.app.f
    public androidx.appcompat.app.a a() {
        v();
        return this.e;
    }

    final androidx.appcompat.app.a l() {
        return this.e;
    }

    final Window.Callback m() {
        return this.f227c.getCallback();
    }

    private void v() {
        y();
        if (this.m && this.e == null) {
            Object obj = this.f225a;
            if (obj instanceof Activity) {
                this.e = new o((Activity) this.f225a, this.n);
            } else if (obj instanceof Dialog) {
                this.e = new o((Dialog) this.f225a);
            }
            androidx.appcompat.app.a aVar = this.e;
            if (aVar != null) {
                aVar.e(this.Z);
            }
        }
    }

    @Override // androidx.appcompat.app.f
    public void a(Toolbar toolbar) {
        if (this.f225a instanceof Activity) {
            androidx.appcompat.app.a aVarA = a();
            if (aVarA instanceof o) {
                throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
            }
            this.f = null;
            if (aVarA != null) {
                aVarA.g();
            }
            if (toolbar != null) {
                androidx.appcompat.app.l lVar = new androidx.appcompat.app.l(toolbar, o(), this.A);
                this.e = lVar;
                this.f227c.setCallback(lVar.h());
            } else {
                this.e = null;
                this.f227c.setCallback(this.A);
            }
            f();
        }
    }

    final Context n() {
        androidx.appcompat.app.a aVarA = a();
        Context contextB = aVarA != null ? aVarA.b() : null;
        return contextB == null ? this.f226b : contextB;
    }

    @Override // androidx.appcompat.app.f
    public MenuInflater b() {
        if (this.f == null) {
            v();
            androidx.appcompat.app.a aVar = this.e;
            this.f = new androidx.appcompat.view.g(aVar != null ? aVar.b() : this.f226b);
        }
        return this.f;
    }

    @Override // androidx.appcompat.app.f
    public <T extends View> T b(int i2) {
        y();
        return (T) this.f227c.findViewById(i2);
    }

    @Override // androidx.appcompat.app.f
    public void a(Configuration configuration) {
        androidx.appcompat.app.a aVarA;
        if (this.m && this.G && (aVarA = a()) != null) {
            aVarA.a(configuration);
        }
        androidx.appcompat.widget.i.b().a(this.f226b);
        b(false);
    }

    @Override // androidx.appcompat.app.f
    public void c() {
        this.R = true;
        u();
    }

    @Override // androidx.appcompat.app.f
    public void d() {
        this.R = false;
        androidx.appcompat.app.a aVarA = a();
        if (aVarA != null) {
            aVarA.f(false);
        }
    }

    @Override // androidx.appcompat.app.f
    public void e() {
        androidx.appcompat.app.a aVarA = a();
        if (aVarA != null) {
            aVarA.f(true);
        }
    }

    @Override // androidx.appcompat.app.f
    public void a(View view) {
        y();
        ViewGroup viewGroup = (ViewGroup) this.l.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.A.a().onContentChanged();
    }

    @Override // androidx.appcompat.app.f
    public void c(int i2) {
        y();
        ViewGroup viewGroup = (ViewGroup) this.l.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f226b).inflate(i2, viewGroup);
        this.A.a().onContentChanged();
    }

    @Override // androidx.appcompat.app.f
    public void a(View view, ViewGroup.LayoutParams layoutParams) {
        y();
        ViewGroup viewGroup = (ViewGroup) this.l.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.A.a().onContentChanged();
    }

    @Override // androidx.appcompat.app.f
    public void b(View view, ViewGroup.LayoutParams layoutParams) {
        y();
        ((ViewGroup) this.l.findViewById(R.id.content)).addView(view, layoutParams);
        this.A.a().onContentChanged();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0048  */
    @Override // androidx.appcompat.app.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void g() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.f225a
            boolean r0 = r0 instanceof android.app.Activity
            if (r0 == 0) goto L9
            b(r3)
        L9:
            boolean r0 = r3.s
            if (r0 == 0) goto L18
            android.view.Window r0 = r3.f227c
            android.view.View r0 = r0.getDecorView()
            java.lang.Runnable r1 = r3.Y
            r0.removeCallbacks(r1)
        L18:
            r0 = 0
            r3.R = r0
            r0 = 1
            r3.r = r0
            int r0 = r3.S
            r1 = -100
            if (r0 == r1) goto L48
            java.lang.Object r0 = r3.f225a
            boolean r1 = r0 instanceof android.app.Activity
            if (r1 == 0) goto L48
            android.app.Activity r0 = (android.app.Activity) r0
            boolean r0 = r0.isChangingConfigurations()
            if (r0 == 0) goto L48
            androidx.b.g<java.lang.String, java.lang.Integer> r0 = androidx.appcompat.app.g.u
            java.lang.Object r1 = r3.f225a
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            int r2 = r3.S
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.put(r1, r2)
            goto L57
        L48:
            androidx.b.g<java.lang.String, java.lang.Integer> r0 = androidx.appcompat.app.g.u
            java.lang.Object r1 = r3.f225a
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            r0.remove(r1)
        L57:
            androidx.appcompat.app.a r0 = r3.e
            if (r0 == 0) goto L5e
            r0.g()
        L5e:
            r3.w()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.g.g():void");
    }

    private void w() {
        f fVar = this.W;
        if (fVar != null) {
            fVar.e();
        }
        f fVar2 = this.X;
        if (fVar2 != null) {
            fVar2.e();
        }
    }

    @Override // androidx.appcompat.app.f
    public void a(int i2) {
        this.T = i2;
    }

    private void x() {
        if (this.f227c == null) {
            Object obj = this.f225a;
            if (obj instanceof Activity) {
                a(((Activity) obj).getWindow());
            }
        }
        if (this.f227c == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    private void a(Window window) {
        if (this.f227c != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof d) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        d dVar = new d(callback);
        this.A = dVar;
        window.setCallback(dVar);
        as asVarA = as.a(this.f226b, (AttributeSet) null, w);
        Drawable drawableB = asVarA.b(0);
        if (drawableB != null) {
            window.setBackgroundDrawable(drawableB);
        }
        asVarA.b();
        this.f227c = window;
    }

    private void y() {
        if (this.G) {
            return;
        }
        this.l = z();
        CharSequence charSequenceO = o();
        if (!TextUtils.isEmpty(charSequenceO)) {
            x xVar = this.C;
            if (xVar != null) {
                xVar.setWindowTitle(charSequenceO);
            } else if (l() != null) {
                l().b(charSequenceO);
            } else {
                TextView textView = this.H;
                if (textView != null) {
                    textView.setText(charSequenceO);
                }
            }
        }
        A();
        a(this.l);
        this.G = true;
        m mVarA = a(0, false);
        if (this.r) {
            return;
        }
        if (mVarA == null || mVarA.j == null) {
            i(com.karumi.dexter.R.styleable.AppCompatTheme_textColorAlertDialogListItem);
        }
    }

    private ViewGroup z() {
        ViewGroup viewGroup;
        Context dVar;
        TypedArray typedArrayObtainStyledAttributes = this.f226b.obtainStyledAttributes(a.j.az);
        if (!typedArrayObtainStyledAttributes.hasValue(a.j.aE)) {
            typedArrayObtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (typedArrayObtainStyledAttributes.getBoolean(a.j.aN, false)) {
            d(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(a.j.aE, false)) {
            d(com.karumi.dexter.R.styleable.AppCompatTheme_textColorAlertDialogListItem);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(a.j.aF, false)) {
            d(com.karumi.dexter.R.styleable.AppCompatTheme_textColorSearchUrl);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(a.j.aG, false)) {
            d(10);
        }
        this.p = typedArrayObtainStyledAttributes.getBoolean(a.j.aA, false);
        typedArrayObtainStyledAttributes.recycle();
        x();
        this.f227c.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f226b);
        if (!this.q) {
            if (this.p) {
                viewGroup = (ViewGroup) layoutInflaterFrom.inflate(a.g.g, (ViewGroup) null);
                this.n = false;
                this.m = false;
            } else if (this.m) {
                TypedValue typedValue = new TypedValue();
                this.f226b.getTheme().resolveAttribute(a.C0008a.f, typedValue, true);
                if (typedValue.resourceId != 0) {
                    dVar = new androidx.appcompat.view.d(this.f226b, typedValue.resourceId);
                } else {
                    dVar = this.f226b;
                }
                viewGroup = (ViewGroup) LayoutInflater.from(dVar).inflate(a.g.q, (ViewGroup) null);
                x xVar = (x) viewGroup.findViewById(a.f.p);
                this.C = xVar;
                xVar.setWindowCallback(m());
                if (this.n) {
                    this.C.a(com.karumi.dexter.R.styleable.AppCompatTheme_textColorSearchUrl);
                }
                if (this.J) {
                    this.C.a(2);
                }
                if (this.K) {
                    this.C.a(5);
                }
            } else {
                viewGroup = null;
            }
        } else {
            viewGroup = this.o ? (ViewGroup) layoutInflaterFrom.inflate(a.g.p, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(a.g.o, (ViewGroup) null);
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.m + ", windowActionBarOverlay: " + this.n + ", android:windowIsFloating: " + this.p + ", windowActionModeOverlay: " + this.o + ", windowNoTitle: " + this.q + " }");
        }
        if (Build.VERSION.SDK_INT >= 21) {
            v.a(viewGroup, new r() { // from class: androidx.appcompat.app.g.3
                @Override // androidx.core.g.r
                public ad a(View view, ad adVar) {
                    int iB = adVar.b();
                    int iA = g.this.a(adVar, (Rect) null);
                    if (iB != iA) {
                        adVar = adVar.a(adVar.a(), iA, adVar.c(), adVar.d());
                    }
                    return v.a(view, adVar);
                }
            });
        } else if (viewGroup instanceof ab) {
            ((ab) viewGroup).setOnFitSystemWindowsListener(new ab.a() { // from class: androidx.appcompat.app.g.4
                @Override // androidx.appcompat.widget.ab.a
                public void a(Rect rect) {
                    rect.top = g.this.a((ad) null, rect);
                }
            });
        }
        if (this.C == null) {
            this.H = (TextView) viewGroup.findViewById(a.f.O);
        }
        ay.b(viewGroup);
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(a.f.f159b);
        ViewGroup viewGroup2 = (ViewGroup) this.f227c.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.f227c.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new ContentFrameLayout.a() { // from class: androidx.appcompat.app.g.5
            @Override // androidx.appcompat.widget.ContentFrameLayout.a
            public void a() {
            }

            @Override // androidx.appcompat.widget.ContentFrameLayout.a
            public void b() {
                g.this.t();
            }
        });
        return viewGroup;
    }

    private void A() {
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) this.l.findViewById(R.id.content);
        View decorView = this.f227c.getDecorView();
        contentFrameLayout.a(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        TypedArray typedArrayObtainStyledAttributes = this.f226b.obtainStyledAttributes(a.j.az);
        typedArrayObtainStyledAttributes.getValue(a.j.aL, contentFrameLayout.getMinWidthMajor());
        typedArrayObtainStyledAttributes.getValue(a.j.aM, contentFrameLayout.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes.hasValue(a.j.aJ)) {
            typedArrayObtainStyledAttributes.getValue(a.j.aJ, contentFrameLayout.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(a.j.aK)) {
            typedArrayObtainStyledAttributes.getValue(a.j.aK, contentFrameLayout.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(a.j.aH)) {
            typedArrayObtainStyledAttributes.getValue(a.j.aH, contentFrameLayout.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(a.j.aI)) {
            typedArrayObtainStyledAttributes.getValue(a.j.aI, contentFrameLayout.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes.recycle();
        contentFrameLayout.requestLayout();
    }

    @Override // androidx.appcompat.app.f
    public boolean d(int i2) {
        int iJ = j(i2);
        if (this.q && iJ == 108) {
            return false;
        }
        if (this.m && iJ == 1) {
            this.m = false;
        }
        if (iJ == 1) {
            C();
            this.q = true;
            return true;
        }
        if (iJ == 2) {
            C();
            this.J = true;
            return true;
        }
        if (iJ == 5) {
            C();
            this.K = true;
            return true;
        }
        if (iJ == 10) {
            C();
            this.o = true;
            return true;
        }
        if (iJ == 108) {
            C();
            this.m = true;
            return true;
        }
        if (iJ == 109) {
            C();
            this.n = true;
            return true;
        }
        return this.f227c.requestFeature(iJ);
    }

    @Override // androidx.appcompat.app.f
    public final void a(CharSequence charSequence) {
        this.B = charSequence;
        x xVar = this.C;
        if (xVar != null) {
            xVar.setWindowTitle(charSequence);
            return;
        }
        if (l() != null) {
            l().b(charSequence);
            return;
        }
        TextView textView = this.H;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    final CharSequence o() {
        Object obj = this.f225a;
        if (obj instanceof Activity) {
            return ((Activity) obj).getTitle();
        }
        return this.B;
    }

    void e(int i2) {
        if (i2 == 108) {
            androidx.appcompat.app.a aVarA = a();
            if (aVarA != null) {
                aVarA.g(false);
                return;
            }
            return;
        }
        if (i2 == 0) {
            m mVarA = a(i2, true);
            if (mVarA.o) {
                a(mVarA, false);
            }
        }
    }

    void f(int i2) {
        androidx.appcompat.app.a aVarA;
        if (i2 != 108 || (aVarA = a()) == null) {
            return;
        }
        aVarA.g(true);
    }

    @Override // androidx.appcompat.view.menu.g.a
    public boolean a(androidx.appcompat.view.menu.g gVar, MenuItem menuItem) {
        m mVarA;
        Window.Callback callbackM = m();
        if (callbackM == null || this.r || (mVarA = a((Menu) gVar.q())) == null) {
            return false;
        }
        return callbackM.onMenuItemSelected(mVarA.f251a, menuItem);
    }

    @Override // androidx.appcompat.view.menu.g.a
    public void a(androidx.appcompat.view.menu.g gVar) {
        a(true);
    }

    @Override // androidx.appcompat.app.f
    public androidx.appcompat.view.b a(b.a aVar) {
        androidx.appcompat.app.e eVar;
        if (aVar == null) {
            throw new IllegalArgumentException("ActionMode callback can not be null.");
        }
        androidx.appcompat.view.b bVar = this.g;
        if (bVar != null) {
            bVar.c();
        }
        c cVar = new c(aVar);
        androidx.appcompat.app.a aVarA = a();
        if (aVarA != null) {
            androidx.appcompat.view.b bVarA = aVarA.a(cVar);
            this.g = bVarA;
            if (bVarA != null && (eVar = this.f228d) != null) {
                eVar.onSupportActionModeStarted(bVarA);
            }
        }
        if (this.g == null) {
            this.g = b(cVar);
        }
        return this.g;
    }

    @Override // androidx.appcompat.app.f
    public void f() {
        androidx.appcompat.app.a aVarA = a();
        if (aVarA == null || !aVarA.e()) {
            i(0);
        }
    }

    androidx.appcompat.view.b b(b.a aVar) {
        androidx.appcompat.view.b bVarOnWindowStartingSupportActionMode;
        Context dVar;
        androidx.appcompat.app.e eVar;
        r();
        androidx.appcompat.view.b bVar = this.g;
        if (bVar != null) {
            bVar.c();
        }
        if (!(aVar instanceof c)) {
            aVar = new c(aVar);
        }
        androidx.appcompat.app.e eVar2 = this.f228d;
        if (eVar2 == null || this.r) {
            bVarOnWindowStartingSupportActionMode = null;
        } else {
            try {
                bVarOnWindowStartingSupportActionMode = eVar2.onWindowStartingSupportActionMode(aVar);
            } catch (AbstractMethodError unused) {
                bVarOnWindowStartingSupportActionMode = null;
            }
        }
        if (bVarOnWindowStartingSupportActionMode != null) {
            this.g = bVarOnWindowStartingSupportActionMode;
        } else {
            if (this.h == null) {
                if (this.p) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = this.f226b.getTheme();
                    theme.resolveAttribute(a.C0008a.f, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme themeNewTheme = this.f226b.getResources().newTheme();
                        themeNewTheme.setTo(theme);
                        themeNewTheme.applyStyle(typedValue.resourceId, true);
                        dVar = new androidx.appcompat.view.d(this.f226b, 0);
                        dVar.getTheme().setTo(themeNewTheme);
                    } else {
                        dVar = this.f226b;
                    }
                    this.h = new ActionBarContextView(dVar);
                    PopupWindow popupWindow = new PopupWindow(dVar, (AttributeSet) null, a.C0008a.i);
                    this.i = popupWindow;
                    androidx.core.widget.h.a(popupWindow, 2);
                    this.i.setContentView(this.h);
                    this.i.setWidth(-1);
                    dVar.getTheme().resolveAttribute(a.C0008a.f142b, typedValue, true);
                    this.h.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, dVar.getResources().getDisplayMetrics()));
                    this.i.setHeight(-2);
                    this.j = new Runnable() { // from class: androidx.appcompat.app.g.6
                        @Override // java.lang.Runnable
                        public void run() {
                            g.this.i.showAtLocation(g.this.h, 55, 0, 0);
                            g.this.r();
                            if (g.this.p()) {
                                g.this.h.setAlpha(0.0f);
                                g gVar = g.this;
                                gVar.k = v.m(gVar.h).a(1.0f);
                                g.this.k.a(new androidx.core.g.ab() { // from class: androidx.appcompat.app.g.6.1
                                    @Override // androidx.core.g.ab, androidx.core.g.aa
                                    public void a(View view) {
                                        g.this.h.setVisibility(0);
                                    }

                                    @Override // androidx.core.g.ab, androidx.core.g.aa
                                    public void b(View view) {
                                        g.this.h.setAlpha(1.0f);
                                        g.this.k.a((aa) null);
                                        g.this.k = null;
                                    }
                                });
                                return;
                            }
                            g.this.h.setAlpha(1.0f);
                            g.this.h.setVisibility(0);
                        }
                    };
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) this.l.findViewById(a.f.h);
                    if (viewStubCompat != null) {
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(n()));
                        this.h = (ActionBarContextView) viewStubCompat.a();
                    }
                }
            }
            if (this.h != null) {
                r();
                this.h.c();
                androidx.appcompat.view.e eVar3 = new androidx.appcompat.view.e(this.h.getContext(), this.h, aVar, this.i == null);
                if (aVar.a(eVar3, eVar3.b())) {
                    eVar3.d();
                    this.h.a(eVar3);
                    this.g = eVar3;
                    if (p()) {
                        this.h.setAlpha(0.0f);
                        z zVarA = v.m(this.h).a(1.0f);
                        this.k = zVarA;
                        zVarA.a(new androidx.core.g.ab() { // from class: androidx.appcompat.app.g.7
                            @Override // androidx.core.g.ab, androidx.core.g.aa
                            public void a(View view) {
                                g.this.h.setVisibility(0);
                                g.this.h.sendAccessibilityEvent(32);
                                if (g.this.h.getParent() instanceof View) {
                                    v.q((View) g.this.h.getParent());
                                }
                            }

                            @Override // androidx.core.g.ab, androidx.core.g.aa
                            public void b(View view) {
                                g.this.h.setAlpha(1.0f);
                                g.this.k.a((aa) null);
                                g.this.k = null;
                            }
                        });
                    } else {
                        this.h.setAlpha(1.0f);
                        this.h.setVisibility(0);
                        this.h.sendAccessibilityEvent(32);
                        if (this.h.getParent() instanceof View) {
                            v.q((View) this.h.getParent());
                        }
                    }
                    if (this.i != null) {
                        this.f227c.getDecorView().post(this.j);
                    }
                } else {
                    this.g = null;
                }
            }
        }
        androidx.appcompat.view.b bVar2 = this.g;
        if (bVar2 != null && (eVar = this.f228d) != null) {
            eVar.onSupportActionModeStarted(bVar2);
        }
        return this.g;
    }

    final boolean p() {
        ViewGroup viewGroup;
        return this.G && (viewGroup = this.l) != null && v.z(viewGroup);
    }

    public boolean q() {
        return this.F;
    }

    void r() {
        z zVar = this.k;
        if (zVar != null) {
            zVar.b();
        }
    }

    boolean s() {
        androidx.appcompat.view.b bVar = this.g;
        if (bVar != null) {
            bVar.c();
            return true;
        }
        androidx.appcompat.app.a aVarA = a();
        return aVarA != null && aVarA.f();
    }

    boolean a(int i2, KeyEvent keyEvent) {
        androidx.appcompat.app.a aVarA = a();
        if (aVarA != null && aVarA.a(i2, keyEvent)) {
            return true;
        }
        m mVar = this.N;
        if (mVar != null && a(mVar, keyEvent.getKeyCode(), keyEvent, 1)) {
            m mVar2 = this.N;
            if (mVar2 != null) {
                mVar2.n = true;
            }
            return true;
        }
        if (this.N == null) {
            m mVarA = a(0, true);
            b(mVarA, keyEvent);
            boolean zA = a(mVarA, keyEvent.getKeyCode(), keyEvent, 1);
            mVarA.m = false;
            if (zA) {
                return true;
            }
        }
        return false;
    }

    boolean a(KeyEvent keyEvent) {
        View decorView;
        Object obj = this.f225a;
        if (((obj instanceof e.a) || (obj instanceof androidx.appcompat.app.h)) && (decorView = this.f227c.getDecorView()) != null && androidx.core.g.e.a(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82 && this.A.a().dispatchKeyEvent(keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        return keyEvent.getAction() == 0 ? c(keyCode, keyEvent) : b(keyCode, keyEvent);
    }

    boolean b(int i2, KeyEvent keyEvent) {
        if (i2 == 4) {
            boolean z2 = this.O;
            this.O = false;
            m mVarA = a(0, false);
            if (mVarA != null && mVarA.o) {
                if (!z2) {
                    a(mVarA, true);
                }
                return true;
            }
            if (s()) {
                return true;
            }
        } else if (i2 == 82) {
            e(0, keyEvent);
            return true;
        }
        return false;
    }

    boolean c(int i2, KeyEvent keyEvent) {
        if (i2 == 4) {
            this.O = (keyEvent.getFlags() & 128) != 0;
        } else if (i2 == 82) {
            d(0, keyEvent);
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View a(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z2;
        boolean zA = false;
        if (this.ac == null) {
            String string = this.f226b.obtainStyledAttributes(a.j.az).getString(a.j.aD);
            if (string == null) {
                this.ac = new androidx.appcompat.app.j();
            } else {
                try {
                    this.ac = (androidx.appcompat.app.j) Class.forName(string).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    this.ac = new androidx.appcompat.app.j();
                }
            }
        }
        boolean z3 = v;
        if (z3) {
            if (attributeSet instanceof XmlPullParser) {
                if (((XmlPullParser) attributeSet).getDepth() > 1) {
                    zA = true;
                }
            } else {
                zA = a((ViewParent) view);
            }
            z2 = zA;
        } else {
            z2 = false;
        }
        return this.ac.a(view, str, context, attributeSet, z2, z3, true, ax.a());
    }

    private boolean a(ViewParent viewParent) {
        if (viewParent == null) {
            return false;
        }
        View decorView = this.f227c.getDecorView();
        while (viewParent != null) {
            if (viewParent == decorView || !(viewParent instanceof View) || v.C((View) viewParent)) {
                return false;
            }
            viewParent = viewParent.getParent();
        }
        return true;
    }

    @Override // androidx.appcompat.app.f
    public void i() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f226b);
        if (layoutInflaterFrom.getFactory() == null) {
            androidx.core.g.f.a(layoutInflaterFrom, this);
        } else {
            if (layoutInflaterFrom.getFactory2() instanceof g) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return a(view, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    private androidx.appcompat.app.d B() {
        for (Context baseContext = this.f226b; baseContext != null; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
            if (baseContext instanceof androidx.appcompat.app.d) {
                return (androidx.appcompat.app.d) baseContext;
            }
            if (!(baseContext instanceof ContextWrapper)) {
                break;
            }
        }
        return null;
    }

    private void a(m mVar, KeyEvent keyEvent) {
        int i2;
        ViewGroup.LayoutParams layoutParams;
        if (mVar.o || this.r) {
            return;
        }
        if (mVar.f251a == 0) {
            if ((this.f226b.getResources().getConfiguration().screenLayout & 15) == 4) {
                return;
            }
        }
        Window.Callback callbackM = m();
        if (callbackM != null && !callbackM.onMenuOpened(mVar.f251a, mVar.j)) {
            a(mVar, true);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f226b.getSystemService("window");
        if (windowManager != null && b(mVar, keyEvent)) {
            if (mVar.g == null || mVar.q) {
                if (mVar.g == null) {
                    if (!a(mVar) || mVar.g == null) {
                        return;
                    }
                } else if (mVar.q && mVar.g.getChildCount() > 0) {
                    mVar.g.removeAllViews();
                }
                if (!c(mVar) || !mVar.a()) {
                    mVar.q = true;
                    return;
                }
                ViewGroup.LayoutParams layoutParams2 = mVar.h.getLayoutParams();
                if (layoutParams2 == null) {
                    layoutParams2 = new ViewGroup.LayoutParams(-2, -2);
                }
                mVar.g.setBackgroundResource(mVar.f252b);
                ViewParent parent = mVar.h.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(mVar.h);
                }
                mVar.g.addView(mVar.h, layoutParams2);
                if (!mVar.h.hasFocus()) {
                    mVar.h.requestFocus();
                }
            } else {
                if (mVar.i != null && (layoutParams = mVar.i.getLayoutParams()) != null && layoutParams.width == -1) {
                    i2 = -1;
                }
                mVar.n = false;
                WindowManager.LayoutParams layoutParams3 = new WindowManager.LayoutParams(i2, -2, mVar.f254d, mVar.e, 1002, 8519680, -3);
                layoutParams3.gravity = mVar.f253c;
                layoutParams3.windowAnimations = mVar.f;
                windowManager.addView(mVar.g, layoutParams3);
                mVar.o = true;
            }
            i2 = -2;
            mVar.n = false;
            WindowManager.LayoutParams layoutParams32 = new WindowManager.LayoutParams(i2, -2, mVar.f254d, mVar.e, 1002, 8519680, -3);
            layoutParams32.gravity = mVar.f253c;
            layoutParams32.windowAnimations = mVar.f;
            windowManager.addView(mVar.g, layoutParams32);
            mVar.o = true;
        }
    }

    private boolean a(m mVar) {
        mVar.a(n());
        mVar.g = new l(mVar.l);
        mVar.f253c = 81;
        return true;
    }

    private void a(boolean z2) {
        x xVar = this.C;
        if (xVar != null && xVar.e() && (!ViewConfiguration.get(this.f226b).hasPermanentMenuKey() || this.C.g())) {
            Window.Callback callbackM = m();
            if (!this.C.f() || !z2) {
                if (callbackM == null || this.r) {
                    return;
                }
                if (this.s && (this.t & 1) != 0) {
                    this.f227c.getDecorView().removeCallbacks(this.Y);
                    this.Y.run();
                }
                m mVarA = a(0, true);
                if (mVarA.j == null || mVarA.r || !callbackM.onPreparePanel(0, mVarA.i, mVarA.j)) {
                    return;
                }
                callbackM.onMenuOpened(com.karumi.dexter.R.styleable.AppCompatTheme_textColorAlertDialogListItem, mVarA.j);
                this.C.h();
                return;
            }
            this.C.i();
            if (this.r) {
                return;
            }
            callbackM.onPanelClosed(com.karumi.dexter.R.styleable.AppCompatTheme_textColorAlertDialogListItem, a(0, true).j);
            return;
        }
        m mVarA2 = a(0, true);
        mVarA2.q = true;
        a(mVarA2, false);
        a(mVarA2, (KeyEvent) null);
    }

    private boolean b(m mVar) {
        Context context = this.f226b;
        if ((mVar.f251a == 0 || mVar.f251a == 108) && this.C != null) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme = context.getTheme();
            theme.resolveAttribute(a.C0008a.f, typedValue, true);
            Resources.Theme themeNewTheme = null;
            if (typedValue.resourceId != 0) {
                themeNewTheme = context.getResources().newTheme();
                themeNewTheme.setTo(theme);
                themeNewTheme.applyStyle(typedValue.resourceId, true);
                themeNewTheme.resolveAttribute(a.C0008a.g, typedValue, true);
            } else {
                theme.resolveAttribute(a.C0008a.g, typedValue, true);
            }
            if (typedValue.resourceId != 0) {
                if (themeNewTheme == null) {
                    themeNewTheme = context.getResources().newTheme();
                    themeNewTheme.setTo(theme);
                }
                themeNewTheme.applyStyle(typedValue.resourceId, true);
            }
            if (themeNewTheme != null) {
                androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context, 0);
                dVar.getTheme().setTo(themeNewTheme);
                context = dVar;
            }
        }
        androidx.appcompat.view.menu.g gVar = new androidx.appcompat.view.menu.g(context);
        gVar.a(this);
        mVar.a(gVar);
        return true;
    }

    private boolean c(m mVar) {
        if (mVar.i != null) {
            mVar.h = mVar.i;
            return true;
        }
        if (mVar.j == null) {
            return false;
        }
        if (this.E == null) {
            this.E = new n();
        }
        mVar.h = (View) mVar.a(this.E);
        return mVar.h != null;
    }

    private boolean b(m mVar, KeyEvent keyEvent) {
        x xVar;
        x xVar2;
        x xVar3;
        if (this.r) {
            return false;
        }
        if (mVar.m) {
            return true;
        }
        m mVar2 = this.N;
        if (mVar2 != null && mVar2 != mVar) {
            a(mVar2, false);
        }
        Window.Callback callbackM = m();
        if (callbackM != null) {
            mVar.i = callbackM.onCreatePanelView(mVar.f251a);
        }
        boolean z2 = mVar.f251a == 0 || mVar.f251a == 108;
        if (z2 && (xVar3 = this.C) != null) {
            xVar3.j();
        }
        if (mVar.i == null && (!z2 || !(l() instanceof androidx.appcompat.app.l))) {
            if (mVar.j == null || mVar.r) {
                if (mVar.j == null && (!b(mVar) || mVar.j == null)) {
                    return false;
                }
                if (z2 && this.C != null) {
                    if (this.D == null) {
                        this.D = new b();
                    }
                    this.C.a(mVar.j, this.D);
                }
                mVar.j.h();
                if (!callbackM.onCreatePanelMenu(mVar.f251a, mVar.j)) {
                    mVar.a((androidx.appcompat.view.menu.g) null);
                    if (z2 && (xVar = this.C) != null) {
                        xVar.a(null, this.D);
                    }
                    return false;
                }
                mVar.r = false;
            }
            mVar.j.h();
            if (mVar.s != null) {
                mVar.j.d(mVar.s);
                mVar.s = null;
            }
            if (!callbackM.onPreparePanel(0, mVar.i, mVar.j)) {
                if (z2 && (xVar2 = this.C) != null) {
                    xVar2.a(null, this.D);
                }
                mVar.j.i();
                return false;
            }
            mVar.p = KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1;
            mVar.j.setQwertyMode(mVar.p);
            mVar.j.i();
        }
        mVar.m = true;
        mVar.n = false;
        this.N = mVar;
        return true;
    }

    void b(androidx.appcompat.view.menu.g gVar) {
        if (this.L) {
            return;
        }
        this.L = true;
        this.C.k();
        Window.Callback callbackM = m();
        if (callbackM != null && !this.r) {
            callbackM.onPanelClosed(com.karumi.dexter.R.styleable.AppCompatTheme_textColorAlertDialogListItem, gVar);
        }
        this.L = false;
    }

    void g(int i2) {
        a(a(i2, true), true);
    }

    void a(m mVar, boolean z2) {
        x xVar;
        if (z2 && mVar.f251a == 0 && (xVar = this.C) != null && xVar.f()) {
            b(mVar.j);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f226b.getSystemService("window");
        if (windowManager != null && mVar.o && mVar.g != null) {
            windowManager.removeView(mVar.g);
            if (z2) {
                a(mVar.f251a, mVar, (Menu) null);
            }
        }
        mVar.m = false;
        mVar.n = false;
        mVar.o = false;
        mVar.h = null;
        mVar.q = true;
        if (this.N == mVar) {
            this.N = null;
        }
    }

    private boolean d(int i2, KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() != 0) {
            return false;
        }
        m mVarA = a(i2, true);
        if (mVarA.o) {
            return false;
        }
        return b(mVarA, keyEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean e(int r4, android.view.KeyEvent r5) {
        /*
            r3 = this;
            androidx.appcompat.view.b r0 = r3.g
            r1 = 0
            if (r0 == 0) goto L6
            return r1
        L6:
            r0 = 1
            androidx.appcompat.app.g$m r2 = r3.a(r4, r0)
            if (r4 != 0) goto L43
            androidx.appcompat.widget.x r4 = r3.C
            if (r4 == 0) goto L43
            boolean r4 = r4.e()
            if (r4 == 0) goto L43
            android.content.Context r4 = r3.f226b
            android.view.ViewConfiguration r4 = android.view.ViewConfiguration.get(r4)
            boolean r4 = r4.hasPermanentMenuKey()
            if (r4 != 0) goto L43
            androidx.appcompat.widget.x r4 = r3.C
            boolean r4 = r4.f()
            if (r4 != 0) goto L3c
            boolean r4 = r3.r
            if (r4 != 0) goto L62
            boolean r4 = r3.b(r2, r5)
            if (r4 == 0) goto L62
            androidx.appcompat.widget.x r4 = r3.C
            boolean r0 = r4.h()
            goto L6a
        L3c:
            androidx.appcompat.widget.x r4 = r3.C
            boolean r0 = r4.i()
            goto L6a
        L43:
            boolean r4 = r2.o
            if (r4 != 0) goto L64
            boolean r4 = r2.n
            if (r4 == 0) goto L4c
            goto L64
        L4c:
            boolean r4 = r2.m
            if (r4 == 0) goto L62
            boolean r4 = r2.r
            if (r4 == 0) goto L5b
            r2.m = r1
            boolean r4 = r3.b(r2, r5)
            goto L5c
        L5b:
            r4 = 1
        L5c:
            if (r4 == 0) goto L62
            r3.a(r2, r5)
            goto L6a
        L62:
            r0 = 0
            goto L6a
        L64:
            boolean r4 = r2.o
            r3.a(r2, r0)
            r0 = r4
        L6a:
            if (r0 == 0) goto L87
            android.content.Context r4 = r3.f226b
            android.content.Context r4 = r4.getApplicationContext()
            java.lang.String r5 = "audio"
            java.lang.Object r4 = r4.getSystemService(r5)
            android.media.AudioManager r4 = (android.media.AudioManager) r4
            if (r4 == 0) goto L80
            r4.playSoundEffect(r1)
            goto L87
        L80:
            java.lang.String r4 = "AppCompatDelegate"
            java.lang.String r5 = "Couldn't get audio manager"
            android.util.Log.w(r4, r5)
        L87:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.g.e(int, android.view.KeyEvent):boolean");
    }

    void a(int i2, m mVar, Menu menu) {
        if (menu == null) {
            if (mVar == null && i2 >= 0) {
                m[] mVarArr = this.M;
                if (i2 < mVarArr.length) {
                    mVar = mVarArr[i2];
                }
            }
            if (mVar != null) {
                menu = mVar.j;
            }
        }
        if ((mVar == null || mVar.o) && !this.r) {
            this.A.a().onPanelClosed(i2, menu);
        }
    }

    m a(Menu menu) {
        m[] mVarArr = this.M;
        int length = mVarArr != null ? mVarArr.length : 0;
        for (int i2 = 0; i2 < length; i2++) {
            m mVar = mVarArr[i2];
            if (mVar != null && mVar.j == menu) {
                return mVar;
            }
        }
        return null;
    }

    protected m a(int i2, boolean z2) {
        m[] mVarArr = this.M;
        if (mVarArr == null || mVarArr.length <= i2) {
            m[] mVarArr2 = new m[i2 + 1];
            if (mVarArr != null) {
                System.arraycopy(mVarArr, 0, mVarArr2, 0, mVarArr.length);
            }
            this.M = mVarArr2;
            mVarArr = mVarArr2;
        }
        m mVar = mVarArr[i2];
        if (mVar != null) {
            return mVar;
        }
        m mVar2 = new m(i2);
        mVarArr[i2] = mVar2;
        return mVar2;
    }

    private boolean a(m mVar, int i2, KeyEvent keyEvent, int i3) {
        boolean zPerformShortcut = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((mVar.m || b(mVar, keyEvent)) && mVar.j != null) {
            zPerformShortcut = mVar.j.performShortcut(i2, keyEvent, i3);
        }
        if (zPerformShortcut && (i3 & 1) == 0 && this.C == null) {
            a(mVar, true);
        }
        return zPerformShortcut;
    }

    private void i(int i2) {
        this.t = (1 << i2) | this.t;
        if (this.s) {
            return;
        }
        v.a(this.f227c.getDecorView(), this.Y);
        this.s = true;
    }

    void h(int i2) {
        m mVarA;
        m mVarA2 = a(i2, true);
        if (mVarA2.j != null) {
            Bundle bundle = new Bundle();
            mVarA2.j.c(bundle);
            if (bundle.size() > 0) {
                mVarA2.s = bundle;
            }
            mVarA2.j.h();
            mVarA2.j.clear();
        }
        mVarA2.r = true;
        mVarA2.q = true;
        if ((i2 != 108 && i2 != 0) || this.C == null || (mVarA = a(0, false)) == null) {
            return;
        }
        mVarA.m = false;
        b(mVarA, (KeyEvent) null);
    }

    final int a(ad adVar, Rect rect) {
        int iB;
        boolean z2;
        boolean z3;
        if (adVar != null) {
            iB = adVar.b();
        } else {
            iB = rect != null ? rect.top : 0;
        }
        ActionBarContextView actionBarContextView = this.h;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z2 = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.h.getLayoutParams();
            if (this.h.isShown()) {
                if (this.aa == null) {
                    this.aa = new Rect();
                    this.ab = new Rect();
                }
                Rect rect2 = this.aa;
                Rect rect3 = this.ab;
                if (adVar == null) {
                    rect2.set(rect);
                } else {
                    rect2.set(adVar.a(), adVar.b(), adVar.c(), adVar.d());
                }
                ay.a(this.l, rect2, rect3);
                int i2 = rect2.top;
                int i3 = rect2.left;
                int i4 = rect2.right;
                ad adVarS = v.s(this.l);
                int iA = adVarS == null ? 0 : adVarS.a();
                int iC = adVarS == null ? 0 : adVarS.c();
                if (marginLayoutParams.topMargin == i2 && marginLayoutParams.leftMargin == i3 && marginLayoutParams.rightMargin == i4) {
                    z3 = false;
                } else {
                    marginLayoutParams.topMargin = i2;
                    marginLayoutParams.leftMargin = i3;
                    marginLayoutParams.rightMargin = i4;
                    z3 = true;
                }
                if (i2 > 0 && this.I == null) {
                    View view = new View(this.f226b);
                    this.I = view;
                    view.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = iA;
                    layoutParams.rightMargin = iC;
                    this.l.addView(this.I, -1, layoutParams);
                } else {
                    View view2 = this.I;
                    if (view2 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
                        if (marginLayoutParams2.height != marginLayoutParams.topMargin || marginLayoutParams2.leftMargin != iA || marginLayoutParams2.rightMargin != iC) {
                            marginLayoutParams2.height = marginLayoutParams.topMargin;
                            marginLayoutParams2.leftMargin = iA;
                            marginLayoutParams2.rightMargin = iC;
                            this.I.setLayoutParams(marginLayoutParams2);
                        }
                    }
                }
                View view3 = this.I;
                z = view3 != null;
                if (z && view3.getVisibility() != 0) {
                    b(this.I);
                }
                if (!this.o && z) {
                    iB = 0;
                }
                z2 = z;
                z = z3;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z2 = false;
            } else {
                z2 = false;
                z = false;
            }
            if (z) {
                this.h.setLayoutParams(marginLayoutParams);
            }
        }
        View view4 = this.I;
        if (view4 != null) {
            view4.setVisibility(z2 ? 0 : 8);
        }
        return iB;
    }

    private void b(View view) {
        int iC;
        if ((v.p(view) & 8192) != 0) {
            iC = androidx.core.content.a.c(this.f226b, a.c.f147b);
        } else {
            iC = androidx.core.content.a.c(this.f226b, a.c.f146a);
        }
        view.setBackgroundColor(iC);
    }

    private void C() {
        if (this.G) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    private int j(int i2) {
        if (i2 == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            return com.karumi.dexter.R.styleable.AppCompatTheme_textColorAlertDialogListItem;
        }
        if (i2 != 9) {
            return i2;
        }
        Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
        return com.karumi.dexter.R.styleable.AppCompatTheme_textColorSearchUrl;
    }

    void t() {
        x xVar = this.C;
        if (xVar != null) {
            xVar.k();
        }
        if (this.i != null) {
            this.f227c.getDecorView().removeCallbacks(this.j);
            if (this.i.isShowing()) {
                try {
                    this.i.dismiss();
                } catch (IllegalArgumentException unused) {
                }
            }
            this.i = null;
        }
        r();
        m mVarA = a(0, false);
        if (mVarA == null || mVarA.j == null) {
            return;
        }
        mVarA.j.close();
    }

    public boolean u() {
        return b(true);
    }

    private boolean b(boolean z2) {
        if (this.r) {
            return false;
        }
        int iD = D();
        boolean zB = b(a(this.f226b, iD), z2);
        if (iD == 0) {
            c(this.f226b).d();
        } else {
            f fVar = this.W;
            if (fVar != null) {
                fVar.e();
            }
        }
        if (iD == 3) {
            d(this.f226b).d();
        } else {
            f fVar2 = this.X;
            if (fVar2 != null) {
                fVar2.e();
            }
        }
        return zB;
    }

    @Override // androidx.appcompat.app.f
    public int j() {
        return this.S;
    }

    int a(Context context, int i2) {
        if (i2 == -100) {
            return -1;
        }
        if (i2 != -1) {
            if (i2 == 0) {
                if (Build.VERSION.SDK_INT < 23 || ((UiModeManager) context.getApplicationContext().getSystemService(UiModeManager.class)).getNightMode() != 0) {
                    return c(context).a();
                }
                return -1;
            }
            if (i2 != 1 && i2 != 2) {
                if (i2 == 3) {
                    return d(context).a();
                }
                throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
            }
        }
        return i2;
    }

    private int D() {
        int i2 = this.S;
        return i2 != -100 ? i2 : k();
    }

    private Configuration a(Context context, int i2, Configuration configuration) {
        int i3;
        if (i2 != 1) {
            i3 = i2 != 2 ? context.getApplicationContext().getResources().getConfiguration().uiMode & 48 : 32;
        } else {
            i3 = 16;
        }
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i3 | (configuration2.uiMode & (-49));
        return configuration2;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean b(int r7, boolean r8) {
        /*
            r6 = this;
            android.content.Context r0 = r6.f226b
            r1 = 0
            android.content.res.Configuration r0 = r6.a(r0, r7, r1)
            boolean r2 = r6.E()
            android.content.Context r3 = r6.f226b
            android.content.res.Resources r3 = r3.getResources()
            android.content.res.Configuration r3 = r3.getConfiguration()
            int r3 = r3.uiMode
            r3 = r3 & 48
            int r0 = r0.uiMode
            r0 = r0 & 48
            r4 = 1
            if (r3 == r0) goto L47
            if (r8 == 0) goto L47
            if (r2 != 0) goto L47
            boolean r8 = r6.P
            if (r8 == 0) goto L47
            boolean r8 = androidx.appcompat.app.g.x
            if (r8 != 0) goto L30
            boolean r8 = r6.Q
            if (r8 == 0) goto L47
        L30:
            java.lang.Object r8 = r6.f225a
            boolean r5 = r8 instanceof android.app.Activity
            if (r5 == 0) goto L47
            android.app.Activity r8 = (android.app.Activity) r8
            boolean r8 = r8.isChild()
            if (r8 != 0) goto L47
            java.lang.Object r8 = r6.f225a
            android.app.Activity r8 = (android.app.Activity) r8
            androidx.core.app.a.e(r8)
            r8 = 1
            goto L48
        L47:
            r8 = 0
        L48:
            if (r8 != 0) goto L50
            if (r3 == r0) goto L50
            r6.a(r0, r2, r1)
            goto L51
        L50:
            r4 = r8
        L51:
            if (r4 == 0) goto L5e
            java.lang.Object r8 = r6.f225a
            boolean r0 = r8 instanceof androidx.appcompat.app.d
            if (r0 == 0) goto L5e
            androidx.appcompat.app.d r8 = (androidx.appcompat.app.d) r8
            r8.onNightModeChanged(r7)
        L5e:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.g.b(int, boolean):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void a(int i2, boolean z2, Configuration configuration) {
        Resources resources = this.f226b.getResources();
        Configuration configuration2 = new Configuration(resources.getConfiguration());
        if (configuration != null) {
            configuration2.updateFrom(configuration);
        }
        configuration2.uiMode = i2 | (resources.getConfiguration().uiMode & (-49));
        resources.updateConfiguration(configuration2, null);
        if (Build.VERSION.SDK_INT < 26) {
            androidx.appcompat.app.k.a(resources);
        }
        int i3 = this.T;
        if (i3 != 0) {
            this.f226b.setTheme(i3);
            if (Build.VERSION.SDK_INT >= 23) {
                this.f226b.getTheme().applyStyle(this.T, true);
            }
        }
        if (z2) {
            Object obj = this.f225a;
            if (obj instanceof Activity) {
                Activity activity = (Activity) obj;
                if (activity instanceof p) {
                    if (((p) activity).getLifecycle().a().a(i.b.STARTED)) {
                        activity.onConfigurationChanged(configuration2);
                    }
                } else if (this.R) {
                    activity.onConfigurationChanged(configuration2);
                }
            }
        }
    }

    private f c(Context context) {
        if (this.W == null) {
            this.W = new C0012g(androidx.appcompat.app.n.a(context));
        }
        return this.W;
    }

    private f d(Context context) {
        if (this.X == null) {
            this.X = new e(context);
        }
        return this.X;
    }

    private boolean E() {
        int i2;
        if (!this.V && (this.f225a instanceof Activity)) {
            PackageManager packageManager = this.f226b.getPackageManager();
            if (packageManager == null) {
                return false;
            }
            try {
                if (Build.VERSION.SDK_INT >= 29) {
                    i2 = 269221888;
                } else {
                    i2 = Build.VERSION.SDK_INT >= 24 ? 786432 : 0;
                }
                ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(this.f226b, this.f225a.getClass()), i2);
                this.U = (activityInfo == null || (activityInfo.configChanges & 512) == 0) ? false : true;
            } catch (PackageManager.NameNotFoundException e2) {
                Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e2);
                this.U = false;
            }
        }
        this.V = true;
        return this.U;
    }

    class c implements b.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private b.a f240b;

        public c(b.a aVar) {
            this.f240b = aVar;
        }

        @Override // androidx.appcompat.view.b.a
        public boolean a(androidx.appcompat.view.b bVar, Menu menu) {
            return this.f240b.a(bVar, menu);
        }

        @Override // androidx.appcompat.view.b.a
        public boolean b(androidx.appcompat.view.b bVar, Menu menu) {
            v.q(g.this.l);
            return this.f240b.b(bVar, menu);
        }

        @Override // androidx.appcompat.view.b.a
        public boolean a(androidx.appcompat.view.b bVar, MenuItem menuItem) {
            return this.f240b.a(bVar, menuItem);
        }

        @Override // androidx.appcompat.view.b.a
        public void a(androidx.appcompat.view.b bVar) {
            this.f240b.a(bVar);
            if (g.this.i != null) {
                g.this.f227c.getDecorView().removeCallbacks(g.this.j);
            }
            if (g.this.h != null) {
                g.this.r();
                g gVar = g.this;
                gVar.k = v.m(gVar.h).a(0.0f);
                g.this.k.a(new androidx.core.g.ab() { // from class: androidx.appcompat.app.g.c.1
                    @Override // androidx.core.g.ab, androidx.core.g.aa
                    public void b(View view) {
                        g.this.h.setVisibility(8);
                        if (g.this.i != null) {
                            g.this.i.dismiss();
                        } else if (g.this.h.getParent() instanceof View) {
                            v.q((View) g.this.h.getParent());
                        }
                        g.this.h.removeAllViews();
                        g.this.k.a((aa) null);
                        g.this.k = null;
                        v.q(g.this.l);
                    }
                });
            }
            if (g.this.f228d != null) {
                g.this.f228d.onSupportActionModeFinished(g.this.g);
            }
            g.this.g = null;
            v.q(g.this.l);
        }
    }

    private final class n implements m.a {
        n() {
        }

        @Override // androidx.appcompat.view.menu.m.a
        public void a(androidx.appcompat.view.menu.g gVar, boolean z) {
            androidx.appcompat.view.menu.g gVarQ = gVar.q();
            boolean z2 = gVarQ != gVar;
            g gVar2 = g.this;
            if (z2) {
                gVar = gVarQ;
            }
            m mVarA = gVar2.a((Menu) gVar);
            if (mVarA != null) {
                if (z2) {
                    g.this.a(mVarA.f251a, mVarA, gVarQ);
                    g.this.a(mVarA, true);
                } else {
                    g.this.a(mVarA, z);
                }
            }
        }

        @Override // androidx.appcompat.view.menu.m.a
        public boolean a(androidx.appcompat.view.menu.g gVar) {
            Window.Callback callbackM;
            if (gVar != gVar.q() || !g.this.m || (callbackM = g.this.m()) == null || g.this.r) {
                return true;
            }
            callbackM.onMenuOpened(com.karumi.dexter.R.styleable.AppCompatTheme_textColorAlertDialogListItem, gVar);
            return true;
        }
    }

    private final class b implements m.a {
        b() {
        }

        @Override // androidx.appcompat.view.menu.m.a
        public boolean a(androidx.appcompat.view.menu.g gVar) {
            Window.Callback callbackM = g.this.m();
            if (callbackM == null) {
                return true;
            }
            callbackM.onMenuOpened(com.karumi.dexter.R.styleable.AppCompatTheme_textColorAlertDialogListItem, gVar);
            return true;
        }

        @Override // androidx.appcompat.view.menu.m.a
        public void a(androidx.appcompat.view.menu.g gVar, boolean z) {
            g.this.b(gVar);
        }
    }

    protected static final class m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f251a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f252b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f253c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f254d;
        int e;
        int f;
        ViewGroup g;
        View h;
        View i;
        androidx.appcompat.view.menu.g j;
        androidx.appcompat.view.menu.e k;
        Context l;
        boolean m;
        boolean n;
        boolean o;
        public boolean p;
        boolean q = false;
        boolean r;
        Bundle s;

        m(int i) {
            this.f251a = i;
        }

        public boolean a() {
            if (this.h == null) {
                return false;
            }
            return this.i != null || this.k.a().getCount() > 0;
        }

        void a(Context context) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme themeNewTheme = context.getResources().newTheme();
            themeNewTheme.setTo(context.getTheme());
            themeNewTheme.resolveAttribute(a.C0008a.f141a, typedValue, true);
            if (typedValue.resourceId != 0) {
                themeNewTheme.applyStyle(typedValue.resourceId, true);
            }
            themeNewTheme.resolveAttribute(a.C0008a.F, typedValue, true);
            if (typedValue.resourceId != 0) {
                themeNewTheme.applyStyle(typedValue.resourceId, true);
            } else {
                themeNewTheme.applyStyle(a.i.f171b, true);
            }
            androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context, 0);
            dVar.getTheme().setTo(themeNewTheme);
            this.l = dVar;
            TypedArray typedArrayObtainStyledAttributes = dVar.obtainStyledAttributes(a.j.az);
            this.f252b = typedArrayObtainStyledAttributes.getResourceId(a.j.aC, 0);
            this.f = typedArrayObtainStyledAttributes.getResourceId(a.j.aB, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        void a(androidx.appcompat.view.menu.g gVar) {
            androidx.appcompat.view.menu.e eVar;
            androidx.appcompat.view.menu.g gVar2 = this.j;
            if (gVar == gVar2) {
                return;
            }
            if (gVar2 != null) {
                gVar2.b(this.k);
            }
            this.j = gVar;
            if (gVar == null || (eVar = this.k) == null) {
                return;
            }
            gVar.a(eVar);
        }

        androidx.appcompat.view.menu.n a(m.a aVar) {
            if (this.j == null) {
                return null;
            }
            if (this.k == null) {
                androidx.appcompat.view.menu.e eVar = new androidx.appcompat.view.menu.e(this.l, a.g.k);
                this.k = eVar;
                eVar.a(aVar);
                this.j.a(this.k);
            }
            return this.k.a(this.g);
        }
    }

    private class l extends ContentFrameLayout {
        public l(Context context) {
            super(context);
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return g.this.a(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() == 0 && a((int) motionEvent.getX(), (int) motionEvent.getY())) {
                g.this.g(0);
                return true;
            }
            return super.onInterceptTouchEvent(motionEvent);
        }

        @Override // android.view.View
        public void setBackgroundResource(int i) {
            setBackgroundDrawable(androidx.appcompat.a.a.a.b(getContext(), i));
        }

        private boolean a(int i, int i2) {
            return i < -5 || i2 < -5 || i > getWidth() + 5 || i2 > getHeight() + 5;
        }
    }

    class d extends androidx.appcompat.view.i {
        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public void onContentChanged() {
        }

        d(Window.Callback callback) {
            super(callback);
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return g.this.a(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            return super.dispatchKeyShortcutEvent(keyEvent) || g.this.a(keyEvent.getKeyCode(), keyEvent);
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean onCreatePanelMenu(int i, Menu menu) {
            if (i != 0 || (menu instanceof androidx.appcompat.view.menu.g)) {
                return super.onCreatePanelMenu(i, menu);
            }
            return false;
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean onPreparePanel(int i, View view, Menu menu) {
            androidx.appcompat.view.menu.g gVar = menu instanceof androidx.appcompat.view.menu.g ? (androidx.appcompat.view.menu.g) menu : null;
            if (i == 0 && gVar == null) {
                return false;
            }
            if (gVar != null) {
                gVar.c(true);
            }
            boolean zOnPreparePanel = super.onPreparePanel(i, view, menu);
            if (gVar != null) {
                gVar.c(false);
            }
            return zOnPreparePanel;
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean onMenuOpened(int i, Menu menu) {
            super.onMenuOpened(i, menu);
            g.this.f(i);
            return true;
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public void onPanelClosed(int i, Menu menu) {
            super.onPanelClosed(i, menu);
            g.this.e(i);
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            if (Build.VERSION.SDK_INT >= 23) {
                return null;
            }
            if (g.this.q()) {
                return a(callback);
            }
            return super.onWindowStartingActionMode(callback);
        }

        final ActionMode a(ActionMode.Callback callback) {
            f.a aVar = new f.a(g.this.f226b, callback);
            androidx.appcompat.view.b bVarA = g.this.a(aVar);
            if (bVarA != null) {
                return aVar.b(bVarA);
            }
            return null;
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
            if (g.this.q() && i == 0) {
                return a(callback);
            }
            return super.onWindowStartingActionMode(callback, i);
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i) {
            m mVarA = g.this.a(0, true);
            if (mVarA != null && mVarA.j != null) {
                super.onProvideKeyboardShortcuts(list, mVarA.j, i);
            } else {
                super.onProvideKeyboardShortcuts(list, menu, i);
            }
        }
    }

    abstract class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private BroadcastReceiver f245a;

        abstract int a();

        abstract void b();

        abstract IntentFilter c();

        f() {
        }

        void d() {
            e();
            IntentFilter intentFilterC = c();
            if (intentFilterC == null || intentFilterC.countActions() == 0) {
                return;
            }
            if (this.f245a == null) {
                this.f245a = new BroadcastReceiver() { // from class: androidx.appcompat.app.g.f.1
                    @Override // android.content.BroadcastReceiver
                    public void onReceive(Context context, Intent intent) {
                        f.this.b();
                    }
                };
            }
            g.this.f226b.registerReceiver(this.f245a, intentFilterC);
        }

        void e() {
            if (this.f245a != null) {
                try {
                    g.this.f226b.unregisterReceiver(this.f245a);
                } catch (IllegalArgumentException unused) {
                }
                this.f245a = null;
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.g$g, reason: collision with other inner class name */
    private class C0012g extends f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final androidx.appcompat.app.n f249c;

        C0012g(androidx.appcompat.app.n nVar) {
            super();
            this.f249c = nVar;
        }

        @Override // androidx.appcompat.app.g.f
        public int a() {
            return this.f249c.a() ? 2 : 1;
        }

        @Override // androidx.appcompat.app.g.f
        public void b() {
            g.this.u();
        }

        @Override // androidx.appcompat.app.g.f
        IntentFilter c() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }
    }

    private class e extends f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final PowerManager f244c;

        e(Context context) {
            super();
            this.f244c = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // androidx.appcompat.app.g.f
        public int a() {
            return (Build.VERSION.SDK_INT < 21 || !this.f244c.isPowerSaveMode()) ? 1 : 2;
        }

        @Override // androidx.appcompat.app.g.f
        public void b() {
            g.this.u();
        }

        @Override // androidx.appcompat.app.g.f
        IntentFilter c() {
            if (Build.VERSION.SDK_INT < 21) {
                return null;
            }
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }
    }

    @Override // androidx.appcompat.app.f
    public final b.a h() {
        return new a();
    }

    private class a implements b.a {
        a() {
        }
    }

    private static Configuration a(Configuration configuration, Configuration configuration2) {
        Configuration configuration3 = new Configuration();
        configuration3.fontScale = 0.0f;
        if (configuration2 != null && configuration.diff(configuration2) != 0) {
            if (configuration.fontScale != configuration2.fontScale) {
                configuration3.fontScale = configuration2.fontScale;
            }
            if (configuration.mcc != configuration2.mcc) {
                configuration3.mcc = configuration2.mcc;
            }
            if (configuration.mnc != configuration2.mnc) {
                configuration3.mnc = configuration2.mnc;
            }
            if (Build.VERSION.SDK_INT >= 24) {
                i.a(configuration, configuration2, configuration3);
            } else if (!androidx.core.f.c.a(configuration.locale, configuration2.locale)) {
                configuration3.locale = configuration2.locale;
            }
            if (configuration.touchscreen != configuration2.touchscreen) {
                configuration3.touchscreen = configuration2.touchscreen;
            }
            if (configuration.keyboard != configuration2.keyboard) {
                configuration3.keyboard = configuration2.keyboard;
            }
            if (configuration.keyboardHidden != configuration2.keyboardHidden) {
                configuration3.keyboardHidden = configuration2.keyboardHidden;
            }
            if (configuration.navigation != configuration2.navigation) {
                configuration3.navigation = configuration2.navigation;
            }
            if (configuration.navigationHidden != configuration2.navigationHidden) {
                configuration3.navigationHidden = configuration2.navigationHidden;
            }
            if (configuration.orientation != configuration2.orientation) {
                configuration3.orientation = configuration2.orientation;
            }
            if ((configuration.screenLayout & 15) != (configuration2.screenLayout & 15)) {
                configuration3.screenLayout |= configuration2.screenLayout & 15;
            }
            if ((configuration.screenLayout & 192) != (configuration2.screenLayout & 192)) {
                configuration3.screenLayout |= configuration2.screenLayout & 192;
            }
            if ((configuration.screenLayout & 48) != (configuration2.screenLayout & 48)) {
                configuration3.screenLayout |= configuration2.screenLayout & 48;
            }
            if ((configuration.screenLayout & 768) != (configuration2.screenLayout & 768)) {
                configuration3.screenLayout |= configuration2.screenLayout & 768;
            }
            if (Build.VERSION.SDK_INT >= 26) {
                j.a(configuration, configuration2, configuration3);
            }
            if ((configuration.uiMode & 15) != (configuration2.uiMode & 15)) {
                configuration3.uiMode |= configuration2.uiMode & 15;
            }
            if ((configuration.uiMode & 48) != (configuration2.uiMode & 48)) {
                configuration3.uiMode |= configuration2.uiMode & 48;
            }
            if (configuration.screenWidthDp != configuration2.screenWidthDp) {
                configuration3.screenWidthDp = configuration2.screenWidthDp;
            }
            if (configuration.screenHeightDp != configuration2.screenHeightDp) {
                configuration3.screenHeightDp = configuration2.screenHeightDp;
            }
            if (configuration.smallestScreenWidthDp != configuration2.smallestScreenWidthDp) {
                configuration3.smallestScreenWidthDp = configuration2.smallestScreenWidthDp;
            }
            if (Build.VERSION.SDK_INT >= 17) {
                h.a(configuration, configuration2, configuration3);
            }
        }
        return configuration3;
    }

    static class h {
        static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            if (configuration.densityDpi != configuration2.densityDpi) {
                configuration3.densityDpi = configuration2.densityDpi;
            }
        }
    }

    static class i {
        static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            LocaleList locales = configuration.getLocales();
            LocaleList locales2 = configuration2.getLocales();
            if (locales.equals(locales2)) {
                return;
            }
            configuration3.setLocales(locales2);
            configuration3.locale = configuration2.locale;
        }
    }

    static class j {
        static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            if ((configuration.colorMode & 3) != (configuration2.colorMode & 3)) {
                configuration3.colorMode |= configuration2.colorMode & 3;
            }
            if ((configuration.colorMode & 12) != (configuration2.colorMode & 12)) {
                configuration3.colorMode |= configuration2.colorMode & 12;
            }
        }
    }
}
