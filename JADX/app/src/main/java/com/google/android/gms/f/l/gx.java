package com.google.android.gms.f.l;

import com.google.firebase.b.d;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
final class gx implements com.google.firebase.b.e<jv> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final gx f6762a = new gx();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.firebase.b.d f6763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.firebase.b.d f6764c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.firebase.b.d f6765d;
    private static final com.google.firebase.b.d e;
    private static final com.google.firebase.b.d f;
    private static final com.google.firebase.b.d g;
    private static final com.google.firebase.b.d h;
    private static final com.google.firebase.b.d i;
    private static final com.google.firebase.b.d j;
    private static final com.google.firebase.b.d k;
    private static final com.google.firebase.b.d l;
    private static final com.google.firebase.b.d m;
    private static final com.google.firebase.b.d n;

    static {
        d.a aVarB = com.google.firebase.b.d.b("appId");
        cm cmVar = new cm();
        cmVar.a(1);
        f6763b = aVarB.a(cmVar.a()).a();
        d.a aVarB2 = com.google.firebase.b.d.b("appVersion");
        cm cmVar2 = new cm();
        cmVar2.a(2);
        f6764c = aVarB2.a(cmVar2.a()).a();
        d.a aVarB3 = com.google.firebase.b.d.b("firebaseProjectId");
        cm cmVar3 = new cm();
        cmVar3.a(3);
        f6765d = aVarB3.a(cmVar3.a()).a();
        d.a aVarB4 = com.google.firebase.b.d.b("mlSdkVersion");
        cm cmVar4 = new cm();
        cmVar4.a(4);
        e = aVarB4.a(cmVar4.a()).a();
        d.a aVarB5 = com.google.firebase.b.d.b("tfliteSchemaVersion");
        cm cmVar5 = new cm();
        cmVar5.a(5);
        f = aVarB5.a(cmVar5.a()).a();
        d.a aVarB6 = com.google.firebase.b.d.b("gcmSenderId");
        cm cmVar6 = new cm();
        cmVar6.a(6);
        g = aVarB6.a(cmVar6.a()).a();
        d.a aVarB7 = com.google.firebase.b.d.b("apiKey");
        cm cmVar7 = new cm();
        cmVar7.a(7);
        h = aVarB7.a(cmVar7.a()).a();
        d.a aVarB8 = com.google.firebase.b.d.b("languages");
        cm cmVar8 = new cm();
        cmVar8.a(8);
        i = aVarB8.a(cmVar8.a()).a();
        d.a aVarB9 = com.google.firebase.b.d.b("mlSdkInstanceId");
        cm cmVar9 = new cm();
        cmVar9.a(9);
        j = aVarB9.a(cmVar9.a()).a();
        d.a aVarB10 = com.google.firebase.b.d.b("isClearcutClient");
        cm cmVar10 = new cm();
        cmVar10.a(10);
        k = aVarB10.a(cmVar10.a()).a();
        d.a aVarB11 = com.google.firebase.b.d.b("isStandaloneMlkit");
        cm cmVar11 = new cm();
        cmVar11.a(11);
        l = aVarB11.a(cmVar11.a()).a();
        d.a aVarB12 = com.google.firebase.b.d.b("isJsonLogging");
        cm cmVar12 = new cm();
        cmVar12.a(12);
        m = aVarB12.a(cmVar12.a()).a();
        d.a aVarB13 = com.google.firebase.b.d.b("buildLevel");
        cm cmVar13 = new cm();
        cmVar13.a(13);
        n = aVarB13.a(cmVar13.a()).a();
    }

    private gx() {
    }

    @Override // com.google.firebase.b.b
    public final /* synthetic */ void encode(Object obj, com.google.firebase.b.f fVar) throws IOException {
        jv jvVar = (jv) obj;
        com.google.firebase.b.f fVar2 = fVar;
        fVar2.a(f6763b, jvVar.a());
        fVar2.a(f6764c, jvVar.b());
        fVar2.a(f6765d, (Object) null);
        fVar2.a(e, jvVar.c());
        fVar2.a(f, jvVar.d());
        fVar2.a(g, (Object) null);
        fVar2.a(h, (Object) null);
        fVar2.a(i, jvVar.e());
        fVar2.a(j, jvVar.f());
        fVar2.a(k, jvVar.g());
        fVar2.a(l, jvVar.h());
        fVar2.a(m, jvVar.i());
        fVar2.a(n, jvVar.j());
    }
}
