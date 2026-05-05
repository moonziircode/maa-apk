package com.google.android.gms.f.d;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class dq extends dw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ dn f5528a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private dq(dn dnVar) {
        super(dnVar, null);
        this.f5528a = dnVar;
    }

    /* synthetic */ dq(dn dnVar, Cdo cdo) {
        this(dnVar);
    }

    @Override // com.google.android.gms.f.d.dw, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<Map.Entry<K, V>> iterator() {
        return new dp(this.f5528a, null);
    }
}
