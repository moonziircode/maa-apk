package com.google.android.gms.f.l;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
class aw<E> extends ax<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Object[] f6389a = new Object[4];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f6390b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f6391c;

    aw(int i) {
    }

    private final void a(int i) {
        Object[] objArr = this.f6389a;
        int length = objArr.length;
        if (length >= i) {
            if (this.f6391c) {
                this.f6389a = (Object[]) objArr.clone();
                this.f6391c = false;
                return;
            }
            return;
        }
        int i2 = length + (length >> 1) + 1;
        if (i2 < i) {
            int iHighestOneBit = Integer.highestOneBit(i - 1);
            i2 = iHighestOneBit + iHighestOneBit;
        }
        if (i2 < 0) {
            i2 = Reader.READ_DONE;
        }
        this.f6389a = Arrays.copyOf(objArr, i2);
        this.f6391c = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ax<E> a(Iterable<? extends E> iterable) {
        if (iterable instanceof Collection) {
            a(this.f6390b + iterable.size());
            if (iterable instanceof ay) {
                this.f6390b = ((ay) iterable).a(this.f6389a, this.f6390b);
                return this;
            }
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            b(it.next());
        }
        return this;
    }

    @Override // com.google.android.gms.f.l.ax
    public /* bridge */ /* synthetic */ ax b(Object obj) {
        throw null;
    }

    public final aw<E> a(E e) {
        Objects.requireNonNull(e);
        a(this.f6390b + 1);
        Object[] objArr = this.f6389a;
        int i = this.f6390b;
        this.f6390b = i + 1;
        objArr[i] = e;
        return this;
    }
}
