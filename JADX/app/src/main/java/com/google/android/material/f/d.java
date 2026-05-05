package com.google.android.material.f;

import android.animation.TypeEvaluator;
import android.graphics.drawable.Drawable;
import android.util.Property;
import com.google.android.material.f.c;

/* JADX INFO: loaded from: classes.dex */
public interface d extends c.a {
    void a();

    void b();

    int getCircularRevealScrimColor();

    C0183d getRevealInfo();

    void setCircularRevealOverlayDrawable(Drawable drawable);

    void setCircularRevealScrimColor(int i);

    void setRevealInfo(C0183d c0183d);

    /* JADX INFO: renamed from: com.google.android.material.f.d$d, reason: collision with other inner class name */
    public static class C0183d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f8529a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f8530b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f8531c;

        private C0183d() {
        }

        public C0183d(float f, float f2, float f3) {
            this.f8529a = f;
            this.f8530b = f2;
            this.f8531c = f3;
        }

        public C0183d(C0183d c0183d) {
            this(c0183d.f8529a, c0183d.f8530b, c0183d.f8531c);
        }

        public void a(float f, float f2, float f3) {
            this.f8529a = f;
            this.f8530b = f2;
            this.f8531c = f3;
        }

        public void a(C0183d c0183d) {
            a(c0183d.f8529a, c0183d.f8530b, c0183d.f8531c);
        }

        public boolean a() {
            return this.f8531c == Float.MAX_VALUE;
        }
    }

    public static class b extends Property<d, C0183d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Property<d, C0183d> f8527a = new b("circularReveal");

        private b(String str) {
            super(C0183d.class, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C0183d get(d dVar) {
            return dVar.getRevealInfo();
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void set(d dVar, C0183d c0183d) {
            dVar.setRevealInfo(c0183d);
        }
    }

    public static class a implements TypeEvaluator<C0183d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final TypeEvaluator<C0183d> f8525a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final C0183d f8526b = new C0183d();

        @Override // android.animation.TypeEvaluator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C0183d evaluate(float f, C0183d c0183d, C0183d c0183d2) {
            this.f8526b.a(com.google.android.material.l.a.a(c0183d.f8529a, c0183d2.f8529a, f), com.google.android.material.l.a.a(c0183d.f8530b, c0183d2.f8530b, f), com.google.android.material.l.a.a(c0183d.f8531c, c0183d2.f8531c, f));
            return this.f8526b;
        }
    }

    public static class c extends Property<d, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Property<d, Integer> f8528a = new c("circularRevealScrimColor");

        private c(String str) {
            super(Integer.class, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer get(d dVar) {
            return Integer.valueOf(dVar.getCircularRevealScrimColor());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void set(d dVar, Integer num) {
            dVar.setCircularRevealScrimColor(num.intValue());
        }
    }
}
