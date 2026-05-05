package com.google.android.gms.f.l;

import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
class af extends ad implements List {
    final /* synthetic */ ag f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    af(ag agVar, @NullableDecl Object obj, List list, @NullableDecl ad adVar) {
        super(agVar, obj, list, adVar);
        this.f = agVar;
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        a();
        boolean zIsEmpty = this.f6365b.isEmpty();
        ((List) this.f6365b).add(i, obj);
        ag.c(this.f);
        if (zIsEmpty) {
            c();
        }
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = ((List) this.f6365b).addAll(i, collection);
        if (!zAddAll) {
            return zAddAll;
        }
        ag.a(this.f, this.f6365b.size() - size);
        if (size != 0) {
            return zAddAll;
        }
        c();
        return true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        a();
        return ((List) this.f6365b).get(i);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        a();
        return ((List) this.f6365b).indexOf(obj);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        a();
        return ((List) this.f6365b).lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        a();
        return new ae(this);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        a();
        Object objRemove = ((List) this.f6365b).remove(i);
        ag.b(this.f);
        b();
        return objRemove;
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        a();
        return ((List) this.f6365b).set(i, obj);
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        a();
        ag agVar = this.f;
        Object obj = this.f6364a;
        List listSubList = ((List) this.f6365b).subList(i, i2);
        ad adVar = this.f6366c;
        if (adVar == null) {
            adVar = this;
        }
        return agVar.a(obj, listSubList, adVar);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        a();
        return new ae(this, i);
    }
}
