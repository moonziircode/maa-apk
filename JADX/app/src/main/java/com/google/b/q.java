package com.google.b;

import com.google.b.u;
import com.google.b.u.a;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
abstract class q<T extends u.a<T>> {
    abstract int a(Map.Entry<?, ?> entry);

    abstract u<T> a(Object obj);

    abstract <UT, UB> UB a(bh bhVar, Object obj, p pVar, u<T> uVar, UB ub, bp<UT, UB> bpVar) throws IOException;

    abstract Object a(p pVar, ar arVar, int i);

    abstract void a(bh bhVar, Object obj, p pVar, u<T> uVar) throws IOException;

    abstract void a(bw bwVar, Map.Entry<?, ?> entry) throws IOException;

    abstract void a(h hVar, Object obj, p pVar, u<T> uVar) throws IOException;

    abstract boolean a(ar arVar);

    abstract u<T> b(Object obj);

    abstract void c(Object obj);

    q() {
    }
}
