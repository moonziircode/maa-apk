package com.google.mlkit.vision.barcode.internal;

import android.content.Context;
import android.media.Image;
import android.os.Build;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.common.internal.q;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import com.google.android.gms.f.l.lr;
import com.google.android.gms.f.l.lt;
import com.google.android.gms.f.l.md;
import com.google.android.gms.f.l.mf;
import com.google.android.gms.f.l.mn;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class l implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private md f10911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f10912b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f10913c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Context f10914d;
    private final com.google.mlkit.vision.barcode.c e;

    l(Context context, com.google.mlkit.vision.barcode.c cVar) {
        this.f10914d = context;
        this.e = cVar;
    }

    static boolean a(Context context) {
        return DynamiteModule.a(context, ModuleDescriptor.MODULE_ID) > 0;
    }

    final md a(DynamiteModule.b bVar, String str, String str2) throws DynamiteModule.a, RemoteException {
        return mf.asInterface(DynamiteModule.a(this.f10914d, bVar, str).a(str2)).newBarcodeScanner(com.google.android.gms.e.d.a(this.f10914d), new lt(this.e.a()));
    }

    @Override // com.google.mlkit.vision.barcode.internal.i
    public final List<com.google.mlkit.vision.barcode.a> a(com.google.mlkit.vision.common.a aVar) throws com.google.mlkit.common.a {
        if (this.f10911a == null && !this.f10912b) {
            a();
        }
        if (this.f10911a == null) {
            throw new com.google.mlkit.common.a("Waiting for the barcode module to be downloaded. Please wait.", 14);
        }
        int iE = aVar.e();
        if (aVar.h() == 35 && Build.VERSION.SDK_INT >= 19) {
            iE = ((Image.Plane[]) q.a(aVar.c()))[0].getRowStride();
        }
        mn mnVar = new mn(aVar.h(), iE, aVar.f(), com.google.mlkit.vision.common.internal.b.a(aVar.g()), SystemClock.elapsedRealtime());
        try {
            List<lr> listA = ((md) q.a(this.f10911a)).a(com.google.mlkit.vision.common.internal.e.a().a(aVar), mnVar);
            ArrayList arrayList = new ArrayList();
            Iterator<lr> it = listA.iterator();
            while (it.hasNext()) {
                arrayList.add(new com.google.mlkit.vision.barcode.a(new k(it.next())));
            }
            return arrayList;
        } catch (RemoteException e) {
            throw new com.google.mlkit.common.a("Failed to run barcode scanner.", 13, e);
        }
    }

    @Override // com.google.mlkit.vision.barcode.internal.i
    public final boolean a() throws com.google.mlkit.common.a {
        if (this.f10911a != null) {
            return this.f10912b;
        }
        if (a(this.f10914d)) {
            this.f10912b = true;
            try {
                md mdVarA = a(DynamiteModule.f5312b, ModuleDescriptor.MODULE_ID, "com.google.mlkit.vision.barcode.internal.ThickBarcodeScannerCreator");
                this.f10911a = mdVarA;
                mdVarA.b();
            } catch (RemoteException e) {
                throw new com.google.mlkit.common.a("Failed to init thick barcode scanner.", 14, e);
            } catch (DynamiteModule.a e2) {
                throw new com.google.mlkit.common.a("Failed to load the bundled barcode module.", 14, e2);
            }
        } else {
            this.f10912b = false;
            try {
                md mdVarA2 = a(DynamiteModule.f5311a, "com.google.android.gms.vision.barcode", "com.google.android.gms.vision.barcode.mlkit.BarcodeScannerCreator");
                this.f10911a = mdVarA2;
                mdVarA2.b();
            } catch (RemoteException e3) {
                throw new com.google.mlkit.common.a("Failed to init thin barcode scanner.", 13, e3);
            } catch (DynamiteModule.a unused) {
                if (!this.f10913c) {
                    com.google.mlkit.common.b.m.a(this.f10914d, "barcode");
                    this.f10913c = true;
                }
            }
        }
        return this.f10912b;
    }

    @Override // com.google.mlkit.vision.barcode.internal.i
    public final void b() {
        md mdVar = this.f10911a;
        if (mdVar != null) {
            try {
                mdVar.c();
            } catch (RemoteException e) {
                Log.e("DecoupledBarcodeScanner", "Failed to release barcode scanner.", e);
            }
            this.f10911a = null;
        }
    }
}
