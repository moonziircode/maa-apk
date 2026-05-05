package com.google.firebase.crashlytics.a.e;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class ab<E> implements List<E>, RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<E> f9870a;

    public static <E> ab<E> a(E... eArr) {
        return new ab<>(Arrays.asList(eArr));
    }

    public static <E> ab<E> a(List<E> list) {
        return new ab<>(list);
    }

    private ab(List<E> list) {
        this.f9870a = Collections.unmodifiableList(list);
    }

    @Override // java.util.List, java.util.Collection
    public int size() {
        return this.f9870a.size();
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return this.f9870a.isEmpty();
    }

    @Override // java.util.List, java.util.Collection
    public boolean contains(Object obj) {
        return this.f9870a.contains(obj);
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        return this.f9870a.iterator();
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return this.f9870a.toArray();
    }

    @Override // java.util.List, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        return (T[]) this.f9870a.toArray(tArr);
    }

    @Override // java.util.List, java.util.Collection
    public boolean add(E e) {
        return this.f9870a.add(e);
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object obj) {
        return this.f9870a.remove(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(Collection<?> collection) {
        return this.f9870a.containsAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection<? extends E> collection) {
        return this.f9870a.addAll(collection);
    }

    @Override // java.util.List
    public boolean addAll(int i, Collection<? extends E> collection) {
        return this.f9870a.addAll(i, collection);
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection<?> collection) {
        return this.f9870a.removeAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection<?> collection) {
        return this.f9870a.retainAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        this.f9870a.clear();
    }

    @Override // java.util.List, java.util.Collection
    public boolean equals(Object obj) {
        return this.f9870a.equals(obj);
    }

    @Override // java.util.List, java.util.Collection
    public int hashCode() {
        return this.f9870a.hashCode();
    }

    @Override // java.util.List
    public E get(int i) {
        return this.f9870a.get(i);
    }

    @Override // java.util.List
    public E set(int i, E e) {
        return this.f9870a.set(i, e);
    }

    @Override // java.util.List
    public void add(int i, E e) {
        this.f9870a.add(i, e);
    }

    @Override // java.util.List
    public E remove(int i) {
        return this.f9870a.remove(i);
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        return this.f9870a.indexOf(obj);
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        return this.f9870a.lastIndexOf(obj);
    }

    @Override // java.util.List
    public ListIterator<E> listIterator() {
        return this.f9870a.listIterator();
    }

    @Override // java.util.List
    public ListIterator<E> listIterator(int i) {
        return this.f9870a.listIterator(i);
    }

    @Override // java.util.List
    public List<E> subList(int i, int i2) {
        return this.f9870a.subList(i, i2);
    }
}
