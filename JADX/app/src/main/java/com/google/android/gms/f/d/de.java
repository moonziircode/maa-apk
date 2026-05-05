package com.google.android.gms.f.d;

import android.content.Context;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;

/* JADX INFO: loaded from: classes.dex */
public final class de extends com.google.android.gms.common.api.e<a.d.C0128d> implements com.google.android.gms.c.c {
    private de(Context context) {
        super(context, com.google.android.gms.c.a.f4910a, (a.d) null, new com.google.android.gms.common.api.internal.a());
    }

    public static com.google.android.gms.c.c a(Context context) {
        return new de(context);
    }

    @Override // com.google.android.gms.c.c
    public final com.google.android.gms.common.api.g<Status> a(com.google.android.gms.c.f fVar) {
        return a(new gh(fVar, d()));
    }
}
