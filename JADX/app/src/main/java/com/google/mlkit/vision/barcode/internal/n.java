package com.google.mlkit.vision.barcode.internal;

import android.content.Context;
import android.media.Image;
import android.os.Build;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.q;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.f.l.mr;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class n implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f10916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f10917b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.gms.f.l.e f10918c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.gms.f.l.g f10919d;

    n(Context context, com.google.mlkit.vision.barcode.c cVar) {
        com.google.android.gms.f.l.e eVar = new com.google.android.gms.f.l.e();
        this.f10918c = eVar;
        this.f10917b = context;
        eVar.f6481a = cVar.a();
    }

    @Override // com.google.mlkit.vision.barcode.internal.i
    public final List<com.google.mlkit.vision.barcode.a> a(com.google.mlkit.vision.common.a aVar) throws com.google.mlkit.common.a {
        mr[] mrVarArrB;
        if (this.f10919d == null) {
            a();
        }
        com.google.android.gms.f.l.g gVar = this.f10919d;
        if (gVar == null) {
            throw new com.google.mlkit.common.a("Waiting for the barcode module to be downloaded. Please wait.", 14);
        }
        com.google.android.gms.f.l.g gVar2 = (com.google.android.gms.f.l.g) q.a(gVar);
        com.google.android.gms.f.l.k kVar = new com.google.android.gms.f.l.k(aVar.e(), aVar.f(), 0, 0L, com.google.mlkit.vision.common.internal.b.a(aVar.g()));
        try {
            int iH = aVar.h();
            if (iH == -1) {
                mrVarArrB = gVar2.b(com.google.android.gms.e.d.a(aVar.a()), kVar);
            } else {
                if (iH != 17) {
                    if (iH != 35) {
                        if (iH == 842094169) {
                            mrVarArrB = gVar2.a(com.google.android.gms.e.d.a(com.google.mlkit.vision.common.internal.d.a().a(aVar, false)), kVar);
                        }
                        int iH2 = aVar.h();
                        StringBuilder sb = new StringBuilder(37);
                        sb.append("Unsupported image format: ");
                        sb.append(iH2);
                        throw new com.google.mlkit.common.a(sb.toString(), 3);
                    }
                    if (Build.VERSION.SDK_INT >= 19) {
                        Image.Plane[] planeArr = (Image.Plane[]) q.a(aVar.c());
                        kVar.f6850a = planeArr[0].getRowStride();
                        mrVarArrB = gVar2.a(com.google.android.gms.e.d.a(planeArr[0].getBuffer()), kVar);
                    }
                    int iH22 = aVar.h();
                    StringBuilder sb2 = new StringBuilder(37);
                    sb2.append("Unsupported image format: ");
                    sb2.append(iH22);
                    throw new com.google.mlkit.common.a(sb2.toString(), 3);
                }
                mrVarArrB = gVar2.a(com.google.android.gms.e.d.a(aVar.d()), kVar);
            }
            ArrayList arrayList = new ArrayList();
            for (mr mrVar : mrVarArrB) {
                arrayList.add(new com.google.mlkit.vision.barcode.a(new m(mrVar)));
            }
            return arrayList;
        } catch (RemoteException e) {
            throw new com.google.mlkit.common.a("Failed to detect with legacy barcode detector", 13, e);
        }
    }

    @Override // com.google.mlkit.vision.barcode.internal.i
    public final boolean a() throws com.google.mlkit.common.a {
        if (this.f10919d != null) {
            return false;
        }
        try {
            com.google.android.gms.f.l.g gVarA = com.google.android.gms.f.l.i.a(DynamiteModule.a(this.f10917b, DynamiteModule.f5311a, "com.google.android.gms.vision.dynamite").a("com.google.android.gms.vision.barcode.ChimeraNativeBarcodeDetectorCreator")).a(com.google.android.gms.e.d.a(this.f10917b), this.f10918c);
            this.f10919d = gVarA;
            if (gVarA == null && !this.f10916a) {
                Log.d("LegacyBarcodeScanner", "Request optional module download.");
                com.google.mlkit.common.b.m.a(this.f10917b, "barcode");
                this.f10916a = true;
            }
            return false;
        } catch (RemoteException e) {
            throw new com.google.mlkit.common.a("Failed to create legacy barcode detector.", 13, e);
        } catch (DynamiteModule.a e2) {
            throw new com.google.mlkit.common.a("Failed to load deprecated vision dynamite module.", 13, e2);
        }
    }

    @Override // com.google.mlkit.vision.barcode.internal.i
    public final void b() {
        com.google.android.gms.f.l.g gVar = this.f10919d;
        if (gVar != null) {
            try {
                gVar.b();
            } catch (RemoteException e) {
                Log.e("LegacyBarcodeScanner", "Failed to release legacy barcode detector.", e);
            }
            this.f10919d = null;
        }
    }
}
