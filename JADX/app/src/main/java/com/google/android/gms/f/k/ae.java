package com.google.android.gms.f.k;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ae implements ah {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final List<ah> f6309a;

    public ae(Context context, ad adVar) {
        ArrayList arrayList = new ArrayList();
        this.f6309a = arrayList;
        if (adVar.c()) {
            arrayList.add(new ao(context, adVar));
        }
        if (adVar.b()) {
            arrayList.add(new aj(context));
        }
    }
}
