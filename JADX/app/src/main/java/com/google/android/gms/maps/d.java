package com.google.android.gms.maps;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.common.internal.q;
import com.google.android.gms.maps.a.s;
import com.google.android.gms.maps.a.v;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f7526a = false;

    public static synchronized int a(Context context) {
        q.a(context, "Context is null");
        if (f7526a) {
            return 0;
        }
        try {
            v vVarA = s.a(context);
            try {
                b.a(vVarA.a());
                com.google.android.gms.maps.model.b.a(vVarA.b());
                f7526a = true;
                return 0;
            } catch (RemoteException e) {
                throw new com.google.android.gms.maps.model.e(e);
            }
        } catch (com.google.android.gms.common.g e2) {
            return e2.f5101a;
        }
    }
}
