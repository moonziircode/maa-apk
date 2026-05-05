package com.google.android.gms.f.d;

import android.content.SharedPreferences;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
final class l extends f<String> {
    l(p pVar, String str, String str2) {
        super(pVar, str, str2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.f.d.f
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final String a(SharedPreferences sharedPreferences) {
        try {
            return sharedPreferences.getString(this.f5572a, null);
        } catch (ClassCastException e) {
            String strValueOf = String.valueOf(this.f5572a);
            Log.e("PhenotypeFlag", strValueOf.length() != 0 ? "Invalid string value in SharedPreferences for ".concat(strValueOf) : new String("Invalid string value in SharedPreferences for "), e);
            return null;
        }
    }

    @Override // com.google.android.gms.f.d.f
    protected final /* synthetic */ String a(String str) {
        return str;
    }
}
