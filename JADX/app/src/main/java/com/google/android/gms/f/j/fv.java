package com.google.android.gms.f.j;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.StrictMode;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class fv implements fz {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ContentResolver f5964c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Uri f5965d;
    private final ContentObserver e;
    private final Object f;
    private volatile Map<String, String> g;
    private final List<fw> h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<Uri, fv> f5963b = new androidx.b.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f5962a = {"key", "value"};

    private fv(ContentResolver contentResolver, Uri uri) {
        ft ftVar = new ft(this, null);
        this.e = ftVar;
        this.f = new Object();
        this.h = new ArrayList();
        Objects.requireNonNull(contentResolver);
        Objects.requireNonNull(uri);
        this.f5964c = contentResolver;
        this.f5965d = uri;
        contentResolver.registerContentObserver(uri, false, ftVar);
    }

    public static fv a(ContentResolver contentResolver, Uri uri) {
        fv fvVar;
        synchronized (fv.class) {
            Map<Uri, fv> map = f5963b;
            fvVar = map.get(uri);
            if (fvVar == null) {
                try {
                    fv fvVar2 = new fv(contentResolver, uri);
                    try {
                        map.put(uri, fvVar2);
                    } catch (SecurityException unused) {
                    }
                    fvVar = fvVar2;
                } catch (SecurityException unused2) {
                }
            }
        }
        return fvVar;
    }

    static synchronized void c() {
        for (fv fvVar : f5963b.values()) {
            fvVar.f5964c.unregisterContentObserver(fvVar.e);
        }
        f5963b.clear();
    }

    @Override // com.google.android.gms.f.j.fz
    public final /* synthetic */ Object a(String str) {
        return a().get(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Map<java.lang.String, java.lang.String>] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [android.os.StrictMode$ThreadPolicy] */
    /* JADX WARN: Type inference failed for: r0v7, types: [android.os.StrictMode$ThreadPolicy] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    public final Map<String, String> a() {
        ?? r0;
        Map<String, String> map;
        Map<String, String> map2 = this.g;
        ?? r02 = map2;
        if (map2 == null) {
            synchronized (this.f) {
                Map<String, String> map3 = this.g;
                r0 = map3;
                if (map3 == null) {
                    ?? AllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    try {
                        try {
                            map = (Map) fx.a(new fy() { // from class: com.google.android.gms.f.j.fs
                                @Override // com.google.android.gms.f.j.fy
                                public final Object a() {
                                    return this.f5960a.b();
                                }
                            });
                        } catch (SQLiteException | IllegalStateException | SecurityException unused) {
                            Log.e("ConfigurationContentLoader", "PhenotypeFlag unable to load ContentProvider, using default values");
                            StrictMode.setThreadPolicy(AllowThreadDiskReads);
                            map = null;
                        }
                        this.g = map;
                        AllowThreadDiskReads = map;
                        r0 = AllowThreadDiskReads;
                    } finally {
                        StrictMode.setThreadPolicy(AllowThreadDiskReads);
                    }
                }
            }
            r02 = r0;
        }
        return r02 != 0 ? r02 : Collections.emptyMap();
    }

    public final /* synthetic */ Map b() {
        Cursor cursorQuery = this.f5964c.query(this.f5965d, f5962a, null, null, null);
        if (cursorQuery == null) {
            return Collections.emptyMap();
        }
        try {
            int count = cursorQuery.getCount();
            if (count == 0) {
                return Collections.emptyMap();
            }
            Map aVar = count <= 256 ? new androidx.b.a(count) : new HashMap(count, 1.0f);
            while (cursorQuery.moveToNext()) {
                aVar.put(cursorQuery.getString(0), cursorQuery.getString(1));
            }
            return aVar;
        } finally {
            cursorQuery.close();
        }
    }

    public final void d() {
        synchronized (this.f) {
            this.g = null;
            gp.c();
        }
        synchronized (this) {
            Iterator<fw> it = this.h.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
        }
    }
}
