package com.google.android.gms.f.l;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
final class ae extends ac implements ListIterator {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ af f6368d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ae(af afVar) {
        super(afVar);
        this.f6368d = afVar;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        boolean zIsEmpty = this.f6368d.isEmpty();
        a();
        ((ListIterator) this.f6361a).add(obj);
        ag.c(this.f6368d.f);
        if (zIsEmpty) {
            this.f6368d.c();
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        a();
        return ((ListIterator) this.f6361a).hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        a();
        return ((ListIterator) this.f6361a).nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        a();
        return ((ListIterator) this.f6361a).previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        a();
        return ((ListIterator) this.f6361a).previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        a();
        ((ListIterator) this.f6361a).set(obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ae(af afVar, int i) {
        super(afVar, ((List) afVar.f6365b).listIterator(i));
        this.f6368d = afVar;
    }
}
