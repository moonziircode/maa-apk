package com.google.android.gms.f.j;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
final class gi extends gp<Long> {
    gi(gm gmVar, String str, Long l, boolean z) {
        super(gmVar, str, l, true, null);
    }

    @Override // com.google.android.gms.f.j.gp
    final /* synthetic */ Long a(Object obj) {
        try {
            return Long.valueOf(Long.parseLong((String) obj));
        } catch (NumberFormatException unused) {
            String strB = super.b();
            String str = (String) obj;
            StringBuilder sb = new StringBuilder(String.valueOf(strB).length() + 25 + str.length());
            sb.append("Invalid long value for ");
            sb.append(strB);
            sb.append(": ");
            sb.append(str);
            Log.e("PhenotypeFlag", sb.toString());
            return null;
        }
    }
}
