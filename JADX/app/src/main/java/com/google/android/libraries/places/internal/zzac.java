package com.google.android.libraries.places.internal;

import com.a.a.a.l;
import com.a.a.p;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
final class zzac extends l {
    private final /* synthetic */ Map zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzac(zzy zzyVar, int i, String str, JSONObject jSONObject, p.b bVar, p.a aVar, Map map) {
        super(0, str, null, bVar, aVar);
        this.zza = map;
    }

    @Override // com.a.a.n
    public final Map<String, String> getHeaders() {
        return this.zza;
    }
}
