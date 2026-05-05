package com.google.android.gms.f.l;

import com.google.firebase.b.d;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
final class fx implements com.google.firebase.b.e<io> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final fx f6670a = new fx();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.firebase.b.d f6671b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.firebase.b.d f6672c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.firebase.b.d f6673d;
    private static final com.google.firebase.b.d e;

    static {
        d.a aVarB = com.google.firebase.b.d.b("isChargingRequired");
        cm cmVar = new cm();
        cmVar.a(1);
        f6671b = aVarB.a(cmVar.a()).a();
        d.a aVarB2 = com.google.firebase.b.d.b("isWifiRequired");
        cm cmVar2 = new cm();
        cmVar2.a(2);
        f6672c = aVarB2.a(cmVar2.a()).a();
        d.a aVarB3 = com.google.firebase.b.d.b("isDeviceIdleRequired");
        cm cmVar3 = new cm();
        cmVar3.a(3);
        f6673d = aVarB3.a(cmVar3.a()).a();
        d.a aVarB4 = com.google.firebase.b.d.b("canDownloadInBackground");
        cm cmVar4 = new cm();
        cmVar4.a(4);
        e = aVarB4.a(cmVar4.a()).a();
    }

    private fx() {
    }

    @Override // com.google.firebase.b.b
    public final /* bridge */ /* synthetic */ void encode(Object obj, com.google.firebase.b.f fVar) throws IOException {
        throw null;
    }
}
