package com.google.android.gms.common;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
final class ab extends z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Callable<String> f4928b;

    private ab(Callable<String> callable) {
        super(false, null, null);
        this.f4928b = callable;
    }

    @Override // com.google.android.gms.common.z
    final String b() {
        try {
            return this.f4928b.call();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
