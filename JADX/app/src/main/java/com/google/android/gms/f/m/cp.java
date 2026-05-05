package com.google.android.gms.f.m;

import com.google.firebase.b.d;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
final class cp implements com.google.firebase.b.e<fb> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final cp f7163a = new cp();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.firebase.b.d f7164b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.firebase.b.d f7165c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.firebase.b.d f7166d;
    private static final com.google.firebase.b.d e;

    static {
        d.a aVarB = com.google.firebase.b.d.b("isChargingRequired");
        h hVar = new h();
        hVar.a(1);
        f7164b = aVarB.a(hVar.a()).a();
        d.a aVarB2 = com.google.firebase.b.d.b("isWifiRequired");
        h hVar2 = new h();
        hVar2.a(2);
        f7165c = aVarB2.a(hVar2.a()).a();
        d.a aVarB3 = com.google.firebase.b.d.b("isDeviceIdleRequired");
        h hVar3 = new h();
        hVar3.a(3);
        f7166d = aVarB3.a(hVar3.a()).a();
        d.a aVarB4 = com.google.firebase.b.d.b("canDownloadInBackground");
        h hVar4 = new h();
        hVar4.a(4);
        e = aVarB4.a(hVar4.a()).a();
    }

    private cp() {
    }

    @Override // com.google.firebase.b.b
    public final /* bridge */ /* synthetic */ void encode(Object obj, com.google.firebase.b.f fVar) throws IOException {
        throw null;
    }
}
