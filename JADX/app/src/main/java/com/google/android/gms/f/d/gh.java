package com.google.android.gms.f.d;

import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.internal.d;

/* JADX INFO: loaded from: classes.dex */
final class gh extends d.a<Status, gl> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.c.f f5658b;

    gh(com.google.android.gms.c.f fVar, com.google.android.gms.common.api.f fVar2) {
        super(com.google.android.gms.c.a.f4910a, fVar2);
        this.f5658b = fVar;
    }

    @Override // com.google.android.gms.common.api.internal.d.a
    protected final /* synthetic */ void b(a.b bVar) throws RemoteException {
        gl glVar = (gl) bVar;
        gk gkVar = new gk(this);
        try {
            com.google.android.gms.c.f fVar = this.f5658b;
            if (fVar.f4924d != null && fVar.f4923c.f.length == 0) {
                fVar.f4923c.f = fVar.f4924d.a();
            }
            if (fVar.e != null && fVar.f4923c.h.length == 0) {
                fVar.f4923c.h = fVar.e.a();
            }
            gi giVar = fVar.f4923c;
            int iD = giVar.d();
            byte[] bArr = new byte[iD];
            ff.a(giVar, bArr, 0, iD);
            fVar.f4922b = bArr;
            ((gp) glVar.v()).a(gkVar, this.f5658b);
        } catch (RuntimeException e) {
            Log.e("ClearcutLoggerApiImpl", "derived ClearcutLogger.MessageProducer ", e);
            a(new Status(10, "MessageProducer"));
        }
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    protected final /* synthetic */ com.google.android.gms.common.api.k c(Status status) {
        return status;
    }
}
