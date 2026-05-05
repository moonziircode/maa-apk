package com.google.android.gms.f.d;

import android.content.SharedPreferences;
import android.util.Base64;
import android.util.Log;
import com.karumi.dexter.BuildConfig;
import java.io.IOException;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes.dex */
final class m<T> extends f<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f5693b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f5694c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private T f5695d;
    private final /* synthetic */ o e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    m(p pVar, String str, Object obj, o oVar) {
        super(pVar, str, obj, null);
        this.e = oVar;
        this.f5693b = new Object();
    }

    @Override // com.google.android.gms.f.d.f
    protected final T a(SharedPreferences sharedPreferences) {
        try {
            return a(sharedPreferences.getString(this.f5572a, BuildConfig.FLAVOR));
        } catch (ClassCastException e) {
            String strValueOf = String.valueOf(this.f5572a);
            Log.e("PhenotypeFlag", strValueOf.length() != 0 ? "Invalid byte[] value in SharedPreferences for ".concat(strValueOf) : new String("Invalid byte[] value in SharedPreferences for "), e);
            return null;
        }
    }

    @Override // com.google.android.gms.f.d.f
    protected final T a(String str) {
        T t;
        try {
            synchronized (this.f5693b) {
                if (!str.equals(this.f5694c)) {
                    T t2 = (T) this.e.a(Base64.decode(str, 3));
                    this.f5694c = str;
                    this.f5695d = t2;
                }
                t = this.f5695d;
            }
            return t;
        } catch (IOException | IllegalArgumentException unused) {
            String str2 = this.f5572a;
            StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 27 + String.valueOf(str).length());
            sb.append("Invalid byte[] value for ");
            sb.append(str2);
            sb.append(": ");
            sb.append(str);
            Log.e("PhenotypeFlag", sb.toString());
            return null;
        }
    }
}
