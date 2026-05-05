package com.google.android.gms.f.l;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
final class bg extends bz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f6402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Object f6403b;

    bg(Object obj) {
        this.f6403b = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f6402a;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f6402a) {
            throw new NoSuchElementException();
        }
        this.f6402a = true;
        return this.f6403b;
    }
}
