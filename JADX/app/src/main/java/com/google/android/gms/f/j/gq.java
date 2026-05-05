package com.google.android.gms.f.j;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.StrictMode;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class gq implements fz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<String, gq> f5986a = new androidx.b.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SharedPreferences f5987b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SharedPreferences.OnSharedPreferenceChangeListener f5988c;

    static gq a(Context context, String str) {
        gq gqVar;
        if (fq.a()) {
            throw null;
        }
        synchronized (gq.class) {
            gqVar = f5986a.get(null);
            if (gqVar == null) {
                StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                try {
                    throw null;
                } catch (Throwable th) {
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                    throw th;
                }
            }
        }
        return gqVar;
    }

    static synchronized void a() {
        Map<String, gq> map = f5986a;
        Iterator<gq> it = map.values().iterator();
        if (it.hasNext()) {
            gq next = it.next();
            SharedPreferences sharedPreferences = next.f5987b;
            SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener = next.f5988c;
            throw null;
        }
        map.clear();
    }

    @Override // com.google.android.gms.f.j.fz
    public final Object a(String str) {
        throw null;
    }
}
