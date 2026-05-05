package androidx.o;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public class d extends aj {
    public d(int i) {
        a(i);
    }

    public d() {
    }

    @Override // androidx.o.aj, androidx.o.m
    public void a(s sVar) {
        super.a(sVar);
        sVar.f2974a.put("android:fade:transitionAlpha", Float.valueOf(ac.c(sVar.f2975b)));
    }

    private Animator a(final View view, float f, float f2) {
        if (f == f2) {
            return null;
        }
        ac.a(view, f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, ac.f2879a, f2);
        objectAnimatorOfFloat.addListener(new a(view));
        a(new n() { // from class: androidx.o.d.1
            @Override // androidx.o.n, androidx.o.m.c
            public void b(m mVar) {
                ac.a(view, 1.0f);
                ac.e(view);
                mVar.b(this);
            }
        });
        return objectAnimatorOfFloat;
    }

    @Override // androidx.o.aj
    public Animator a(ViewGroup viewGroup, View view, s sVar, s sVar2) {
        float fA = a(sVar, 0.0f);
        return a(view, fA != 1.0f ? fA : 0.0f, 1.0f);
    }

    @Override // androidx.o.aj
    public Animator b(ViewGroup viewGroup, View view, s sVar, s sVar2) {
        ac.d(view);
        return a(view, a(sVar, 1.0f), 0.0f);
    }

    private static float a(s sVar, float f) {
        Float f2;
        return (sVar == null || (f2 = (Float) sVar.f2974a.get("android:fade:transitionAlpha")) == null) ? f : f2.floatValue();
    }

    private static class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f2926a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f2927b = false;

        a(View view) {
            this.f2926a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (androidx.core.g.v.t(this.f2926a) && this.f2926a.getLayerType() == 0) {
                this.f2927b = true;
                this.f2926a.setLayerType(2, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ac.a(this.f2926a, 1.0f);
            if (this.f2927b) {
                this.f2926a.setLayerType(0, null);
            }
        }
    }
}
