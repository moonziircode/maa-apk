package com.google.android.gms.measurement.internal;

import com.google.android.gms.f.j.nb;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class eo implements nb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f7764a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ep f7765b;

    eo(ep epVar, String str) {
        this.f7765b = epVar;
        this.f7764a = str;
    }

    @Override // com.google.android.gms.f.j.nb
    public final String a(String str) {
        Map map = (Map) this.f7765b.f7768c.get(this.f7764a);
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return (String) map.get(str);
    }
}
