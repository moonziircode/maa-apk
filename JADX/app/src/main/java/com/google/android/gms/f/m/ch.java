package com.google.android.gms.f.m;

import com.google.firebase.b.d;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
final class ch implements com.google.firebase.b.e<er> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final ch f7133a = new ch();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.firebase.b.d f7134b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.firebase.b.d f7135c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.firebase.b.d f7136d;
    private static final com.google.firebase.b.d e;
    private static final com.google.firebase.b.d f;
    private static final com.google.firebase.b.d g;
    private static final com.google.firebase.b.d h;

    static {
        d.a aVarB = com.google.firebase.b.d.b("durationMs");
        h hVar = new h();
        hVar.a(1);
        f7134b = aVarB.a(hVar.a()).a();
        d.a aVarB2 = com.google.firebase.b.d.b("imageSource");
        h hVar2 = new h();
        hVar2.a(2);
        f7135c = aVarB2.a(hVar2.a()).a();
        d.a aVarB3 = com.google.firebase.b.d.b("imageFormat");
        h hVar3 = new h();
        hVar3.a(3);
        f7136d = aVarB3.a(hVar3.a()).a();
        d.a aVarB4 = com.google.firebase.b.d.b("imageByteSize");
        h hVar4 = new h();
        hVar4.a(4);
        e = aVarB4.a(hVar4.a()).a();
        d.a aVarB5 = com.google.firebase.b.d.b("imageWidth");
        h hVar5 = new h();
        hVar5.a(5);
        f = aVarB5.a(hVar5.a()).a();
        d.a aVarB6 = com.google.firebase.b.d.b("imageHeight");
        h hVar6 = new h();
        hVar6.a(6);
        g = aVarB6.a(hVar6.a()).a();
        d.a aVarB7 = com.google.firebase.b.d.b("rotationDegrees");
        h hVar7 = new h();
        hVar7.a(7);
        h = aVarB7.a(hVar7.a()).a();
    }

    private ch() {
    }

    @Override // com.google.firebase.b.b
    public final /* synthetic */ void encode(Object obj, com.google.firebase.b.f fVar) throws IOException {
        er erVar = (er) obj;
        com.google.firebase.b.f fVar2 = fVar;
        fVar2.a(f7134b, erVar.a());
        fVar2.a(f7135c, erVar.b());
        fVar2.a(f7136d, erVar.c());
        fVar2.a(e, erVar.d());
        fVar2.a(f, erVar.e());
        fVar2.a(g, erVar.f());
        fVar2.a(h, erVar.g());
    }
}
