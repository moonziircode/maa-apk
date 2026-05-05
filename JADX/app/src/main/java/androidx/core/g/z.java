package androidx.core.g;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.Interpolator;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Runnable f2107a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Runnable f2108b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f2109c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private WeakReference<View> f2110d;

    z(View view) {
        this.f2110d = new WeakReference<>(view);
    }

    static class a implements aa {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        z f2117a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f2118b;

        a(z zVar) {
            this.f2117a = zVar;
        }

        @Override // androidx.core.g.aa
        public void a(View view) {
            this.f2118b = false;
            if (this.f2117a.f2109c > -1) {
                view.setLayerType(2, null);
            }
            if (this.f2117a.f2107a != null) {
                Runnable runnable = this.f2117a.f2107a;
                this.f2117a.f2107a = null;
                runnable.run();
            }
            Object tag = view.getTag(2113929216);
            aa aaVar = tag instanceof aa ? (aa) tag : null;
            if (aaVar != null) {
                aaVar.a(view);
            }
        }

        @Override // androidx.core.g.aa
        public void b(View view) {
            if (this.f2117a.f2109c > -1) {
                view.setLayerType(this.f2117a.f2109c, null);
                this.f2117a.f2109c = -1;
            }
            if (Build.VERSION.SDK_INT >= 16 || !this.f2118b) {
                if (this.f2117a.f2108b != null) {
                    Runnable runnable = this.f2117a.f2108b;
                    this.f2117a.f2108b = null;
                    runnable.run();
                }
                Object tag = view.getTag(2113929216);
                aa aaVar = tag instanceof aa ? (aa) tag : null;
                if (aaVar != null) {
                    aaVar.b(view);
                }
                this.f2118b = true;
            }
        }

        @Override // androidx.core.g.aa
        public void c(View view) {
            Object tag = view.getTag(2113929216);
            aa aaVar = tag instanceof aa ? (aa) tag : null;
            if (aaVar != null) {
                aaVar.c(view);
            }
        }
    }

    public z a(long j) {
        View view = this.f2110d.get();
        if (view != null) {
            view.animate().setDuration(j);
        }
        return this;
    }

    public z a(float f) {
        View view = this.f2110d.get();
        if (view != null) {
            view.animate().alpha(f);
        }
        return this;
    }

    public z b(float f) {
        View view = this.f2110d.get();
        if (view != null) {
            view.animate().translationY(f);
        }
        return this;
    }

    public z a(Runnable runnable) {
        View view = this.f2110d.get();
        if (view != null) {
            if (Build.VERSION.SDK_INT >= 16) {
                view.animate().withEndAction(runnable);
            } else {
                a(view, new a(this));
                this.f2108b = runnable;
            }
        }
        return this;
    }

    public long a() {
        View view = this.f2110d.get();
        if (view != null) {
            return view.animate().getDuration();
        }
        return 0L;
    }

    public z a(Interpolator interpolator) {
        View view = this.f2110d.get();
        if (view != null) {
            view.animate().setInterpolator(interpolator);
        }
        return this;
    }

    public z b(long j) {
        View view = this.f2110d.get();
        if (view != null) {
            view.animate().setStartDelay(j);
        }
        return this;
    }

    public void b() {
        View view = this.f2110d.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public void c() {
        View view = this.f2110d.get();
        if (view != null) {
            view.animate().start();
        }
    }

    public z a(aa aaVar) {
        View view = this.f2110d.get();
        if (view != null) {
            if (Build.VERSION.SDK_INT >= 16) {
                a(view, aaVar);
            } else {
                view.setTag(2113929216, aaVar);
                a(view, new a(this));
            }
        }
        return this;
    }

    private void a(final View view, final aa aaVar) {
        if (aaVar != null) {
            view.animate().setListener(new AnimatorListenerAdapter() { // from class: androidx.core.g.z.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    aaVar.c(view);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    aaVar.b(view);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    aaVar.a(view);
                }
            });
        } else {
            view.animate().setListener(null);
        }
    }

    public z a(final ac acVar) {
        final View view = this.f2110d.get();
        if (view != null && Build.VERSION.SDK_INT >= 19) {
            view.animate().setUpdateListener(acVar != null ? new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.core.g.z.2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    acVar.a(view);
                }
            } : null);
        }
        return this;
    }
}
