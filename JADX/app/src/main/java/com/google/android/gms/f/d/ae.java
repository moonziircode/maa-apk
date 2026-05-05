package com.google.android.gms.f.d;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
final class ae implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f5368a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5369b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final /* synthetic */ ad f5370c;

    ae(ad adVar) {
        this.f5370c = adVar;
        this.f5369b = adVar.a();
    }

    private final byte a() {
        try {
            ad adVar = this.f5370c;
            int i = this.f5368a;
            this.f5368a = i + 1;
            return adVar.a(i);
        } catch (IndexOutOfBoundsException e) {
            throw new NoSuchElementException(e.getMessage());
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f5368a < this.f5369b;
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        return Byte.valueOf(a());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
