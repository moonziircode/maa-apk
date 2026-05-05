package com.google.android.gms.f.d;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ConcurrentHashMap<Uri, c> f5470a = new ConcurrentHashMap<>();
    private static final String[] i = {"key", "value"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ContentResolver f5471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Uri f5472c;
    private volatile Map<String, String> f;
    private final Object e = new Object();
    private final Object g = new Object();
    private final List<e> h = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ContentObserver f5473d = new d(this, null);

    private c(ContentResolver contentResolver, Uri uri) {
        this.f5471b = contentResolver;
        this.f5472c = uri;
    }

    public static c a(ContentResolver contentResolver, Uri uri) {
        ConcurrentHashMap<Uri, c> concurrentHashMap = f5470a;
        c cVar = concurrentHashMap.get(uri);
        if (cVar != null) {
            return cVar;
        }
        c cVar2 = new c(contentResolver, uri);
        c cVarPutIfAbsent = concurrentHashMap.putIfAbsent(uri, cVar2);
        if (cVarPutIfAbsent != null) {
            return cVarPutIfAbsent;
        }
        cVar2.f5471b.registerContentObserver(cVar2.f5472c, false, cVar2.f5473d);
        return cVar2;
    }

    private final Map<String, String> c() {
        try {
            HashMap map = new HashMap();
            Cursor cursorQuery = this.f5471b.query(this.f5472c, i, null, null, null);
            if (cursorQuery != null) {
                while (cursorQuery.moveToNext()) {
                    try {
                        map.put(cursorQuery.getString(0), cursorQuery.getString(1));
                    } catch (Throwable th) {
                        cursorQuery.close();
                        throw th;
                    }
                }
                cursorQuery.close();
            }
            return map;
        } catch (SQLiteException | SecurityException unused) {
            Log.e("ConfigurationContentLoader", "PhenotypeFlag unable to load ContentProvider, using default values");
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d() {
        synchronized (this.g) {
            Iterator<e> it = this.h.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
        }
    }

    public final Map<String, String> a() {
        Map<String, String> mapC = f.a("gms:phenotype:phenotype_flag:debug_disable_caching", false) ? c() : this.f;
        if (mapC == null) {
            synchronized (this.e) {
                mapC = this.f;
                if (mapC == null) {
                    mapC = c();
                    this.f = mapC;
                }
            }
        }
        return mapC != null ? mapC : Collections.emptyMap();
    }

    public final void b() {
        synchronized (this.e) {
            this.f = null;
        }
    }
}
