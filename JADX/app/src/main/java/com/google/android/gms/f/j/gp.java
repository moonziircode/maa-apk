package com.google.android.gms.f.j;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.StrictMode;
import android.util.Log;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class gp<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f5982c = 0;
    private static volatile gn e = null;
    private static volatile boolean f = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final gm f5984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f5985b;
    private final T j;
    private volatile int k = -1;
    private volatile T l;
    private final boolean m;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Object f5983d = new Object();
    private static final AtomicReference<Collection<gp<?>>> g = new AtomicReference<>();
    private static final gr h = new gr(gg.f5976a, null);
    private static final AtomicInteger i = new AtomicInteger();

    /* JADX WARN: Multi-variable type inference failed */
    /* synthetic */ gp(gm gmVar, String str, Object obj, boolean z, go goVar) {
        if (gmVar.f5979b == null) {
            throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
        }
        this.f5984a = gmVar;
        this.f5985b = str;
        this.j = obj;
        this.m = true;
    }

    @Deprecated
    public static void a(final Context context) {
        synchronized (f5983d) {
            gn gnVar = e;
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            if (gnVar == null || gnVar.a() != context) {
                fv.c();
                gq.a();
                gc.a();
                e = new fr(context, hb.a(new gx() { // from class: com.google.android.gms.f.j.gh
                    @Override // com.google.android.gms.f.j.gx
                    public final Object a() {
                        gu guVarC;
                        gu guVarC2;
                        Context contextCreateDeviceProtectedStorageContext = context;
                        int i2 = gp.f5982c;
                        String str = Build.TYPE;
                        String str2 = Build.TAGS;
                        if ((!str.equals("eng") && !str.equals("userdebug")) || (!str2.contains("dev-keys") && !str2.contains("test-keys"))) {
                            return gu.c();
                        }
                        if (fq.a() && !contextCreateDeviceProtectedStorageContext.isDeviceProtectedStorage()) {
                            contextCreateDeviceProtectedStorageContext = contextCreateDeviceProtectedStorageContext.createDeviceProtectedStorageContext();
                        }
                        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                        try {
                            StrictMode.allowThreadDiskWrites();
                            try {
                                File file = new File(contextCreateDeviceProtectedStorageContext.getDir("phenotype_hermetic", 0), "overrides.txt");
                                guVarC = file.exists() ? gu.a(file) : gu.c();
                            } catch (RuntimeException e2) {
                                Log.e("HermeticFileOverrides", "no data dir", e2);
                                guVarC = gu.c();
                            }
                            if (guVarC.b()) {
                                File file2 = (File) guVarC.a();
                                try {
                                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file2)));
                                    try {
                                        HashMap map = new HashMap();
                                        HashMap map2 = new HashMap();
                                        while (true) {
                                            String line = bufferedReader.readLine();
                                            if (line == null) {
                                                break;
                                            }
                                            String[] strArrSplit = line.split(" ", 3);
                                            if (strArrSplit.length != 3) {
                                                Log.e("HermeticFileOverrides", line.length() != 0 ? "Invalid: ".concat(line) : new String("Invalid: "));
                                            } else {
                                                String str3 = new String(strArrSplit[0]);
                                                String strDecode = Uri.decode(new String(strArrSplit[1]));
                                                String strDecode2 = (String) map2.get(strArrSplit[2]);
                                                if (strDecode2 == null) {
                                                    String str4 = new String(strArrSplit[2]);
                                                    strDecode2 = Uri.decode(str4);
                                                    if (strDecode2.length() < 1024 || strDecode2 == str4) {
                                                        map2.put(str4, strDecode2);
                                                    }
                                                }
                                                if (!map.containsKey(str3)) {
                                                    map.put(str3, new HashMap());
                                                }
                                                ((Map) map.get(str3)).put(strDecode, strDecode2);
                                            }
                                        }
                                        String strValueOf = String.valueOf(file2);
                                        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 7);
                                        sb.append("Parsed ");
                                        sb.append(strValueOf);
                                        Log.i("HermeticFileOverrides", sb.toString());
                                        gd gdVar = new gd(map);
                                        bufferedReader.close();
                                        guVarC2 = gu.a(gdVar);
                                    } catch (Throwable th) {
                                        try {
                                            bufferedReader.close();
                                        } catch (Throwable unused) {
                                        }
                                        throw th;
                                    }
                                } catch (IOException e3) {
                                    throw new RuntimeException(e3);
                                }
                            } else {
                                guVarC2 = gu.c();
                            }
                            return guVarC2;
                        } finally {
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                        }
                    }
                }));
                i.incrementAndGet();
            }
        }
    }

    static void c() {
        i.incrementAndGet();
    }

    abstract T a(Object obj);

    public final String b() {
        String str = this.f5984a.f5981d;
        return this.f5985b;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b8 A[Catch: all -> 0x011e, TryCatch #0 {, blocks: (B:8:0x0016, B:10:0x001a, B:12:0x0020, B:14:0x0037, B:16:0x0043, B:18:0x004c, B:20:0x005e, B:22:0x0069, B:21:0x0063, B:49:0x00e4, B:51:0x00f4, B:53:0x010a, B:54:0x010d, B:55:0x0111, B:37:0x00b8, B:39:0x00be, B:43:0x00d4, B:45:0x00da, B:48:0x00e2, B:42:0x00d0, B:24:0x006e, B:26:0x0074, B:28:0x0082, B:32:0x00a7, B:34:0x00b1, B:30:0x0099, B:56:0x0116, B:57:0x011b, B:58:0x011c), top: B:65:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f4 A[Catch: all -> 0x011e, TryCatch #0 {, blocks: (B:8:0x0016, B:10:0x001a, B:12:0x0020, B:14:0x0037, B:16:0x0043, B:18:0x004c, B:20:0x005e, B:22:0x0069, B:21:0x0063, B:49:0x00e4, B:51:0x00f4, B:53:0x010a, B:54:0x010d, B:55:0x0111, B:37:0x00b8, B:39:0x00be, B:43:0x00d4, B:45:0x00da, B:48:0x00e2, B:42:0x00d0, B:24:0x006e, B:26:0x0074, B:28:0x0082, B:32:0x00a7, B:34:0x00b1, B:30:0x0099, B:56:0x0116, B:57:0x011b, B:58:0x011c), top: B:65:0x0016 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final T a() {
        /*
            Method dump skipped, instruction units count: 292
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.f.j.gp.a():java.lang.Object");
    }
}
