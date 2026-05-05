package com.google.android.gms.f.l;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
abstract class ap<T> implements Iterator<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f6377b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f6378c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f6379d = -1;
    final /* synthetic */ at e;

    /* synthetic */ ap(at atVar, al alVar) {
        this.e = atVar;
        this.f6377b = atVar.f;
        this.f6378c = atVar.d();
    }

    private final void a() {
        if (this.e.f != this.f6377b) {
            throw new ConcurrentModificationException();
        }
    }

    abstract T a(int i);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6378c >= 0;
    }

    @Override // java.util.Iterator
    public final T next() {
        a();
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i = this.f6378c;
        this.f6379d = i;
        T tA = a(i);
        this.f6378c = this.e.b(this.f6378c);
        return tA;
    }

    @Override // java.util.Iterator
    public final void remove() {
        a();
        r.a(this.f6379d >= 0, "no calls to next() since the last call to remove()");
        this.f6377b += 32;
        at atVar = this.e;
        atVar.remove(atVar.f6387b[this.f6379d]);
        this.f6378c--;
        this.f6379d = -1;
    }
}
