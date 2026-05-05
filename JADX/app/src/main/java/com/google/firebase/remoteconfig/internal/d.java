package com.google.firebase.remoteconfig.internal;

import android.util.Log;
import com.karumi.dexter.BuildConfig;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f10590a = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Pattern f10591b = Pattern.compile("^(1|true|t|yes|y|on)$", 2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final Pattern f10592c = Pattern.compile("^(0|false|f|no|n|off|)$", 2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set<com.google.android.gms.common.util.d<String, b>> f10593d = new HashSet();
    private final Executor e;
    private final a f;
    private final a g;

    public d(Executor executor, a aVar, a aVar2) {
        this.e = executor;
        this.f = aVar;
        this.g = aVar2;
    }

    public com.google.firebase.remoteconfig.h a(String str) {
        String strA = a(this.f, str);
        if (strA != null) {
            a(str, b(this.f));
            return new h(strA, 2);
        }
        String strA2 = a(this.g, str);
        if (strA2 != null) {
            return new h(strA2, 1);
        }
        a(str, "FirebaseRemoteConfigValue");
        return new h(BuildConfig.FLAVOR, 0);
    }

    public Map<String, com.google.firebase.remoteconfig.h> a() {
        HashSet<String> hashSet = new HashSet();
        hashSet.addAll(a(this.f));
        hashSet.addAll(a(this.g));
        HashMap map = new HashMap();
        for (String str : hashSet) {
            map.put(str, a(str));
        }
        return map;
    }

    public void a(com.google.android.gms.common.util.d<String, b> dVar) {
        synchronized (this.f10593d) {
            this.f10593d.add(dVar);
        }
    }

    private void a(final String str, final b bVar) {
        if (bVar == null) {
            return;
        }
        synchronized (this.f10593d) {
            for (final com.google.android.gms.common.util.d<String, b> dVar : this.f10593d) {
                this.e.execute(new Runnable() { // from class: com.google.firebase.remoteconfig.internal.-$$Lambda$d$SvHvNq0Dmdd2IHmJ_WaZOksCvjE
                    @Override // java.lang.Runnable
                    public final void run() {
                        dVar.accept(str, bVar);
                    }
                });
            }
        }
    }

    private static String a(a aVar, String str) {
        b bVarB = b(aVar);
        if (bVarB == null) {
            return null;
        }
        try {
            return bVarB.a().getString(str);
        } catch (JSONException unused) {
            return null;
        }
    }

    private static Set<String> a(a aVar) {
        HashSet hashSet = new HashSet();
        b bVarB = b(aVar);
        if (bVarB == null) {
            return hashSet;
        }
        Iterator<String> itKeys = bVarB.a().keys();
        while (itKeys.hasNext()) {
            hashSet.add(itKeys.next());
        }
        return hashSet;
    }

    private static b b(a aVar) {
        return aVar.a();
    }

    private static void a(String str, String str2) {
        Log.w("FirebaseRemoteConfig", String.format("No value of type '%s' exists for parameter key '%s'.", str2, str));
    }
}
