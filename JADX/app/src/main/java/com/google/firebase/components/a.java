package com.google.firebase.components;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
abstract class a implements c {
    a() {
    }

    @Override // com.google.firebase.components.c
    public <T> T a(Class<T> cls) {
        com.google.firebase.e.b<T> bVarC = c(cls);
        if (bVarC == null) {
            return null;
        }
        return bVarC.get();
    }

    @Override // com.google.firebase.components.c
    public <T> Set<T> b(Class<T> cls) {
        return e(cls).get();
    }
}
