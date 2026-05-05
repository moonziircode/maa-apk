package com.google.android.gms.f.j;

import android.content.Context;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class fr extends gn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f5958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final gx<gu<gd>> f5959b;

    fr(Context context, gx<gu<gd>> gxVar) {
        Objects.requireNonNull(context, "Null context");
        this.f5958a = context;
        this.f5959b = gxVar;
    }

    @Override // com.google.android.gms.f.j.gn
    final Context a() {
        return this.f5958a;
    }

    @Override // com.google.android.gms.f.j.gn
    final gx<gu<gd>> b() {
        return this.f5959b;
    }

    public final boolean equals(Object obj) {
        gx<gu<gd>> gxVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof gn) {
            gn gnVar = (gn) obj;
            if (this.f5958a.equals(gnVar.a()) && ((gxVar = this.f5959b) != null ? gxVar.equals(gnVar.b()) : gnVar.b() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f5958a.hashCode() ^ 1000003) * 1000003;
        gx<gu<gd>> gxVar = this.f5959b;
        return iHashCode ^ (gxVar == null ? 0 : gxVar.hashCode());
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f5958a);
        String strValueOf2 = String.valueOf(this.f5959b);
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 46 + String.valueOf(strValueOf2).length());
        sb.append("FlagsContext{context=");
        sb.append(strValueOf);
        sb.append(", hermeticFileOverrides=");
        sb.append(strValueOf2);
        sb.append("}");
        return sb.toString();
    }
}
