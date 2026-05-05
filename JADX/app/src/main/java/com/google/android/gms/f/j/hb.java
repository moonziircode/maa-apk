package com.google.android.gms.f.j;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class hb {
    public static <T> gx<T> a(gx<T> gxVar) {
        return ((gxVar instanceof gz) || (gxVar instanceof gy)) ? gxVar : gxVar instanceof Serializable ? new gy(gxVar) : new gz(gxVar);
    }

    public static <T> gx<T> a(T t) {
        return new ha(t);
    }
}
