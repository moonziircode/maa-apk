package com.google.android.gms.f.m;

import com.google.firebase.b.d;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
final class bj implements com.google.firebase.b.e<an> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final bj f7045a = new bj();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.firebase.b.d f7046b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.firebase.b.d f7047c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.firebase.b.d f7048d;
    private static final com.google.firebase.b.d e;

    static {
        d.a aVarB = com.google.firebase.b.d.b("remoteModelOptions");
        h hVar = new h();
        hVar.a(1);
        f7046b = aVarB.a(hVar.a()).a();
        d.a aVarB2 = com.google.firebase.b.d.b("localModelOptions");
        h hVar2 = new h();
        hVar2.a(2);
        f7047c = aVarB2.a(hVar2.a()).a();
        d.a aVarB3 = com.google.firebase.b.d.b("errorCodes");
        h hVar3 = new h();
        hVar3.a(3);
        f7048d = aVarB3.a(hVar3.a()).a();
        d.a aVarB4 = com.google.firebase.b.d.b("modelInitializationMs");
        h hVar4 = new h();
        hVar4.a(4);
        e = aVarB4.a(hVar4.a()).a();
    }

    private bj() {
    }

    @Override // com.google.firebase.b.b
    public final /* bridge */ /* synthetic */ void encode(Object obj, com.google.firebase.b.f fVar) throws IOException {
        throw null;
    }
}
