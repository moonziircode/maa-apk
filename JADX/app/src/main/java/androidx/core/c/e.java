package androidx.core.c;

import android.os.Build;
import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final e f1918a = a(new Locale[0]);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private g f1919b;

    private e(g gVar) {
        this.f1919b = gVar;
    }

    public static e a(LocaleList localeList) {
        return new e(new h(localeList));
    }

    public static e a(Locale... localeArr) {
        if (Build.VERSION.SDK_INT >= 24) {
            return a(new LocaleList(localeArr));
        }
        return new e(new f(localeArr));
    }

    public Locale a(int i) {
        return this.f1919b.a(i);
    }

    public int a() {
        return this.f1919b.b();
    }

    static Locale a(String str) {
        if (str.contains("-")) {
            String[] strArrSplit = str.split("-", -1);
            if (strArrSplit.length > 2) {
                return new Locale(strArrSplit[0], strArrSplit[1], strArrSplit[2]);
            }
            if (strArrSplit.length > 1) {
                return new Locale(strArrSplit[0], strArrSplit[1]);
            }
            if (strArrSplit.length == 1) {
                return new Locale(strArrSplit[0]);
            }
        } else if (str.contains("_")) {
            String[] strArrSplit2 = str.split("_", -1);
            if (strArrSplit2.length > 2) {
                return new Locale(strArrSplit2[0], strArrSplit2[1], strArrSplit2[2]);
            }
            if (strArrSplit2.length > 1) {
                return new Locale(strArrSplit2[0], strArrSplit2[1]);
            }
            if (strArrSplit2.length == 1) {
                return new Locale(strArrSplit2[0]);
            }
        } else {
            return new Locale(str);
        }
        throw new IllegalArgumentException("Can not parse language tag: [" + str + "]");
    }

    public boolean equals(Object obj) {
        return (obj instanceof e) && this.f1919b.equals(((e) obj).f1919b);
    }

    public int hashCode() {
        return this.f1919b.hashCode();
    }

    public String toString() {
        return this.f1919b.toString();
    }
}
