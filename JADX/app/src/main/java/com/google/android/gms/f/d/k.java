package com.google.android.gms.f.d;

import android.content.SharedPreferences;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
final class k extends f<Boolean> {
    k(p pVar, String str, Boolean bool) {
        super(pVar, str, bool, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.f.d.f
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Boolean a(SharedPreferences sharedPreferences) {
        try {
            return Boolean.valueOf(sharedPreferences.getBoolean(this.f5572a, false));
        } catch (ClassCastException e) {
            String strValueOf = String.valueOf(this.f5572a);
            Log.e("PhenotypeFlag", strValueOf.length() != 0 ? "Invalid boolean value in SharedPreferences for ".concat(strValueOf) : new String("Invalid boolean value in SharedPreferences for "), e);
            return null;
        }
    }

    @Override // com.google.android.gms.f.d.f
    protected final /* synthetic */ Boolean a(String str) {
        if (ha.f5687a.matcher(str).matches()) {
            return true;
        }
        if (ha.f5688b.matcher(str).matches()) {
            return false;
        }
        String str2 = this.f5572a;
        StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 28 + String.valueOf(str).length());
        sb.append("Invalid boolean value for ");
        sb.append(str2);
        sb.append(": ");
        sb.append(str);
        Log.e("PhenotypeFlag", sb.toString());
        return null;
    }
}
