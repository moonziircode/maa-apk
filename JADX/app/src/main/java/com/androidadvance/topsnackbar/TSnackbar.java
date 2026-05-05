package com.androidadvance.topsnackbar;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.g.ab;
import androidx.core.g.v;
import com.androidadvance.topsnackbar.b;
import com.androidadvance.topsnackbar.c;
import com.google.android.material.behavior.SwipeDismissBehavior;

/* JADX INFO: loaded from: classes.dex */
public final class TSnackbar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Handler f3668a = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.androidadvance.topsnackbar.TSnackbar.1
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                ((TSnackbar) message.obj).d();
                return true;
            }
            if (i != 1) {
                return false;
            }
            ((TSnackbar) message.obj).b(message.arg1);
            return true;
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ViewGroup f3669b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f3670c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SnackbarLayout f3671d;
    private int e;
    private b f;
    private final c.a g = new c.a() { // from class: com.androidadvance.topsnackbar.TSnackbar.2
        @Override // com.androidadvance.topsnackbar.c.a
        public void a() {
            TSnackbar.f3668a.sendMessage(TSnackbar.f3668a.obtainMessage(0, TSnackbar.this));
        }

        @Override // com.androidadvance.topsnackbar.c.a
        public void a(int i) {
            TSnackbar.f3668a.sendMessage(TSnackbar.f3668a.obtainMessage(1, i, 0, TSnackbar.this));
        }
    };

    public static abstract class b {
        public void a(TSnackbar tSnackbar) {
        }

        public void a(TSnackbar tSnackbar, int i) {
        }
    }

    private TSnackbar(ViewGroup viewGroup) {
        this.f3669b = viewGroup;
        Context context = viewGroup.getContext();
        this.f3670c = context;
        this.f3671d = (SnackbarLayout) LayoutInflater.from(context).inflate(b.c.f3692a, viewGroup, false);
    }

    public static TSnackbar a(View view, CharSequence charSequence, int i) {
        TSnackbar tSnackbar = new TSnackbar(a(view));
        tSnackbar.a(charSequence);
        tSnackbar.a(i);
        return tSnackbar;
    }

    private static ViewGroup a(View view) {
        ViewGroup viewGroup = null;
        while (!(view instanceof CoordinatorLayout)) {
            if (view instanceof FrameLayout) {
                if (view.getId() == 16908290) {
                    return (ViewGroup) view;
                }
                viewGroup = (ViewGroup) view;
            } else if (((view instanceof Toolbar) || (Build.VERSION.SDK_INT >= 21 && (view instanceof android.widget.Toolbar))) && (view.getParent() instanceof ViewGroup)) {
                ViewGroup viewGroup2 = (ViewGroup) view.getParent();
                if (viewGroup2.getChildCount() > 1) {
                    int childCount = viewGroup2.getChildCount();
                    int i = 0;
                    while (true) {
                        if (i >= childCount) {
                            break;
                        }
                        if (viewGroup2.getChildAt(i) != view) {
                            i++;
                        } else if (i < childCount - 1) {
                            while (i < childCount) {
                                i++;
                                View childAt = viewGroup2.getChildAt(i);
                                if (childAt instanceof ViewGroup) {
                                    return (ViewGroup) childAt;
                                }
                            }
                        }
                    }
                }
            }
            if (view != null) {
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            if (view == null) {
                return viewGroup;
            }
        }
        return (ViewGroup) view;
    }

    public TSnackbar a(CharSequence charSequence) {
        this.f3671d.getMessageView().setText(charSequence);
        return this;
    }

    public TSnackbar a(int i) {
        this.e = i;
        return this;
    }

    public View a() {
        return this.f3671d;
    }

    public void b() {
        c.a().a(this.e, this.g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(int i) {
        c.a().a(this.g, i);
    }

    public boolean c() {
        return c.a().e(this.g);
    }

    final void d() {
        if (this.f3671d.getParent() == null) {
            ViewGroup.LayoutParams layoutParams = this.f3671d.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.e) {
                a aVar = new a();
                aVar.a(0.1f);
                aVar.b(0.6f);
                aVar.a(0);
                aVar.a(new SwipeDismissBehavior.a() { // from class: com.androidadvance.topsnackbar.TSnackbar.3
                    @Override // com.google.android.material.behavior.SwipeDismissBehavior.a
                    public void a(View view) {
                        TSnackbar.this.c(0);
                    }

                    @Override // com.google.android.material.behavior.SwipeDismissBehavior.a
                    public void a(int i) {
                        if (i == 0) {
                            c.a().d(TSnackbar.this.g);
                        } else if (i == 1 || i == 2) {
                            c.a().c(TSnackbar.this.g);
                        }
                    }
                });
                ((CoordinatorLayout.e) layoutParams).a(aVar);
            }
            this.f3669b.addView(this.f3671d);
        }
        this.f3671d.setOnAttachStateChangeListener(new SnackbarLayout.a() { // from class: com.androidadvance.topsnackbar.TSnackbar.4
            @Override // com.androidadvance.topsnackbar.TSnackbar.SnackbarLayout.a
            public void a(View view) {
            }

            @Override // com.androidadvance.topsnackbar.TSnackbar.SnackbarLayout.a
            public void b(View view) {
                if (TSnackbar.this.c()) {
                    TSnackbar.f3668a.post(new Runnable() { // from class: com.androidadvance.topsnackbar.TSnackbar.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            TSnackbar.this.e(3);
                        }
                    });
                }
            }
        });
        if (v.z(this.f3671d)) {
            f();
        } else {
            this.f3671d.setOnLayoutChangeListener(new SnackbarLayout.b() { // from class: com.androidadvance.topsnackbar.TSnackbar.5
                @Override // com.androidadvance.topsnackbar.TSnackbar.SnackbarLayout.b
                public void a(View view, int i, int i2, int i3, int i4) {
                    TSnackbar.this.f();
                    TSnackbar.this.f3671d.setOnLayoutChangeListener(null);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        this.f3671d.setTranslationY(-r0.getHeight());
        v.m(this.f3671d).b(0.0f).a(com.androidadvance.topsnackbar.a.f3686b).a(250L).a(new ab() { // from class: com.androidadvance.topsnackbar.TSnackbar.6
            @Override // androidx.core.g.ab, androidx.core.g.aa
            public void a(View view) {
                TSnackbar.this.f3671d.a(70, 180);
            }

            @Override // androidx.core.g.ab, androidx.core.g.aa
            public void b(View view) {
                if (TSnackbar.this.f != null) {
                    TSnackbar.this.f.a(TSnackbar.this);
                }
                c.a().b(TSnackbar.this.g);
            }
        }).c();
    }

    private void d(final int i) {
        v.m(this.f3671d).b(-this.f3671d.getHeight()).a(com.androidadvance.topsnackbar.a.f3686b).a(250L).a(new ab() { // from class: com.androidadvance.topsnackbar.TSnackbar.7
            @Override // androidx.core.g.ab, androidx.core.g.aa
            public void a(View view) {
                TSnackbar.this.f3671d.b(0, 180);
            }

            @Override // androidx.core.g.ab, androidx.core.g.aa
            public void b(View view) {
                TSnackbar.this.e(i);
            }
        }).c();
    }

    final void b(int i) {
        if (this.f3671d.getVisibility() != 0 || g()) {
            e(i);
        } else {
            d(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(int i) {
        c.a().a(this.g);
        b bVar = this.f;
        if (bVar != null) {
            bVar.a(this, i);
        }
        ViewParent parent = this.f3671d.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.f3671d);
        }
    }

    private boolean g() {
        ViewGroup.LayoutParams layoutParams = this.f3671d.getLayoutParams();
        if (!(layoutParams instanceof CoordinatorLayout.e)) {
            return false;
        }
        CoordinatorLayout.b bVarB = ((CoordinatorLayout.e) layoutParams).b();
        return (bVarB instanceof SwipeDismissBehavior) && ((SwipeDismissBehavior) bVarB).b() != 0;
    }

    public static class SnackbarLayout extends LinearLayout {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private TextView f3680a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Button f3681b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f3682c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f3683d;
        private b e;
        private a f;

        interface a {
            void a(View view);

            void b(View view);
        }

        interface b {
            void a(View view, int i, int i2, int i3, int i4);
        }

        public SnackbarLayout(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.d.ay);
            this.f3682c = typedArrayObtainStyledAttributes.getDimensionPixelSize(b.d.az, -1);
            this.f3683d = typedArrayObtainStyledAttributes.getDimensionPixelSize(b.d.aB, -1);
            if (typedArrayObtainStyledAttributes.hasValue(b.d.aA)) {
                v.b(this, typedArrayObtainStyledAttributes.getDimensionPixelSize(b.d.aA, 0));
            }
            typedArrayObtainStyledAttributes.recycle();
            setClickable(true);
            LayoutInflater.from(context).inflate(b.c.f3693b, this);
            v.d(this, 1);
        }

        @Override // android.view.View
        protected void onFinishInflate() {
            super.onFinishInflate();
            this.f3680a = (TextView) findViewById(b.C0089b.f3691b);
            this.f3681b = (Button) findViewById(b.C0089b.f3690a);
        }

        TextView getMessageView() {
            return this.f3680a;
        }

        Button getActionView() {
            return this.f3681b;
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x0060  */
        @Override // android.widget.LinearLayout, android.view.View
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        protected void onMeasure(int r8, int r9) {
            /*
                r7 = this;
                super.onMeasure(r8, r9)
                int r0 = r7.f3682c
                if (r0 <= 0) goto L18
                int r0 = r7.getMeasuredWidth()
                int r1 = r7.f3682c
                if (r0 <= r1) goto L18
                r8 = 1073741824(0x40000000, float:2.0)
                int r8 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r8)
                super.onMeasure(r8, r9)
            L18:
                android.content.res.Resources r0 = r7.getResources()
                int r1 = com.androidadvance.topsnackbar.b.a.f3689b
                int r0 = r0.getDimensionPixelSize(r1)
                android.content.res.Resources r1 = r7.getResources()
                int r2 = com.androidadvance.topsnackbar.b.a.f3688a
                int r1 = r1.getDimensionPixelSize(r2)
                android.widget.TextView r2 = r7.f3680a
                android.text.Layout r2 = r2.getLayout()
                int r2 = r2.getLineCount()
                r3 = 0
                r4 = 1
                if (r2 <= r4) goto L3c
                r2 = 1
                goto L3d
            L3c:
                r2 = 0
            L3d:
                if (r2 == 0) goto L56
                int r5 = r7.f3683d
                if (r5 <= 0) goto L56
                android.widget.Button r5 = r7.f3681b
                int r5 = r5.getMeasuredWidth()
                int r6 = r7.f3683d
                if (r5 <= r6) goto L56
                int r1 = r0 - r1
                boolean r0 = r7.a(r4, r0, r1)
                if (r0 == 0) goto L61
                goto L60
            L56:
                if (r2 == 0) goto L59
                goto L5a
            L59:
                r0 = r1
            L5a:
                boolean r0 = r7.a(r3, r0, r0)
                if (r0 == 0) goto L61
            L60:
                r3 = 1
            L61:
                if (r3 == 0) goto L66
                super.onMeasure(r8, r9)
            L66:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.androidadvance.topsnackbar.TSnackbar.SnackbarLayout.onMeasure(int, int):void");
        }

        void a(int i, int i2) {
            this.f3680a.setAlpha(0.0f);
            long j = i2;
            long j2 = i;
            v.m(this.f3680a).a(1.0f).a(j).b(j2).c();
            if (this.f3681b.getVisibility() == 0) {
                this.f3681b.setAlpha(0.0f);
                v.m(this.f3681b).a(1.0f).a(j).b(j2).c();
            }
        }

        void b(int i, int i2) {
            this.f3680a.setAlpha(1.0f);
            long j = i2;
            long j2 = i;
            v.m(this.f3680a).a(0.0f).a(j).b(j2).c();
            if (this.f3681b.getVisibility() == 0) {
                this.f3681b.setAlpha(1.0f);
                v.m(this.f3681b).a(0.0f).a(j).b(j2).c();
            }
        }

        @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
            super.onLayout(z, i, i2, i3, i4);
            b bVar = this.e;
            if (bVar != null) {
                bVar.a(this, i, i2, i3, i4);
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onAttachedToWindow() {
            super.onAttachedToWindow();
            a aVar = this.f;
            if (aVar != null) {
                aVar.a(this);
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            a aVar = this.f;
            if (aVar != null) {
                aVar.b(this);
            }
        }

        void setOnLayoutChangeListener(b bVar) {
            this.e = bVar;
        }

        void setOnAttachStateChangeListener(a aVar) {
            this.f = aVar;
        }

        private boolean a(int i, int i2, int i3) {
            boolean z;
            if (i != getOrientation()) {
                setOrientation(i);
                z = true;
            } else {
                z = false;
            }
            if (this.f3680a.getPaddingTop() == i2 && this.f3680a.getPaddingBottom() == i3) {
                return z;
            }
            a(this.f3680a, i2, i3);
            return true;
        }

        private static void a(View view, int i, int i2) {
            if (v.u(view)) {
                v.a(view, v.i(view), i, v.j(view), i2);
            } else {
                view.setPadding(view.getPaddingLeft(), i, view.getPaddingRight(), i2);
            }
        }
    }

    final class a extends SwipeDismissBehavior<SnackbarLayout> {
        a() {
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior
        public boolean a(View view) {
            return view instanceof SnackbarLayout;
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.b
        public boolean a(CoordinatorLayout coordinatorLayout, SnackbarLayout snackbarLayout, MotionEvent motionEvent) {
            if (coordinatorLayout.a(snackbarLayout, (int) motionEvent.getX(), (int) motionEvent.getY())) {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    c.a().c(TSnackbar.this.g);
                } else if (actionMasked == 1 || actionMasked == 3) {
                    c.a().d(TSnackbar.this.g);
                }
            }
            return super.a(coordinatorLayout, snackbarLayout, motionEvent);
        }
    }
}
