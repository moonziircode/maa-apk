package com.google.firebase;

import com.google.android.gms.common.internal.q;

/* JADX INFO: loaded from: classes.dex */
public class c extends Exception {
    @Deprecated
    protected c() {
    }

    public c(String str) {
        super(q.a(str, (Object) "Detail message must not be empty"));
    }

    public c(String str, Throwable th) {
        super(q.a(str, (Object) "Detail message must not be empty"), th);
    }
}
