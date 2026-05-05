package com.google.android.gms.f.j;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final List<an> f6298a = new ArrayList();

    protected x() {
    }

    final q a(String str) {
        if (!this.f6298a.contains(fu.a(str))) {
            throw new IllegalArgumentException("Command not supported");
        }
        String strValueOf = String.valueOf(str);
        throw new UnsupportedOperationException(strValueOf.length() != 0 ? "Command not implemented: ".concat(strValueOf) : new String("Command not implemented: "));
    }

    public abstract q a(String str, et etVar, List<q> list);
}
