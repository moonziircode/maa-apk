package com.google.android.material.internal;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.util.StateSet;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<a> f8613b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f8614c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ValueAnimator f8612a = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Animator.AnimatorListener f8615d = new AnimatorListenerAdapter() { // from class: com.google.android.material.internal.g.1
        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (g.this.f8612a == animator) {
                g.this.f8612a = null;
            }
        }
    };

    public void a(int[] iArr, ValueAnimator valueAnimator) {
        a aVar = new a(iArr, valueAnimator);
        valueAnimator.addListener(this.f8615d);
        this.f8613b.add(aVar);
    }

    public void a(int[] iArr) {
        a aVar;
        int size = this.f8613b.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                aVar = null;
                break;
            }
            aVar = this.f8613b.get(i);
            if (StateSet.stateSetMatches(aVar.f8617a, iArr)) {
                break;
            } else {
                i++;
            }
        }
        a aVar2 = this.f8614c;
        if (aVar == aVar2) {
            return;
        }
        if (aVar2 != null) {
            b();
        }
        this.f8614c = aVar;
        if (aVar != null) {
            a(aVar);
        }
    }

    private void a(a aVar) {
        ValueAnimator valueAnimator = aVar.f8618b;
        this.f8612a = valueAnimator;
        valueAnimator.start();
    }

    private void b() {
        ValueAnimator valueAnimator = this.f8612a;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f8612a = null;
        }
    }

    public void a() {
        ValueAnimator valueAnimator = this.f8612a;
        if (valueAnimator != null) {
            valueAnimator.end();
            this.f8612a = null;
        }
    }

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int[] f8617a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final ValueAnimator f8618b;

        a(int[] iArr, ValueAnimator valueAnimator) {
            this.f8617a = iArr;
            this.f8618b = valueAnimator;
        }
    }
}
