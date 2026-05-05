package com.google.android.gms.f.j;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public abstract class gu<T> implements Serializable {
    gu() {
    }

    public static <T> gu<T> a(T t) {
        return new gw(t);
    }

    public static <T> gu<T> c() {
        return gs.f5989a;
    }

    public abstract T a();

    public abstract boolean b();
}
