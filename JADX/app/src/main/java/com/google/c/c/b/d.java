package com.google.c.c.b;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f9218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<b> f9219b;

    public d(a aVar) {
        this.f9218a = aVar;
        ArrayList arrayList = new ArrayList();
        this.f9219b = arrayList;
        arrayList.add(new b(aVar, new int[]{1}));
    }

    private b a(int i) {
        if (i >= this.f9219b.size()) {
            List<b> list = this.f9219b;
            b bVarB = list.get(list.size() - 1);
            for (int size = this.f9219b.size(); size <= i; size++) {
                a aVar = this.f9218a;
                bVarB = bVarB.b(new b(aVar, new int[]{1, aVar.a((size - 1) + aVar.d())}));
                this.f9219b.add(bVarB);
            }
        }
        return this.f9219b.get(i);
    }

    public void a(int[] iArr, int i) {
        if (i == 0) {
            throw new IllegalArgumentException("No error correction bytes");
        }
        int length = iArr.length - i;
        if (length <= 0) {
            throw new IllegalArgumentException("No data bytes provided");
        }
        b bVarA = a(i);
        int[] iArr2 = new int[length];
        System.arraycopy(iArr, 0, iArr2, 0, length);
        int[] iArrA = new b(this.f9218a, iArr2).a(i, 1).c(bVarA)[1].a();
        int length2 = i - iArrA.length;
        for (int i2 = 0; i2 < length2; i2++) {
            iArr[length + i2] = 0;
        }
        System.arraycopy(iArrA, 0, iArr, length + length2, iArrA.length);
    }
}
