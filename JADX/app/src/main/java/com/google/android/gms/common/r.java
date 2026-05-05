package com.google.android.gms.common;

import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.aq;
import com.google.android.gms.common.internal.as;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
abstract class r extends as {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f5220a;

    protected r(byte[] bArr) {
        com.google.android.gms.common.internal.q.b(bArr.length == 25);
        this.f5220a = Arrays.hashCode(bArr);
    }

    abstract byte[] c();

    public int hashCode() {
        return this.f5220a;
    }

    public boolean equals(Object obj) {
        com.google.android.gms.e.b bVarA;
        if (obj != null && (obj instanceof aq)) {
            try {
                aq aqVar = (aq) obj;
                if (aqVar.b() == hashCode() && (bVarA = aqVar.a()) != null) {
                    return Arrays.equals(c(), (byte[]) com.google.android.gms.e.d.a(bVarA));
                }
                return false;
            } catch (RemoteException e) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);
            }
        }
        return false;
    }

    @Override // com.google.android.gms.common.internal.aq
    public final com.google.android.gms.e.b a() {
        return com.google.android.gms.e.d.a(c());
    }

    @Override // com.google.android.gms.common.internal.aq
    public final int b() {
        return hashCode();
    }

    protected static byte[] a(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }
}
