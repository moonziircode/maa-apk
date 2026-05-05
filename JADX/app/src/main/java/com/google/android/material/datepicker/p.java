package com.google.android.material.datepicker;

import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
abstract class p<S> extends androidx.fragment.app.e {
    protected final LinkedHashSet<o<S>> e = new LinkedHashSet<>();

    p() {
    }

    boolean a(o<S> oVar) {
        return this.e.add(oVar);
    }

    void g() {
        this.e.clear();
    }
}
