package com.google.android.gms.common.api.internal;

import android.os.Looper;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.a.d;
import org.checkerframework.checker.initialization.qual.NotOnlyInitialized;

/* JADX INFO: loaded from: classes.dex */
public final class aa<O extends a.d> extends bb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotOnlyInitialized
    private final com.google.android.gms.common.api.e<O> f4958a;

    public aa(com.google.android.gms.common.api.e<O> eVar) {
        super("Method is not supported by connectionless client. APIs supporting connectionless client must not call this method.");
        this.f4958a = eVar;
    }

    @Override // com.google.android.gms.common.api.f
    public final Looper a() {
        return this.f4958a.e();
    }
}
