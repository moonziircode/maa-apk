package com.google.android.gms.f.j;

/* JADX INFO: loaded from: classes.dex */
abstract class hn implements hp {
    hn() {
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Byte next() {
        return Byte.valueOf(a());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
