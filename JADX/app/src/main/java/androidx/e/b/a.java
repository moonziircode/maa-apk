package androidx.e.b;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.b.h;
import androidx.core.g.a.d;
import androidx.core.g.a.e;
import androidx.core.g.v;
import androidx.core.g.y;
import androidx.e.b.b;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends androidx.core.g.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Rect f2239c = new Rect(Reader.READ_DONE, Reader.READ_DONE, Integer.MIN_VALUE, Integer.MIN_VALUE);
    private static final b.a<androidx.core.g.a.c> l = new b.a<androidx.core.g.a.c>() { // from class: androidx.e.b.a.1
        @Override // androidx.e.b.b.a
        public void a(androidx.core.g.a.c cVar, Rect rect) {
            cVar.a(rect);
        }
    };
    private static final b.InterfaceC0055b<h<androidx.core.g.a.c>, androidx.core.g.a.c> m = new b.InterfaceC0055b<h<androidx.core.g.a.c>, androidx.core.g.a.c>() { // from class: androidx.e.b.a.2
        @Override // androidx.e.b.b.InterfaceC0055b
        public androidx.core.g.a.c a(h<androidx.core.g.a.c> hVar, int i) {
            return hVar.e(i);
        }

        @Override // androidx.e.b.b.InterfaceC0055b
        public int a(h<androidx.core.g.a.c> hVar) {
            return hVar.b();
        }
    };
    private final AccessibilityManager h;
    private final View i;
    private C0054a j;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Rect f2242d = new Rect();
    private final Rect e = new Rect();
    private final Rect f = new Rect();
    private final int[] g = new int[2];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f2240a = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f2241b = Integer.MIN_VALUE;
    private int k = Integer.MIN_VALUE;

    private static int d(int i) {
        if (i == 19) {
            return 33;
        }
        if (i != 21) {
            return i != 22 ? 130 : 66;
        }
        return 17;
    }

    protected abstract int a(float f, float f2);

    protected void a(int i, AccessibilityEvent accessibilityEvent) {
    }

    protected abstract void a(int i, androidx.core.g.a.c cVar);

    protected void a(int i, boolean z) {
    }

    protected void a(AccessibilityEvent accessibilityEvent) {
    }

    protected void a(androidx.core.g.a.c cVar) {
    }

    protected abstract void a(List<Integer> list);

    protected abstract boolean b(int i, int i2, Bundle bundle);

    public a(View view) {
        if (view == null) {
            throw new IllegalArgumentException("View may not be null");
        }
        this.i = view;
        this.h = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        view.setFocusable(true);
        if (v.f(view) == 0) {
            v.b(view, 1);
        }
    }

    @Override // androidx.core.g.a
    public d a(View view) {
        if (this.j == null) {
            this.j = new C0054a();
        }
        return this.j;
    }

    public final boolean a(MotionEvent motionEvent) {
        if (!this.h.isEnabled() || !this.h.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 7 || action == 9) {
            int iA = a(motionEvent.getX(), motionEvent.getY());
            e(iA);
            return iA != Integer.MIN_VALUE;
        }
        if (action != 10 || this.k == Integer.MIN_VALUE) {
            return false;
        }
        e(Integer.MIN_VALUE);
        return true;
    }

    public final boolean a(KeyEvent keyEvent) {
        int i = 0;
        if (keyEvent.getAction() == 1) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode != 61) {
            if (keyCode != 66) {
                switch (keyCode) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                        if (!keyEvent.hasNoModifiers()) {
                            return false;
                        }
                        int iD = d(keyCode);
                        int repeatCount = keyEvent.getRepeatCount() + 1;
                        boolean z = false;
                        while (i < repeatCount && b(iD, (Rect) null)) {
                            i++;
                            z = true;
                        }
                        return z;
                    case 23:
                        break;
                    default:
                        return false;
                }
            }
            if (!keyEvent.hasNoModifiers() || keyEvent.getRepeatCount() != 0) {
                return false;
            }
            e();
            return true;
        }
        if (keyEvent.hasNoModifiers()) {
            return b(2, (Rect) null);
        }
        if (keyEvent.hasModifiers(1)) {
            return b(1, (Rect) null);
        }
        return false;
    }

    public final void a(boolean z, int i, Rect rect) {
        int i2 = this.f2241b;
        if (i2 != Integer.MIN_VALUE) {
            c(i2);
        }
        if (z) {
            b(i, rect);
        }
    }

    public final int b() {
        return this.f2240a;
    }

    public final int c() {
        return this.f2241b;
    }

    private void a(int i, Rect rect) {
        a(i).a(rect);
    }

    private boolean b(int i, Rect rect) {
        androidx.core.g.a.c cVar;
        h<androidx.core.g.a.c> hVarD = d();
        int i2 = this.f2241b;
        androidx.core.g.a.c cVarA = i2 == Integer.MIN_VALUE ? null : hVarD.a(i2);
        if (i == 1 || i == 2) {
            cVar = (androidx.core.g.a.c) b.a(hVarD, m, l, cVarA, i, v.g(this.i) == 1, false);
        } else if (i == 17 || i == 33 || i == 66 || i == 130) {
            Rect rect2 = new Rect();
            int i3 = this.f2241b;
            if (i3 != Integer.MIN_VALUE) {
                a(i3, rect2);
            } else if (rect != null) {
                rect2.set(rect);
            } else {
                a(this.i, i, rect2);
            }
            cVar = (androidx.core.g.a.c) b.a(hVarD, m, l, cVarA, rect2, i);
        } else {
            throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        return b(cVar != null ? hVarD.d(hVarD.a(cVar)) : Integer.MIN_VALUE);
    }

    private h<androidx.core.g.a.c> d() {
        ArrayList arrayList = new ArrayList();
        a(arrayList);
        h<androidx.core.g.a.c> hVar = new h<>();
        for (int i = 0; i < arrayList.size(); i++) {
            hVar.b(i, g(i));
        }
        return hVar;
    }

    private static Rect a(View view, int i, Rect rect) {
        int width = view.getWidth();
        int height = view.getHeight();
        if (i == 17) {
            rect.set(width, 0, width, height);
        } else if (i == 33) {
            rect.set(0, height, width, height);
        } else if (i == 66) {
            rect.set(-1, 0, -1, height);
        } else if (i == 130) {
            rect.set(0, -1, width, -1);
        } else {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        return rect;
    }

    private boolean e() {
        int i = this.f2241b;
        return i != Integer.MIN_VALUE && b(i, 16, null);
    }

    public final boolean a(int i, int i2) {
        ViewParent parent;
        if (i == Integer.MIN_VALUE || !this.h.isEnabled() || (parent = this.i.getParent()) == null) {
            return false;
        }
        return y.a(parent, this.i, b(i, i2));
    }

    private void e(int i) {
        int i2 = this.k;
        if (i2 == i) {
            return;
        }
        this.k = i;
        a(i, 128);
        a(i2, 256);
    }

    private AccessibilityEvent b(int i, int i2) {
        if (i == -1) {
            return f(i2);
        }
        return c(i, i2);
    }

    private AccessibilityEvent f(int i) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i);
        this.i.onInitializeAccessibilityEvent(accessibilityEventObtain);
        return accessibilityEventObtain;
    }

    @Override // androidx.core.g.a
    public void d(View view, AccessibilityEvent accessibilityEvent) {
        super.d(view, accessibilityEvent);
        a(accessibilityEvent);
    }

    private AccessibilityEvent c(int i, int i2) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i2);
        androidx.core.g.a.c cVarA = a(i);
        accessibilityEventObtain.getText().add(cVarA.q());
        accessibilityEventObtain.setContentDescription(cVarA.r());
        accessibilityEventObtain.setScrollable(cVarA.n());
        accessibilityEventObtain.setPassword(cVarA.m());
        accessibilityEventObtain.setEnabled(cVarA.l());
        accessibilityEventObtain.setChecked(cVarA.f());
        a(i, accessibilityEventObtain);
        if (accessibilityEventObtain.getText().isEmpty() && accessibilityEventObtain.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
        }
        accessibilityEventObtain.setClassName(cVarA.p());
        e.a(accessibilityEventObtain, this.i, i);
        accessibilityEventObtain.setPackageName(this.i.getContext().getPackageName());
        return accessibilityEventObtain;
    }

    androidx.core.g.a.c a(int i) {
        if (i == -1) {
            return f();
        }
        return g(i);
    }

    private androidx.core.g.a.c f() {
        androidx.core.g.a.c cVarA = androidx.core.g.a.c.a(this.i);
        v.a(this.i, cVarA);
        ArrayList arrayList = new ArrayList();
        a(arrayList);
        if (cVarA.c() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            cVarA.b(this.i, ((Integer) arrayList.get(i)).intValue());
        }
        return cVarA;
    }

    @Override // androidx.core.g.a
    public void a(View view, androidx.core.g.a.c cVar) {
        super.a(view, cVar);
        a(cVar);
    }

    private androidx.core.g.a.c g(int i) {
        androidx.core.g.a.c cVarB = androidx.core.g.a.c.b();
        cVarB.h(true);
        cVarB.c(true);
        cVarB.b("android.view.View");
        Rect rect = f2239c;
        cVarB.b(rect);
        cVarB.d(rect);
        cVarB.b(this.i);
        a(i, cVarB);
        if (cVarB.q() == null && cVarB.r() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        cVarB.a(this.e);
        if (this.e.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
        int iD = cVarB.d();
        if ((iD & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        if ((iD & 128) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        cVarB.a((CharSequence) this.i.getContext().getPackageName());
        cVarB.a(this.i, i);
        if (this.f2240a == i) {
            cVarB.f(true);
            cVarB.a(128);
        } else {
            cVarB.f(false);
            cVarB.a(64);
        }
        boolean z = this.f2241b == i;
        if (z) {
            cVarB.a(2);
        } else if (cVarB.g()) {
            cVarB.a(1);
        }
        cVarB.d(z);
        this.i.getLocationOnScreen(this.g);
        cVarB.c(this.f2242d);
        if (this.f2242d.equals(rect)) {
            cVarB.a(this.f2242d);
            if (cVarB.f2045a != -1) {
                androidx.core.g.a.c cVarB2 = androidx.core.g.a.c.b();
                for (int i2 = cVarB.f2045a; i2 != -1; i2 = cVarB2.f2045a) {
                    cVarB2.c(this.i, -1);
                    cVarB2.b(f2239c);
                    a(i2, cVarB2);
                    cVarB2.a(this.e);
                    this.f2242d.offset(this.e.left, this.e.top);
                }
                cVarB2.s();
            }
            this.f2242d.offset(this.g[0] - this.i.getScrollX(), this.g[1] - this.i.getScrollY());
        }
        if (this.i.getLocalVisibleRect(this.f)) {
            this.f.offset(this.g[0] - this.i.getScrollX(), this.g[1] - this.i.getScrollY());
            if (this.f2242d.intersect(this.f)) {
                cVarB.d(this.f2242d);
                if (a(this.f2242d)) {
                    cVarB.e(true);
                }
            }
        }
        return cVarB;
    }

    boolean a(int i, int i2, Bundle bundle) {
        if (i == -1) {
            return a(i2, bundle);
        }
        return c(i, i2, bundle);
    }

    private boolean a(int i, Bundle bundle) {
        return v.a(this.i, i, bundle);
    }

    private boolean c(int i, int i2, Bundle bundle) {
        if (i2 == 1) {
            return b(i);
        }
        if (i2 == 2) {
            return c(i);
        }
        if (i2 == 64) {
            return h(i);
        }
        if (i2 == 128) {
            return i(i);
        }
        return b(i, i2, bundle);
    }

    private boolean a(Rect rect) {
        if (rect == null || rect.isEmpty() || this.i.getWindowVisibility() != 0) {
            return false;
        }
        Object parent = this.i.getParent();
        while (parent instanceof View) {
            View view = (View) parent;
            if (view.getAlpha() <= 0.0f || view.getVisibility() != 0) {
                return false;
            }
            parent = view.getParent();
        }
        return parent != null;
    }

    private boolean h(int i) {
        int i2;
        if (!this.h.isEnabled() || !this.h.isTouchExplorationEnabled() || (i2 = this.f2240a) == i) {
            return false;
        }
        if (i2 != Integer.MIN_VALUE) {
            i(i2);
        }
        this.f2240a = i;
        this.i.invalidate();
        a(i, 32768);
        return true;
    }

    private boolean i(int i) {
        if (this.f2240a != i) {
            return false;
        }
        this.f2240a = Integer.MIN_VALUE;
        this.i.invalidate();
        a(i, 65536);
        return true;
    }

    public final boolean b(int i) {
        int i2;
        if ((!this.i.isFocused() && !this.i.requestFocus()) || (i2 = this.f2241b) == i) {
            return false;
        }
        if (i2 != Integer.MIN_VALUE) {
            c(i2);
        }
        this.f2241b = i;
        a(i, true);
        a(i, 8);
        return true;
    }

    public final boolean c(int i) {
        if (this.f2241b != i) {
            return false;
        }
        this.f2241b = Integer.MIN_VALUE;
        a(i, false);
        a(i, 8);
        return true;
    }

    /* JADX INFO: renamed from: androidx.e.b.a$a, reason: collision with other inner class name */
    private class C0054a extends d {
        C0054a() {
        }

        @Override // androidx.core.g.a.d
        public androidx.core.g.a.c a(int i) {
            return androidx.core.g.a.c.a(a.this.a(i));
        }

        @Override // androidx.core.g.a.d
        public boolean a(int i, int i2, Bundle bundle) {
            return a.this.a(i, i2, bundle);
        }

        @Override // androidx.core.g.a.d
        public androidx.core.g.a.c b(int i) {
            int i2 = i == 2 ? a.this.f2240a : a.this.f2241b;
            if (i2 == Integer.MIN_VALUE) {
                return null;
            }
            return a(i2);
        }
    }
}
