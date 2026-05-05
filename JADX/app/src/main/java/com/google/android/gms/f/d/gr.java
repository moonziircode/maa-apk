package com.google.android.gms.f.d;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.c.a;
import com.google.android.gms.f.d.gd;
import com.karumi.dexter.BuildConfig;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class gr implements a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Charset f5664a = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final p f5665b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final p f5666c;
    private static final ConcurrentHashMap<String, f<gd.a>> e;
    private static final HashMap<String, f<String>> f;
    private static Boolean g;
    private static Long h;
    private static final f<Boolean> i;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Context f5667d;

    static {
        p pVarB = new p(com.google.android.gms.g.b.a("com.google.android.gms.clearcut.public")).a("gms:playlog:service:samplingrules_").b("LogSamplingRules__");
        f5665b = pVarB;
        f5666c = new p(com.google.android.gms.g.b.a("com.google.android.gms.clearcut.public")).a("gms:playlog:service:sampling_").b("LogSampling__");
        e = new ConcurrentHashMap<>();
        f = new HashMap<>();
        g = null;
        h = null;
        i = pVarB.a("enable_log_sampling_rules", false);
    }

    public gr(Context context) {
        this.f5667d = context;
        if (context != null) {
            f.a(context);
        }
    }

    private static long a(String str, long j) {
        if (str == null || str.isEmpty()) {
            return gm.a(ByteBuffer.allocate(8).putLong(j).array());
        }
        byte[] bytes = str.getBytes(f5664a);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bytes.length + 8);
        byteBufferAllocate.put(bytes);
        byteBufferAllocate.putLong(j);
        return gm.a(byteBufferAllocate.array());
    }

    private static gd.a.b a(String str) {
        String strSubstring;
        if (str == null) {
            return null;
        }
        int iIndexOf = str.indexOf(44);
        int i2 = 0;
        if (iIndexOf >= 0) {
            i2 = iIndexOf + 1;
            strSubstring = str.substring(0, iIndexOf);
        } else {
            strSubstring = BuildConfig.FLAVOR;
        }
        int iIndexOf2 = str.indexOf(47, i2);
        if (iIndexOf2 <= 0) {
            String strValueOf = String.valueOf(str);
            Log.e("LogSamplerImpl", strValueOf.length() != 0 ? "Failed to parse the rule: ".concat(strValueOf) : new String("Failed to parse the rule: "));
            return null;
        }
        try {
            long j = Long.parseLong(str.substring(i2, iIndexOf2));
            long j2 = Long.parseLong(str.substring(iIndexOf2 + 1));
            if (j >= 0 && j2 >= 0) {
                return gd.a.b.p().a(strSubstring).a(j).b(j2).e();
            }
            StringBuilder sb = new StringBuilder(72);
            sb.append("negative values not supported: ");
            sb.append(j);
            sb.append("/");
            sb.append(j2);
            Log.e("LogSamplerImpl", sb.toString());
            return null;
        } catch (NumberFormatException e2) {
            String strValueOf2 = String.valueOf(str);
            Log.e("LogSamplerImpl", strValueOf2.length() != 0 ? "parseLong() failed while parsing: ".concat(strValueOf2) : new String("parseLong() failed while parsing: "), e2);
            return null;
        }
    }

    private static boolean a(long j, long j2, long j3) {
        if (j2 < 0 || j3 <= 0) {
            return true;
        }
        return ((j > 0L ? 1 : (j == 0L ? 0 : -1)) >= 0 ? j % j3 : (((Long.MAX_VALUE % j3) + 1) + ((j & Long.MAX_VALUE) % j3)) % j3) < j2;
    }

    private static boolean a(Context context) {
        if (g == null) {
            g = Boolean.valueOf(com.google.android.gms.common.c.c.a(context).a("com.google.android.providers.gsf.permission.READ_GSERVICES") == 0);
        }
        return g.booleanValue();
    }

    private static long b(Context context) {
        if (h == null) {
            if (context == null) {
                return 0L;
            }
            h = Long.valueOf(a(context) ? ha.a(context.getContentResolver(), "android_id", 0L) : 0L);
        }
        return h.longValue();
    }

    @Override // com.google.android.gms.c.a.b
    public final boolean a(com.google.android.gms.c.f fVar) {
        List<gd.a.b> listA;
        f<gd.a> fVarPutIfAbsent;
        String strValueOf = fVar.f4921a.f5670b;
        int i2 = fVar.f4921a.f5669a;
        int i3 = fVar.f4923c != null ? fVar.f4923c.e : 0;
        String strA = null;
        if (!i.a().booleanValue()) {
            if (strValueOf == null || strValueOf.isEmpty()) {
                strValueOf = i2 >= 0 ? String.valueOf(i2) : null;
            }
            if (strValueOf == null) {
                return true;
            }
            Context context = this.f5667d;
            if (context != null && a(context)) {
                HashMap<String, f<String>> map = f;
                f<String> fVarA = map.get(strValueOf);
                if (fVarA == null) {
                    fVarA = f5666c.a(strValueOf, (String) null);
                    map.put(strValueOf, fVarA);
                }
                strA = fVarA.a();
            }
            gd.a.b bVarA = a(strA);
            if (bVarA != null) {
                return a(a(bVarA.m(), b(this.f5667d)), bVarA.n(), bVarA.o());
            }
            return true;
        }
        if (strValueOf == null || strValueOf.isEmpty()) {
            strValueOf = i2 >= 0 ? String.valueOf(i2) : null;
        }
        if (strValueOf == null) {
            return true;
        }
        if (this.f5667d == null) {
            listA = Collections.emptyList();
        } else {
            ConcurrentHashMap<String, f<gd.a>> concurrentHashMap = e;
            f<gd.a> fVarA2 = concurrentHashMap.get(strValueOf);
            if (fVarA2 == null && (fVarPutIfAbsent = concurrentHashMap.putIfAbsent(strValueOf, (fVarA2 = f5665b.a(strValueOf, gd.a.l(), gs.f5668a)))) != null) {
                fVarA2 = fVarPutIfAbsent;
            }
            listA = fVarA2.a().a();
        }
        for (gd.a.b bVar : listA) {
            if (!bVar.a() || bVar.l() == 0 || bVar.l() == i3) {
                if (!a(a(bVar.m(), b(this.f5667d)), bVar.n(), bVar.o())) {
                    return false;
                }
            }
        }
        return true;
    }
}
