package com.google.android.material.g;

import android.content.Context;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.View;
import com.google.android.material.n.b;

/* JADX INFO: loaded from: classes.dex */
public class a {
    public static int a(View view, int i) {
        return b.a(view, i);
    }

    public static int a(Context context, int i, String str) {
        return b.a(context, i, str);
    }

    public static int a(View view, int i, int i2) {
        return a(view.getContext(), i, i2);
    }

    public static int a(Context context, int i, int i2) {
        TypedValue typedValueA = b.a(context, i);
        return typedValueA != null ? typedValueA.data : i2;
    }

    public static int a(View view, int i, int i2, float f) {
        return a(a(view, i), a(view, i2), f);
    }

    public static int a(int i, int i2, float f) {
        return a(i, androidx.core.graphics.a.b(i2, Math.round(Color.alpha(i2) * f)));
    }

    public static int a(int i, int i2) {
        return androidx.core.graphics.a.a(i2, i);
    }
}
