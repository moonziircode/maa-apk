package com.google.android.gms.f.l;

import com.google.firebase.b.d;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
final class fn implements com.google.firebase.b.e<hy> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final fn f6632a = new fn();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.firebase.b.d f6633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.firebase.b.d f6634c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.firebase.b.d f6635d;

    static {
        d.a aVarB = com.google.firebase.b.d.b("imageFormat");
        cm cmVar = new cm();
        cmVar.a(1);
        f6633b = aVarB.a(cmVar.a()).a();
        d.a aVarB2 = com.google.firebase.b.d.b("originalImageSize");
        cm cmVar2 = new cm();
        cmVar2.a(2);
        f6634c = aVarB2.a(cmVar2.a()).a();
        d.a aVarB3 = com.google.firebase.b.d.b("compressedImageSize");
        cm cmVar3 = new cm();
        cmVar3.a(3);
        f6635d = aVarB3.a(cmVar3.a()).a();
    }

    private fn() {
    }

    @Override // com.google.firebase.b.b
    public final /* synthetic */ void encode(Object obj, com.google.firebase.b.f fVar) throws IOException {
        hy hyVar = (hy) obj;
        com.google.firebase.b.f fVar2 = fVar;
        fVar2.a(f6633b, hyVar.a());
        fVar2.a(f6634c, hyVar.b());
        fVar2.a(f6635d, (Object) null);
    }
}
