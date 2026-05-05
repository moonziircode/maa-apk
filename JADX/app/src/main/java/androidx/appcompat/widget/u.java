package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.LocaleList;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.appcompat.a;
import androidx.core.content.b.f;
import java.lang.ref.WeakReference;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextView f752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private aq f753b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private aq f754c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private aq f755d;
    private aq e;
    private aq f;
    private aq g;
    private aq h;
    private final v i;
    private int j = 0;
    private int k = -1;
    private Typeface l;
    private boolean m;

    u(TextView textView) {
        this.f752a = textView;
        this.i = new v(textView);
    }

    void a(AttributeSet attributeSet, int i) {
        ColorStateList colorStateListE;
        String strD;
        boolean zA;
        boolean z;
        ColorStateList colorStateListE2;
        String strD2;
        ColorStateList colorStateListE3;
        boolean z2;
        int i2;
        Context context = this.f752a.getContext();
        i iVarB = i.b();
        as asVarA = as.a(context, attributeSet, a.j.aa, i, 0);
        TextView textView = this.f752a;
        androidx.core.g.v.a(textView, textView.getContext(), a.j.aa, attributeSet, asVarA.a(), i, 0);
        int iG = asVarA.g(a.j.ab, -1);
        if (asVarA.g(a.j.ae)) {
            this.f753b = a(context, iVarB, asVarA.g(a.j.ae, 0));
        }
        if (asVarA.g(a.j.ac)) {
            this.f754c = a(context, iVarB, asVarA.g(a.j.ac, 0));
        }
        if (asVarA.g(a.j.af)) {
            this.f755d = a(context, iVarB, asVarA.g(a.j.af, 0));
        }
        if (asVarA.g(a.j.ad)) {
            this.e = a(context, iVarB, asVarA.g(a.j.ad, 0));
        }
        if (Build.VERSION.SDK_INT >= 17) {
            if (asVarA.g(a.j.ag)) {
                this.f = a(context, iVarB, asVarA.g(a.j.ag, 0));
            }
            if (asVarA.g(a.j.ah)) {
                this.g = a(context, iVarB, asVarA.g(a.j.ah, 0));
            }
        }
        asVarA.b();
        boolean z3 = this.f752a.getTransformationMethod() instanceof PasswordTransformationMethod;
        if (iG != -1) {
            as asVarA2 = as.a(context, iG, a.j.cX);
            if (z3 || !asVarA2.g(a.j.di)) {
                zA = false;
                z = false;
            } else {
                zA = asVarA2.a(a.j.di, false);
                z = true;
            }
            a(context, asVarA2);
            if (Build.VERSION.SDK_INT < 23) {
                colorStateListE3 = asVarA2.g(a.j.db) ? asVarA2.e(a.j.db) : null;
                colorStateListE = asVarA2.g(a.j.dc) ? asVarA2.e(a.j.dc) : null;
                colorStateListE2 = asVarA2.g(a.j.dd) ? asVarA2.e(a.j.dd) : null;
            } else {
                colorStateListE = null;
                colorStateListE2 = null;
                colorStateListE3 = null;
            }
            strD2 = asVarA2.g(a.j.dj) ? asVarA2.d(a.j.dj) : null;
            strD = (Build.VERSION.SDK_INT < 26 || !asVarA2.g(a.j.dh)) ? null : asVarA2.d(a.j.dh);
            asVarA2.b();
        } else {
            colorStateListE = null;
            strD = null;
            zA = false;
            z = false;
            colorStateListE2 = null;
            strD2 = null;
            colorStateListE3 = null;
        }
        as asVarA3 = as.a(context, attributeSet, a.j.cX, i, 0);
        if (z3 || !asVarA3.g(a.j.di)) {
            z2 = z;
        } else {
            zA = asVarA3.a(a.j.di, false);
            z2 = true;
        }
        if (Build.VERSION.SDK_INT < 23) {
            if (asVarA3.g(a.j.db)) {
                colorStateListE3 = asVarA3.e(a.j.db);
            }
            if (asVarA3.g(a.j.dc)) {
                colorStateListE = asVarA3.e(a.j.dc);
            }
            if (asVarA3.g(a.j.dd)) {
                colorStateListE2 = asVarA3.e(a.j.dd);
            }
        }
        if (asVarA3.g(a.j.dj)) {
            strD2 = asVarA3.d(a.j.dj);
        }
        if (Build.VERSION.SDK_INT >= 26 && asVarA3.g(a.j.dh)) {
            strD = asVarA3.d(a.j.dh);
        }
        if (Build.VERSION.SDK_INT >= 28 && asVarA3.g(a.j.cY) && asVarA3.e(a.j.cY, -1) == 0) {
            this.f752a.setTextSize(0, 0.0f);
        }
        a(context, asVarA3);
        asVarA3.b();
        if (colorStateListE3 != null) {
            this.f752a.setTextColor(colorStateListE3);
        }
        if (colorStateListE != null) {
            this.f752a.setHintTextColor(colorStateListE);
        }
        if (colorStateListE2 != null) {
            this.f752a.setLinkTextColor(colorStateListE2);
        }
        if (!z3 && z2) {
            a(zA);
        }
        Typeface typeface = this.l;
        if (typeface != null) {
            if (this.k == -1) {
                this.f752a.setTypeface(typeface, this.j);
            } else {
                this.f752a.setTypeface(typeface);
            }
        }
        if (strD != null) {
            this.f752a.setFontVariationSettings(strD);
        }
        if (strD2 != null) {
            if (Build.VERSION.SDK_INT >= 24) {
                this.f752a.setTextLocales(LocaleList.forLanguageTags(strD2));
            } else if (Build.VERSION.SDK_INT >= 21) {
                this.f752a.setTextLocale(Locale.forLanguageTag(strD2.substring(0, strD2.indexOf(44))));
            }
        }
        this.i.a(attributeSet, i);
        if (androidx.core.widget.b.f2176d && this.i.a() != 0) {
            int[] iArrE = this.i.e();
            if (iArrE.length > 0) {
                if (this.f752a.getAutoSizeStepGranularity() != -1.0f) {
                    this.f752a.setAutoSizeTextTypeUniformWithConfiguration(this.i.c(), this.i.d(), this.i.b(), 0);
                } else {
                    this.f752a.setAutoSizeTextTypeUniformWithPresetSizes(iArrE, 0);
                }
            }
        }
        as asVarA4 = as.a(context, attributeSet, a.j.ai);
        int iG2 = asVarA4.g(a.j.aq, -1);
        Drawable drawableA = iG2 != -1 ? iVarB.a(context, iG2) : null;
        int iG3 = asVarA4.g(a.j.av, -1);
        Drawable drawableA2 = iG3 != -1 ? iVarB.a(context, iG3) : null;
        int iG4 = asVarA4.g(a.j.ar, -1);
        Drawable drawableA3 = iG4 != -1 ? iVarB.a(context, iG4) : null;
        int iG5 = asVarA4.g(a.j.ao, -1);
        Drawable drawableA4 = iG5 != -1 ? iVarB.a(context, iG5) : null;
        int iG6 = asVarA4.g(a.j.as, -1);
        Drawable drawableA5 = iG6 != -1 ? iVarB.a(context, iG6) : null;
        int iG7 = asVarA4.g(a.j.ap, -1);
        a(drawableA, drawableA2, drawableA3, drawableA4, drawableA5, iG7 != -1 ? iVarB.a(context, iG7) : null);
        if (asVarA4.g(a.j.at)) {
            androidx.core.widget.i.a(this.f752a, asVarA4.e(a.j.at));
        }
        if (asVarA4.g(a.j.au)) {
            i2 = -1;
            androidx.core.widget.i.a(this.f752a, z.a(asVarA4.a(a.j.au, -1), null));
        } else {
            i2 = -1;
        }
        int iE = asVarA4.e(a.j.aw, i2);
        int iE2 = asVarA4.e(a.j.ax, i2);
        int iE3 = asVarA4.e(a.j.ay, i2);
        asVarA4.b();
        if (iE != i2) {
            androidx.core.widget.i.b(this.f752a, iE);
        }
        if (iE2 != i2) {
            androidx.core.widget.i.c(this.f752a, iE2);
        }
        if (iE3 != i2) {
            androidx.core.widget.i.d(this.f752a, iE3);
        }
    }

    private void a(Context context, as asVar) {
        int i;
        String strD;
        this.j = asVar.a(a.j.da, this.j);
        if (Build.VERSION.SDK_INT >= 28) {
            int iA = asVar.a(a.j.df, -1);
            this.k = iA;
            if (iA != -1) {
                this.j = (this.j & 2) | 0;
            }
        }
        if (asVar.g(a.j.de) || asVar.g(a.j.dg)) {
            this.l = null;
            if (asVar.g(a.j.dg)) {
                i = a.j.dg;
            } else {
                i = a.j.de;
            }
            final int i2 = this.k;
            final int i3 = this.j;
            if (!context.isRestricted()) {
                final WeakReference weakReference = new WeakReference(this.f752a);
                try {
                    Typeface typefaceA = asVar.a(i, this.j, new f.a() { // from class: androidx.appcompat.widget.u.1
                        @Override // androidx.core.content.b.f.a
                        public void a(int i4) {
                        }

                        @Override // androidx.core.content.b.f.a
                        public void a(Typeface typeface) {
                            int i4;
                            if (Build.VERSION.SDK_INT >= 28 && (i4 = i2) != -1) {
                                typeface = Typeface.create(typeface, i4, (i3 & 2) != 0);
                            }
                            u.this.a(weakReference, typeface);
                        }
                    });
                    if (typefaceA != null) {
                        if (Build.VERSION.SDK_INT >= 28 && this.k != -1) {
                            this.l = Typeface.create(Typeface.create(typefaceA, 0), this.k, (this.j & 2) != 0);
                        } else {
                            this.l = typefaceA;
                        }
                    }
                    this.m = this.l == null;
                } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
                }
            }
            if (this.l != null || (strD = asVar.d(i)) == null) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 28 && this.k != -1) {
                this.l = Typeface.create(Typeface.create(strD, 0), this.k, (this.j & 2) != 0);
                return;
            } else {
                this.l = Typeface.create(strD, this.j);
                return;
            }
        }
        if (asVar.g(a.j.cZ)) {
            this.m = false;
            int iA2 = asVar.a(a.j.cZ, 1);
            if (iA2 == 1) {
                this.l = Typeface.SANS_SERIF;
            } else if (iA2 == 2) {
                this.l = Typeface.SERIF;
            } else {
                if (iA2 != 3) {
                    return;
                }
                this.l = Typeface.MONOSPACE;
            }
        }
    }

    void a(WeakReference<TextView> weakReference, Typeface typeface) {
        if (this.m) {
            this.l = typeface;
            TextView textView = weakReference.get();
            if (textView != null) {
                textView.setTypeface(typeface, this.j);
            }
        }
    }

    void a(Context context, int i) {
        String strD;
        ColorStateList colorStateListE;
        as asVarA = as.a(context, i, a.j.cX);
        if (asVarA.g(a.j.di)) {
            a(asVarA.a(a.j.di, false));
        }
        if (Build.VERSION.SDK_INT < 23 && asVarA.g(a.j.db) && (colorStateListE = asVarA.e(a.j.db)) != null) {
            this.f752a.setTextColor(colorStateListE);
        }
        if (asVarA.g(a.j.cY) && asVarA.e(a.j.cY, -1) == 0) {
            this.f752a.setTextSize(0, 0.0f);
        }
        a(context, asVarA);
        if (Build.VERSION.SDK_INT >= 26 && asVarA.g(a.j.dh) && (strD = asVarA.d(a.j.dh)) != null) {
            this.f752a.setFontVariationSettings(strD);
        }
        asVarA.b();
        Typeface typeface = this.l;
        if (typeface != null) {
            this.f752a.setTypeface(typeface, this.j);
        }
    }

    void a(boolean z) {
        this.f752a.setAllCaps(z);
    }

    void a() {
        b();
    }

    void b() {
        if (this.f753b != null || this.f754c != null || this.f755d != null || this.e != null) {
            Drawable[] compoundDrawables = this.f752a.getCompoundDrawables();
            a(compoundDrawables[0], this.f753b);
            a(compoundDrawables[1], this.f754c);
            a(compoundDrawables[2], this.f755d);
            a(compoundDrawables[3], this.e);
        }
        if (Build.VERSION.SDK_INT >= 17) {
            if (this.f == null && this.g == null) {
                return;
            }
            Drawable[] compoundDrawablesRelative = this.f752a.getCompoundDrawablesRelative();
            a(compoundDrawablesRelative[0], this.f);
            a(compoundDrawablesRelative[2], this.g);
        }
    }

    private void a(Drawable drawable, aq aqVar) {
        if (drawable == null || aqVar == null) {
            return;
        }
        i.a(drawable, aqVar, this.f752a.getDrawableState());
    }

    private static aq a(Context context, i iVar, int i) {
        ColorStateList colorStateListB = iVar.b(context, i);
        if (colorStateListB == null) {
            return null;
        }
        aq aqVar = new aq();
        aqVar.f640d = true;
        aqVar.f637a = colorStateListB;
        return aqVar;
    }

    void a(boolean z, int i, int i2, int i3, int i4) {
        if (androidx.core.widget.b.f2176d) {
            return;
        }
        c();
    }

    void a(int i, float f) {
        if (androidx.core.widget.b.f2176d || d()) {
            return;
        }
        b(i, f);
    }

    void c() {
        this.i.f();
    }

    boolean d() {
        return this.i.g();
    }

    private void b(int i, float f) {
        this.i.a(i, f);
    }

    void a(int i) {
        this.i.a(i);
    }

    void a(int i, int i2, int i3, int i4) throws IllegalArgumentException {
        this.i.a(i, i2, i3, i4);
    }

    void a(int[] iArr, int i) throws IllegalArgumentException {
        this.i.a(iArr, i);
    }

    int e() {
        return this.i.a();
    }

    int f() {
        return this.i.b();
    }

    int g() {
        return this.i.c();
    }

    int h() {
        return this.i.d();
    }

    int[] i() {
        return this.i.e();
    }

    ColorStateList j() {
        aq aqVar = this.h;
        if (aqVar != null) {
            return aqVar.f637a;
        }
        return null;
    }

    void a(ColorStateList colorStateList) {
        if (this.h == null) {
            this.h = new aq();
        }
        this.h.f637a = colorStateList;
        this.h.f640d = colorStateList != null;
        l();
    }

    PorterDuff.Mode k() {
        aq aqVar = this.h;
        if (aqVar != null) {
            return aqVar.f638b;
        }
        return null;
    }

    void a(PorterDuff.Mode mode) {
        if (this.h == null) {
            this.h = new aq();
        }
        this.h.f638b = mode;
        this.h.f639c = mode != null;
        l();
    }

    private void l() {
        aq aqVar = this.h;
        this.f753b = aqVar;
        this.f754c = aqVar;
        this.f755d = aqVar;
        this.e = aqVar;
        this.f = aqVar;
        this.g = aqVar;
    }

    private void a(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
        if (Build.VERSION.SDK_INT >= 17 && (drawable5 != null || drawable6 != null)) {
            Drawable[] compoundDrawablesRelative = this.f752a.getCompoundDrawablesRelative();
            TextView textView = this.f752a;
            if (drawable5 == null) {
                drawable5 = compoundDrawablesRelative[0];
            }
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative[1];
            }
            if (drawable6 == null) {
                drawable6 = compoundDrawablesRelative[2];
            }
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable5, drawable2, drawable6, drawable4);
            return;
        }
        if (drawable == null && drawable2 == null && drawable3 == null && drawable4 == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 17) {
            Drawable[] compoundDrawablesRelative2 = this.f752a.getCompoundDrawablesRelative();
            if (compoundDrawablesRelative2[0] != null || compoundDrawablesRelative2[2] != null) {
                TextView textView2 = this.f752a;
                Drawable drawable7 = compoundDrawablesRelative2[0];
                if (drawable2 == null) {
                    drawable2 = compoundDrawablesRelative2[1];
                }
                Drawable drawable8 = compoundDrawablesRelative2[2];
                if (drawable4 == null) {
                    drawable4 = compoundDrawablesRelative2[3];
                }
                textView2.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable7, drawable2, drawable8, drawable4);
                return;
            }
        }
        Drawable[] compoundDrawables = this.f752a.getCompoundDrawables();
        TextView textView3 = this.f752a;
        if (drawable == null) {
            drawable = compoundDrawables[0];
        }
        if (drawable2 == null) {
            drawable2 = compoundDrawables[1];
        }
        if (drawable3 == null) {
            drawable3 = compoundDrawables[2];
        }
        if (drawable4 == null) {
            drawable4 = compoundDrawables[3];
        }
        textView3.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }
}
