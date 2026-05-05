package com.google.android.gms.f.l;

import com.google.firebase.b.d;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
final class fk implements com.google.firebase.b.e<ht> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final fk f6620a = new fk();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.firebase.b.d f6621b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.firebase.b.d f6622c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.firebase.b.d f6623d;
    private static final com.google.firebase.b.d e;
    private static final com.google.firebase.b.d f;
    private static final com.google.firebase.b.d g;

    static {
        d.a aVarB = com.google.firebase.b.d.b("maxMs");
        cm cmVar = new cm();
        cmVar.a(1);
        f6621b = aVarB.a(cmVar.a()).a();
        d.a aVarB2 = com.google.firebase.b.d.b("minMs");
        cm cmVar2 = new cm();
        cmVar2.a(2);
        f6622c = aVarB2.a(cmVar2.a()).a();
        d.a aVarB3 = com.google.firebase.b.d.b("avgMs");
        cm cmVar3 = new cm();
        cmVar3.a(3);
        f6623d = aVarB3.a(cmVar3.a()).a();
        d.a aVarB4 = com.google.firebase.b.d.b("firstQuartileMs");
        cm cmVar4 = new cm();
        cmVar4.a(4);
        e = aVarB4.a(cmVar4.a()).a();
        d.a aVarB5 = com.google.firebase.b.d.b("medianMs");
        cm cmVar5 = new cm();
        cmVar5.a(5);
        f = aVarB5.a(cmVar5.a()).a();
        d.a aVarB6 = com.google.firebase.b.d.b("thirdQuartileMs");
        cm cmVar6 = new cm();
        cmVar6.a(6);
        g = aVarB6.a(cmVar6.a()).a();
    }

    private fk() {
    }

    @Override // com.google.firebase.b.b
    public final /* synthetic */ void encode(Object obj, com.google.firebase.b.f fVar) throws IOException {
        ht htVar = (ht) obj;
        com.google.firebase.b.f fVar2 = fVar;
        fVar2.a(f6621b, htVar.a());
        fVar2.a(f6622c, htVar.b());
        fVar2.a(f6623d, htVar.c());
        fVar2.a(e, htVar.d());
        fVar2.a(f, htVar.e());
        fVar2.a(g, htVar.f());
    }
}
