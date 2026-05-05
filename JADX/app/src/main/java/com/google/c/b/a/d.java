package com.google.c.b.a;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import java.util.EnumMap;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f9174a = "d";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f9175b = Pattern.compile(",");

    private d() {
    }

    public static Map<com.google.c.e, Object> a(Intent intent) {
        Bundle extras = intent.getExtras();
        if (extras == null || extras.isEmpty()) {
            return null;
        }
        EnumMap enumMap = new EnumMap(com.google.c.e.class);
        for (com.google.c.e eVar : com.google.c.e.values()) {
            if (eVar != com.google.c.e.CHARACTER_SET && eVar != com.google.c.e.NEED_RESULT_POINT_CALLBACK && eVar != com.google.c.e.POSSIBLE_FORMATS) {
                String strName = eVar.name();
                if (extras.containsKey(strName)) {
                    if (eVar.a().equals(Void.class)) {
                        enumMap.put(eVar, Boolean.TRUE);
                    } else {
                        Object obj = extras.get(strName);
                        if (eVar.a().isInstance(obj)) {
                            enumMap.put(eVar, obj);
                        } else {
                            Log.w(f9174a, "Ignoring hint " + eVar + " because it is not assignable from " + obj);
                        }
                    }
                }
            }
        }
        Log.i(f9174a, "Hints from the Intent: " + enumMap);
        return enumMap;
    }
}
