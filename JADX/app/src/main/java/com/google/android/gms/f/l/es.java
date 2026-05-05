package com.google.android.gms.f.l;

import com.google.firebase.b.d;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
final class es implements com.google.firebase.b.e<ka> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final es f6553a = new es();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.firebase.b.d f6554b;

    static {
        d.a aVarB = com.google.firebase.b.d.b("format");
        cm cmVar = new cm();
        cmVar.a(1);
        f6554b = aVarB.a(cmVar.a()).a();
    }

    private es() {
    }

    @Override // com.google.firebase.b.b
    public final /* synthetic */ void encode(Object obj, com.google.firebase.b.f fVar) throws IOException {
        fVar.a(f6554b, ((ka) obj).a());
    }
}
