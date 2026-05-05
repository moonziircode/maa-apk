package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class di extends ft {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static final AtomicReference<String[]> f7687a = new AtomicReference<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static final AtomicReference<String[]> f7688b = new AtomicReference<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected static final AtomicReference<String[]> f7689c = new AtomicReference<>();

    di(ey eyVar) {
        super(eyVar);
    }

    private static final String a(String str, String[] strArr, String[] strArr2, AtomicReference<String[]> atomicReference) {
        String str2;
        com.google.android.gms.common.internal.q.a(strArr);
        com.google.android.gms.common.internal.q.a(strArr2);
        com.google.android.gms.common.internal.q.a(atomicReference);
        com.google.android.gms.common.internal.q.b(strArr.length == strArr2.length);
        for (int i = 0; i < strArr.length; i++) {
            if (kd.c(str, strArr[i])) {
                synchronized (atomicReference) {
                    String[] strArr3 = atomicReference.get();
                    if (strArr3 == null) {
                        strArr3 = new String[strArr2.length];
                        atomicReference.set(strArr3);
                    }
                    str2 = strArr3[i];
                    if (str2 == null) {
                        str2 = strArr2[i] + "(" + strArr[i] + ")";
                        strArr3[i] = str2;
                    }
                }
                return str2;
            }
        }
        return str;
    }

    protected final boolean I_() {
        this.s.D_();
        return this.s.F() && Log.isLoggable(this.s.y_().l(), 3);
    }

    protected final String a(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        if (!I_()) {
            return bundle.toString();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Bundle[{");
        for (String str : bundle.keySet()) {
            if (sb.length() != 8) {
                sb.append(", ");
            }
            sb.append(b(str));
            sb.append("=");
            Object obj = bundle.get(str);
            sb.append(obj instanceof Bundle ? a(new Object[]{obj}) : obj instanceof Object[] ? a((Object[]) obj) : obj instanceof ArrayList ? a(((ArrayList) obj).toArray()) : String.valueOf(obj));
        }
        sb.append("}]");
        return sb.toString();
    }

    protected final String a(String str) {
        if (str == null) {
            return null;
        }
        return !I_() ? str : a(str, fw.f7851c, fw.f7849a, f7687a);
    }

    protected final String a(Object[] objArr) {
        if (objArr == null) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (Object obj : objArr) {
            String strA = obj instanceof Bundle ? a((Bundle) obj) : String.valueOf(obj);
            if (strA != null) {
                if (sb.length() != 1) {
                    sb.append(", ");
                }
                sb.append(strA);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    protected final String b(String str) {
        if (str == null) {
            return null;
        }
        return !I_() ? str : a(str, fx.f7854b, fx.f7853a, f7688b);
    }

    protected final String c(String str) {
        if (str == null) {
            return null;
        }
        if (!I_()) {
            return str;
        }
        if (!str.startsWith("_exp_")) {
            return a(str, fy.f7858b, fy.f7857a, f7689c);
        }
        return "experiment_id(" + str + ")";
    }

    @Override // com.google.android.gms.measurement.internal.ft
    protected final boolean f() {
        return false;
    }
}
