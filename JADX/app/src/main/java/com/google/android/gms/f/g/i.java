package com.google.android.gms.f.g;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
final class i implements com.google.firebase.b.e<k> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final i f5760a = new i();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.firebase.b.d f5761b = com.google.firebase.b.d.a("messagingClientEventExtension");

    private i() {
    }

    @Override // com.google.firebase.b.b
    public final /* synthetic */ void encode(Object obj, com.google.firebase.b.f fVar) throws IOException {
        fVar.a(f5761b, ((k) obj).a());
    }
}
