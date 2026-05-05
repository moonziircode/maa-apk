package com.google.android.gms.measurement.internal;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.PatternSyntaxException;

/* JADX INFO: loaded from: classes.dex */
abstract class ks {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f8154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f8155c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    Boolean f8156d;
    Boolean e;
    Long f;
    Long g;

    ks(String str, int i) {
        this.f8154b = str;
        this.f8155c = i;
    }

    static Boolean a(double d2, com.google.android.gms.f.j.di diVar) {
        try {
            return a(new BigDecimal(d2), diVar, Math.ulp(d2));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    static Boolean a(long j, com.google.android.gms.f.j.di diVar) {
        try {
            return a(new BigDecimal(j), diVar, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    static Boolean a(Boolean bool, boolean z) {
        if (bool == null) {
            return null;
        }
        return Boolean.valueOf(bool.booleanValue() != z);
    }

    private static Boolean a(String str, int i, boolean z, String str2, List<String> list, String str3, dn dnVar) {
        if (i == 7) {
            if (list == null || list.size() == 0) {
                return null;
            }
        } else if (str2 == null) {
            return null;
        }
        if (!z && i != 2) {
            str = str.toUpperCase(Locale.ENGLISH);
        }
        switch (i - 1) {
            case 1:
                if (str3 != null) {
                    try {
                    } catch (PatternSyntaxException unused) {
                        if (dnVar != null) {
                            dnVar.i().a("Invalid regular expression in REGEXP audience filter. expression", str3);
                        }
                        return null;
                    }
                    break;
                }
                break;
            case 6:
                if (list != null) {
                    break;
                }
                break;
        }
        return null;
    }

    static Boolean a(String str, com.google.android.gms.f.j.di diVar) {
        if (!jy.a(str)) {
            return null;
        }
        try {
            return a(new BigDecimal(str), diVar, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    static Boolean a(String str, com.google.android.gms.f.j.dp dpVar, dn dnVar) {
        List<String> list;
        com.google.android.gms.common.internal.q.a(dpVar);
        if (str == null || !dpVar.i() || dpVar.j() == 1) {
            return null;
        }
        if (dpVar.j() == 7) {
            if (dpVar.a() == 0) {
                return null;
            }
        } else if (!dpVar.h()) {
            return null;
        }
        int iJ = dpVar.j();
        boolean zF = dpVar.f();
        String strD = (zF || iJ == 2 || iJ == 7) ? dpVar.d() : dpVar.d().toUpperCase(Locale.ENGLISH);
        if (dpVar.a() == 0) {
            list = null;
        } else {
            List<String> listE = dpVar.e();
            if (!zF) {
                ArrayList arrayList = new ArrayList(listE.size());
                Iterator<String> it = listE.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().toUpperCase(Locale.ENGLISH));
                }
                listE = Collections.unmodifiableList(arrayList);
            }
            list = listE;
        }
        return a(str, iJ, zF, strD, list, iJ == 2 ? strD : null, dnVar);
    }

    static Boolean a(BigDecimal bigDecimal, com.google.android.gms.f.j.di diVar, double d2) {
        BigDecimal bigDecimal2;
        BigDecimal bigDecimal3;
        BigDecimal bigDecimal4;
        com.google.android.gms.common.internal.q.a(diVar);
        if (diVar.g()) {
            if (diVar.l() != 1) {
                if (diVar.l() == 5) {
                    if (!diVar.k() || !diVar.j()) {
                        return null;
                    }
                } else if (!diVar.h()) {
                    return null;
                }
                int iL = diVar.l();
                if (diVar.l() == 5) {
                    if (jy.a(diVar.e()) && jy.a(diVar.d())) {
                        try {
                            BigDecimal bigDecimal5 = new BigDecimal(diVar.e());
                            bigDecimal4 = new BigDecimal(diVar.d());
                            bigDecimal3 = bigDecimal5;
                            bigDecimal2 = null;
                        } catch (NumberFormatException unused) {
                        }
                    }
                    return null;
                }
                if (!jy.a(diVar.c())) {
                    return null;
                }
                try {
                    bigDecimal2 = new BigDecimal(diVar.c());
                    bigDecimal3 = null;
                    bigDecimal4 = null;
                } catch (NumberFormatException unused2) {
                }
                if (iL == 5) {
                    if (bigDecimal3 == null) {
                        return null;
                    }
                } else if (bigDecimal2 == null) {
                    return null;
                }
                int i = iL - 1;
                if (i == 1) {
                    if (bigDecimal2 == null) {
                        return null;
                    }
                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) < 0);
                }
                if (i == 2) {
                    if (bigDecimal2 == null) {
                        return null;
                    }
                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) > 0);
                }
                if (i != 3) {
                    if (i == 4 && bigDecimal3 != null) {
                        return Boolean.valueOf(bigDecimal.compareTo(bigDecimal3) >= 0 && bigDecimal.compareTo(bigDecimal4) <= 0);
                    }
                    return null;
                }
                if (bigDecimal2 == null) {
                    return null;
                }
                if (d2 != 0.0d) {
                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2.subtract(new BigDecimal(d2).multiply(new BigDecimal(2)))) > 0 && bigDecimal.compareTo(bigDecimal2.add(new BigDecimal(d2).multiply(new BigDecimal(2)))) < 0);
                }
                return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) == 0);
            }
        }
        return null;
    }

    abstract int a();

    abstract boolean b();

    abstract boolean c();
}
