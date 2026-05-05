package com.google.android.gms.f.l;

import com.google.firebase.b.d;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
final class eb implements com.google.firebase.b.e<df> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final eb f6487a = new eb();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.firebase.b.d f6488b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.firebase.b.d f6489c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.firebase.b.d f6490d;
    private static final com.google.firebase.b.d e;
    private static final com.google.firebase.b.d f;
    private static final com.google.firebase.b.d g;
    private static final com.google.firebase.b.d h;

    static {
        d.a aVarB = com.google.firebase.b.d.b("errorCode");
        cm cmVar = new cm();
        cmVar.a(1);
        f6488b = aVarB.a(cmVar.a()).a();
        d.a aVarB2 = com.google.firebase.b.d.b("hasResult");
        cm cmVar2 = new cm();
        cmVar2.a(2);
        f6489c = aVarB2.a(cmVar2.a()).a();
        d.a aVarB3 = com.google.firebase.b.d.b("isColdCall");
        cm cmVar3 = new cm();
        cmVar3.a(3);
        f6490d = aVarB3.a(cmVar3.a()).a();
        d.a aVarB4 = com.google.firebase.b.d.b("imageInfo");
        cm cmVar4 = new cm();
        cmVar4.a(4);
        e = aVarB4.a(cmVar4.a()).a();
        d.a aVarB5 = com.google.firebase.b.d.b("options");
        cm cmVar5 = new cm();
        cmVar5.a(5);
        f = aVarB5.a(cmVar5.a()).a();
        d.a aVarB6 = com.google.firebase.b.d.b("detectedBarcodeFormats");
        cm cmVar6 = new cm();
        cmVar6.a(6);
        g = aVarB6.a(cmVar6.a()).a();
        d.a aVarB7 = com.google.firebase.b.d.b("detectedBarcodeValueTypes");
        cm cmVar7 = new cm();
        cmVar7.a(7);
        h = aVarB7.a(cmVar7.a()).a();
    }

    private eb() {
    }

    @Override // com.google.firebase.b.b
    public final /* synthetic */ void encode(Object obj, com.google.firebase.b.f fVar) throws IOException {
        df dfVar = (df) obj;
        com.google.firebase.b.f fVar2 = fVar;
        fVar2.a(f6488b, dfVar.a());
        fVar2.a(f6489c, (Object) null);
        fVar2.a(f6490d, dfVar.b());
        fVar2.a(e, dfVar.c());
        fVar2.a(f, dfVar.d());
        fVar2.a(g, dfVar.e());
        fVar2.a(h, dfVar.f());
    }
}
