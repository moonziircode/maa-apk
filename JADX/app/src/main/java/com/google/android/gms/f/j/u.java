package com.google.android.gms.f.j;

import com.karumi.dexter.BuildConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class u implements q, Iterable<q> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f6297a;

    public u(String str) {
        if (str == null) {
            throw new IllegalArgumentException("StringValue cannot be null.");
        }
        this.f6297a = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v101 */
    /* JADX WARN: Type inference failed for: r0v78 */
    /* JADX WARN: Type inference failed for: r0v79, types: [int] */
    @Override // com.google.android.gms.f.j.q
    public final q a(String str, et etVar, List<q> list) {
        String str2;
        String str3;
        String str4;
        String str5;
        byte b2;
        u uVar;
        int i;
        q iVar;
        String strF;
        u uVar2;
        int i2;
        boolean z;
        et etVar2;
        int iA;
        if ("charAt".equals(str) || "concat".equals(str) || "hasOwnProperty".equals(str) || "indexOf".equals(str) || "lastIndexOf".equals(str) || "match".equals(str) || "replace".equals(str) || "search".equals(str) || "slice".equals(str) || "split".equals(str) || "substring".equals(str) || "toLowerCase".equals(str) || "toLocaleLowerCase".equals(str) || "toString".equals(str) || "toUpperCase".equals(str)) {
            str2 = "toLocaleUpperCase";
        } else {
            str2 = "toLocaleUpperCase";
            if (!str2.equals(str) && !"trim".equals(str)) {
                throw new IllegalArgumentException(String.format("%s is not a String function", str));
            }
        }
        switch (str.hashCode()) {
            case -1789698943:
                str3 = "charAt";
                str4 = "hasOwnProperty";
                if (str.equals(str4)) {
                    str5 = "toString";
                    b2 = 2;
                }
                b2 = -1;
                str5 = "toString";
                break;
            case -1776922004:
                str3 = "charAt";
                if (str.equals("toString")) {
                    b2 = 14;
                    str4 = "hasOwnProperty";
                    str5 = "toString";
                }
                str4 = "hasOwnProperty";
                b2 = -1;
                str5 = "toString";
                break;
            case -1464939364:
                str3 = "charAt";
                if (str.equals("toLocaleLowerCase")) {
                    b2 = 12;
                    str4 = "hasOwnProperty";
                    str5 = "toString";
                }
                str4 = "hasOwnProperty";
                b2 = -1;
                str5 = "toString";
                break;
            case -1361633751:
                str3 = "charAt";
                if (str.equals(str3)) {
                    str4 = "hasOwnProperty";
                    b2 = 0;
                    str5 = "toString";
                }
                str4 = "hasOwnProperty";
                b2 = -1;
                str5 = "toString";
                break;
            case -1354795244:
                if (str.equals("concat")) {
                    str3 = "charAt";
                    str4 = "hasOwnProperty";
                    b2 = 1;
                    str5 = "toString";
                } else {
                    str3 = "charAt";
                    str4 = "hasOwnProperty";
                    b2 = -1;
                    str5 = "toString";
                }
                break;
            case -1137582698:
                if (str.equals("toLowerCase")) {
                    b2 = 13;
                    str3 = "charAt";
                    str4 = "hasOwnProperty";
                    str5 = "toString";
                } else {
                    str3 = "charAt";
                    str4 = "hasOwnProperty";
                    b2 = -1;
                    str5 = "toString";
                }
                break;
            case -906336856:
                if (str.equals("search")) {
                    b2 = 7;
                    str3 = "charAt";
                    str4 = "hasOwnProperty";
                    str5 = "toString";
                } else {
                    str3 = "charAt";
                    str4 = "hasOwnProperty";
                    b2 = -1;
                    str5 = "toString";
                }
                break;
            case -726908483:
                if (str.equals(str2)) {
                    b2 = 11;
                    str3 = "charAt";
                    str4 = "hasOwnProperty";
                    str5 = "toString";
                } else {
                    str3 = "charAt";
                    str4 = "hasOwnProperty";
                    b2 = -1;
                    str5 = "toString";
                }
                break;
            case -467511597:
                if (str.equals("lastIndexOf")) {
                    b2 = 4;
                    str3 = "charAt";
                    str4 = "hasOwnProperty";
                    str5 = "toString";
                } else {
                    str3 = "charAt";
                    str4 = "hasOwnProperty";
                    b2 = -1;
                    str5 = "toString";
                }
                break;
            case -399551817:
                if (str.equals("toUpperCase")) {
                    b2 = 15;
                    str3 = "charAt";
                    str4 = "hasOwnProperty";
                    str5 = "toString";
                } else {
                    str3 = "charAt";
                    str4 = "hasOwnProperty";
                    b2 = -1;
                    str5 = "toString";
                }
                break;
            case 3568674:
                if (str.equals("trim")) {
                    b2 = 16;
                    str3 = "charAt";
                    str4 = "hasOwnProperty";
                    str5 = "toString";
                } else {
                    str3 = "charAt";
                    str4 = "hasOwnProperty";
                    b2 = -1;
                    str5 = "toString";
                }
                break;
            case 103668165:
                if (str.equals("match")) {
                    b2 = 5;
                    str3 = "charAt";
                    str4 = "hasOwnProperty";
                    str5 = "toString";
                } else {
                    str3 = "charAt";
                    str4 = "hasOwnProperty";
                    b2 = -1;
                    str5 = "toString";
                }
                break;
            case 109526418:
                if (str.equals("slice")) {
                    b2 = 8;
                    str3 = "charAt";
                    str4 = "hasOwnProperty";
                    str5 = "toString";
                } else {
                    str3 = "charAt";
                    str4 = "hasOwnProperty";
                    b2 = -1;
                    str5 = "toString";
                }
                break;
            case 109648666:
                if (str.equals("split")) {
                    b2 = 9;
                    str3 = "charAt";
                    str4 = "hasOwnProperty";
                    str5 = "toString";
                } else {
                    str3 = "charAt";
                    str4 = "hasOwnProperty";
                    b2 = -1;
                    str5 = "toString";
                }
                break;
            case 530542161:
                if (str.equals("substring")) {
                    b2 = 10;
                    str3 = "charAt";
                    str4 = "hasOwnProperty";
                    str5 = "toString";
                } else {
                    str3 = "charAt";
                    str4 = "hasOwnProperty";
                    b2 = -1;
                    str5 = "toString";
                }
                break;
            case 1094496948:
                if (str.equals("replace")) {
                    b2 = 6;
                    str3 = "charAt";
                    str4 = "hasOwnProperty";
                    str5 = "toString";
                } else {
                    str3 = "charAt";
                    str4 = "hasOwnProperty";
                    b2 = -1;
                    str5 = "toString";
                }
                break;
            case 1943291465:
                if (str.equals("indexOf")) {
                    b2 = 3;
                    str3 = "charAt";
                    str4 = "hasOwnProperty";
                    str5 = "toString";
                } else {
                    str3 = "charAt";
                    str4 = "hasOwnProperty";
                    b2 = -1;
                    str5 = "toString";
                }
                break;
            default:
                str3 = "charAt";
                str4 = "hasOwnProperty";
                b2 = -1;
                str5 = "toString";
                break;
        }
        String strF2 = BuildConfig.FLAVOR;
        String str6 = str3;
        switch (b2) {
            case 0:
                fu.c(str6, 1, list);
                int iA2 = list.size() > 0 ? (int) fu.a(etVar.a(list.get(0)).e().doubleValue()) : 0;
                String str7 = this.f6297a;
                return (iA2 < 0 || iA2 >= str7.length()) ? q.m : new u(String.valueOf(str7.charAt(iA2)));
            case 1:
                uVar = this;
                if (list.size() != 0) {
                    StringBuilder sb = new StringBuilder(uVar.f6297a);
                    for (int i3 = 0; i3 < list.size(); i3++) {
                        sb.append(etVar.a(list.get(i3)).f());
                    }
                    return new u(sb.toString());
                }
                return uVar;
            case 2:
                fu.a(str4, 1, list);
                String str8 = this.f6297a;
                q qVarA = etVar.a(list.get(0));
                if ("length".equals(qVarA.f())) {
                    return g.k;
                }
                double dDoubleValue = qVarA.e().doubleValue();
                return (dDoubleValue != Math.floor(dDoubleValue) || (i = (int) dDoubleValue) < 0 || i >= str8.length()) ? g.l : g.k;
            case 3:
                fu.c("indexOf", 2, list);
                iVar = new i(Double.valueOf(this.f6297a.indexOf(list.size() > 0 ? etVar.a(list.get(0)).f() : "undefined", (int) fu.a(list.size() < 2 ? 0.0d : etVar.a(list.get(1)).e().doubleValue()))));
                return iVar;
            case 4:
                fu.c("lastIndexOf", 2, list);
                String str9 = this.f6297a;
                String strF3 = list.size() > 0 ? etVar.a(list.get(0)).f() : "undefined";
                return new i(Double.valueOf(str9.lastIndexOf(strF3, (int) (Double.isNaN(list.size() < 2 ? Double.NaN : etVar.a(list.get(1)).e().doubleValue()) ? Double.POSITIVE_INFINITY : fu.a(r3)))));
            case 5:
                fu.c("match", 1, list);
                String str10 = this.f6297a;
                if (list.size() > 0) {
                    strF2 = etVar.a(list.get(0)).f();
                }
                Matcher matcher = Pattern.compile(strF2).matcher(str10);
                return matcher.find() ? new f(Arrays.asList(new u(matcher.group()))) : q.g;
            case 6:
                uVar = this;
                fu.c("replace", 2, list);
                q qVarA2 = q.f;
                if (list.size() > 0) {
                    strF = etVar.a(list.get(0)).f();
                    if (list.size() > 1) {
                        qVarA2 = etVar.a(list.get(1));
                    }
                }
                String str11 = strF;
                String str12 = uVar.f6297a;
                int iIndexOf = str12.indexOf(str11);
                if (iIndexOf >= 0) {
                    if (qVarA2 instanceof j) {
                        qVarA2 = ((j) qVarA2).a(etVar, Arrays.asList(new u(str11), new i(Double.valueOf(iIndexOf)), uVar));
                    }
                    String strSubstring = str12.substring(0, iIndexOf);
                    String strF4 = qVarA2.f();
                    String strSubstring2 = str12.substring(iIndexOf + str11.length());
                    StringBuilder sb2 = new StringBuilder(String.valueOf(strSubstring).length() + String.valueOf(strF4).length() + String.valueOf(strSubstring2).length());
                    sb2.append(strSubstring);
                    sb2.append(strF4);
                    sb2.append(strSubstring2);
                    iVar = new u(sb2.toString());
                    return iVar;
                }
                return uVar;
            case 7:
                fu.c("search", 1, list);
                return Pattern.compile(list.size() > 0 ? etVar.a(list.get(0)).f() : "undefined").matcher(this.f6297a).find() ? new i(Double.valueOf(r0.start())) : new i(Double.valueOf(-1.0d));
            case 8:
                fu.c("slice", 2, list);
                String str13 = this.f6297a;
                double dA = fu.a(list.size() > 0 ? etVar.a(list.get(0)).e().doubleValue() : 0.0d);
                int iMax = (int) (dA < 0.0d ? Math.max(((double) str13.length()) + dA, 0.0d) : Math.min(dA, str13.length()));
                double dA2 = fu.a(list.size() > 1 ? etVar.a(list.get(1)).e().doubleValue() : str13.length());
                uVar2 = new u(str13.substring(iMax, Math.max(0, ((int) (dA2 < 0.0d ? Math.max(((double) str13.length()) + dA2, 0.0d) : Math.min(dA2, str13.length()))) - iMax) + iMax));
                return uVar2;
            case 9:
                fu.c("split", 2, list);
                String str14 = this.f6297a;
                if (str14.length() == 0) {
                    return new f(Arrays.asList(this));
                }
                ArrayList arrayList = new ArrayList();
                if (list.size() == 0) {
                    arrayList.add(this);
                } else {
                    String strF5 = etVar.a(list.get(0)).f();
                    long jC = list.size() > 1 ? fu.c(etVar.a(list.get(1)).e().doubleValue()) : 2147483647L;
                    if (jC == 0) {
                        return new f();
                    }
                    String[] strArrSplit = str14.split(Pattern.quote(strF5), ((int) jC) + 1);
                    int length = strArrSplit.length;
                    if (!strF5.equals(BuildConfig.FLAVOR) || length <= 0) {
                        i2 = length;
                        z = false;
                    } else {
                        boolean zEquals = strArrSplit[0].equals(BuildConfig.FLAVOR);
                        i2 = length - 1;
                        if (!strArrSplit[i2].equals(BuildConfig.FLAVOR)) {
                            i2 = length;
                        }
                        z = zEquals;
                    }
                    if (length > jC) {
                        i2--;
                    }
                    for (?? r0 = z; r0 < i2; r0++) {
                        arrayList.add(new u(strArrSplit[r0]));
                    }
                }
                return new f(arrayList);
            case 10:
                fu.c("substring", 2, list);
                String str15 = this.f6297a;
                if (list.size() > 0) {
                    etVar2 = etVar;
                    iA = (int) fu.a(etVar2.a(list.get(0)).e().doubleValue());
                } else {
                    etVar2 = etVar;
                    iA = 0;
                }
                int iA3 = list.size() > 1 ? (int) fu.a(etVar2.a(list.get(1)).e().doubleValue()) : str15.length();
                int iMin = Math.min(Math.max(iA, 0), str15.length());
                int iMin2 = Math.min(Math.max(iA3, 0), str15.length());
                uVar2 = new u(str15.substring(Math.min(iMin, iMin2), Math.max(iMin, iMin2)));
                return uVar2;
            case 11:
                fu.a(str2, 0, list);
                return new u(this.f6297a.toUpperCase());
            case 12:
                fu.a("toLocaleLowerCase", 0, list);
                return new u(this.f6297a.toLowerCase());
            case 13:
                fu.a("toLowerCase", 0, list);
                return new u(this.f6297a.toLowerCase(Locale.ENGLISH));
            case 14:
                uVar = this;
                fu.a(str5, 0, list);
                return uVar;
            case 15:
                fu.a("toUpperCase", 0, list);
                return new u(this.f6297a.toUpperCase(Locale.ENGLISH));
            case 16:
                fu.a("toUpperCase", 0, list);
                return new u(this.f6297a.trim());
            default:
                throw new IllegalArgumentException("Command not supported");
        }
    }

    @Override // com.google.android.gms.f.j.q
    public final q c() {
        return new u(this.f6297a);
    }

    @Override // com.google.android.gms.f.j.q
    public final Boolean d() {
        return Boolean.valueOf(!this.f6297a.isEmpty());
    }

    @Override // com.google.android.gms.f.j.q
    public final Double e() {
        if (this.f6297a.isEmpty()) {
            return Double.valueOf(0.0d);
        }
        try {
            return Double.valueOf(this.f6297a);
        } catch (NumberFormatException unused) {
            return Double.valueOf(Double.NaN);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof u) {
            return this.f6297a.equals(((u) obj).f6297a);
        }
        return false;
    }

    @Override // com.google.android.gms.f.j.q
    public final String f() {
        return this.f6297a;
    }

    @Override // com.google.android.gms.f.j.q
    public final Iterator<q> h() {
        return new s(this);
    }

    public final int hashCode() {
        return this.f6297a.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator<q> iterator() {
        return new t(this);
    }

    public final String toString() {
        String str = this.f6297a;
        StringBuilder sb = new StringBuilder(str.length() + 2);
        sb.append('\"');
        sb.append(str);
        sb.append('\"');
        return sb.toString();
    }
}
