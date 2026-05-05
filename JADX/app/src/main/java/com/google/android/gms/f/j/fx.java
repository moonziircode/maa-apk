package com.google.android.gms.f.j;

import android.os.Binder;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fx {
    public static <V> V a(fy<V> fyVar) {
        try {
            return fyVar.a();
        } catch (SecurityException unused) {
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                return fyVar.a();
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        }
    }
}
