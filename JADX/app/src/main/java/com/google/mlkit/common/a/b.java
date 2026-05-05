package com.google.mlkit.common.a;

import com.google.android.gms.common.internal.p;
import com.google.android.gms.f.k.av;
import com.google.android.gms.f.k.aw;
import com.google.mlkit.common.b.l;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f10806b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.mlkit.common.b.a.a f10807c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final l f10808d;
    private static final Map<com.google.mlkit.common.b.a.a, String> e = new EnumMap(com.google.mlkit.common.b.a.a.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Map<com.google.mlkit.common.b.a.a, String> f10805a = new EnumMap(com.google.mlkit.common.b.a.a.class);

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return p.a(this.f10806b, bVar.f10806b) && p.a(this.f10807c, bVar.f10807c) && p.a(this.f10808d, bVar.f10808d);
    }

    public int hashCode() {
        return p.a(this.f10806b, this.f10807c, this.f10808d);
    }

    public String toString() {
        av avVarA = aw.a("RemoteModel");
        avVarA.a("modelName", this.f10806b);
        avVarA.a("baseModel", this.f10807c);
        avVarA.a("modelType", this.f10808d);
        return avVarA.toString();
    }
}
