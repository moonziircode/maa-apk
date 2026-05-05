package com.google.android.gms.h;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.f;

/* JADX INFO: loaded from: classes.dex */
final class d extends a.AbstractC0126a<com.google.android.gms.h.a.a, a> {
    d() {
    }

    @Override // com.google.android.gms.common.api.a.AbstractC0126a
    public final /* synthetic */ a.f a(Context context, Looper looper, com.google.android.gms.common.internal.e eVar, a aVar, f.a aVar2, f.b bVar) {
        a aVar3 = aVar;
        if (aVar3 == null) {
            aVar3 = a.f7394b;
        }
        return new com.google.android.gms.h.a.a(context, looper, true, eVar, aVar3, aVar2, bVar);
    }
}
