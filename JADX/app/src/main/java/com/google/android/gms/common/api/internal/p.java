package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes.dex */
public class p {
    public static void a(Status status, com.google.android.gms.j.m<Void> mVar) {
        a(status, null, mVar);
    }

    public static <TResult> void a(Status status, TResult tresult, com.google.android.gms.j.m<TResult> mVar) {
        if (status.e()) {
            mVar.a(tresult);
        } else {
            mVar.a((Exception) new com.google.android.gms.common.api.b(status));
        }
    }

    @Deprecated
    public static com.google.android.gms.j.l<Void> a(com.google.android.gms.j.l<Boolean> lVar) {
        return lVar.a(new aj());
    }
}
