package com.google.android.gms.common.api;

import android.os.Looper;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set<f> f4951a = Collections.newSetFromMap(new WeakHashMap());

    @Deprecated
    public interface a extends com.google.android.gms.common.api.internal.e {
    }

    @Deprecated
    public interface b extends com.google.android.gms.common.api.internal.k {
    }

    public Looper a() {
        throw new UnsupportedOperationException();
    }
}
