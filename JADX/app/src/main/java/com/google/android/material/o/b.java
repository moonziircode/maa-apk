package com.google.android.material.o;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Build;
import android.util.Log;
import android.util.StateSet;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f8670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final String f8671b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f8672c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f8673d;
    private static final int[] e;
    private static final int[] f;
    private static final int[] g;
    private static final int[] h;
    private static final int[] i;
    private static final int[] j;
    private static final int[] k;
    private static final int[] l;

    static {
        f8670a = Build.VERSION.SDK_INT >= 21;
        f8672c = new int[]{R.attr.state_pressed};
        f8673d = new int[]{R.attr.state_hovered, R.attr.state_focused};
        e = new int[]{R.attr.state_focused};
        f = new int[]{R.attr.state_hovered};
        g = new int[]{R.attr.state_selected, R.attr.state_pressed};
        h = new int[]{R.attr.state_selected, R.attr.state_hovered, R.attr.state_focused};
        i = new int[]{R.attr.state_selected, R.attr.state_focused};
        j = new int[]{R.attr.state_selected, R.attr.state_hovered};
        k = new int[]{R.attr.state_selected};
        l = new int[]{R.attr.state_enabled, R.attr.state_pressed};
        f8671b = b.class.getSimpleName();
    }

    private b() {
    }

    public static ColorStateList a(ColorStateList colorStateList) {
        if (f8670a) {
            return new ColorStateList(new int[][]{k, StateSet.NOTHING}, new int[]{a(colorStateList, g), a(colorStateList, f8672c)});
        }
        int[] iArr = g;
        int[] iArr2 = h;
        int[] iArr3 = i;
        int[] iArr4 = j;
        int[] iArr5 = f8672c;
        int[] iArr6 = f8673d;
        int[] iArr7 = e;
        int[] iArr8 = f;
        return new ColorStateList(new int[][]{iArr, iArr2, iArr3, iArr4, k, iArr5, iArr6, iArr7, iArr8, StateSet.NOTHING}, new int[]{a(colorStateList, iArr), a(colorStateList, iArr2), a(colorStateList, iArr3), a(colorStateList, iArr4), 0, a(colorStateList, iArr5), a(colorStateList, iArr6), a(colorStateList, iArr7), a(colorStateList, iArr8), 0});
    }

    public static ColorStateList b(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (Build.VERSION.SDK_INT >= 22 && Build.VERSION.SDK_INT <= 27 && Color.alpha(colorStateList.getDefaultColor()) == 0 && Color.alpha(colorStateList.getColorForState(l, 0)) != 0) {
                Log.w(f8671b, "Use a non-transparent color for the default color as it will be used to finish ripple animations.");
            }
            return colorStateList;
        }
        return ColorStateList.valueOf(0);
    }

    public static boolean a(int[] iArr) {
        boolean z = false;
        boolean z2 = false;
        for (int i2 : iArr) {
            if (i2 == 16842910) {
                z = true;
            } else if (i2 == 16842908 || i2 == 16842919 || i2 == 16843623) {
                z2 = true;
            }
        }
        return z && z2;
    }

    private static int a(ColorStateList colorStateList, int[] iArr) {
        int colorForState = colorStateList != null ? colorStateList.getColorForState(iArr, colorStateList.getDefaultColor()) : 0;
        return f8670a ? a(colorForState) : colorForState;
    }

    private static int a(int i2) {
        return androidx.core.graphics.a.b(i2, Math.min(Color.alpha(i2) * 2, 255));
    }
}
