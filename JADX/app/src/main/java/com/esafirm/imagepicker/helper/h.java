package com.esafirm.imagepicker.helper;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import com.esafirm.imagepicker.a;

/* JADX INFO: loaded from: classes.dex */
public class h {
    public static Drawable a(Context context) {
        int i;
        if (Build.VERSION.SDK_INT >= 17 && context.getResources().getConfiguration().getLayoutDirection() == 1) {
            i = a.b.f4446c;
        } else {
            i = a.b.f4445b;
        }
        return androidx.core.content.a.a(context.getApplicationContext(), i);
    }
}
