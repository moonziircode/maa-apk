package com.google.android.gms.f.l;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
final class cw implements com.google.firebase.b.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f6446a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.b.d f6447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.firebase.b.f f6448c;

    cw(com.google.firebase.b.d dVar, com.google.firebase.b.f fVar) {
        this.f6447b = dVar;
        this.f6448c = fVar;
    }

    private final void a() {
        if (this.f6446a) {
            throw new com.google.firebase.b.c("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f6446a = true;
    }

    @Override // com.google.firebase.b.h
    public final com.google.firebase.b.h a(String str) throws IOException {
        a();
        this.f6448c.a(this.f6447b, str);
        return this;
    }

    @Override // com.google.firebase.b.h
    public final com.google.firebase.b.h a(boolean z) throws IOException {
        a();
        ((cs) this.f6448c).b(this.f6447b, z);
        return this;
    }
}
