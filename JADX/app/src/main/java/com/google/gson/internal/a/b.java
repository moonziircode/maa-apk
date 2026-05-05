package com.google.gson.internal.a;

import com.google.gson.internal.d;
import java.lang.reflect.AccessibleObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final b f10657a;

    public abstract void a(AccessibleObject accessibleObject);

    static {
        f10657a = d.a() < 9 ? new a() : new c();
    }

    public static b a() {
        return f10657a;
    }
}
