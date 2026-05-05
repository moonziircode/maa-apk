package com.google.android.gms.f.m;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class go implements gt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final List<gt> f7308a;

    public go(Context context, gn gnVar) {
        ArrayList arrayList = new ArrayList();
        this.f7308a = arrayList;
        if (gnVar.c()) {
            arrayList.add(new hc(context, gnVar));
        }
        if (gnVar.b()) {
            arrayList.add(new gw(context));
        }
    }

    @Override // com.google.android.gms.f.m.gt
    public final void a(gv gvVar) {
        Iterator<gt> it = this.f7308a.iterator();
        while (it.hasNext()) {
            it.next().a(gvVar);
        }
    }
}
