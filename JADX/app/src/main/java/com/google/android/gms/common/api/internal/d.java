package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;

/* JADX INFO: loaded from: classes.dex */
public class d {

    public static abstract class a<R extends com.google.android.gms.common.api.k, A extends a.b> extends BasePendingResult<R> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a.c<A> f5022b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final com.google.android.gms.common.api.a<?> f5023c;

        protected void a(R r) {
        }

        protected abstract void b(A a2) throws RemoteException;

        protected a(com.google.android.gms.common.api.a<?> aVar, com.google.android.gms.common.api.f fVar) {
            super((com.google.android.gms.common.api.f) com.google.android.gms.common.internal.q.a(fVar, "GoogleApiClient must not be null"));
            com.google.android.gms.common.internal.q.a(aVar, "Api must not be null");
            this.f5022b = (a.c<A>) aVar.b();
            this.f5023c = aVar;
        }

        public final void a(A a2) throws DeadObjectException {
            try {
                b(a2);
            } catch (DeadObjectException e) {
                a(e);
                throw e;
            } catch (RemoteException e2) {
                a(e2);
            }
        }

        public final void a(Status status) {
            com.google.android.gms.common.internal.q.b(!status.e(), "Failed result must not be success");
            R rC = c(status);
            b(rC);
            a(rC);
        }

        private void a(RemoteException remoteException) {
            a(new Status(8, remoteException.getLocalizedMessage(), (PendingIntent) null));
        }
    }
}
