package com.google.mlkit.vision.barcode;

import com.google.android.gms.common.internal.q;
import com.google.mlkit.vision.barcode.internal.j;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f10886a;

    public a(j jVar) {
        this.f10886a = (j) q.a(jVar);
    }

    public String a() {
        return this.f10886a.a();
    }

    public int b() {
        int iB = this.f10886a.b();
        if (iB > 4096 || iB == 0) {
            return -1;
        }
        return iB;
    }

    public int c() {
        return this.f10886a.c();
    }
}
