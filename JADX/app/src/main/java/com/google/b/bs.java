package com.google.b;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public class bs extends AbstractList<String> implements ag, RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ag f9014a;

    @Override // com.google.b.ag
    public ag e() {
        return this;
    }

    public bs(ag agVar) {
        this.f9014a = agVar;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String get(int i) {
        return (String) this.f9014a.get(i);
    }

    @Override // com.google.b.ag
    public Object d(int i) {
        return this.f9014a.d(i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f9014a.size();
    }

    @Override // com.google.b.ag
    public void a(h hVar) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator<String> listIterator(int i) {
        return new ListIterator<String>(i) { // from class: com.google.b.bs.1

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            ListIterator<String> f9015a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ int f9016b;

            {
                this.f9016b = i;
                this.f9015a = bs.this.f9014a.listIterator(i);
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public boolean hasNext() {
                return this.f9015a.hasNext();
            }

            @Override // java.util.ListIterator, java.util.Iterator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public String next() {
                return this.f9015a.next();
            }

            @Override // java.util.ListIterator
            public boolean hasPrevious() {
                return this.f9015a.hasPrevious();
            }

            @Override // java.util.ListIterator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public String previous() {
                return this.f9015a.previous();
            }

            @Override // java.util.ListIterator
            public int nextIndex() {
                return this.f9015a.nextIndex();
            }

            @Override // java.util.ListIterator
            public int previousIndex() {
                return this.f9015a.previousIndex();
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException();
            }

            @Override // java.util.ListIterator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void set(String str) {
                throw new UnsupportedOperationException();
            }

            @Override // java.util.ListIterator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void add(String str) {
                throw new UnsupportedOperationException();
            }
        };
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<String> iterator() {
        return new Iterator<String>() { // from class: com.google.b.bs.2

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Iterator<String> f9018a;

            {
                this.f9018a = bs.this.f9014a.iterator();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f9018a.hasNext();
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public String next() {
                return this.f9018a.next();
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException();
            }
        };
    }

    @Override // com.google.b.ag
    public List<?> d() {
        return this.f9014a.d();
    }
}
