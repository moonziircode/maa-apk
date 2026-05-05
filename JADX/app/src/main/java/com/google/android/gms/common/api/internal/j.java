package com.google.android.gms.common.api.internal;

import android.os.Looper;
import com.google.android.gms.common.api.internal.i;

/* JADX INFO: loaded from: classes.dex */
public class j {
    public static <L> i<L> a(L l, Looper looper, String str) {
        com.google.android.gms.common.internal.q.a(l, "Listener must not be null");
        com.google.android.gms.common.internal.q.a(looper, "Looper must not be null");
        com.google.android.gms.common.internal.q.a(str, (Object) "Listener type must not be null");
        return new i<>(looper, l, str);
    }

    public static <L> i.a<L> a(L l, String str) {
        com.google.android.gms.common.internal.q.a(l, "Listener must not be null");
        com.google.android.gms.common.internal.q.a(str, (Object) "Listener type must not be null");
        com.google.android.gms.common.internal.q.a(str, (Object) "Listener type must not be empty");
        return new i.a<>(l, str);
    }
}
