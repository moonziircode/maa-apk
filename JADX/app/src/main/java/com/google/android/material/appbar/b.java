package com.google.android.material.appbar;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.g.ad;
import androidx.core.g.v;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
abstract class b extends c<View> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Rect f8288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Rect f8289b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8290c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f8291d;

    private static int c(int i) {
        if (i == 0) {
            return 8388659;
        }
        return i;
    }

    float a(View view) {
        return 1.0f;
    }

    abstract View b(List<View> list);

    protected boolean b() {
        return false;
    }

    public b() {
        this.f8288a = new Rect();
        this.f8289b = new Rect();
        this.f8290c = 0;
    }

    public b(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f8288a = new Rect();
        this.f8289b = new Rect();
        this.f8290c = 0;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean a(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int i4) {
        View viewB;
        ad lastWindowInsets;
        int i5 = view.getLayoutParams().height;
        if ((i5 != -1 && i5 != -2) || (viewB = b(coordinatorLayout.c(view))) == null) {
            return false;
        }
        int size = View.MeasureSpec.getSize(i3);
        if (size > 0) {
            if (v.r(viewB) && (lastWindowInsets = coordinatorLayout.getLastWindowInsets()) != null) {
                size += lastWindowInsets.b() + lastWindowInsets.d();
            }
        } else {
            size = coordinatorLayout.getHeight();
        }
        int iB = size + b(viewB);
        int measuredHeight = viewB.getMeasuredHeight();
        if (b()) {
            view.setTranslationY(-measuredHeight);
        } else {
            iB -= measuredHeight;
        }
        coordinatorLayout.a(view, i, i2, View.MeasureSpec.makeMeasureSpec(iB, i5 == -1 ? 1073741824 : Integer.MIN_VALUE), i4);
        return true;
    }

    @Override // com.google.android.material.appbar.c
    protected void b(CoordinatorLayout coordinatorLayout, View view, int i) {
        View viewB = b(coordinatorLayout.c(view));
        if (viewB != null) {
            CoordinatorLayout.e eVar = (CoordinatorLayout.e) view.getLayoutParams();
            Rect rect = this.f8288a;
            rect.set(coordinatorLayout.getPaddingLeft() + eVar.leftMargin, viewB.getBottom() + eVar.topMargin, (coordinatorLayout.getWidth() - coordinatorLayout.getPaddingRight()) - eVar.rightMargin, ((coordinatorLayout.getHeight() + viewB.getBottom()) - coordinatorLayout.getPaddingBottom()) - eVar.bottomMargin);
            ad lastWindowInsets = coordinatorLayout.getLastWindowInsets();
            if (lastWindowInsets != null && v.r(coordinatorLayout) && !v.r(view)) {
                rect.left += lastWindowInsets.a();
                rect.right -= lastWindowInsets.c();
            }
            Rect rect2 = this.f8289b;
            androidx.core.g.d.a(c(eVar.f1828c), view.getMeasuredWidth(), view.getMeasuredHeight(), rect, rect2, i);
            int iC = c(viewB);
            view.layout(rect2.left, rect2.top - iC, rect2.right, rect2.bottom - iC);
            this.f8290c = rect2.top - viewB.getBottom();
            return;
        }
        super.b(coordinatorLayout, view, i);
        this.f8290c = 0;
    }

    final int c(View view) {
        if (this.f8291d == 0) {
            return 0;
        }
        float fA = a(view);
        int i = this.f8291d;
        return androidx.core.b.a.a((int) (fA * i), 0, i);
    }

    int b(View view) {
        return view.getMeasuredHeight();
    }

    final int d() {
        return this.f8290c;
    }

    public final void b(int i) {
        this.f8291d = i;
    }

    public final int e() {
        return this.f8291d;
    }
}
