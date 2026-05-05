package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.Transformation;
import androidx.core.c.b;
import androidx.fragment.a;
import androidx.fragment.app.aa;

/* JADX INFO: loaded from: classes.dex */
class g {
    static a a(Context context, e eVar, boolean z) {
        int iA;
        int nextTransition = eVar.getNextTransition();
        int nextAnim = eVar.getNextAnim();
        boolean z2 = false;
        eVar.setNextAnim(0);
        if (eVar.mContainer != null && eVar.mContainer.getTag(a.b.f2278c) != null) {
            eVar.mContainer.setTag(a.b.f2278c, null);
        }
        if (eVar.mContainer != null && eVar.mContainer.getLayoutTransition() != null) {
            return null;
        }
        Animation animationOnCreateAnimation = eVar.onCreateAnimation(nextTransition, z, nextAnim);
        if (animationOnCreateAnimation != null) {
            return new a(animationOnCreateAnimation);
        }
        Animator animatorOnCreateAnimator = eVar.onCreateAnimator(nextTransition, z, nextAnim);
        if (animatorOnCreateAnimator != null) {
            return new a(animatorOnCreateAnimator);
        }
        if (nextAnim != 0) {
            boolean zEquals = "anim".equals(context.getResources().getResourceTypeName(nextAnim));
            if (zEquals) {
                try {
                    Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, nextAnim);
                    if (animationLoadAnimation != null) {
                        return new a(animationLoadAnimation);
                    }
                    z2 = true;
                } catch (Resources.NotFoundException e) {
                    throw e;
                } catch (RuntimeException unused) {
                }
            }
            if (!z2) {
                try {
                    Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(context, nextAnim);
                    if (animatorLoadAnimator != null) {
                        return new a(animatorLoadAnimator);
                    }
                } catch (RuntimeException e2) {
                    if (zEquals) {
                        throw e2;
                    }
                    Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, nextAnim);
                    if (animationLoadAnimation2 != null) {
                        return new a(animationLoadAnimation2);
                    }
                }
            }
        }
        if (nextTransition != 0 && (iA = a(nextTransition, z)) >= 0) {
            return new a(AnimationUtils.loadAnimation(context, iA));
        }
        return null;
    }

    static void a(final e eVar, a aVar, final aa.a aVar2) {
        final View view = eVar.mView;
        final ViewGroup viewGroup = eVar.mContainer;
        viewGroup.startViewTransition(view);
        final androidx.core.c.b bVar = new androidx.core.c.b();
        bVar.a(new b.a() { // from class: androidx.fragment.app.g.1
            @Override // androidx.core.c.b.a
            public void a() {
                if (eVar.getAnimatingAway() != null) {
                    View animatingAway = eVar.getAnimatingAway();
                    eVar.setAnimatingAway(null);
                    animatingAway.clearAnimation();
                }
                eVar.setAnimator(null);
            }
        });
        aVar2.a(eVar, bVar);
        if (aVar.f2436a != null) {
            b bVar2 = new b(aVar.f2436a, viewGroup, view);
            eVar.setAnimatingAway(eVar.mView);
            bVar2.setAnimationListener(new Animation.AnimationListener() { // from class: androidx.fragment.app.g.2
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    viewGroup.post(new Runnable() { // from class: androidx.fragment.app.g.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (eVar.getAnimatingAway() != null) {
                                eVar.setAnimatingAway(null);
                                aVar2.b(eVar, bVar);
                            }
                        }
                    });
                }
            });
            eVar.mView.startAnimation(bVar2);
            return;
        }
        Animator animator = aVar.f2437b;
        eVar.setAnimator(aVar.f2437b);
        animator.addListener(new AnimatorListenerAdapter() { // from class: androidx.fragment.app.g.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator2) {
                viewGroup.endViewTransition(view);
                Animator animator3 = eVar.getAnimator();
                eVar.setAnimator(null);
                if (animator3 == null || viewGroup.indexOfChild(view) >= 0) {
                    return;
                }
                aVar2.b(eVar, bVar);
            }
        });
        animator.setTarget(eVar.mView);
        animator.start();
    }

    private static int a(int i, boolean z) {
        if (i == 4097) {
            return z ? a.C0057a.e : a.C0057a.f;
        }
        if (i == 4099) {
            return z ? a.C0057a.f2274c : a.C0057a.f2275d;
        }
        if (i != 8194) {
            return -1;
        }
        return z ? a.C0057a.f2272a : a.C0057a.f2273b;
    }

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Animation f2436a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Animator f2437b;

        a(Animation animation) {
            this.f2436a = animation;
            this.f2437b = null;
            if (animation == null) {
                throw new IllegalStateException("Animation cannot be null");
            }
        }

        a(Animator animator) {
            this.f2436a = null;
            this.f2437b = animator;
            if (animator == null) {
                throw new IllegalStateException("Animator cannot be null");
            }
        }
    }

    static class c extends AnimationSet {
        c(Animation animation) {
            super(false);
            addAnimation(animation);
        }
    }

    static class b extends AnimationSet implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ViewGroup f2438a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final View f2439b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f2440c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f2441d;
        private boolean e;

        b(Animation animation, ViewGroup viewGroup, View view) {
            super(false);
            this.e = true;
            this.f2438a = viewGroup;
            this.f2439b = view;
            addAnimation(animation);
            viewGroup.post(this);
        }

        @Override // android.view.animation.AnimationSet, android.view.animation.Animation
        public boolean getTransformation(long j, Transformation transformation) {
            this.e = true;
            if (this.f2440c) {
                return !this.f2441d;
            }
            if (!super.getTransformation(j, transformation)) {
                this.f2440c = true;
                androidx.core.g.s.a(this.f2438a, this);
            }
            return true;
        }

        @Override // android.view.animation.Animation
        public boolean getTransformation(long j, Transformation transformation, float f) {
            this.e = true;
            if (this.f2440c) {
                return !this.f2441d;
            }
            if (!super.getTransformation(j, transformation, f)) {
                this.f2440c = true;
                androidx.core.g.s.a(this.f2438a, this);
            }
            return true;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.f2440c && this.e) {
                this.e = false;
                this.f2438a.post(this);
            } else {
                this.f2438a.endViewTransition(this.f2439b);
                this.f2441d = true;
            }
        }
    }
}
