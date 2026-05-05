package com.google.android.gms.f.m;

import com.google.firebase.b.d;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
final class dh implements com.google.firebase.b.e<fu> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final dh f7226a = new dh();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.firebase.b.d f7227b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.firebase.b.d f7228c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.firebase.b.d f7229d;

    static {
        d.a aVarB = com.google.firebase.b.d.b("detectorMode");
        h hVar = new h();
        hVar.a(1);
        f7227b = aVarB.a(hVar.a()).a();
        d.a aVarB2 = com.google.firebase.b.d.b("personDetectionMode");
        h hVar2 = new h();
        hVar2.a(2);
        f7228c = aVarB2.a(hVar2.a()).a();
        d.a aVarB3 = com.google.firebase.b.d.b("landmarkDetectionMode");
        h hVar3 = new h();
        hVar3.a(3);
        f7229d = aVarB3.a(hVar3.a()).a();
    }

    private dh() {
    }

    @Override // com.google.firebase.b.b
    public final /* bridge */ /* synthetic */ void encode(Object obj, com.google.firebase.b.f fVar) throws IOException {
        throw null;
    }
}
