package com.google.android.gms.f.j;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class fp {
    static HashMap<String, String> e;
    private static Object l;
    private static boolean m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Uri f5953a = Uri.parse("content://com.google.android.gsf.gservices");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Uri f5954b = Uri.parse("content://com.google.android.gsf.gservices/prefix");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f5955c = Pattern.compile("^(1|true|t|on|yes|y)$", 2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Pattern f5956d = Pattern.compile("^(0|false|f|off|no|n)$", 2);
    private static final AtomicBoolean k = new AtomicBoolean();
    static final HashMap<String, Boolean> f = new HashMap<>();
    static final HashMap<String, Integer> g = new HashMap<>();
    static final HashMap<String, Long> h = new HashMap<>();
    static final HashMap<String, Float> i = new HashMap<>();
    static final String[] j = new String[0];

    public static String a(ContentResolver contentResolver, String str, String str2) {
        synchronized (fp.class) {
            if (e == null) {
                k.set(false);
                e = new HashMap<>();
                l = new Object();
                m = false;
                contentResolver.registerContentObserver(f5953a, true, new fo(null));
            } else if (k.getAndSet(false)) {
                e.clear();
                f.clear();
                g.clear();
                h.clear();
                i.clear();
                l = new Object();
                m = false;
            }
            Object obj = l;
            if (e.containsKey(str)) {
                String str3 = e.get(str);
                if (str3 != null) {
                    str = str3;
                }
                return str;
            }
            int length = j.length;
            Cursor cursorQuery = contentResolver.query(f5953a, null, null, new String[]{str}, null);
            if (cursorQuery == null) {
                return null;
            }
            try {
                if (!cursorQuery.moveToFirst()) {
                    a(obj, str, (String) null);
                    return null;
                }
                String string = cursorQuery.getString(1);
                if (string != null && string.equals(null)) {
                    string = null;
                }
                a(obj, str, string);
                return string != null ? string : null;
            } finally {
                cursorQuery.close();
            }
        }
    }

    private static void a(Object obj, String str, String str2) {
        synchronized (fp.class) {
            if (obj == l) {
                e.put(str, str2);
            }
        }
    }
}
