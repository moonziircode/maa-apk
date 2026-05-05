package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import androidx.appcompat.a;
import androidx.appcompat.widget.ah;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final PorterDuff.Mode f701a = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static i f702b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ah f703c;

    public static synchronized void a() {
        if (f702b == null) {
            i iVar = new i();
            f702b = iVar;
            iVar.f703c = ah.a();
            f702b.f703c.a(new ah.e() { // from class: androidx.appcompat.widget.i.1

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                private final int[] f704a = {a.e.S, a.e.Q, a.e.f154a};

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                private final int[] f705b = {a.e.o, a.e.B, a.e.t, a.e.p, a.e.q, a.e.s, a.e.r};

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                private final int[] f706c = {a.e.P, a.e.R, a.e.k, a.e.I, a.e.J, a.e.L, a.e.N, a.e.K, a.e.M, a.e.O};

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                private final int[] f707d = {a.e.w, a.e.i, a.e.v};
                private final int[] e = {a.e.H, a.e.T};
                private final int[] f = {a.e.f156c, a.e.g, a.e.f157d, a.e.h};

                private ColorStateList a(Context context) {
                    return b(context, an.a(context, a.C0008a.t));
                }

                private ColorStateList b(Context context) {
                    return b(context, 0);
                }

                private ColorStateList c(Context context) {
                    return b(context, an.a(context, a.C0008a.s));
                }

                private ColorStateList b(Context context, int i) {
                    int iA = an.a(context, a.C0008a.v);
                    return new ColorStateList(new int[][]{an.f629a, an.f632d, an.f630b, an.h}, new int[]{an.c(context, a.C0008a.t), androidx.core.graphics.a.a(iA, i), androidx.core.graphics.a.a(iA, i), i});
                }

                private ColorStateList d(Context context) {
                    int[][] iArr = new int[3][];
                    int[] iArr2 = new int[3];
                    ColorStateList colorStateListB = an.b(context, a.C0008a.y);
                    if (colorStateListB != null && colorStateListB.isStateful()) {
                        iArr[0] = an.f629a;
                        iArr2[0] = colorStateListB.getColorForState(iArr[0], 0);
                        iArr[1] = an.e;
                        iArr2[1] = an.a(context, a.C0008a.u);
                        iArr[2] = an.h;
                        iArr2[2] = colorStateListB.getDefaultColor();
                    } else {
                        iArr[0] = an.f629a;
                        iArr2[0] = an.c(context, a.C0008a.y);
                        iArr[1] = an.e;
                        iArr2[1] = an.a(context, a.C0008a.u);
                        iArr[2] = an.h;
                        iArr2[2] = an.a(context, a.C0008a.y);
                    }
                    return new ColorStateList(iArr, iArr2);
                }

                @Override // androidx.appcompat.widget.ah.e
                public Drawable a(ah ahVar, Context context, int i) {
                    if (i == a.e.j) {
                        return new LayerDrawable(new Drawable[]{ahVar.a(context, a.e.i), ahVar.a(context, a.e.k)});
                    }
                    return null;
                }

                private void a(Drawable drawable, int i, PorterDuff.Mode mode) {
                    if (z.c(drawable)) {
                        drawable = drawable.mutate();
                    }
                    if (mode == null) {
                        mode = i.f701a;
                    }
                    drawable.setColorFilter(i.a(i, mode));
                }

                @Override // androidx.appcompat.widget.ah.e
                public boolean a(Context context, int i, Drawable drawable) {
                    if (i == a.e.C) {
                        LayerDrawable layerDrawable = (LayerDrawable) drawable;
                        a(layerDrawable.findDrawableByLayerId(R.id.background), an.a(context, a.C0008a.w), i.f701a);
                        a(layerDrawable.findDrawableByLayerId(R.id.secondaryProgress), an.a(context, a.C0008a.w), i.f701a);
                        a(layerDrawable.findDrawableByLayerId(R.id.progress), an.a(context, a.C0008a.u), i.f701a);
                        return true;
                    }
                    if (i != a.e.y && i != a.e.x && i != a.e.z) {
                        return false;
                    }
                    LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                    a(layerDrawable2.findDrawableByLayerId(R.id.background), an.c(context, a.C0008a.w), i.f701a);
                    a(layerDrawable2.findDrawableByLayerId(R.id.secondaryProgress), an.a(context, a.C0008a.u), i.f701a);
                    a(layerDrawable2.findDrawableByLayerId(R.id.progress), an.a(context, a.C0008a.u), i.f701a);
                    return true;
                }

                private boolean a(int[] iArr, int i) {
                    for (int i2 : iArr) {
                        if (i2 == i) {
                            return true;
                        }
                    }
                    return false;
                }

                @Override // androidx.appcompat.widget.ah.e
                public ColorStateList a(Context context, int i) {
                    if (i == a.e.m) {
                        return androidx.appcompat.a.a.a.a(context, a.c.e);
                    }
                    if (i == a.e.G) {
                        return androidx.appcompat.a.a.a.a(context, a.c.h);
                    }
                    if (i == a.e.F) {
                        return d(context);
                    }
                    if (i == a.e.f) {
                        return a(context);
                    }
                    if (i == a.e.f155b) {
                        return b(context);
                    }
                    if (i == a.e.e) {
                        return c(context);
                    }
                    if (i == a.e.D || i == a.e.E) {
                        return androidx.appcompat.a.a.a.a(context, a.c.g);
                    }
                    if (a(this.f705b, i)) {
                        return an.b(context, a.C0008a.w);
                    }
                    if (a(this.e, i)) {
                        return androidx.appcompat.a.a.a.a(context, a.c.f149d);
                    }
                    if (a(this.f, i)) {
                        return androidx.appcompat.a.a.a.a(context, a.c.f148c);
                    }
                    if (i == a.e.A) {
                        return androidx.appcompat.a.a.a.a(context, a.c.f);
                    }
                    return null;
                }

                /* JADX WARN: Removed duplicated region for block: B:21:0x0046  */
                /* JADX WARN: Removed duplicated region for block: B:28:0x0061 A[RETURN] */
                @Override // androidx.appcompat.widget.ah.e
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public boolean b(android.content.Context r7, int r8, android.graphics.drawable.Drawable r9) {
                    /*
                        r6 = this;
                        android.graphics.PorterDuff$Mode r0 = androidx.appcompat.widget.i.c()
                        int[] r1 = r6.f704a
                        boolean r1 = r6.a(r1, r8)
                        r2 = 16842801(0x1010031, float:2.3693695E-38)
                        r3 = -1
                        r4 = 0
                        r5 = 1
                        if (r1 == 0) goto L17
                        int r2 = androidx.appcompat.a.C0008a.w
                    L14:
                        r8 = -1
                    L15:
                        r1 = 1
                        goto L44
                    L17:
                        int[] r1 = r6.f706c
                        boolean r1 = r6.a(r1, r8)
                        if (r1 == 0) goto L22
                        int r2 = androidx.appcompat.a.C0008a.u
                        goto L14
                    L22:
                        int[] r1 = r6.f707d
                        boolean r1 = r6.a(r1, r8)
                        if (r1 == 0) goto L2d
                        android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.MULTIPLY
                        goto L14
                    L2d:
                        int r1 = androidx.appcompat.a.e.u
                        if (r8 != r1) goto L3c
                        r2 = 16842800(0x1010030, float:2.3693693E-38)
                        r8 = 1109603123(0x42233333, float:40.8)
                        int r8 = java.lang.Math.round(r8)
                        goto L15
                    L3c:
                        int r1 = androidx.appcompat.a.e.l
                        if (r8 != r1) goto L41
                        goto L14
                    L41:
                        r8 = -1
                        r1 = 0
                        r2 = 0
                    L44:
                        if (r1 == 0) goto L61
                        boolean r1 = androidx.appcompat.widget.z.c(r9)
                        if (r1 == 0) goto L50
                        android.graphics.drawable.Drawable r9 = r9.mutate()
                    L50:
                        int r7 = androidx.appcompat.widget.an.a(r7, r2)
                        android.graphics.PorterDuffColorFilter r7 = androidx.appcompat.widget.i.a(r7, r0)
                        r9.setColorFilter(r7)
                        if (r8 == r3) goto L60
                        r9.setAlpha(r8)
                    L60:
                        return r5
                    L61:
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.i.AnonymousClass1.b(android.content.Context, int, android.graphics.drawable.Drawable):boolean");
                }

                @Override // androidx.appcompat.widget.ah.e
                public PorterDuff.Mode a(int i) {
                    if (i == a.e.F) {
                        return PorterDuff.Mode.MULTIPLY;
                    }
                    return null;
                }
            });
        }
    }

    public static synchronized i b() {
        if (f702b == null) {
            a();
        }
        return f702b;
    }

    public synchronized Drawable a(Context context, int i) {
        return this.f703c.a(context, i);
    }

    synchronized Drawable a(Context context, int i, boolean z) {
        return this.f703c.a(context, i, z);
    }

    public synchronized void a(Context context) {
        this.f703c.a(context);
    }

    synchronized ColorStateList b(Context context, int i) {
        return this.f703c.b(context, i);
    }

    static void a(Drawable drawable, aq aqVar, int[] iArr) {
        ah.a(drawable, aqVar, iArr);
    }

    public static synchronized PorterDuffColorFilter a(int i, PorterDuff.Mode mode) {
        return ah.a(i, mode);
    }
}
