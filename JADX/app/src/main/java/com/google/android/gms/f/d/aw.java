package com.google.android.gms.f.d;

import com.google.android.gms.f.d.bd;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
abstract class aw<T extends bd<T>> {
    aw() {
    }

    abstract int a(Map.Entry<?, ?> entry);

    abstract ba<T> a(Object obj);

    abstract void a(ex exVar, Map.Entry<?, ?> entry) throws IOException;

    abstract void a(Object obj, ba<T> baVar);

    abstract boolean a(cs csVar);

    abstract ba<T> b(Object obj);

    abstract void c(Object obj);
}
