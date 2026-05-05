package com.google.android.gms.f.l;

import com.google.firebase.b.d;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
final class ea implements com.google.firebase.b.e<dg> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final ea f6483a = new ea();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.firebase.b.d f6484b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.firebase.b.d f6485c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.firebase.b.d f6486d;

    static {
        d.a aVarB = com.google.firebase.b.d.b("logEventKey");
        cm cmVar = new cm();
        cmVar.a(1);
        f6484b = aVarB.a(cmVar.a()).a();
        d.a aVarB2 = com.google.firebase.b.d.b("eventCount");
        cm cmVar2 = new cm();
        cmVar2.a(2);
        f6485c = aVarB2.a(cmVar2.a()).a();
        d.a aVarB3 = com.google.firebase.b.d.b("inferenceDurationStats");
        cm cmVar3 = new cm();
        cmVar3.a(3);
        f6486d = aVarB3.a(cmVar3.a()).a();
    }

    private ea() {
    }

    @Override // com.google.firebase.b.b
    public final /* synthetic */ void encode(Object obj, com.google.firebase.b.f fVar) throws IOException {
        dg dgVar = (dg) obj;
        com.google.firebase.b.f fVar2 = fVar;
        fVar2.a(f6484b, dgVar.a());
        fVar2.a(f6485c, dgVar.b());
        fVar2.a(f6486d, dgVar.c());
    }
}
