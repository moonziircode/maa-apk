package com.github.gcacace.signaturepad.b;

import android.os.Build;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class a {
    public static boolean a(View view) {
        if (Build.VERSION.SDK_INT >= 19) {
            return view.isLaidOut();
        }
        return view.getWidth() > 0 && view.getHeight() > 0;
    }
}
