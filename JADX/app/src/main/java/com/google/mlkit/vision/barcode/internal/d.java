package com.google.mlkit.vision.barcode.internal;

import com.google.android.gms.f.l.la;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f10899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.mlkit.common.b.d f10900b;

    d(e eVar, com.google.mlkit.common.b.d dVar) {
        this.f10899a = eVar;
        this.f10900b = dVar;
    }

    public final BarcodeScannerImpl a() {
        return a(BarcodeScannerImpl.f10892b);
    }

    public final BarcodeScannerImpl a(com.google.mlkit.vision.barcode.c cVar) {
        return new BarcodeScannerImpl(cVar, this.f10899a.b(cVar), this.f10900b.a(cVar.b()), la.a(a.a()));
    }
}
