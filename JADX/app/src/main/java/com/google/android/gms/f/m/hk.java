package com.google.android.gms.f.m;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
class hk<E> extends hl<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Object[] f7339a = new Object[4];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f7340b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f7341c;

    hk(int i) {
    }

    private final void a(int i) {
        Object[] objArr = this.f7339a;
        int length = objArr.length;
        if (length >= i) {
            if (this.f7341c) {
                this.f7339a = (Object[]) objArr.clone();
                this.f7341c = false;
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
        this.f7339a = Arrays.copyOf(objArr, i2);
        this.f7341c = false;
    }

    public final hk<E> a(E e) {
        Objects.requireNonNull(e);
        a(this.f7340b + 1);
        Object[] objArr = this.f7339a;
        int i = this.f7340b;
        this.f7340b = i + 1;
        objArr[i] = e;
        return this;
    }
}
