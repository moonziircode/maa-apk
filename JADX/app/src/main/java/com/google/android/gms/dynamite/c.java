package com.google.android.gms.dynamite;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;

/* JADX INFO: loaded from: classes.dex */
final class c implements DynamiteModule.b {
    c() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.b
    public final DynamiteModule.b.a a(Context context, String str, DynamiteModule.b.InterfaceC0133b interfaceC0133b) throws DynamiteModule.a {
        DynamiteModule.b.a aVar = new DynamiteModule.b.a();
        aVar.f5316b = interfaceC0133b.a(context, str, false);
        if (aVar.f5316b == 0) {
            aVar.f5317c = 0;
        } else {
            aVar.f5317c = 1;
        }
        return aVar;
    }
}
