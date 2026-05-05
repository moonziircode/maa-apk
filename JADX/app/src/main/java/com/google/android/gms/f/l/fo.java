package com.google.android.gms.f.l;

import com.google.firebase.b.d;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
final class fo implements com.google.firebase.b.e<ib> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final fo f6636a = new fo();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.firebase.b.d f6637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.firebase.b.d f6638c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.firebase.b.d f6639d;
    private static final com.google.firebase.b.d e;
    private static final com.google.firebase.b.d f;
    private static final com.google.firebase.b.d g;
    private static final com.google.firebase.b.d h;
    private static final com.google.firebase.b.d i;
    private static final com.google.firebase.b.d j;
    private static final com.google.firebase.b.d k;

    static {
        d.a aVarB = com.google.firebase.b.d.b("durationMs");
        cm cmVar = new cm();
        cmVar.a(1);
        f6637b = aVarB.a(cmVar.a()).a();
        d.a aVarB2 = com.google.firebase.b.d.b("errorCode");
        cm cmVar2 = new cm();
        cmVar2.a(2);
        f6638c = aVarB2.a(cmVar2.a()).a();
        d.a aVarB3 = com.google.firebase.b.d.b("isColdCall");
        cm cmVar3 = new cm();
        cmVar3.a(3);
        f6639d = aVarB3.a(cmVar3.a()).a();
        d.a aVarB4 = com.google.firebase.b.d.b("autoManageModelOnBackground");
        cm cmVar4 = new cm();
        cmVar4.a(4);
        e = aVarB4.a(cmVar4.a()).a();
        d.a aVarB5 = com.google.firebase.b.d.b("autoManageModelOnLowMemory");
        cm cmVar5 = new cm();
        cmVar5.a(5);
        f = aVarB5.a(cmVar5.a()).a();
        d.a aVarB6 = com.google.firebase.b.d.b("isNnApiEnabled");
        cm cmVar6 = new cm();
        cmVar6.a(6);
        g = aVarB6.a(cmVar6.a()).a();
        d.a aVarB7 = com.google.firebase.b.d.b("eventsCount");
        cm cmVar7 = new cm();
        cmVar7.a(7);
        h = aVarB7.a(cmVar7.a()).a();
        d.a aVarB8 = com.google.firebase.b.d.b("otherErrors");
        cm cmVar8 = new cm();
        cmVar8.a(8);
        i = aVarB8.a(cmVar8.a()).a();
        d.a aVarB9 = com.google.firebase.b.d.b("remoteConfigValueForAcceleration");
        cm cmVar9 = new cm();
        cmVar9.a(9);
        j = aVarB9.a(cmVar9.a()).a();
        d.a aVarB10 = com.google.firebase.b.d.b("isAccelerated");
        cm cmVar10 = new cm();
        cmVar10.a(10);
        k = aVarB10.a(cmVar10.a()).a();
    }

    private fo() {
    }

    @Override // com.google.firebase.b.b
    public final /* synthetic */ void encode(Object obj, com.google.firebase.b.f fVar) throws IOException {
        ib ibVar = (ib) obj;
        com.google.firebase.b.f fVar2 = fVar;
        fVar2.a(f6637b, ibVar.a());
        fVar2.a(f6638c, ibVar.b());
        fVar2.a(f6639d, ibVar.c());
        fVar2.a(e, ibVar.d());
        fVar2.a(f, ibVar.e());
        fVar2.a(g, (Object) null);
        fVar2.a(h, (Object) null);
        fVar2.a(i, (Object) null);
        fVar2.a(j, (Object) null);
        fVar2.a(k, (Object) null);
    }
}
