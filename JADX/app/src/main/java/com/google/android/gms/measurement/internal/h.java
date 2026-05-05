package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f7927a = new h(null, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Boolean f7928b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Boolean f7929c;

    public h(Boolean bool, Boolean bool2) {
        this.f7928b = bool;
        this.f7929c = bool2;
    }

    static final int a(Boolean bool) {
        if (bool == null) {
            return 0;
        }
        return bool.booleanValue() ? 1 : 2;
    }

    public static h a(Bundle bundle) {
        return bundle == null ? f7927a : new h(b(bundle.getString("ad_storage")), b(bundle.getString("analytics_storage")));
    }

    public static h a(String str) {
        Boolean boolA;
        if (str != null) {
            Boolean boolA2 = str.length() >= 3 ? a(str.charAt(2)) : null;
            boolA = str.length() >= 4 ? a(str.charAt(3)) : null;
            bool = boolA2;
        } else {
            boolA = null;
        }
        return new h(bool, boolA);
    }

    private static Boolean a(char c2) {
        if (c2 == '0') {
            return Boolean.FALSE;
        }
        if (c2 != '1') {
            return null;
        }
        return Boolean.TRUE;
    }

    static Boolean a(Boolean bool, Boolean bool2) {
        if (bool == null) {
            return bool2;
        }
        if (bool2 == null) {
            return bool;
        }
        boolean z = false;
        if (bool.booleanValue() && bool2.booleanValue()) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static boolean a(int i, int i2) {
        return i <= i2;
    }

    private static final char b(Boolean bool) {
        if (bool == null) {
            return '-';
        }
        return bool.booleanValue() ? '1' : '0';
    }

    private static Boolean b(String str) {
        if (str == null) {
            return null;
        }
        if (str.equals("granted")) {
            return Boolean.TRUE;
        }
        if (str.equals("denied")) {
            return Boolean.FALSE;
        }
        return null;
    }

    public static String b(Bundle bundle) {
        String string = bundle.getString("ad_storage");
        if (string != null && b(string) == null) {
            return string;
        }
        String string2 = bundle.getString("analytics_storage");
        if (string2 == null || b(string2) != null) {
            return null;
        }
        return string2;
    }

    public final h a(h hVar) {
        return new h(a(this.f7928b, hVar.f7928b), a(this.f7929c, hVar.f7929c));
    }

    public final Boolean a() {
        return this.f7928b;
    }

    public final h b(h hVar) {
        Boolean bool = this.f7928b;
        if (bool == null) {
            bool = hVar.f7928b;
        }
        Boolean bool2 = this.f7929c;
        if (bool2 == null) {
            bool2 = hVar.f7929c;
        }
        return new h(bool, bool2);
    }

    public final Boolean b() {
        return this.f7929c;
    }

    public final String c() {
        return "G1" + b(this.f7928b) + b(this.f7929c);
    }

    public final boolean c(h hVar) {
        if (this.f7928b != Boolean.FALSE || hVar.f7928b == Boolean.FALSE) {
            return this.f7929c == Boolean.FALSE && hVar.f7929c != Boolean.FALSE;
        }
        return true;
    }

    public final boolean d() {
        Boolean bool = this.f7928b;
        return bool == null || bool.booleanValue();
    }

    public final boolean e() {
        Boolean bool = this.f7929c;
        return bool == null || bool.booleanValue();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return a(this.f7928b) == a(hVar.f7928b) && a(this.f7929c) == a(hVar.f7929c);
    }

    public final int hashCode() {
        return ((a(this.f7928b) + 527) * 31) + a(this.f7929c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ConsentSettings: ");
        sb.append("adStorage=");
        Boolean bool = this.f7928b;
        if (bool == null) {
            sb.append("uninitialized");
        } else {
            sb.append(true != bool.booleanValue() ? "denied" : "granted");
        }
        sb.append(", analyticsStorage=");
        Boolean bool2 = this.f7929c;
        if (bool2 == null) {
            sb.append("uninitialized");
        } else {
            sb.append(true == bool2.booleanValue() ? "granted" : "denied");
        }
        return sb.toString();
    }
}
