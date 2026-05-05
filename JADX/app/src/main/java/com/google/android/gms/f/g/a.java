package com.google.android.gms.f.g;

import com.google.firebase.b.d;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
final class a implements com.google.firebase.b.e<com.google.firebase.messaging.a.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final a f5728a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.firebase.b.d f5729b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.firebase.b.d f5730c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.firebase.b.d f5731d;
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
    private static final com.google.firebase.b.d o;
    private static final com.google.firebase.b.d p;

    static {
        d.a aVarB = com.google.firebase.b.d.b("projectNumber");
        ab abVar = new ab();
        abVar.a(1);
        f5729b = aVarB.a(abVar.a()).a();
        d.a aVarB2 = com.google.firebase.b.d.b("messageId");
        ab abVar2 = new ab();
        abVar2.a(2);
        f5730c = aVarB2.a(abVar2.a()).a();
        d.a aVarB3 = com.google.firebase.b.d.b("instanceId");
        ab abVar3 = new ab();
        abVar3.a(3);
        f5731d = aVarB3.a(abVar3.a()).a();
        d.a aVarB4 = com.google.firebase.b.d.b("messageType");
        ab abVar4 = new ab();
        abVar4.a(4);
        e = aVarB4.a(abVar4.a()).a();
        d.a aVarB5 = com.google.firebase.b.d.b("sdkPlatform");
        ab abVar5 = new ab();
        abVar5.a(5);
        f = aVarB5.a(abVar5.a()).a();
        d.a aVarB6 = com.google.firebase.b.d.b("packageName");
        ab abVar6 = new ab();
        abVar6.a(6);
        g = aVarB6.a(abVar6.a()).a();
        d.a aVarB7 = com.google.firebase.b.d.b("collapseKey");
        ab abVar7 = new ab();
        abVar7.a(7);
        h = aVarB7.a(abVar7.a()).a();
        d.a aVarB8 = com.google.firebase.b.d.b("priority");
        ab abVar8 = new ab();
        abVar8.a(8);
        i = aVarB8.a(abVar8.a()).a();
        d.a aVarB9 = com.google.firebase.b.d.b("ttl");
        ab abVar9 = new ab();
        abVar9.a(9);
        j = aVarB9.a(abVar9.a()).a();
        d.a aVarB10 = com.google.firebase.b.d.b("topic");
        ab abVar10 = new ab();
        abVar10.a(10);
        k = aVarB10.a(abVar10.a()).a();
        d.a aVarB11 = com.google.firebase.b.d.b("bulkId");
        ab abVar11 = new ab();
        abVar11.a(11);
        l = aVarB11.a(abVar11.a()).a();
        d.a aVarB12 = com.google.firebase.b.d.b("event");
        ab abVar12 = new ab();
        abVar12.a(12);
        m = aVarB12.a(abVar12.a()).a();
        d.a aVarB13 = com.google.firebase.b.d.b("analyticsLabel");
        ab abVar13 = new ab();
        abVar13.a(13);
        n = aVarB13.a(abVar13.a()).a();
        d.a aVarB14 = com.google.firebase.b.d.b("campaignId");
        ab abVar14 = new ab();
        abVar14.a(14);
        o = aVarB14.a(abVar14.a()).a();
        d.a aVarB15 = com.google.firebase.b.d.b("composerLabel");
        ab abVar15 = new ab();
        abVar15.a(15);
        p = aVarB15.a(abVar15.a()).a();
    }

    private a() {
    }

    @Override // com.google.firebase.b.b
    public final /* synthetic */ void encode(Object obj, com.google.firebase.b.f fVar) throws IOException {
        com.google.firebase.messaging.a.a aVar = (com.google.firebase.messaging.a.a) obj;
        com.google.firebase.b.f fVar2 = fVar;
        fVar2.a(f5729b, aVar.b());
        fVar2.a(f5730c, aVar.c());
        fVar2.a(f5731d, aVar.d());
        fVar2.a(e, aVar.e());
        fVar2.a(f, aVar.f());
        fVar2.a(g, aVar.g());
        fVar2.a(h, aVar.h());
        fVar2.a(i, aVar.i());
        fVar2.a(j, aVar.j());
        fVar2.a(k, aVar.k());
        fVar2.a(l, aVar.l());
        fVar2.a(m, aVar.m());
        fVar2.a(n, aVar.n());
        fVar2.a(o, aVar.o());
        fVar2.a(p, aVar.p());
    }
}
