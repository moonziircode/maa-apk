package com.google.android.gms.j;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class ao implements c<Void, l<List<l<?>>>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ Collection f7442a;

    ao(Collection collection) {
        this.f7442a = collection;
    }

    @Override // com.google.android.gms.j.c
    public final /* synthetic */ l<List<l<?>>> then(l<Void> lVar) throws Exception {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f7442a);
        return o.a(arrayList);
    }
}
