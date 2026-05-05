package com.google.android.material.internal;

import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import com.google.crypto.tink.shaded.protobuf.Reader;
import com.karumi.dexter.BuildConfig;
import java.lang.reflect.Constructor;

/* JADX INFO: loaded from: classes.dex */
final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f8619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Constructor<StaticLayout> f8620b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Object f8621c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CharSequence f8622d;
    private final TextPaint e;
    private final int f;
    private int h;
    private boolean l;
    private int g = 0;
    private Layout.Alignment i = Layout.Alignment.ALIGN_NORMAL;
    private int j = Reader.READ_DONE;
    private boolean k = true;
    private TextUtils.TruncateAt m = null;

    private h(CharSequence charSequence, TextPaint textPaint, int i) {
        this.f8622d = charSequence;
        this.e = textPaint;
        this.f = i;
        this.h = charSequence.length();
    }

    public static h a(CharSequence charSequence, TextPaint textPaint, int i) {
        return new h(charSequence, textPaint, i);
    }

    public h a(Layout.Alignment alignment) {
        this.i = alignment;
        return this;
    }

    public h a(boolean z) {
        this.k = z;
        return this;
    }

    public h a(int i) {
        this.j = i;
        return this;
    }

    public h a(TextUtils.TruncateAt truncateAt) {
        this.m = truncateAt;
        return this;
    }

    public StaticLayout a() throws a {
        if (this.f8622d == null) {
            this.f8622d = BuildConfig.FLAVOR;
        }
        int iMax = Math.max(0, this.f);
        CharSequence charSequenceEllipsize = this.f8622d;
        if (this.j == 1) {
            charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.e, iMax, this.m);
        }
        this.h = Math.min(charSequenceEllipsize.length(), this.h);
        if (Build.VERSION.SDK_INT >= 23) {
            if (this.l) {
                this.i = Layout.Alignment.ALIGN_OPPOSITE;
            }
            StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequenceEllipsize, this.g, this.h, this.e, iMax);
            builderObtain.setAlignment(this.i);
            builderObtain.setIncludePad(this.k);
            builderObtain.setTextDirection(this.l ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
            TextUtils.TruncateAt truncateAt = this.m;
            if (truncateAt != null) {
                builderObtain.setEllipsize(truncateAt);
            }
            builderObtain.setMaxLines(this.j);
            return builderObtain.build();
        }
        b();
        try {
            return (StaticLayout) ((Constructor) androidx.core.f.f.a(f8620b)).newInstance(charSequenceEllipsize, Integer.valueOf(this.g), Integer.valueOf(this.h), this.e, Integer.valueOf(iMax), this.i, androidx.core.f.f.a(f8621c), Float.valueOf(1.0f), Float.valueOf(0.0f), Boolean.valueOf(this.k), null, Integer.valueOf(iMax), Integer.valueOf(this.j));
        } catch (Exception e) {
            throw new a(e);
        }
    }

    private void b() throws a {
        Class<?> cls;
        if (f8619a) {
            return;
        }
        try {
            boolean z = this.l && Build.VERSION.SDK_INT >= 23;
            if (Build.VERSION.SDK_INT >= 18) {
                cls = TextDirectionHeuristic.class;
                f8621c = z ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
            } else {
                ClassLoader classLoader = h.class.getClassLoader();
                String str = this.l ? "RTL" : "LTR";
                Class<?> clsLoadClass = classLoader.loadClass("android.text.TextDirectionHeuristic");
                Class<?> clsLoadClass2 = classLoader.loadClass("android.text.TextDirectionHeuristics");
                f8621c = clsLoadClass2.getField(str).get(clsLoadClass2);
                cls = clsLoadClass;
            }
            Constructor<StaticLayout> declaredConstructor = StaticLayout.class.getDeclaredConstructor(CharSequence.class, Integer.TYPE, Integer.TYPE, TextPaint.class, Integer.TYPE, Layout.Alignment.class, cls, Float.TYPE, Float.TYPE, Boolean.TYPE, TextUtils.TruncateAt.class, Integer.TYPE, Integer.TYPE);
            f8620b = declaredConstructor;
            declaredConstructor.setAccessible(true);
            f8619a = true;
        } catch (Exception e) {
            throw new a(e);
        }
    }

    public h b(boolean z) {
        this.l = z;
        return this;
    }

    static class a extends Exception {
        a(Throwable th) {
            super("Error thrown initializing StaticLayout " + th.getMessage(), th);
        }
    }
}
