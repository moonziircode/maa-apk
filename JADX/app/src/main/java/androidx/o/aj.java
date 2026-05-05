package androidx.o;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import androidx.o.a;
import androidx.o.m;

/* JADX INFO: loaded from: classes.dex */
public abstract class aj extends m {
    private static final String[] h = {"android:visibility:visibility", "android:visibility:parent"};
    private int i = 3;

    public Animator a(ViewGroup viewGroup, View view, s sVar, s sVar2) {
        return null;
    }

    public Animator b(ViewGroup viewGroup, View view, s sVar, s sVar2) {
        return null;
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f2900a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f2901b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f2902c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f2903d;
        ViewGroup e;
        ViewGroup f;

        b() {
        }
    }

    public void a(int i) {
        if ((i & (-4)) != 0) {
            throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
        }
        this.i = i;
    }

    @Override // androidx.o.m
    public String[] a() {
        return h;
    }

    private void d(s sVar) {
        sVar.f2974a.put("android:visibility:visibility", Integer.valueOf(sVar.f2975b.getVisibility()));
        sVar.f2974a.put("android:visibility:parent", sVar.f2975b.getParent());
        int[] iArr = new int[2];
        sVar.f2975b.getLocationOnScreen(iArr);
        sVar.f2974a.put("android:visibility:screenLocation", iArr);
    }

    @Override // androidx.o.m
    public void a(s sVar) {
        d(sVar);
    }

    @Override // androidx.o.m
    public void b(s sVar) {
        d(sVar);
    }

    private b b(s sVar, s sVar2) {
        b bVar = new b();
        bVar.f2900a = false;
        bVar.f2901b = false;
        if (sVar != null && sVar.f2974a.containsKey("android:visibility:visibility")) {
            bVar.f2902c = ((Integer) sVar.f2974a.get("android:visibility:visibility")).intValue();
            bVar.e = (ViewGroup) sVar.f2974a.get("android:visibility:parent");
        } else {
            bVar.f2902c = -1;
            bVar.e = null;
        }
        if (sVar2 != null && sVar2.f2974a.containsKey("android:visibility:visibility")) {
            bVar.f2903d = ((Integer) sVar2.f2974a.get("android:visibility:visibility")).intValue();
            bVar.f = (ViewGroup) sVar2.f2974a.get("android:visibility:parent");
        } else {
            bVar.f2903d = -1;
            bVar.f = null;
        }
        if (sVar != null && sVar2 != null) {
            if (bVar.f2902c == bVar.f2903d && bVar.e == bVar.f) {
                return bVar;
            }
            if (bVar.f2902c != bVar.f2903d) {
                if (bVar.f2902c == 0) {
                    bVar.f2901b = false;
                    bVar.f2900a = true;
                } else if (bVar.f2903d == 0) {
                    bVar.f2901b = true;
                    bVar.f2900a = true;
                }
            } else if (bVar.f == null) {
                bVar.f2901b = false;
                bVar.f2900a = true;
            } else if (bVar.e == null) {
                bVar.f2901b = true;
                bVar.f2900a = true;
            }
        } else if (sVar == null && bVar.f2903d == 0) {
            bVar.f2901b = true;
            bVar.f2900a = true;
        } else if (sVar2 == null && bVar.f2902c == 0) {
            bVar.f2901b = false;
            bVar.f2900a = true;
        }
        return bVar;
    }

    @Override // androidx.o.m
    public Animator a(ViewGroup viewGroup, s sVar, s sVar2) {
        b bVarB = b(sVar, sVar2);
        if (!bVarB.f2900a) {
            return null;
        }
        if (bVarB.e == null && bVarB.f == null) {
            return null;
        }
        if (bVarB.f2901b) {
            return a(viewGroup, sVar, bVarB.f2902c, sVar2, bVarB.f2903d);
        }
        return b(viewGroup, sVar, bVarB.f2902c, sVar2, bVarB.f2903d);
    }

    public Animator a(ViewGroup viewGroup, s sVar, int i, s sVar2, int i2) {
        if ((this.i & 1) != 1 || sVar2 == null) {
            return null;
        }
        if (sVar == null) {
            View view = (View) sVar2.f2975b.getParent();
            if (b(b(view, false), a(view, false)).f2900a) {
                return null;
            }
        }
        return a(viewGroup, sVar2.f2975b, sVar, sVar2);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0085 A[PHI: r2
      0x0085: PHI (r2v3 android.view.View) = 
      (r2v2 android.view.View)
      (r2v2 android.view.View)
      (r2v2 android.view.View)
      (r2v2 android.view.View)
      (r2v2 android.view.View)
      (r2v2 android.view.View)
      (r2v6 android.view.View)
     binds: [B:26:0x003e, B:31:0x004d, B:36:0x0072, B:38:0x0075, B:40:0x007b, B:42:0x007f, B:34:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.animation.Animator b(final android.view.ViewGroup r11, androidx.o.s r12, int r13, androidx.o.s r14, int r15) {
        /*
            Method dump skipped, instruction units count: 256
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.o.aj.b(android.view.ViewGroup, androidx.o.s, int, androidx.o.s, int):android.animation.Animator");
    }

    @Override // androidx.o.m
    public boolean a(s sVar, s sVar2) {
        if (sVar == null && sVar2 == null) {
            return false;
        }
        if (sVar != null && sVar2 != null && sVar2.f2974a.containsKey("android:visibility:visibility") != sVar.f2974a.containsKey("android:visibility:visibility")) {
            return false;
        }
        b bVarB = b(sVar, sVar2);
        if (bVarB.f2900a) {
            return bVarB.f2902c == 0 || bVarB.f2903d == 0;
        }
        return false;
    }

    private static class a extends AnimatorListenerAdapter implements a.InterfaceC0074a, m.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f2896a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final View f2897b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f2898c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final ViewGroup f2899d;
        private final boolean e;
        private boolean f;

        @Override // androidx.o.m.c
        public void a(m mVar) {
        }

        @Override // androidx.o.m.c
        public void e(m mVar) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }

        a(View view, int i, boolean z) {
            this.f2897b = view;
            this.f2898c = i;
            this.f2899d = (ViewGroup) view.getParent();
            this.e = z;
            a(true);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener, androidx.o.a.InterfaceC0074a
        public void onAnimationPause(Animator animator) {
            if (this.f2896a) {
                return;
            }
            ac.a(this.f2897b, this.f2898c);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener, androidx.o.a.InterfaceC0074a
        public void onAnimationResume(Animator animator) {
            if (this.f2896a) {
                return;
            }
            ac.a(this.f2897b, 0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f2896a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            a();
        }

        @Override // androidx.o.m.c
        public void b(m mVar) {
            a();
            mVar.b(this);
        }

        @Override // androidx.o.m.c
        public void c(m mVar) {
            a(false);
        }

        @Override // androidx.o.m.c
        public void d(m mVar) {
            a(true);
        }

        private void a() {
            if (!this.f2896a) {
                ac.a(this.f2897b, this.f2898c);
                ViewGroup viewGroup = this.f2899d;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            a(false);
        }

        private void a(boolean z) {
            ViewGroup viewGroup;
            if (!this.e || this.f == z || (viewGroup = this.f2899d) == null) {
                return;
            }
            this.f = z;
            x.a(viewGroup, z);
        }
    }
}
