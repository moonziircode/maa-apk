package com.google.android.gms.f.j;

import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class pw extends j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Callable<Object> f6285c;

    public pw(String str, Callable<Object> callable) {
        super("internal.appMetadata");
        this.f6285c = callable;
    }

    @Override // com.google.android.gms.f.j.j
    public final q a(et etVar, List<q> list) {
        try {
            return gv.a(this.f6285c.call());
        } catch (Exception unused) {
            return q.f;
        }
    }
}
