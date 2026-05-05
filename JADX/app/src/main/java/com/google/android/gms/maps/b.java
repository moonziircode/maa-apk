package com.google.android.gms.maps;

import android.os.RemoteException;
import com.google.android.gms.common.internal.q;
import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static com.google.android.gms.maps.a.a f7522a;

    private static com.google.android.gms.maps.a.a a() {
        return (com.google.android.gms.maps.a.a) q.a(f7522a, "CameraUpdateFactory is not initialized");
    }

    public static void a(com.google.android.gms.maps.a.a aVar) {
        f7522a = (com.google.android.gms.maps.a.a) q.a(aVar);
    }

    public static a a(LatLng latLng, float f) {
        try {
            return new a(a().a(latLng, f));
        } catch (RemoteException e) {
            throw new com.google.android.gms.maps.model.e(e);
        }
    }
}
