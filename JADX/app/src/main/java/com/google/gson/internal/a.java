package com.google.gson.internal;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class a {
    public static <T> T a(T t) {
        Objects.requireNonNull(t);
        return t;
    }

    public static void a(boolean z) {
        if (!z) {
            throw new IllegalArgumentException();
        }
    }
}
