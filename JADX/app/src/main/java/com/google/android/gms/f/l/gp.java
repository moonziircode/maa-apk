package com.google.android.gms.f.l;

import com.google.firebase.b.d;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
final class gp implements com.google.firebase.b.e<jl> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final gp f6735a = new gp();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.firebase.b.d f6736b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.firebase.b.d f6737c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.firebase.b.d f6738d;

    static {
        d.a aVarB = com.google.firebase.b.d.b("detectorMode");
        cm cmVar = new cm();
        cmVar.a(1);
        f6736b = aVarB.a(cmVar.a()).a();
        d.a aVarB2 = com.google.firebase.b.d.b("personDetectionMode");
        cm cmVar2 = new cm();
        cmVar2.a(2);
        f6737c = aVarB2.a(cmVar2.a()).a();
        d.a aVarB3 = com.google.firebase.b.d.b("landmarkDetectionMode");
        cm cmVar3 = new cm();
        cmVar3.a(3);
        f6738d = aVarB3.a(cmVar3.a()).a();
    }

    private gp() {
    }

    @Override // com.google.firebase.b.b
    public final /* bridge */ /* synthetic */ void encode(Object obj, com.google.firebase.b.f fVar) throws IOException {
        throw null;
    }
}
