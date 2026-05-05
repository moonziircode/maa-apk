package com.google.android.gms.f.j;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
final class s implements Iterator<q> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ u f6293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6294b = 0;

    s(u uVar) {
        this.f6293a = uVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6294b < this.f6293a.f6297a.length();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ q next() {
        if (this.f6294b >= this.f6293a.f6297a.length()) {
            throw new NoSuchElementException();
        }
        int i = this.f6294b;
        this.f6294b = i + 1;
        return new u(String.valueOf(i));
    }
}
