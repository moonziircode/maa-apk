package com.google.android.material.q;

import android.graphics.drawable.Drawable;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class h {
    static d a(int i) {
        if (i == 0) {
            return new j();
        }
        if (i == 1) {
            return new e();
        }
        return a();
    }

    static d a() {
        return new j();
    }

    static f b() {
        return new f();
    }

    public static void a(View view, float f) {
        Drawable background = view.getBackground();
        if (background instanceof g) {
            ((g) background).r(f);
        }
    }

    public static void a(View view) {
        Drawable background = view.getBackground();
        if (background instanceof g) {
            a(view, (g) background);
        }
    }

    public static void a(View view, g gVar) {
        if (gVar.Q()) {
            gVar.q(com.google.android.material.internal.l.c(view));
        }
    }
}
