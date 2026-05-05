package com.google.android.gms.common.a;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static InterfaceC0125a f4927a;

    /* JADX INFO: renamed from: com.google.android.gms.common.a.a$a, reason: collision with other inner class name */
    public interface InterfaceC0125a {
        @Deprecated
        ScheduledExecutorService a();
    }

    @Deprecated
    public static synchronized InterfaceC0125a a() {
        if (f4927a == null) {
            f4927a = new b();
        }
        return f4927a;
    }
}
