package com.google.android.material.a;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;

/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f8250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f8251b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TimeInterpolator f8252c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f8253d;
    private int e;

    public i(long j, long j2) {
        this.f8250a = 0L;
        this.f8251b = 300L;
        this.f8252c = null;
        this.f8253d = 0;
        this.e = 1;
        this.f8250a = j;
        this.f8251b = j2;
    }

    public i(long j, long j2, TimeInterpolator timeInterpolator) {
        this.f8250a = 0L;
        this.f8251b = 300L;
        this.f8252c = null;
        this.f8253d = 0;
        this.e = 1;
        this.f8250a = j;
        this.f8251b = j2;
        this.f8252c = timeInterpolator;
    }

    public void a(Animator animator) {
        animator.setStartDelay(a());
        animator.setDuration(b());
        animator.setInterpolator(c());
        if (animator instanceof ValueAnimator) {
            ValueAnimator valueAnimator = (ValueAnimator) animator;
            valueAnimator.setRepeatCount(d());
            valueAnimator.setRepeatMode(e());
        }
    }

    public long a() {
        return this.f8250a;
    }

    public long b() {
        return this.f8251b;
    }

    public TimeInterpolator c() {
        TimeInterpolator timeInterpolator = this.f8252c;
        return timeInterpolator != null ? timeInterpolator : a.f8237b;
    }

    public int d() {
        return this.f8253d;
    }

    public int e() {
        return this.e;
    }

    static i a(ValueAnimator valueAnimator) {
        i iVar = new i(valueAnimator.getStartDelay(), valueAnimator.getDuration(), b(valueAnimator));
        iVar.f8253d = valueAnimator.getRepeatCount();
        iVar.e = valueAnimator.getRepeatMode();
        return iVar;
    }

    private static TimeInterpolator b(ValueAnimator valueAnimator) {
        TimeInterpolator interpolator = valueAnimator.getInterpolator();
        if ((interpolator instanceof AccelerateDecelerateInterpolator) || interpolator == null) {
            return a.f8237b;
        }
        if (interpolator instanceof AccelerateInterpolator) {
            return a.f8238c;
        }
        return interpolator instanceof DecelerateInterpolator ? a.f8239d : interpolator;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        if (a() == iVar.a() && b() == iVar.b() && d() == iVar.d() && e() == iVar.e()) {
            return c().getClass().equals(iVar.c().getClass());
        }
        return false;
    }

    public int hashCode() {
        return (((((((((int) (a() ^ (a() >>> 32))) * 31) + ((int) (b() ^ (b() >>> 32)))) * 31) + c().getClass().hashCode()) * 31) + d()) * 31) + e();
    }

    public String toString() {
        return '\n' + getClass().getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " delay: " + a() + " duration: " + b() + " interpolator: " + c().getClass() + " repeatCount: " + d() + " repeatMode: " + e() + "}\n";
    }
}
