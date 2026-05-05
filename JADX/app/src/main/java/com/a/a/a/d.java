package com.a.a.a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static final Comparator<byte[]> f3581a = new Comparator<byte[]>() { // from class: com.a.a.a.d.1
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(byte[] bArr, byte[] bArr2) {
            return bArr.length - bArr2.length;
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<byte[]> f3582b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<byte[]> f3583c = new ArrayList(64);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f3584d = 0;
    private final int e;

    public d(int i) {
        this.e = i;
    }

    public synchronized byte[] a(int i) {
        for (int i2 = 0; i2 < this.f3583c.size(); i2++) {
            byte[] bArr = this.f3583c.get(i2);
            if (bArr.length >= i) {
                this.f3584d -= bArr.length;
                this.f3583c.remove(i2);
                this.f3582b.remove(bArr);
                return bArr;
            }
        }
        return new byte[i];
    }

    public synchronized void a(byte[] bArr) {
        if (bArr != null) {
            if (bArr.length <= this.e) {
                this.f3582b.add(bArr);
                int iBinarySearch = Collections.binarySearch(this.f3583c, bArr, f3581a);
                if (iBinarySearch < 0) {
                    iBinarySearch = (-iBinarySearch) - 1;
                }
                this.f3583c.add(iBinarySearch, bArr);
                this.f3584d += bArr.length;
                a();
            }
        }
    }

    private synchronized void a() {
        while (this.f3584d > this.e) {
            byte[] bArrRemove = this.f3582b.remove(0);
            this.f3583c.remove(bArrRemove);
            this.f3584d -= bArrRemove.length;
        }
    }
}
