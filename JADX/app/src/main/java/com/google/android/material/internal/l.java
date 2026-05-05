package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewParent;
import androidx.core.g.ad;
import androidx.core.g.r;
import androidx.core.g.v;
import com.google.android.material.a;

/* JADX INFO: loaded from: classes.dex */
public class l {

    public interface a {
        ad a(View view, ad adVar, b bVar);
    }

    public static PorterDuff.Mode a(int i, PorterDuff.Mode mode) {
        if (i == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    public static boolean a(View view) {
        return v.g(view) == 1;
    }

    public static float a(Context context, int i) {
        return TypedValue.applyDimension(1, i, context.getResources().getDisplayMetrics());
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f8638a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f8639b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f8640c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f8641d;

        public b(int i, int i2, int i3, int i4) {
            this.f8638a = i;
            this.f8639b = i2;
            this.f8640c = i3;
            this.f8641d = i4;
        }

        public b(b bVar) {
            this.f8638a = bVar.f8638a;
            this.f8639b = bVar.f8639b;
            this.f8640c = bVar.f8640c;
            this.f8641d = bVar.f8641d;
        }

        public void a(View view) {
            v.a(view, this.f8638a, this.f8639b, this.f8640c, this.f8641d);
        }
    }

    public static void a(View view, AttributeSet attributeSet, int i, int i2, final a aVar) {
        TypedArray typedArrayObtainStyledAttributes = view.getContext().obtainStyledAttributes(attributeSet, a.l.cb, i, i2);
        final boolean z = typedArrayObtainStyledAttributes.getBoolean(a.l.cc, false);
        final boolean z2 = typedArrayObtainStyledAttributes.getBoolean(a.l.cd, false);
        final boolean z3 = typedArrayObtainStyledAttributes.getBoolean(a.l.ce, false);
        typedArrayObtainStyledAttributes.recycle();
        a(view, new a() { // from class: com.google.android.material.internal.l.1
            @Override // com.google.android.material.internal.l.a
            public ad a(View view2, ad adVar, b bVar) {
                if (z) {
                    bVar.f8641d += adVar.d();
                }
                boolean zA = l.a(view2);
                if (z2) {
                    if (zA) {
                        bVar.f8640c += adVar.a();
                    } else {
                        bVar.f8638a += adVar.a();
                    }
                }
                if (z3) {
                    if (zA) {
                        bVar.f8638a += adVar.c();
                    } else {
                        bVar.f8640c += adVar.c();
                    }
                }
                bVar.a(view2);
                a aVar2 = aVar;
                return aVar2 != null ? aVar2.a(view2, adVar, bVar) : adVar;
            }
        });
    }

    public static void a(View view, final a aVar) {
        final b bVar = new b(v.i(view), view.getPaddingTop(), v.j(view), view.getPaddingBottom());
        v.a(view, new r() { // from class: com.google.android.material.internal.l.2
            @Override // androidx.core.g.r
            public ad a(View view2, ad adVar) {
                return aVar.a(view2, adVar, new b(bVar));
            }
        });
        b(view);
    }

    public static void b(View view) {
        if (v.C(view)) {
            v.q(view);
        } else {
            view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.google.android.material.internal.l.3
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View view2) {
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View view2) {
                    view2.removeOnAttachStateChangeListener(this);
                    v.q(view2);
                }
            });
        }
    }

    public static float c(View view) {
        float fN = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            fN += v.n((View) parent);
        }
        return fN;
    }
}
