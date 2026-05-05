package com.google.mlkit.vision.barcode.internal;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends com.google.mlkit.common.b.e<com.google.mlkit.vision.barcode.c, h> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.mlkit.common.b.i f10901a;

    public e(com.google.mlkit.common.b.i iVar) {
        this.f10901a = iVar;
    }

    @Override // com.google.mlkit.common.b.e
    protected final /* synthetic */ h a(com.google.mlkit.vision.barcode.c cVar) {
        com.google.mlkit.vision.barcode.c cVar2 = cVar;
        Context contextB = this.f10901a.b();
        return new h(this.f10901a, cVar2, (l.a(contextB) || com.google.android.gms.common.f.b().c(contextB) >= 204490000) ? new l(contextB, cVar2) : new n(contextB, cVar2));
    }
}
