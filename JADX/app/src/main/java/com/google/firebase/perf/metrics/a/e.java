package com.google.firebase.perf.metrics.a;

import android.content.Context;
import com.google.firebase.perf.e.b;
import com.google.firebase.perf.f.p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class e {
    public abstract boolean a();

    private static List<e> b(p pVar, Context context) {
        ArrayList arrayList = new ArrayList();
        if (pVar.c()) {
            arrayList.add(new d(pVar.d()));
        }
        if (pVar.e()) {
            arrayList.add(new c(pVar.f(), context));
        }
        if (pVar.a()) {
            arrayList.add(new a(pVar.b()));
        }
        if (pVar.g()) {
            arrayList.add(new b(pVar.h()));
        }
        return arrayList;
    }

    public static boolean a(p pVar, Context context) {
        List<e> listB = b(pVar, context);
        if (listB.isEmpty()) {
            com.google.firebase.perf.c.a.a().a("No validators found for PerfMetric.");
            return false;
        }
        Iterator<e> it = listB.iterator();
        while (it.hasNext()) {
            if (!it.next().a()) {
                return false;
            }
        }
        return true;
    }

    public static String a(String str) {
        if (str == null) {
            return "Trace name must not be null";
        }
        if (str.length() > 100) {
            return String.format(Locale.US, "Trace name must not exceed %d characters", 100);
        }
        if (!str.startsWith("_")) {
            return null;
        }
        for (b.EnumC0230b enumC0230b : b.EnumC0230b.values()) {
            if (enumC0230b.toString().equals(str)) {
                return null;
            }
        }
        if (str.startsWith("_st_")) {
            return null;
        }
        return "Trace name must not start with '_'";
    }

    public static String b(String str) {
        if (str == null) {
            return "Metric name must not be null";
        }
        if (str.length() > 100) {
            return String.format(Locale.US, "Metric name must not exceed %d characters", 100);
        }
        if (!str.startsWith("_")) {
            return null;
        }
        for (b.a aVar : b.a.values()) {
            if (aVar.toString().equals(str)) {
                return null;
            }
        }
        return "Metric name must not start with '_'";
    }

    public static String a(Map.Entry<String, String> entry) {
        String key = entry.getKey();
        String value = entry.getValue();
        if (key == null) {
            return "Attribute key must not be null";
        }
        if (value == null) {
            return "Attribute value must not be null";
        }
        if (key.length() > 40) {
            return String.format(Locale.US, "Attribute key length must not exceed %d characters", 40);
        }
        if (value.length() > 100) {
            return String.format(Locale.US, "Attribute value length must not exceed %d characters", 100);
        }
        if (key.matches("^(?!(firebase_|google_|ga_))[A-Za-z][A-Za-z_0-9]*")) {
            return null;
        }
        return "Attribute key must start with letter, must only contain alphanumeric characters and underscore and must not start with \"firebase_\", \"google_\" and \"ga_";
    }
}
