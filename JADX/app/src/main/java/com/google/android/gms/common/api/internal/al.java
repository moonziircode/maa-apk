package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.internal.d;
import com.google.android.gms.common.api.internal.d.a;
import com.google.android.gms.common.api.internal.f;

/* JADX INFO: loaded from: classes.dex */
public final class al<A extends d.a<? extends com.google.android.gms.common.api.k, a.b>> extends ae {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final A f4973b;

    public al(int i, A a2) {
        super(i);
        this.f4973b = (A) com.google.android.gms.common.internal.q.a(a2, "Null methods are not runnable.");
    }

    @Override // com.google.android.gms.common.api.internal.ae
    public final void c(f.a<?> aVar) throws DeadObjectException {
        try {
            this.f4973b.a(aVar.b());
        } catch (RuntimeException e) {
            a(e);
        }
    }

    @Override // com.google.android.gms.common.api.internal.ae
    public final void a(Status status) {
        try {
            this.f4973b.a(status);
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // com.google.android.gms.common.api.internal.ae
    public final void a(Exception exc) {
        String simpleName = exc.getClass().getSimpleName();
        String localizedMessage = exc.getLocalizedMessage();
        StringBuilder sb = new StringBuilder(String.valueOf(simpleName).length() + 2 + String.valueOf(localizedMessage).length());
        sb.append(simpleName);
        sb.append(": ");
        sb.append(localizedMessage);
        try {
            this.f4973b.a(new Status(10, sb.toString()));
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // com.google.android.gms.common.api.internal.ae
    public final void a(ay ayVar, boolean z) {
        ayVar.a(this.f4973b, z);
    }
}
