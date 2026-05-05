package com.google.android.gms.f.j;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
final class gj extends gp<Boolean> {
    gj(gm gmVar, String str, Boolean bool, boolean z) {
        super(gmVar, str, bool, true, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.f.j.gp
    final /* synthetic */ Boolean a(Object obj) {
        if (fp.f5955c.matcher(obj).matches()) {
            return true;
        }
        if (fp.f5956d.matcher(obj).matches()) {
            return false;
        }
        String strB = super.b();
        String str = (String) obj;
        StringBuilder sb = new StringBuilder(String.valueOf(strB).length() + 28 + str.length());
        sb.append("Invalid boolean value for ");
        sb.append(strB);
        sb.append(": ");
        sb.append(str);
        Log.e("PhenotypeFlag", sb.toString());
        return null;
    }
}
