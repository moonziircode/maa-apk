package com.google.mlkit.vision.barcode.internal;

import com.google.android.gms.f.l.ih;
import com.google.android.gms.f.l.ik;
import com.google.android.gms.f.l.iu;
import com.google.android.gms.f.l.iv;
import com.google.android.gms.f.l.kp;
import com.google.android.gms.f.l.kq;
import com.google.mlkit.vision.barcode.c;
import com.google.mlkit.vision.common.internal.MobileVisionBase;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public class BarcodeScannerImpl extends MobileVisionBase<List<com.google.mlkit.vision.barcode.a>> implements com.google.mlkit.vision.barcode.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.mlkit.vision.barcode.c f10892b = new c.a().a();

    BarcodeScannerImpl(com.google.mlkit.vision.barcode.c cVar, h hVar, Executor executor, kp kpVar) {
        super(hVar, executor);
        iu iuVar = new iu();
        iuVar.a(a.a(cVar));
        iv ivVarA = iuVar.a();
        ik ikVar = new ik();
        ikVar.a(ivVarA);
        kpVar.a(kq.a(ikVar), ih.ON_DEVICE_BARCODE_CREATE);
    }

    @Override // com.google.mlkit.vision.barcode.b
    public final com.google.android.gms.j.l<List<com.google.mlkit.vision.barcode.a>> a(com.google.mlkit.vision.common.a aVar) {
        return super.b(aVar);
    }
}
