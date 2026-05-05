package com.google.android.material.behavior;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.a.a;

/* JADX INFO: loaded from: classes.dex */
public class HideBottomViewOnScrollBehavior<V extends View> extends CoordinatorLayout.b<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f8309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f8310b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8311c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ViewPropertyAnimator f8312d;

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean a(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i, int i2) {
        return i == 2;
    }

    public HideBottomViewOnScrollBehavior() {
        this.f8309a = 0;
        this.f8310b = 2;
        this.f8311c = 0;
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f8309a = 0;
        this.f8310b = 2;
        this.f8311c = 0;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean a(CoordinatorLayout coordinatorLayout, V v, int i) {
        this.f8309a = v.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) v.getLayoutParams()).bottomMargin;
        return super.a(coordinatorLayout, v, i);
    }

    public void a(V v, int i) {
        this.f8311c = i;
        if (this.f8310b == 1) {
            v.setTranslationY(this.f8309a + i);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public void a(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        if (i2 > 0) {
            b(v);
        } else if (i2 < 0) {
            a(v);
        }
    }

    public void a(V v) {
        if (this.f8310b == 2) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f8312d;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            v.clearAnimation();
        }
        this.f8310b = 2;
        a(v, 0, 225L, a.f8239d);
    }

    public void b(V v) {
        if (this.f8310b == 1) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f8312d;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            v.clearAnimation();
        }
        this.f8310b = 1;
        a(v, this.f8309a + this.f8311c, 175L, a.f8238c);
    }

    private void a(V v, int i, long j, TimeInterpolator timeInterpolator) {
        this.f8312d = v.animate().translationY(i).setInterpolator(timeInterpolator).setDuration(j).setListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.behavior.HideBottomViewOnScrollBehavior.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                HideBottomViewOnScrollBehavior.this.f8312d = null;
            }
        });
    }
}
