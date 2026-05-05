package com.google.android.gms.f.l;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
final class v extends bl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ x f6955a;

    v(x xVar) {
        this.f6955a = xVar;
    }

    @Override // com.google.android.gms.f.l.bl
    final Map a() {
        return this.f6955a;
    }

    @Override // com.google.android.gms.f.l.bl, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        Set setEntrySet = this.f6955a.f6959a.entrySet();
        Objects.requireNonNull(setEntrySet);
        try {
            return setEntrySet.contains(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<Map.Entry> iterator() {
        return new w(this.f6955a);
    }

    @Override // com.google.android.gms.f.l.bl, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (!contains(obj)) {
            return false;
        }
        ag.a(this.f6955a.f6960b, ((Map.Entry) obj).getKey());
        return true;
    }
}
