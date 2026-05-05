package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import androidx.appcompat.a;

/* JADX INFO: loaded from: classes.dex */
public class an {
    private static final ThreadLocal<TypedValue> i = new ThreadLocal<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int[] f629a = {-16842910};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int[] f630b = {R.attr.state_focused};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int[] f631c = {R.attr.state_activated};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int[] f632d = {R.attr.state_pressed};
    static final int[] e = {R.attr.state_checked};
    static final int[] f = {R.attr.state_selected};
    static final int[] g = {-16842919, -16842908};
    static final int[] h = new int[0];
    private static final int[] j = new int[1];

    public static int a(Context context, int i2) {
        int[] iArr = j;
        iArr[0] = i2;
        as asVarA = as.a(context, (AttributeSet) null, iArr);
        try {
            return asVarA.b(0, 0);
        } finally {
            asVarA.b();
        }
    }

    public static ColorStateList b(Context context, int i2) {
        int[] iArr = j;
        iArr[0] = i2;
        as asVarA = as.a(context, (AttributeSet) null, iArr);
        try {
            return asVarA.e(0);
        } finally {
            asVarA.b();
        }
    }

    public static int c(Context context, int i2) {
        ColorStateList colorStateListB = b(context, i2);
        if (colorStateListB != null && colorStateListB.isStateful()) {
            return colorStateListB.getColorForState(f629a, colorStateListB.getDefaultColor());
        }
        TypedValue typedValueA = a();
        context.getTheme().resolveAttribute(R.attr.disabledAlpha, typedValueA, true);
        return a(context, i2, typedValueA.getFloat());
    }

    private static TypedValue a() {
        ThreadLocal<TypedValue> threadLocal = i;
        TypedValue typedValue = threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }

    static int a(Context context, int i2, float f2) {
        return androidx.core.graphics.a.b(a(context, i2), Math.round(Color.alpha(r0) * f2));
    }

    public static void a(View view, Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(a.j.az);
        try {
            if (!typedArrayObtainStyledAttributes.hasValue(a.j.aE)) {
                Log.e("ThemeUtils", "View " + view.getClass() + " is an AppCompat widget that can only be used with a Theme.AppCompat theme (or descendant).");
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
