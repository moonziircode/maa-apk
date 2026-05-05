package com.google.android.gms.measurement.internal;

import android.text.TextUtils;
import android.util.Log;
import com.karumi.dexter.BuildConfig;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: loaded from: classes.dex */
public final class dn extends ft {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private char f7699a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f7700b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f7701c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final dl f7702d;
    private final dl e;
    private final dl f;
    private final dl g;
    private final dl h;
    private final dl i;
    private final dl j;
    private final dl k;
    private final dl l;

    dn(ey eyVar) {
        super(eyVar);
        this.f7699a = (char) 0;
        this.f7700b = -1L;
        this.f7702d = new dl(this, 6, false, false);
        this.e = new dl(this, 6, true, false);
        this.f = new dl(this, 6, false, true);
        this.g = new dl(this, 5, false, false);
        this.h = new dl(this, 5, true, false);
        this.i = new dl(this, 5, false, true);
        this.j = new dl(this, 4, false, false);
        this.k = new dl(this, 3, false, false);
        this.l = new dl(this, 2, false, false);
    }

    protected static Object a(String str) {
        if (str == null) {
            return null;
        }
        return new dm(str);
    }

    static String a(boolean z, Object obj) {
        String className;
        String str = BuildConfig.FLAVOR;
        if (obj == null) {
            return BuildConfig.FLAVOR;
        }
        if (obj instanceof Integer) {
            obj = Long.valueOf(((Integer) obj).intValue());
        }
        int i = 0;
        if (obj instanceof Long) {
            if (!z) {
                return String.valueOf(obj);
            }
            Long l = (Long) obj;
            if (Math.abs(l.longValue()) < 100) {
                return String.valueOf(obj);
            }
            if (String.valueOf(obj).charAt(0) == '-') {
                str = "-";
            }
            String strValueOf = String.valueOf(Math.abs(l.longValue()));
            long jRound = Math.round(Math.pow(10.0d, strValueOf.length() - 1));
            long jRound2 = Math.round(Math.pow(10.0d, strValueOf.length()) - 1.0d);
            StringBuilder sb = new StringBuilder(str.length() + 43 + str.length());
            sb.append(str);
            sb.append(jRound);
            sb.append("...");
            sb.append(str);
            sb.append(jRound2);
            return sb.toString();
        }
        if (obj instanceof Boolean) {
            return String.valueOf(obj);
        }
        if (!(obj instanceof Throwable)) {
            return obj instanceof dm ? ((dm) obj).f7698a : z ? "-" : String.valueOf(obj);
        }
        Throwable th = (Throwable) obj;
        StringBuilder sb2 = new StringBuilder(z ? th.getClass().getName() : th.toString());
        String strB = b(ey.class.getCanonicalName());
        StackTraceElement[] stackTrace = th.getStackTrace();
        int length = stackTrace.length;
        while (true) {
            if (i >= length) {
                break;
            }
            StackTraceElement stackTraceElement = stackTrace[i];
            if (!stackTraceElement.isNativeMethod() && (className = stackTraceElement.getClassName()) != null && b(className).equals(strB)) {
                sb2.append(": ");
                sb2.append(stackTraceElement);
                break;
            }
            i++;
        }
        return sb2.toString();
    }

    static String a(boolean z, String str, Object obj, Object obj2, Object obj3) {
        String str2 = BuildConfig.FLAVOR;
        if (str == null) {
            str = BuildConfig.FLAVOR;
        }
        String strA = a(z, obj);
        String strA2 = a(z, obj2);
        String strA3 = a(z, obj3);
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
            str2 = ": ";
        }
        String str3 = ", ";
        if (!TextUtils.isEmpty(strA)) {
            sb.append(str2);
            sb.append(strA);
            str2 = ", ";
        }
        if (TextUtils.isEmpty(strA2)) {
            str3 = str2;
        } else {
            sb.append(str2);
            sb.append(strA2);
        }
        if (!TextUtils.isEmpty(strA3)) {
            sb.append(str3);
            sb.append(strA3);
        }
        return sb.toString();
    }

    private static String b(String str) {
        if (TextUtils.isEmpty(str)) {
            return BuildConfig.FLAVOR;
        }
        int iLastIndexOf = str.lastIndexOf(46);
        return iLastIndexOf == -1 ? str : str.substring(0, iLastIndexOf);
    }

    public final dl J_() {
        return this.k;
    }

    public final dl K_() {
        return this.f7702d;
    }

    public final dl L_() {
        return this.e;
    }

    protected final void a(int i, boolean z, boolean z2, String str, Object obj, Object obj2, Object obj3) {
        if (!z && Log.isLoggable(l(), i)) {
            Log.println(i, l(), a(false, str, obj, obj2, obj3));
        }
        if (z2 || i < 5) {
            return;
        }
        com.google.android.gms.common.internal.q.a(str);
        ev evVarO = this.s.o();
        if (evVarO == null) {
            Log.println(6, l(), "Scheduler not set. Not logging error/warn");
        } else if (evVarO.q()) {
            evVarO.b(new dk(this, i >= 9 ? 8 : i, str, obj, obj2, obj3));
        } else {
            Log.println(6, l(), "Scheduler not initialized. Not logging error/warn");
        }
    }

    public final dl d() {
        return this.f;
    }

    @Override // com.google.android.gms.measurement.internal.ft
    protected final boolean f() {
        return false;
    }

    public final dl g() {
        return this.j;
    }

    public final dl h() {
        return this.l;
    }

    public final dl i() {
        return this.g;
    }

    public final dl j() {
        return this.i;
    }

    public final dl k() {
        return this.h;
    }

    @EnsuresNonNull({"logTagDoNotUseDirectly"})
    protected final String l() {
        String str;
        synchronized (this) {
            if (this.f7701c == null) {
                if (this.s.x() != null) {
                    this.f7701c = this.s.x();
                } else {
                    this.f7701c = this.s.f().f();
                }
            }
            com.google.android.gms.common.internal.q.a(this.f7701c);
            str = this.f7701c;
        }
        return str;
    }
}
