package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.core.c.b;
import androidx.fragment.app.ah;
import androidx.fragment.app.g;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class c extends ah {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap<ah.b, HashSet<androidx.core.c.b>> f2377c;

    c(ViewGroup viewGroup) {
        super(viewGroup);
        this.f2377c = new HashMap<>();
    }

    private void b(ah.b bVar, androidx.core.c.b bVar2) {
        if (this.f2377c.get(bVar) == null) {
            this.f2377c.put(bVar, new HashSet<>());
        }
        this.f2377c.get(bVar).add(bVar2);
    }

    void a(ah.b bVar, androidx.core.c.b bVar2) {
        HashSet<androidx.core.c.b> hashSet = this.f2377c.get(bVar);
        if (hashSet != null && hashSet.remove(bVar2) && hashSet.isEmpty()) {
            this.f2377c.remove(bVar);
            bVar.a();
        }
    }

    void a(ah.b bVar) {
        HashSet<androidx.core.c.b> hashSetRemove = this.f2377c.remove(bVar);
        if (hashSetRemove != null) {
            Iterator<androidx.core.c.b> it = hashSetRemove.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
        }
    }

    @Override // androidx.fragment.app.ah
    void a(List<ah.b> list) {
        boolean z = !list.isEmpty() && list.get(list.size() - 1).b() == ah.b.a.REMOVE;
        ArrayList<a> arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        final ArrayList arrayList3 = new ArrayList(list);
        for (final ah.b bVar : list) {
            androidx.core.c.b bVar2 = new androidx.core.c.b();
            b(bVar, bVar2);
            arrayList.add(new a(bVar, bVar2));
            androidx.core.c.b bVar3 = new androidx.core.c.b();
            b(bVar, bVar3);
            arrayList2.add(new b(bVar, bVar3, z));
            bVar.a(new Runnable() { // from class: androidx.fragment.app.c.1
                @Override // java.lang.Runnable
                public void run() {
                    if (arrayList3.contains(bVar)) {
                        arrayList3.remove(bVar);
                        c.this.b(bVar);
                    }
                }
            });
            bVar.d().a(new b.a() { // from class: androidx.fragment.app.c.2
                @Override // androidx.core.c.b.a
                public void a() {
                    c.this.a(bVar);
                }
            });
        }
        b(arrayList2);
        for (a aVar : arrayList) {
            c(aVar.a(), aVar.b());
        }
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            b((ah.b) it.next());
        }
        arrayList3.clear();
    }

    private void c(final ah.b bVar, final androidx.core.c.b bVar2) {
        Animation bVar3;
        final ViewGroup viewGroupA = a();
        Context context = viewGroupA.getContext();
        e eVarC = bVar.c();
        final View view = eVarC.mView;
        g.a aVarA = g.a(context, eVarC, bVar.b() == ah.b.a.ADD);
        if (aVarA == null) {
            a(bVar, bVar2);
            return;
        }
        viewGroupA.startViewTransition(view);
        if (aVarA.f2436a != null) {
            if (bVar.b() == ah.b.a.ADD) {
                bVar3 = new g.c(aVarA.f2436a);
            } else {
                bVar3 = new g.b(aVarA.f2436a, viewGroupA, view);
            }
            Animation animation = bVar3;
            animation.setAnimationListener(new Animation.AnimationListener() { // from class: androidx.fragment.app.c.3
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation2) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation2) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation2) {
                    viewGroupA.post(new Runnable() { // from class: androidx.fragment.app.c.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            viewGroupA.endViewTransition(view);
                            c.this.a(bVar, bVar2);
                        }
                    });
                }
            });
            view.startAnimation(animation);
        } else {
            aVarA.f2437b.addListener(new AnimatorListenerAdapter() { // from class: androidx.fragment.app.c.4
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    viewGroupA.endViewTransition(view);
                    c.this.a(bVar, bVar2);
                }
            });
            aVarA.f2437b.setTarget(view);
            aVarA.f2437b.start();
        }
        bVar2.a(new b.a() { // from class: androidx.fragment.app.c.5
            @Override // androidx.core.c.b.a
            public void a() {
                view.clearAnimation();
            }
        });
    }

    private void b(List<b> list) {
        ac acVar = null;
        for (b bVar : list) {
            ac acVarE = bVar.e();
            if (acVar == null) {
                acVar = acVarE;
            } else if (acVarE != null && acVar != acVarE) {
                throw new IllegalArgumentException("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + bVar.a().c() + " returned Transition " + bVar.c() + " which uses a different Transition  type than other Fragments.");
            }
        }
        if (acVar == null) {
            for (b bVar2 : list) {
                a(bVar2.a(), bVar2.b());
            }
            return;
        }
        Object objA = null;
        Object objA2 = null;
        for (b bVar3 : list) {
            Object objC = bVar3.c();
            if (objC == null) {
                a(bVar3.a(), bVar3.b());
            } else if (bVar3.d()) {
                objA = acVar.a(objA, objC, (Object) null);
            } else {
                objA2 = acVar.a(objA2, objC, (Object) null);
            }
        }
        Object objB = acVar.b(objA, objA2, (Object) null);
        for (final b bVar4 : list) {
            if (bVar4.c() != null) {
                acVar.a(bVar4.a().c(), objB, bVar4.b(), new Runnable() { // from class: androidx.fragment.app.c.6
                    @Override // java.lang.Runnable
                    public void run() {
                        c.this.a(bVar4.a(), bVar4.b());
                    }
                });
            }
        }
        acVar.a(a(), objB);
    }

    void b(ah.b bVar) {
        View view = bVar.c().mView;
        if (bVar.b() == ah.b.a.ADD) {
            view.setVisibility(0);
        } else {
            a().removeView(view);
        }
    }

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ah.b f2396a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final androidx.core.c.b f2397b;

        a(ah.b bVar, androidx.core.c.b bVar2) {
            this.f2396a = bVar;
            this.f2397b = bVar2;
        }

        ah.b a() {
            return this.f2396a;
        }

        androidx.core.c.b b() {
            return this.f2397b;
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ah.b f2398a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final androidx.core.c.b f2399b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Object f2400c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f2401d;

        b(ah.b bVar, androidx.core.c.b bVar2, boolean z) {
            Object exitTransition;
            Object enterTransition;
            boolean allowReturnTransitionOverlap;
            this.f2398a = bVar;
            this.f2399b = bVar2;
            if (bVar.b() != ah.b.a.ADD) {
                if (z) {
                    exitTransition = bVar.c().getReturnTransition();
                } else {
                    exitTransition = bVar.c().getExitTransition();
                }
                this.f2400c = exitTransition;
                this.f2401d = true;
                return;
            }
            if (z) {
                enterTransition = bVar.c().getReenterTransition();
            } else {
                enterTransition = bVar.c().getEnterTransition();
            }
            this.f2400c = enterTransition;
            if (z) {
                allowReturnTransitionOverlap = bVar.c().getAllowEnterTransitionOverlap();
            } else {
                allowReturnTransitionOverlap = bVar.c().getAllowReturnTransitionOverlap();
            }
            this.f2401d = allowReturnTransitionOverlap;
        }

        ah.b a() {
            return this.f2398a;
        }

        androidx.core.c.b b() {
            return this.f2399b;
        }

        Object c() {
            return this.f2400c;
        }

        boolean d() {
            return this.f2401d;
        }

        ac e() {
            if (this.f2400c == null) {
                return null;
            }
            if (aa.f2298a != null && aa.f2298a.a(this.f2400c)) {
                return aa.f2298a;
            }
            if (aa.f2299b != null && aa.f2299b.a(this.f2400c)) {
                return aa.f2299b;
            }
            throw new IllegalArgumentException("Transition " + this.f2400c + " for fragment " + this.f2398a.c() + " is not a valid framework Transition or AndroidX Transition");
        }
    }
}
