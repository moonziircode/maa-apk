package com.google.android.gms.f.k;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
final class k extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f6343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Object f6344b;

    k(Object obj) {
        this.f6344b = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f6343a;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f6343a) {
            throw new NoSuchElementException();
        }
        this.f6343a = true;
        return this.f6344b;
    }
}
