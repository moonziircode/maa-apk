package com.google.android.gms.f.j;

/* JADX INFO: loaded from: classes.dex */
public final class ge {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static volatile gu<Boolean> f5973a = gu.c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f5974b = new Object();

    /* JADX WARN: Can't wrap try/catch for region: R(11:17|(1:19)(8:20|(1:22)(1:23)|24|(0)|34|35|36|37)|29|43|30|31|(1:33)|34|35|36|37) */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean a(android.content.Context r5, android.net.Uri r6) {
        /*
            java.lang.String r6 = r6.getAuthority()
            java.lang.String r0 = "com.google.android.gms.phenotype"
            boolean r0 = r0.equals(r6)
            r1 = 0
            if (r0 != 0) goto L2e
            java.lang.String r5 = java.lang.String.valueOf(r6)
            int r5 = r5.length()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            int r5 = r5 + 91
            r0.<init>(r5)
            r0.append(r6)
            java.lang.String r5 = " is an unsupported authority. Only com.google.android.gms.phenotype authority is supported."
            r0.append(r5)
            java.lang.String r5 = "PhenotypeClientHelper"
            java.lang.String r6 = r0.toString()
            android.util.Log.e(r5, r6)
            return r1
        L2e:
            com.google.android.gms.f.j.gu<java.lang.Boolean> r6 = com.google.android.gms.f.j.ge.f5973a
            boolean r6 = r6.b()
            if (r6 == 0) goto L43
            com.google.android.gms.f.j.gu<java.lang.Boolean> r5 = com.google.android.gms.f.j.ge.f5973a
            java.lang.Object r5 = r5.a()
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            return r5
        L43:
            java.lang.Object r6 = com.google.android.gms.f.j.ge.f5974b
            monitor-enter(r6)
            com.google.android.gms.f.j.gu<java.lang.Boolean> r0 = com.google.android.gms.f.j.ge.f5973a     // Catch: java.lang.Throwable -> Lb3
            boolean r0 = r0.b()     // Catch: java.lang.Throwable -> Lb3
            if (r0 == 0) goto L5c
            com.google.android.gms.f.j.gu<java.lang.Boolean> r5 = com.google.android.gms.f.j.ge.f5973a     // Catch: java.lang.Throwable -> Lb3
            java.lang.Object r5 = r5.a()     // Catch: java.lang.Throwable -> Lb3
            java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch: java.lang.Throwable -> Lb3
            boolean r5 = r5.booleanValue()     // Catch: java.lang.Throwable -> Lb3
            monitor-exit(r6)     // Catch: java.lang.Throwable -> Lb3
            return r5
        L5c:
            java.lang.String r0 = "com.google.android.gms"
            java.lang.String r2 = r5.getPackageName()     // Catch: java.lang.Throwable -> Lb3
            boolean r0 = r0.equals(r2)     // Catch: java.lang.Throwable -> Lb3
            if (r0 == 0) goto L69
            goto L8a
        L69:
            android.content.pm.PackageManager r0 = r5.getPackageManager()     // Catch: java.lang.Throwable -> Lb3
            java.lang.String r2 = "com.google.android.gms.phenotype"
            int r3 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> Lb3
            r4 = 29
            if (r3 >= r4) goto L77
            r3 = 0
            goto L79
        L77:
            r3 = 268435456(0x10000000, float:2.524355E-29)
        L79:
            android.content.pm.ProviderInfo r0 = r0.resolveContentProvider(r2, r3)     // Catch: java.lang.Throwable -> Lb3
            if (r0 == 0) goto L9b
            java.lang.String r2 = "com.google.android.gms"
            java.lang.String r0 = r0.packageName     // Catch: java.lang.Throwable -> Lb3
            boolean r0 = r2.equals(r0)     // Catch: java.lang.Throwable -> Lb3
            if (r0 != 0) goto L8a
            goto L9b
        L8a:
            android.content.pm.PackageManager r5 = r5.getPackageManager()     // Catch: java.lang.Throwable -> Lb3
            java.lang.String r0 = "com.google.android.gms"
            android.content.pm.ApplicationInfo r5 = r5.getApplicationInfo(r0, r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9b java.lang.Throwable -> Lb3
            int r5 = r5.flags     // Catch: java.lang.Throwable -> Lb3
            r5 = r5 & 129(0x81, float:1.81E-43)
            if (r5 == 0) goto L9b
            r1 = 1
        L9b:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r1)     // Catch: java.lang.Throwable -> Lb3
            com.google.android.gms.f.j.gu r5 = com.google.android.gms.f.j.gu.a(r5)     // Catch: java.lang.Throwable -> Lb3
            com.google.android.gms.f.j.ge.f5973a = r5     // Catch: java.lang.Throwable -> Lb3
            monitor-exit(r6)     // Catch: java.lang.Throwable -> Lb3
            com.google.android.gms.f.j.gu<java.lang.Boolean> r5 = com.google.android.gms.f.j.ge.f5973a
            java.lang.Object r5 = r5.a()
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            return r5
        Lb3:
            r5 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> Lb3
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.f.j.ge.a(android.content.Context, android.net.Uri):boolean");
    }
}
