package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.g.v;
import com.google.crypto.tink.shaded.protobuf.Reader;

/* JADX INFO: loaded from: classes.dex */
abstract class a<V extends View> extends c<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    OverScroller f8281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Runnable f8282b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f8283c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f8284d;
    private int e;
    private int f;
    private VelocityTracker g;

    boolean c(V v) {
        return false;
    }

    void e(CoordinatorLayout coordinatorLayout, V v) {
    }

    public a() {
        this.f8284d = -1;
        this.f = -1;
    }

    public a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f8284d = -1;
        this.f = -1;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean a(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        int iFindPointerIndex;
        if (this.f < 0) {
            this.f = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.f8283c) {
            int i = this.f8284d;
            if (i == -1 || (iFindPointerIndex = motionEvent.findPointerIndex(i)) == -1) {
                return false;
            }
            int y = (int) motionEvent.getY(iFindPointerIndex);
            if (Math.abs(y - this.e) > this.f) {
                this.e = y;
                return true;
            }
        }
        if (motionEvent.getActionMasked() == 0) {
            this.f8284d = -1;
            int x = (int) motionEvent.getX();
            int y2 = (int) motionEvent.getY();
            boolean z = c(v) && coordinatorLayout.a(v, x, y2);
            this.f8283c = z;
            if (z) {
                this.e = y2;
                this.f8284d = motionEvent.getPointerId(0);
                d();
                OverScroller overScroller = this.f8281a;
                if (overScroller != null && !overScroller.isFinished()) {
                    this.f8281a.abortAnimation();
                    return true;
                }
            }
        }
        VelocityTracker velocityTracker = this.g;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean b(androidx.coordinatorlayout.widget.CoordinatorLayout r12, V r13, android.view.MotionEvent r14) {
        /*
            r11 = this;
            int r0 = r14.getActionMasked()
            r1 = -1
            r2 = 1
            r3 = 0
            if (r0 == r2) goto L4e
            r4 = 2
            if (r0 == r4) goto L2d
            r12 = 3
            if (r0 == r12) goto L72
            r12 = 6
            if (r0 == r12) goto L13
            goto L4c
        L13:
            int r12 = r14.getActionIndex()
            if (r12 != 0) goto L1b
            r12 = 1
            goto L1c
        L1b:
            r12 = 0
        L1c:
            int r13 = r14.getPointerId(r12)
            r11.f8284d = r13
            float r12 = r14.getY(r12)
            r13 = 1056964608(0x3f000000, float:0.5)
            float r12 = r12 + r13
            int r12 = (int) r12
            r11.e = r12
            goto L4c
        L2d:
            int r0 = r11.f8284d
            int r0 = r14.findPointerIndex(r0)
            if (r0 != r1) goto L36
            return r3
        L36:
            float r0 = r14.getY(r0)
            int r0 = (int) r0
            int r1 = r11.e
            int r7 = r1 - r0
            r11.e = r0
            int r8 = r11.b(r13)
            r9 = 0
            r4 = r11
            r5 = r12
            r6 = r13
            r4.b(r5, r6, r7, r8, r9)
        L4c:
            r12 = 0
            goto L81
        L4e:
            android.view.VelocityTracker r0 = r11.g
            if (r0 == 0) goto L72
            r0.addMovement(r14)
            android.view.VelocityTracker r0 = r11.g
            r4 = 1000(0x3e8, float:1.401E-42)
            r0.computeCurrentVelocity(r4)
            android.view.VelocityTracker r0 = r11.g
            int r4 = r11.f8284d
            float r10 = r0.getYVelocity(r4)
            int r0 = r11.a(r13)
            int r8 = -r0
            r9 = 0
            r5 = r11
            r6 = r12
            r7 = r13
            r5.a(r6, r7, r8, r9, r10)
            r12 = 1
            goto L73
        L72:
            r12 = 0
        L73:
            r11.f8283c = r3
            r11.f8284d = r1
            android.view.VelocityTracker r13 = r11.g
            if (r13 == 0) goto L81
            r13.recycle()
            r13 = 0
            r11.g = r13
        L81:
            android.view.VelocityTracker r13 = r11.g
            if (r13 == 0) goto L88
            r13.addMovement(r14)
        L88:
            boolean r13 = r11.f8283c
            if (r13 != 0) goto L90
            if (r12 == 0) goto L8f
            goto L90
        L8f:
            r2 = 0
        L90:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.a.b(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    int a_(CoordinatorLayout coordinatorLayout, V v, int i) {
        return a(coordinatorLayout, (View) v, i, Integer.MIN_VALUE, Reader.READ_DONE);
    }

    int a(CoordinatorLayout coordinatorLayout, V v, int i, int i2, int i3) {
        int iA;
        int iC = c();
        if (i2 == 0 || iC < i2 || iC > i3 || iC == (iA = androidx.core.b.a.a(i, i2, i3))) {
            return 0;
        }
        a(iA);
        return iC - iA;
    }

    int b() {
        return c();
    }

    final int b(CoordinatorLayout coordinatorLayout, V v, int i, int i2, int i3) {
        return a(coordinatorLayout, (View) v, b() - i, i2, i3);
    }

    final boolean a(CoordinatorLayout coordinatorLayout, V v, int i, int i2, float f) {
        Runnable runnable = this.f8282b;
        if (runnable != null) {
            v.removeCallbacks(runnable);
            this.f8282b = null;
        }
        if (this.f8281a == null) {
            this.f8281a = new OverScroller(v.getContext());
        }
        this.f8281a.fling(0, c(), 0, Math.round(f), 0, 0, i, i2);
        if (this.f8281a.computeScrollOffset()) {
            RunnableC0178a runnableC0178a = new RunnableC0178a(coordinatorLayout, v);
            this.f8282b = runnableC0178a;
            v.a(v, runnableC0178a);
            return true;
        }
        e(coordinatorLayout, v);
        return false;
    }

    int b(V v) {
        return -v.getHeight();
    }

    int a(V v) {
        return v.getHeight();
    }

    private void d() {
        if (this.g == null) {
            this.g = VelocityTracker.obtain();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.appbar.a$a, reason: collision with other inner class name */
    private class RunnableC0178a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final CoordinatorLayout f8286b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final V f8287c;

        RunnableC0178a(CoordinatorLayout coordinatorLayout, V v) {
            this.f8286b = coordinatorLayout;
            this.f8287c = v;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f8287c == null || a.this.f8281a == null) {
                return;
            }
            if (a.this.f8281a.computeScrollOffset()) {
                a aVar = a.this;
                aVar.a_(this.f8286b, this.f8287c, aVar.f8281a.getCurrY());
                v.a(this.f8287c, this);
                return;
            }
            a.this.e(this.f8286b, this.f8287c);
        }
    }
}
