package com.google.android.gms.f.m;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
final class hs extends hx {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f7349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Object f7350b;

    hs(Object obj) {
        this.f7350b = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f7349a;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f7349a) {
            throw new NoSuchElementException();
        }
        this.f7349a = true;
        return this.f7350b;
    }
}
