package com.google.android.gms.f.j;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
final class gk extends gp<Double> {
    gk(gm gmVar, String str, Double d2, boolean z) {
        super(gmVar, "measurement.test.double_flag", d2, true, null);
    }

    @Override // com.google.android.gms.f.j.gp
    final /* synthetic */ Double a(Object obj) {
        try {
            return Double.valueOf(Double.parseDouble((String) obj));
        } catch (NumberFormatException unused) {
            String strB = super.b();
            String str = (String) obj;
            StringBuilder sb = new StringBuilder(String.valueOf(strB).length() + 27 + str.length());
            sb.append("Invalid double value for ");
            sb.append(strB);
            sb.append(": ");
            sb.append(str);
            Log.e("PhenotypeFlag", sb.toString());
            return null;
        }
    }
}
