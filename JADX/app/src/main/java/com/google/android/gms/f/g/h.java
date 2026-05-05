package com.google.android.gms.f.g;

import com.google.firebase.b.d;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
final class h implements com.google.firebase.b.e<com.google.firebase.messaging.a.b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final h f5758a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.firebase.b.d f5759b;

    static {
        d.a aVarB = com.google.firebase.b.d.b("messagingClientEvent");
        ab abVar = new ab();
        abVar.a(1);
        f5759b = aVarB.a(abVar.a()).a();
    }

    private h() {
    }

    @Override // com.google.firebase.b.b
    public final /* synthetic */ void encode(Object obj, com.google.firebase.b.f fVar) throws IOException {
        fVar.a(f5759b, ((com.google.firebase.messaging.a.b) obj).c());
    }
}
