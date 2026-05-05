package com.google.firebase.g;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile c f10104b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<e> f10105a = new HashSet();

    c() {
    }

    Set<e> a() {
        Set<e> setUnmodifiableSet;
        synchronized (this.f10105a) {
            setUnmodifiableSet = Collections.unmodifiableSet(this.f10105a);
        }
        return setUnmodifiableSet;
    }

    public static c b() {
        c cVar = f10104b;
        if (cVar == null) {
            synchronized (c.class) {
                cVar = f10104b;
                if (cVar == null) {
                    cVar = new c();
                    f10104b = cVar;
                }
            }
        }
        return cVar;
    }
}
