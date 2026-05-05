package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.content.Context;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.f;
import com.google.android.gms.common.internal.c;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class h<T extends IInterface> extends c<T> implements a.f {
    private final e e;
    private final Set<Scope> f;
    private final Account g;

    protected Set<Scope> a(Set<Scope> set) {
        return set;
    }

    protected h(Context context, Looper looper, int i, e eVar, com.google.android.gms.common.api.internal.e eVar2, com.google.android.gms.common.api.internal.k kVar) {
        this(context, looper, i.a(context), com.google.android.gms.common.e.a(), i, eVar, (com.google.android.gms.common.api.internal.e) q.a(eVar2), (com.google.android.gms.common.api.internal.k) q.a(kVar));
    }

    @Deprecated
    protected h(Context context, Looper looper, int i, e eVar, f.a aVar, f.b bVar) {
        this(context, looper, i, eVar, (com.google.android.gms.common.api.internal.e) aVar, (com.google.android.gms.common.api.internal.k) bVar);
    }

    private h(Context context, Looper looper, i iVar, com.google.android.gms.common.e eVar, int i, e eVar2, com.google.android.gms.common.api.internal.e eVar3, com.google.android.gms.common.api.internal.k kVar) {
        super(context, looper, iVar, eVar, i, a(eVar3), a(kVar), eVar2.f());
        this.e = eVar2;
        this.g = eVar2.a();
        this.f = b(eVar2.d());
    }

    private final Set<Scope> b(Set<Scope> set) {
        Set<Scope> setA = a(set);
        Iterator<Scope> it = setA.iterator();
        while (it.hasNext()) {
            if (!set.contains(it.next())) {
                throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
            }
        }
        return setA;
    }

    @Override // com.google.android.gms.common.internal.c
    public final Account q() {
        return this.g;
    }

    @Override // com.google.android.gms.common.internal.c
    protected final Set<Scope> y() {
        return this.f;
    }

    @Override // com.google.android.gms.common.api.a.f
    public Set<Scope> i() {
        return d() ? this.f : Collections.emptySet();
    }

    private static c.a a(com.google.android.gms.common.api.internal.e eVar) {
        if (eVar == null) {
            return null;
        }
        return new y(eVar);
    }

    private static c.b a(com.google.android.gms.common.api.internal.k kVar) {
        if (kVar == null) {
            return null;
        }
        return new z(kVar);
    }
}
