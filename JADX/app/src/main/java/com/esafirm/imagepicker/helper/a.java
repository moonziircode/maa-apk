package com.esafirm.imagepicker.helper;

import android.content.Context;
import com.esafirm.imagepicker.a;
import com.esafirm.imagepicker.features.j;

/* JADX INFO: loaded from: classes.dex */
public class a {
    public static com.esafirm.imagepicker.features.c a(com.esafirm.imagepicker.features.c cVar) {
        if (cVar == null) {
            throw new IllegalStateException("ImagePickerConfig cannot be null");
        }
        if (cVar.b() == 1 || !(cVar.p() == j.GALLERY_ONLY || cVar.p() == j.ALL)) {
            return cVar;
        }
        throw new IllegalStateException("ReturnMode.GALLERY_ONLY and ReturnMode.ALL is only applicable in Single Mode!");
    }

    public static boolean a(com.esafirm.imagepicker.features.c.a aVar, boolean z) {
        j jVarP = aVar.p();
        return z ? jVarP == j.ALL || jVarP == j.CAMERA_ONLY : jVarP == j.ALL || jVarP == j.GALLERY_ONLY;
    }

    public static String a(Context context, com.esafirm.imagepicker.features.c cVar) {
        String strH = cVar.h();
        return c.a(strH) ? context.getString(a.f.k) : strH;
    }

    public static String b(Context context, com.esafirm.imagepicker.features.c cVar) {
        String strI = cVar.i();
        return c.a(strI) ? context.getString(a.f.l) : strI;
    }

    public static String c(Context context, com.esafirm.imagepicker.features.c cVar) {
        String strJ = cVar.j();
        return c.a(strJ) ? context.getString(a.f.f4457a) : strJ;
    }
}
