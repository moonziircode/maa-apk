package com.esafirm.imagepicker.features.camera;

import android.content.Context;
import android.content.Intent;
import android.widget.Toast;
import com.esafirm.imagepicker.a;

/* JADX INFO: loaded from: classes.dex */
public class a {
    public static boolean a(Context context) {
        boolean z = new Intent("android.media.action.IMAGE_CAPTURE").resolveActivity(context.getPackageManager()) != null;
        if (!z) {
            Context applicationContext = context.getApplicationContext();
            Toast.makeText(applicationContext, applicationContext.getString(a.f.f4459c), 1).show();
        }
        return z;
    }
}
