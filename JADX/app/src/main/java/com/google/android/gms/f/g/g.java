package com.google.android.gms.f.g;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
final class g implements com.google.firebase.b.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f5754a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f5755b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.google.firebase.b.d f5756c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f5757d;

    g(c cVar) {
        this.f5757d = cVar;
    }

    private final void a() {
        if (this.f5754a) {
            throw new com.google.firebase.b.c("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f5754a = true;
    }

    final void a(com.google.firebase.b.d dVar, boolean z) {
        this.f5754a = false;
        this.f5756c = dVar;
        this.f5755b = z;
    }

    @Override // com.google.firebase.b.h
    public final com.google.firebase.b.h a(String str) throws IOException {
        a();
        this.f5757d.a(this.f5756c, str, this.f5755b);
        return this;
    }

    @Override // com.google.firebase.b.h
    public final com.google.firebase.b.h a(boolean z) throws IOException {
        a();
        this.f5757d.a(this.f5756c, z ? 1 : 0, this.f5755b);
        return this;
    }
}
