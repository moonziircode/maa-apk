package com.google.android.gms.f.l;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Objects;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
class ad extends AbstractCollection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NullableDecl
    final Object f6364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Collection f6365b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NullableDecl
    final ad f6366c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NullableDecl
    final Collection f6367d;
    final /* synthetic */ ag e;

    ad(ag agVar, @NullableDecl Object obj, Collection collection, @NullableDecl ad adVar) {
        this.e = agVar;
        this.f6364a = obj;
        this.f6365b = collection;
        this.f6366c = adVar;
        this.f6367d = adVar == null ? null : adVar.f6365b;
    }

    final void a() {
        Collection collection;
        ad adVar = this.f6366c;
        if (adVar != null) {
            adVar.a();
            if (this.f6366c.f6365b != this.f6367d) {
                throw new ConcurrentModificationException();
            }
        } else {
            if (!this.f6365b.isEmpty() || (collection = (Collection) this.e.f6369a.get(this.f6364a)) == null) {
                return;
            }
            this.f6365b = collection;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        a();
        boolean zIsEmpty = this.f6365b.isEmpty();
        boolean zAdd = this.f6365b.add(obj);
        if (!zAdd) {
            return zAdd;
        }
        ag.c(this.e);
        if (!zIsEmpty) {
            return zAdd;
        }
        c();
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = this.f6365b.addAll(collection);
        if (!zAddAll) {
            return zAddAll;
        }
        ag.a(this.e, this.f6365b.size() - size);
        if (size != 0) {
            return zAddAll;
        }
        c();
        return true;
    }

    final void b() {
        ad adVar = this.f6366c;
        if (adVar != null) {
            adVar.b();
        } else if (this.f6365b.isEmpty()) {
            this.e.f6369a.remove(this.f6364a);
        }
    }

    final void c() {
        ad adVar = this.f6366c;
        if (adVar != null) {
            adVar.c();
        } else {
            this.e.f6369a.put(this.f6364a, this.f6365b);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        int size = size();
        if (size == 0) {
            return;
        }
        this.f6365b.clear();
        ag.b(this.e, size);
        b();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        a();
        return this.f6365b.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean containsAll(Collection<?> collection) {
        a();
        return this.f6365b.containsAll(collection);
    }

    @Override // java.util.Collection
    public final boolean equals(@NullableDecl Object obj) {
        if (obj == this) {
            return true;
        }
        a();
        return this.f6365b.equals(obj);
    }

    @Override // java.util.Collection
    public final int hashCode() {
        a();
        return this.f6365b.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        a();
        return new ac(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        a();
        boolean zRemove = this.f6365b.remove(obj);
        if (zRemove) {
            ag.b(this.e);
            b();
        }
        return zRemove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection<?> collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zRemoveAll = this.f6365b.removeAll(collection);
        if (zRemoveAll) {
            ag.a(this.e, this.f6365b.size() - size);
            b();
        }
        return zRemoveAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        a();
        return this.f6365b.size();
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        a();
        return this.f6365b.toString();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection<?> collection) {
        Objects.requireNonNull(collection);
        int size = size();
        boolean zRetainAll = this.f6365b.retainAll(collection);
        if (zRetainAll) {
            ag.a(this.e, this.f6365b.size() - size);
            b();
        }
        return zRetainAll;
    }
}
