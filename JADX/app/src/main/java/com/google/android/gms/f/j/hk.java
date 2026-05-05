package com.google.android.gms.f.j;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
final class hk extends hn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ hu f6009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6010b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f6011c;

    hk(hu huVar) {
        this.f6009a = huVar;
        this.f6011c = huVar.b();
    }

    @Override // com.google.android.gms.f.j.hp
    public final byte a() {
        int i = this.f6010b;
        if (i >= this.f6011c) {
            throw new NoSuchElementException();
        }
        this.f6010b = i + 1;
        return this.f6009a.b(i);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6010b < this.f6011c;
    }
}
