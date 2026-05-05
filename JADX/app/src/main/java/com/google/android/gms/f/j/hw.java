package com.google.android.gms.f.j;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class hw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Map<String, Callable<? extends j>> f6018a = new HashMap();

    public final void a(String str, Callable<? extends j> callable) {
        this.f6018a.put(str, callable);
    }
}
