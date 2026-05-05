package com.google.android.gms.f.g;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final f f5763a;

    static {
        e eVar = new e();
        j.f5762a.a(eVar);
        f5763a = eVar.a();
    }

    private k() {
    }

    public static byte[] a(Object obj) {
        f fVar = f5763a;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            fVar.a(obj, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }

    public abstract com.google.firebase.messaging.a.b a();
}
