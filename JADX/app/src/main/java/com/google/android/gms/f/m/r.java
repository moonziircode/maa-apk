package com.google.android.gms.f.m;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
final class r implements com.google.firebase.b.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f7379a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.b.d f7380b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.firebase.b.f f7381c;

    r(com.google.firebase.b.d dVar, com.google.firebase.b.f fVar) {
        this.f7380b = dVar;
        this.f7381c = fVar;
    }

    private final void a() {
        if (this.f7379a) {
            throw new com.google.firebase.b.c("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f7379a = true;
    }

    @Override // com.google.firebase.b.h
    public final com.google.firebase.b.h a(String str) throws IOException {
        a();
        this.f7381c.a(this.f7380b, str);
        return this;
    }

    @Override // com.google.firebase.b.h
    public final com.google.firebase.b.h a(boolean z) throws IOException {
        a();
        ((n) this.f7381c).b(this.f7380b, z);
        return this;
    }
}
