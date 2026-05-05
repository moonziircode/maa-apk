package com.google.android.libraries.places.internal;

import com.a.a.a;
import com.a.a.j;
import com.a.a.m;
import com.a.a.s;
import com.a.a.t;
import com.a.a.u;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.b;
import com.google.android.libraries.places.api.net.PlacesStatusCodes;

/* JADX INFO: loaded from: classes.dex */
final class zzw {
    static b zza(u uVar) {
        return new b(new Status(uVar instanceof j ? 7 : uVar instanceof t ? 15 : ((uVar instanceof s) || (uVar instanceof m)) ? 8 : uVar instanceof a ? PlacesStatusCodes.REQUEST_DENIED : 13, String.format("Unexpected server error (HTTP Code: %s. Message: %s.)", uVar.f3653a == null ? "N/A" : String.valueOf(uVar.f3653a.f3634a), uVar)));
    }
}
