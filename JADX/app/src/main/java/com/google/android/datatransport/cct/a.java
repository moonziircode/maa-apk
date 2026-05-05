package com.google.android.datatransport.cct;

import com.google.android.datatransport.runtime.f;
import com.karumi.dexter.BuildConfig;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final String f4602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final String f4603b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f4604c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f4605d;
    private static final String e;
    private static final Set<com.google.android.datatransport.b> f;
    private final String g;
    private final String h;

    @Override // com.google.android.datatransport.runtime.e
    public String a() {
        return "cct";
    }

    static {
        String strA = c.a("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        f4602a = strA;
        String strA2 = c.a("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        f4603b = strA2;
        String strA3 = c.a("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        e = strA3;
        f = Collections.unmodifiableSet(new HashSet(Arrays.asList(com.google.android.datatransport.b.a("proto"), com.google.android.datatransport.b.a("json"))));
        f4604c = new a(strA, null);
        f4605d = new a(strA2, strA3);
    }

    public a(String str, String str2) {
        this.g = str;
        this.h = str2;
    }

    @Override // com.google.android.datatransport.runtime.e
    public byte[] b() {
        return f();
    }

    @Override // com.google.android.datatransport.runtime.f
    public Set<com.google.android.datatransport.b> c() {
        return f;
    }

    public String d() {
        return this.h;
    }

    public String e() {
        return this.g;
    }

    public byte[] f() {
        String str = this.h;
        if (str == null && this.g == null) {
            return null;
        }
        Object[] objArr = new Object[4];
        objArr[0] = "1$";
        objArr[1] = this.g;
        objArr[2] = "\\";
        if (str == null) {
            str = BuildConfig.FLAVOR;
        }
        objArr[3] = str;
        return String.format("%s%s%s%s", objArr).getBytes(Charset.forName("UTF-8"));
    }

    public static a a(byte[] bArr) {
        String str = new String(bArr, Charset.forName("UTF-8"));
        if (!str.startsWith("1$")) {
            throw new IllegalArgumentException("Version marker missing from extras");
        }
        String[] strArrSplit = str.substring(2).split(Pattern.quote("\\"), 2);
        if (strArrSplit.length != 2) {
            throw new IllegalArgumentException("Extra is not a valid encoded LegacyFlgDestination");
        }
        String str2 = strArrSplit[0];
        if (str2.isEmpty()) {
            throw new IllegalArgumentException("Missing endpoint in CCTDestination extras");
        }
        String str3 = strArrSplit[1];
        if (str3.isEmpty()) {
            str3 = null;
        }
        return new a(str2, str3);
    }
}
