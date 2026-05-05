package com.google.c.b.a;

import android.content.Intent;
import java.util.Arrays;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Set<com.google.c.a> f9170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Set<com.google.c.a> f9171b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final Set<com.google.c.a> f9172c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final Set<com.google.c.a> f9173d;
    static final Set<com.google.c.a> e;
    static final Set<com.google.c.a> f;
    private static final Pattern g = Pattern.compile(",");
    private static final Set<com.google.c.a> h;
    private static final Map<String, Set<com.google.c.a>> i;

    static {
        EnumSet enumSetOf = EnumSet.of(com.google.c.a.QR_CODE);
        f9172c = enumSetOf;
        EnumSet enumSetOf2 = EnumSet.of(com.google.c.a.DATA_MATRIX);
        f9173d = enumSetOf2;
        EnumSet enumSetOf3 = EnumSet.of(com.google.c.a.AZTEC);
        e = enumSetOf3;
        EnumSet enumSetOf4 = EnumSet.of(com.google.c.a.PDF_417);
        f = enumSetOf4;
        EnumSet enumSetOf5 = EnumSet.of(com.google.c.a.UPC_A, com.google.c.a.UPC_E, com.google.c.a.EAN_13, com.google.c.a.EAN_8, com.google.c.a.RSS_14, com.google.c.a.RSS_EXPANDED);
        f9170a = enumSetOf5;
        EnumSet enumSetOf6 = EnumSet.of(com.google.c.a.CODE_39, com.google.c.a.CODE_93, com.google.c.a.CODE_128, com.google.c.a.ITF, com.google.c.a.CODABAR);
        f9171b = enumSetOf6;
        EnumSet enumSetCopyOf = EnumSet.copyOf((Collection) enumSetOf5);
        h = enumSetCopyOf;
        enumSetCopyOf.addAll(enumSetOf6);
        HashMap map = new HashMap();
        i = map;
        map.put("ONE_D_MODE", enumSetCopyOf);
        map.put("PRODUCT_MODE", enumSetOf5);
        map.put("QR_CODE_MODE", enumSetOf);
        map.put("DATA_MATRIX_MODE", enumSetOf2);
        map.put("AZTEC_MODE", enumSetOf3);
        map.put("PDF417_MODE", enumSetOf4);
    }

    public static Set<com.google.c.a> a(Intent intent) {
        String stringExtra = intent.getStringExtra("SCAN_FORMATS");
        return a(stringExtra != null ? Arrays.asList(g.split(stringExtra)) : null, intent.getStringExtra("SCAN_MODE"));
    }

    private static Set<com.google.c.a> a(Iterable<String> iterable, String str) {
        if (iterable != null) {
            EnumSet enumSetNoneOf = EnumSet.noneOf(com.google.c.a.class);
            try {
                Iterator<String> it = iterable.iterator();
                while (it.hasNext()) {
                    enumSetNoneOf.add(com.google.c.a.valueOf(it.next()));
                }
                return enumSetNoneOf;
            } catch (IllegalArgumentException unused) {
            }
        }
        if (str != null) {
            return i.get(str);
        }
        return null;
    }
}
