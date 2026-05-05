package com.google.android.material.q;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import com.google.android.material.a;

/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f8695a = new i(0.5f);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    d f8696b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    d f8697c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    d f8698d;
    d e;
    c f;
    c g;
    c h;
    c i;
    f j;
    f k;
    f l;
    f m;

    public interface b {
        c a(c cVar);
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private d f8699a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private d f8700b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private d f8701c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private d f8702d;
        private c e;
        private c f;
        private c g;
        private c h;
        private f i;
        private f j;
        private f k;
        private f l;

        public a() {
            this.f8699a = h.a();
            this.f8700b = h.a();
            this.f8701c = h.a();
            this.f8702d = h.a();
            this.e = new com.google.android.material.q.a(0.0f);
            this.f = new com.google.android.material.q.a(0.0f);
            this.g = new com.google.android.material.q.a(0.0f);
            this.h = new com.google.android.material.q.a(0.0f);
            this.i = h.b();
            this.j = h.b();
            this.k = h.b();
            this.l = h.b();
        }

        public a(k kVar) {
            this.f8699a = h.a();
            this.f8700b = h.a();
            this.f8701c = h.a();
            this.f8702d = h.a();
            this.e = new com.google.android.material.q.a(0.0f);
            this.f = new com.google.android.material.q.a(0.0f);
            this.g = new com.google.android.material.q.a(0.0f);
            this.h = new com.google.android.material.q.a(0.0f);
            this.i = h.b();
            this.j = h.b();
            this.k = h.b();
            this.l = h.b();
            this.f8699a = kVar.f8696b;
            this.f8700b = kVar.f8697c;
            this.f8701c = kVar.f8698d;
            this.f8702d = kVar.e;
            this.e = kVar.f;
            this.f = kVar.g;
            this.g = kVar.h;
            this.h = kVar.i;
            this.i = kVar.j;
            this.j = kVar.k;
            this.k = kVar.l;
            this.l = kVar.m;
        }

        public a a(float f) {
            return b(f).c(f).d(f).e(f);
        }

        public a b(float f) {
            this.e = new com.google.android.material.q.a(f);
            return this;
        }

        public a a(c cVar) {
            this.e = cVar;
            return this;
        }

        public a c(float f) {
            this.f = new com.google.android.material.q.a(f);
            return this;
        }

        public a b(c cVar) {
            this.f = cVar;
            return this;
        }

        public a d(float f) {
            this.g = new com.google.android.material.q.a(f);
            return this;
        }

        public a c(c cVar) {
            this.g = cVar;
            return this;
        }

        public a e(float f) {
            this.h = new com.google.android.material.q.a(f);
            return this;
        }

        public a d(c cVar) {
            this.h = cVar;
            return this;
        }

        public a a(int i, c cVar) {
            return a(h.a(i)).a(cVar);
        }

        public a a(d dVar) {
            this.f8699a = dVar;
            float fE = e(dVar);
            if (fE != -1.0f) {
                b(fE);
            }
            return this;
        }

        public a b(int i, c cVar) {
            return b(h.a(i)).b(cVar);
        }

        public a b(d dVar) {
            this.f8700b = dVar;
            float fE = e(dVar);
            if (fE != -1.0f) {
                c(fE);
            }
            return this;
        }

        public a c(int i, c cVar) {
            return c(h.a(i)).c(cVar);
        }

        public a c(d dVar) {
            this.f8701c = dVar;
            float fE = e(dVar);
            if (fE != -1.0f) {
                d(fE);
            }
            return this;
        }

        public a d(int i, c cVar) {
            return d(h.a(i)).d(cVar);
        }

        public a d(d dVar) {
            this.f8702d = dVar;
            float fE = e(dVar);
            if (fE != -1.0f) {
                e(fE);
            }
            return this;
        }

        public a a(f fVar) {
            this.i = fVar;
            return this;
        }

        private static float e(d dVar) {
            if (dVar instanceof j) {
                return ((j) dVar).f8694a;
            }
            if (dVar instanceof e) {
                return ((e) dVar).f8681a;
            }
            return -1.0f;
        }

        public k a() {
            return new k(this);
        }
    }

    public static a a() {
        return new a();
    }

    public static a a(Context context, AttributeSet attributeSet, int i, int i2) {
        return a(context, attributeSet, i, i2, 0);
    }

    public static a a(Context context, AttributeSet attributeSet, int i, int i2, int i3) {
        return a(context, attributeSet, i, i2, new com.google.android.material.q.a(i3));
    }

    public static a a(Context context, AttributeSet attributeSet, int i, int i2, c cVar) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.l.di, i, i2);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(a.l.dj, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(a.l.dk, 0);
        typedArrayObtainStyledAttributes.recycle();
        return a(context, resourceId, resourceId2, cVar);
    }

    public static a a(Context context, int i, int i2) {
        return a(context, i, i2, 0);
    }

    private static a a(Context context, int i, int i2, int i3) {
        return a(context, i, i2, new com.google.android.material.q.a(i3));
    }

    private static a a(Context context, int i, int i2, c cVar) {
        if (i2 != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i);
            i = i2;
            context = contextThemeWrapper;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, a.l.dF);
        try {
            int i3 = typedArrayObtainStyledAttributes.getInt(a.l.dG, 0);
            int i4 = typedArrayObtainStyledAttributes.getInt(a.l.dJ, i3);
            int i5 = typedArrayObtainStyledAttributes.getInt(a.l.dK, i3);
            int i6 = typedArrayObtainStyledAttributes.getInt(a.l.dI, i3);
            int i7 = typedArrayObtainStyledAttributes.getInt(a.l.dH, i3);
            c cVarA = a(typedArrayObtainStyledAttributes, a.l.dL, cVar);
            c cVarA2 = a(typedArrayObtainStyledAttributes, a.l.dO, cVarA);
            c cVarA3 = a(typedArrayObtainStyledAttributes, a.l.dP, cVarA);
            c cVarA4 = a(typedArrayObtainStyledAttributes, a.l.dN, cVarA);
            return new a().a(i4, cVarA2).b(i5, cVarA3).c(i6, cVarA4).d(i7, a(typedArrayObtainStyledAttributes, a.l.dM, cVarA));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private static c a(TypedArray typedArray, int i, c cVar) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i);
        if (typedValuePeekValue == null) {
            return cVar;
        }
        if (typedValuePeekValue.type == 5) {
            return new com.google.android.material.q.a(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
        }
        return typedValuePeekValue.type == 6 ? new i(typedValuePeekValue.getFraction(1.0f, 1.0f)) : cVar;
    }

    private k(a aVar) {
        this.f8696b = aVar.f8699a;
        this.f8697c = aVar.f8700b;
        this.f8698d = aVar.f8701c;
        this.e = aVar.f8702d;
        this.f = aVar.e;
        this.g = aVar.f;
        this.h = aVar.g;
        this.i = aVar.h;
        this.j = aVar.i;
        this.k = aVar.j;
        this.l = aVar.k;
        this.m = aVar.l;
    }

    public k() {
        this.f8696b = h.a();
        this.f8697c = h.a();
        this.f8698d = h.a();
        this.e = h.a();
        this.f = new com.google.android.material.q.a(0.0f);
        this.g = new com.google.android.material.q.a(0.0f);
        this.h = new com.google.android.material.q.a(0.0f);
        this.i = new com.google.android.material.q.a(0.0f);
        this.j = h.b();
        this.k = h.b();
        this.l = h.b();
        this.m = h.b();
    }

    public d b() {
        return this.f8696b;
    }

    public d c() {
        return this.f8697c;
    }

    public d d() {
        return this.f8698d;
    }

    public d e() {
        return this.e;
    }

    public c f() {
        return this.f;
    }

    public c g() {
        return this.g;
    }

    public c h() {
        return this.h;
    }

    public c i() {
        return this.i;
    }

    public f j() {
        return this.m;
    }

    public f k() {
        return this.j;
    }

    public f l() {
        return this.k;
    }

    public f m() {
        return this.l;
    }

    public a n() {
        return new a(this);
    }

    public k a(float f) {
        return n().a(f).a();
    }

    public k a(b bVar) {
        return n().a(bVar.a(f())).b(bVar.a(g())).d(bVar.a(i())).c(bVar.a(h())).a();
    }

    public boolean a(RectF rectF) {
        boolean z = this.m.getClass().equals(f.class) && this.k.getClass().equals(f.class) && this.j.getClass().equals(f.class) && this.l.getClass().equals(f.class);
        float fA = this.f.a(rectF);
        return z && ((this.g.a(rectF) > fA ? 1 : (this.g.a(rectF) == fA ? 0 : -1)) == 0 && (this.i.a(rectF) > fA ? 1 : (this.i.a(rectF) == fA ? 0 : -1)) == 0 && (this.h.a(rectF) > fA ? 1 : (this.h.a(rectF) == fA ? 0 : -1)) == 0) && ((this.f8697c instanceof j) && (this.f8696b instanceof j) && (this.f8698d instanceof j) && (this.e instanceof j));
    }
}
