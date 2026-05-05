package com.google.c.h.a;

import com.google.c.q;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f9455a;

    i(boolean z) {
        this.f9455a = z;
    }

    public void a(q[] qVarArr) {
        if (!this.f9455a || qVarArr == null || qVarArr.length < 3) {
            return;
        }
        q qVar = qVarArr[0];
        qVarArr[0] = qVarArr[2];
        qVarArr[2] = qVar;
    }
}
