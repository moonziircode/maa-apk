package com.google.android.gms.f.l;

import com.google.firebase.b.d;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
final class fz implements com.google.firebase.b.e<iv> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final fz f6678a = new fz();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.firebase.b.d f6679b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.firebase.b.d f6680c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.firebase.b.d f6681d;
    private static final com.google.firebase.b.d e;
    private static final com.google.firebase.b.d f;

    static {
        d.a aVarB = com.google.firebase.b.d.b("inferenceCommonLogEvent");
        cm cmVar = new cm();
        cmVar.a(1);
        f6679b = aVarB.a(cmVar.a()).a();
        d.a aVarB2 = com.google.firebase.b.d.b("options");
        cm cmVar2 = new cm();
        cmVar2.a(2);
        f6680c = aVarB2.a(cmVar2.a()).a();
        d.a aVarB3 = com.google.firebase.b.d.b("detectedBarcodeFormats");
        cm cmVar3 = new cm();
        cmVar3.a(3);
        f6681d = aVarB3.a(cmVar3.a()).a();
        d.a aVarB4 = com.google.firebase.b.d.b("detectedBarcodeValueTypes");
        cm cmVar4 = new cm();
        cmVar4.a(4);
        e = aVarB4.a(cmVar4.a()).a();
        d.a aVarB5 = com.google.firebase.b.d.b("imageInfo");
        cm cmVar5 = new cm();
        cmVar5.a(5);
        f = aVarB5.a(cmVar5.a()).a();
    }

    private fz() {
    }

    @Override // com.google.firebase.b.b
    public final /* synthetic */ void encode(Object obj, com.google.firebase.b.f fVar) throws IOException {
        iv ivVar = (iv) obj;
        com.google.firebase.b.f fVar2 = fVar;
        fVar2.a(f6679b, ivVar.a());
        fVar2.a(f6680c, ivVar.b());
        fVar2.a(f6681d, ivVar.c());
        fVar2.a(e, ivVar.d());
        fVar2.a(f, ivVar.e());
    }
}
