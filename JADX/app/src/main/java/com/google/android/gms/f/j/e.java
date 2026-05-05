package com.google.android.gms.f.j;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
final class e implements Iterator<q> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ f f5941a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5942b = 0;

    e(f fVar) {
        this.f5941a = fVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f5942b < this.f5941a.b();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ q next() {
        if (this.f5942b < this.f5941a.b()) {
            f fVar = this.f5941a;
            int i = this.f5942b;
            this.f5942b = i + 1;
            return fVar.a(i);
        }
        int i2 = this.f5942b;
        StringBuilder sb = new StringBuilder(32);
        sb.append("Out of bounds index: ");
        sb.append(i2);
        throw new NoSuchElementException(sb.toString());
    }
}
