package com.google.android.gms.f.j;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
final class t implements Iterator<q> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ u f6295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6296b = 0;

    t(u uVar) {
        this.f6295a = uVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6296b < this.f6295a.f6297a.length();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ q next() {
        if (this.f6296b >= this.f6295a.f6297a.length()) {
            throw new NoSuchElementException();
        }
        String str = this.f6295a.f6297a;
        int i = this.f6296b;
        this.f6296b = i + 1;
        return new u(String.valueOf(str.charAt(i)));
    }
}
