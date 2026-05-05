package com.google.android.gms.f.m;

import com.google.firebase.b.d;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
final class dp implements com.google.firebase.b.e<ge> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final dp f7253a = new dp();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.firebase.b.d f7254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.firebase.b.d f7255c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.firebase.b.d f7256d;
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
        h hVar = new h();
        hVar.a(1);
        f7254b = aVarB.a(hVar.a()).a();
        d.a aVarB2 = com.google.firebase.b.d.b("appVersion");
        h hVar2 = new h();
        hVar2.a(2);
        f7255c = aVarB2.a(hVar2.a()).a();
        d.a aVarB3 = com.google.firebase.b.d.b("firebaseProjectId");
        h hVar3 = new h();
        hVar3.a(3);
        f7256d = aVarB3.a(hVar3.a()).a();
        d.a aVarB4 = com.google.firebase.b.d.b("mlSdkVersion");
        h hVar4 = new h();
        hVar4.a(4);
        e = aVarB4.a(hVar4.a()).a();
        d.a aVarB5 = com.google.firebase.b.d.b("tfliteSchemaVersion");
        h hVar5 = new h();
        hVar5.a(5);
        f = aVarB5.a(hVar5.a()).a();
        d.a aVarB6 = com.google.firebase.b.d.b("gcmSenderId");
        h hVar6 = new h();
        hVar6.a(6);
        g = aVarB6.a(hVar6.a()).a();
        d.a aVarB7 = com.google.firebase.b.d.b("apiKey");
        h hVar7 = new h();
        hVar7.a(7);
        h = aVarB7.a(hVar7.a()).a();
        d.a aVarB8 = com.google.firebase.b.d.b("languages");
        h hVar8 = new h();
        hVar8.a(8);
        i = aVarB8.a(hVar8.a()).a();
        d.a aVarB9 = com.google.firebase.b.d.b("mlSdkInstanceId");
        h hVar9 = new h();
        hVar9.a(9);
        j = aVarB9.a(hVar9.a()).a();
        d.a aVarB10 = com.google.firebase.b.d.b("isClearcutClient");
        h hVar10 = new h();
        hVar10.a(10);
        k = aVarB10.a(hVar10.a()).a();
        d.a aVarB11 = com.google.firebase.b.d.b("isStandaloneMlkit");
        h hVar11 = new h();
        hVar11.a(11);
        l = aVarB11.a(hVar11.a()).a();
        d.a aVarB12 = com.google.firebase.b.d.b("isJsonLogging");
        h hVar12 = new h();
        hVar12.a(12);
        m = aVarB12.a(hVar12.a()).a();
        d.a aVarB13 = com.google.firebase.b.d.b("buildLevel");
        h hVar13 = new h();
        hVar13.a(13);
        n = aVarB13.a(hVar13.a()).a();
    }

    private dp() {
    }

    @Override // com.google.firebase.b.b
    public final /* synthetic */ void encode(Object obj, com.google.firebase.b.f fVar) throws IOException {
        ge geVar = (ge) obj;
        com.google.firebase.b.f fVar2 = fVar;
        fVar2.a(f7254b, geVar.a());
        fVar2.a(f7255c, geVar.b());
        fVar2.a(f7256d, (Object) null);
        fVar2.a(e, geVar.c());
        fVar2.a(f, geVar.d());
        fVar2.a(g, (Object) null);
        fVar2.a(h, (Object) null);
        fVar2.a(i, geVar.e());
        fVar2.a(j, geVar.f());
        fVar2.a(k, geVar.g());
        fVar2.a(l, geVar.h());
        fVar2.a(m, geVar.i());
        fVar2.a(n, geVar.j());
    }
}
