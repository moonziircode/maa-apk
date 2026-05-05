package com.google.android.gms.f.l;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class ac implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Iterator f6361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Collection f6362b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ ad f6363c;

    ac(ad adVar) {
        this.f6363c = adVar;
        this.f6362b = adVar.f6365b;
        Collection collection = adVar.f6365b;
        this.f6361a = collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    ac(ad adVar, Iterator it) {
        this.f6363c = adVar;
        this.f6362b = adVar.f6365b;
        this.f6361a = it;
    }

    final void a() {
        this.f6363c.a();
        if (this.f6363c.f6365b != this.f6362b) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        a();
        return this.f6361a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        a();
        return this.f6361a.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f6361a.remove();
        ag.b(this.f6363c.e);
        this.f6363c.b();
    }
}
