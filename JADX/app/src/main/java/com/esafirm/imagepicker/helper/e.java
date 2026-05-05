package com.esafirm.imagepicker.helper;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static e f4552a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f4553b = true;

    public static e a() {
        if (f4552a == null) {
            f4552a = new e();
        }
        return f4552a;
    }

    private e() {
    }

    public void a(String str) {
        if (this.f4553b) {
            Log.d("ImagePicker", str);
        }
    }

    public void b(String str) {
        if (this.f4553b) {
            Log.e("ImagePicker", str);
        }
    }

    public void c(String str) {
        if (this.f4553b) {
            Log.w("ImagePicker", str);
        }
    }
}
