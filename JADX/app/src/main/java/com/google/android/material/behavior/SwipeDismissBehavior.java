package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.g.a.c;
import androidx.core.g.a.f;
import androidx.core.g.v;
import androidx.e.b.c;

/* JADX INFO: loaded from: classes.dex */
public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.b<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f8314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    c f8315b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    a f8316c;
    private boolean i;
    private float h = 0.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f8317d = 2;
    float e = 0.5f;
    float f = 0.0f;
    float g = 0.5f;
    private final c.a j = new c.a() { // from class: com.google.android.material.behavior.SwipeDismissBehavior.1

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f8319b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f8320c = -1;

        @Override // androidx.e.b.c.a
        public boolean b(View view, int i) {
            int i2 = this.f8320c;
            return (i2 == -1 || i2 == i) && SwipeDismissBehavior.this.a(view);
        }

        @Override // androidx.e.b.c.a
        public void a(View view, int i) {
            this.f8320c = i;
            this.f8319b = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }

        @Override // androidx.e.b.c.a
        public void a(int i) {
            if (SwipeDismissBehavior.this.f8316c != null) {
                SwipeDismissBehavior.this.f8316c.a(i);
            }
        }

        @Override // androidx.e.b.c.a
        public void a(View view, float f, float f2) {
            int i;
            boolean z;
            this.f8320c = -1;
            int width = view.getWidth();
            if (a(view, f)) {
                int left = view.getLeft();
                int i2 = this.f8319b;
                i = left < i2 ? i2 - width : i2 + width;
                z = true;
            } else {
                i = this.f8319b;
                z = false;
            }
            if (SwipeDismissBehavior.this.f8315b.a(i, view.getTop())) {
                v.a(view, new b(view, z));
            } else {
                if (!z || SwipeDismissBehavior.this.f8316c == null) {
                    return;
                }
                SwipeDismissBehavior.this.f8316c.a(view);
            }
        }

        private boolean a(View view, float f) {
            if (f == 0.0f) {
                return Math.abs(view.getLeft() - this.f8319b) >= Math.round(((float) view.getWidth()) * SwipeDismissBehavior.this.e);
            }
            boolean z = v.g(view) == 1;
            if (SwipeDismissBehavior.this.f8317d == 2) {
                return true;
            }
            if (SwipeDismissBehavior.this.f8317d == 0) {
                if (z) {
                    if (f >= 0.0f) {
                        return false;
                    }
                } else if (f <= 0.0f) {
                    return false;
                }
                return true;
            }
            if (SwipeDismissBehavior.this.f8317d != 1) {
                return false;
            }
            if (z) {
                if (f <= 0.0f) {
                    return false;
                }
            } else if (f >= 0.0f) {
                return false;
            }
            return true;
        }

        @Override // androidx.e.b.c.a
        public int a(View view) {
            return view.getWidth();
        }

        @Override // androidx.e.b.c.a
        public int a(View view, int i, int i2) {
            int width;
            int width2;
            int width3;
            boolean z = v.g(view) == 1;
            if (SwipeDismissBehavior.this.f8317d == 0) {
                if (z) {
                    width = this.f8319b - view.getWidth();
                    width2 = this.f8319b;
                } else {
                    width = this.f8319b;
                    width3 = view.getWidth();
                    width2 = width3 + width;
                }
            } else if (SwipeDismissBehavior.this.f8317d != 1) {
                width = this.f8319b - view.getWidth();
                width2 = view.getWidth() + this.f8319b;
            } else if (z) {
                width = this.f8319b;
                width3 = view.getWidth();
                width2 = width3 + width;
            } else {
                width = this.f8319b - view.getWidth();
                width2 = this.f8319b;
            }
            return SwipeDismissBehavior.a(width, i, width2);
        }

        @Override // androidx.e.b.c.a
        public int b(View view, int i, int i2) {
            return view.getTop();
        }

        @Override // androidx.e.b.c.a
        public void a(View view, int i, int i2, int i3, int i4) {
            float width = this.f8319b + (view.getWidth() * SwipeDismissBehavior.this.f);
            float width2 = this.f8319b + (view.getWidth() * SwipeDismissBehavior.this.g);
            float f = i;
            if (f <= width) {
                view.setAlpha(1.0f);
            } else if (f >= width2) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(SwipeDismissBehavior.a(0.0f, 1.0f - SwipeDismissBehavior.b(width, width2, f), 1.0f));
            }
        }
    };

    public interface a {
        void a(int i);

        void a(View view);
    }

    static float b(float f, float f2, float f3) {
        return (f3 - f) / (f2 - f);
    }

    public boolean a(View view) {
        return true;
    }

    public void a(a aVar) {
        this.f8316c = aVar;
    }

    public void a(int i) {
        this.f8317d = i;
    }

    public void a(float f) {
        this.f = a(0.0f, f, 1.0f);
    }

    public void b(float f) {
        this.g = a(0.0f, f, 1.0f);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean a(CoordinatorLayout coordinatorLayout, V v, int i) {
        boolean zA = super.a(coordinatorLayout, v, i);
        if (v.f(v) == 0) {
            v.b((View) v, 1);
            b(v);
        }
        return zA;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean a(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        boolean zA = this.f8314a;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            zA = coordinatorLayout.a(v, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f8314a = zA;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f8314a = false;
        }
        if (!zA) {
            return false;
        }
        a((ViewGroup) coordinatorLayout);
        return this.f8315b.a(motionEvent);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean b(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        c cVar = this.f8315b;
        if (cVar == null) {
            return false;
        }
        cVar.b(motionEvent);
        return true;
    }

    private void a(ViewGroup viewGroup) {
        c cVarA;
        if (this.f8315b == null) {
            if (this.i) {
                cVarA = c.a(viewGroup, this.h, this.j);
            } else {
                cVarA = c.a(viewGroup, this.j);
            }
            this.f8315b = cVarA;
        }
    }

    private class b implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final View f8323b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f8324c;

        b(View view, boolean z) {
            this.f8323b = view;
            this.f8324c = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SwipeDismissBehavior.this.f8315b != null && SwipeDismissBehavior.this.f8315b.a(true)) {
                v.a(this.f8323b, this);
            } else {
                if (!this.f8324c || SwipeDismissBehavior.this.f8316c == null) {
                    return;
                }
                SwipeDismissBehavior.this.f8316c.a(this.f8323b);
            }
        }
    }

    private void b(View view) {
        v.c(view, 1048576);
        if (a(view)) {
            v.a(view, c.a.u, null, new f() { // from class: com.google.android.material.behavior.SwipeDismissBehavior.2
                @Override // androidx.core.g.a.f
                public boolean a(View view2, f.a aVar) {
                    boolean z = false;
                    if (!SwipeDismissBehavior.this.a(view2)) {
                        return false;
                    }
                    boolean z2 = v.g(view2) == 1;
                    if ((SwipeDismissBehavior.this.f8317d == 0 && z2) || (SwipeDismissBehavior.this.f8317d == 1 && !z2)) {
                        z = true;
                    }
                    int width = view2.getWidth();
                    if (z) {
                        width = -width;
                    }
                    v.f(view2, width);
                    view2.setAlpha(0.0f);
                    if (SwipeDismissBehavior.this.f8316c != null) {
                        SwipeDismissBehavior.this.f8316c.a(view2);
                    }
                    return true;
                }
            });
        }
    }

    static float a(float f, float f2, float f3) {
        return Math.min(Math.max(f, f2), f3);
    }

    static int a(int i, int i2, int i3) {
        return Math.min(Math.max(i, i2), i3);
    }

    public int b() {
        androidx.e.b.c cVar = this.f8315b;
        if (cVar != null) {
            return cVar.a();
        }
        return 0;
    }
}
