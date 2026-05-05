package com.google.android.gms.f.l;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class kh implements ko {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final List<ko> f6863a;

    public kh(Context context, kg kgVar) {
        ArrayList arrayList = new ArrayList();
        this.f6863a = arrayList;
        if (kgVar.c()) {
            arrayList.add(new kx(context, kgVar));
        }
        if (kgVar.b()) {
            arrayList.add(new kr(context));
        }
    }

    @Override // com.google.android.gms.f.l.ko
    public final void a(kq kqVar) {
        Iterator<ko> it = this.f6863a.iterator();
        while (it.hasNext()) {
            it.next().a(kqVar);
        }
    }
}
