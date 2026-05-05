package com.google.android.gms.dynamite;

import android.content.Context;
import android.database.Cursor;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.common.internal.q;
import dalvik.system.DelegateLastClassLoader;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public final class DynamiteModule {
    private static Boolean g = null;
    private static k h = null;
    private static m i = null;
    private static String j = null;
    private static int k = -1;
    private final Context o;
    private static final ThreadLocal<c> l = new ThreadLocal<>();
    private static final b.InterfaceC0133b m = new com.google.android.gms.dynamite.b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f5311a = new com.google.android.gms.dynamite.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f5312b = new com.google.android.gms.dynamite.d();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f5313c = new com.google.android.gms.dynamite.c();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f5314d = new f();
    public static final b e = new e();
    public static final b f = new h();
    private static final b n = new g();

    public static class DynamiteLoaderClassLoader {
        public static ClassLoader sClassLoader;
    }

    public interface b {

        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f5315a = 0;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f5316b = 0;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f5317c = 0;
        }

        /* JADX INFO: renamed from: com.google.android.gms.dynamite.DynamiteModule$b$b, reason: collision with other inner class name */
        public interface InterfaceC0133b {
            int a(Context context, String str);

            int a(Context context, String str, boolean z) throws a;
        }

        a a(Context context, String str, InterfaceC0133b interfaceC0133b) throws a;
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Cursor f5318a;

        private c() {
        }

        /* synthetic */ c(com.google.android.gms.dynamite.b bVar) {
            this();
        }
    }

    public static DynamiteModule a(Context context, b bVar, String str) throws a {
        ThreadLocal<c> threadLocal = l;
        c cVar = threadLocal.get();
        com.google.android.gms.dynamite.b bVar2 = null;
        c cVar2 = new c(bVar2);
        threadLocal.set(cVar2);
        try {
            b.a aVarA = bVar.a(context, str, m);
            int i2 = aVarA.f5315a;
            int i3 = aVarA.f5316b;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 68 + String.valueOf(str).length());
            sb.append("Considering local module ");
            sb.append(str);
            sb.append(":");
            sb.append(i2);
            sb.append(" and remote module ");
            sb.append(str);
            sb.append(":");
            sb.append(i3);
            Log.i("DynamiteModule", sb.toString());
            if (aVarA.f5317c == 0 || ((aVarA.f5317c == -1 && aVarA.f5315a == 0) || (aVarA.f5317c == 1 && aVarA.f5316b == 0))) {
                int i4 = aVarA.f5315a;
                int i5 = aVarA.f5316b;
                StringBuilder sb2 = new StringBuilder(91);
                sb2.append("No acceptable module found. Local version is ");
                sb2.append(i4);
                sb2.append(" and remote version is ");
                sb2.append(i5);
                sb2.append(".");
                throw new a(sb2.toString(), bVar2);
            }
            if (aVarA.f5317c == -1) {
                DynamiteModule dynamiteModuleC = c(context, str);
                if (cVar2.f5318a != null) {
                    cVar2.f5318a.close();
                }
                threadLocal.set(cVar);
                return dynamiteModuleC;
            }
            if (aVarA.f5317c != 1) {
                int i6 = aVarA.f5317c;
                StringBuilder sb3 = new StringBuilder(47);
                sb3.append("VersionPolicy returned invalid code:");
                sb3.append(i6);
                throw new a(sb3.toString(), bVar2);
            }
            try {
                DynamiteModule dynamiteModuleA = a(context, str, aVarA.f5316b);
                if (cVar2.f5318a != null) {
                    cVar2.f5318a.close();
                }
                threadLocal.set(cVar);
                return dynamiteModuleA;
            } catch (a e2) {
                String strValueOf = String.valueOf(e2.getMessage());
                Log.w("DynamiteModule", strValueOf.length() != 0 ? "Failed to load remote module: ".concat(strValueOf) : new String("Failed to load remote module: "));
                if (aVarA.f5315a == 0 || bVar.a(context, str, new d(aVarA.f5315a, 0)).f5317c != -1) {
                    throw new a("Remote load failed. No local fallback found.", e2, bVar2);
                }
                DynamiteModule dynamiteModuleC2 = c(context, str);
                if (cVar2.f5318a != null) {
                    cVar2.f5318a.close();
                }
                l.set(cVar);
                return dynamiteModuleC2;
            }
        } catch (Throwable th) {
            if (cVar2.f5318a != null) {
                cVar2.f5318a.close();
            }
            l.set(cVar);
            throw th;
        }
    }

    public static class a extends Exception {
        private a(String str) {
            super(str);
        }

        private a(String str, Throwable th) {
            super(str, th);
        }

        /* synthetic */ a(String str, com.google.android.gms.dynamite.b bVar) {
            this(str);
        }

        /* synthetic */ a(String str, Throwable th, com.google.android.gms.dynamite.b bVar) {
            this(str, th);
        }
    }

    private static class d implements b.InterfaceC0133b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f5319a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f5320b = 0;

        public d(int i, int i2) {
            this.f5319a = i;
        }

        @Override // com.google.android.gms.dynamite.DynamiteModule.b.InterfaceC0133b
        public final int a(Context context, String str, boolean z) {
            return 0;
        }

        @Override // com.google.android.gms.dynamite.DynamiteModule.b.InterfaceC0133b
        public final int a(Context context, String str) {
            return this.f5319a;
        }
    }

    public static int a(Context context, String str) {
        try {
            ClassLoader classLoader = context.getApplicationContext().getClassLoader();
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 61);
            sb.append("com.google.android.gms.dynamite.descriptors.");
            sb.append(str);
            sb.append(".ModuleDescriptor");
            Class<?> clsLoadClass = classLoader.loadClass(sb.toString());
            Field declaredField = clsLoadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = clsLoadClass.getDeclaredField("MODULE_VERSION");
            if (!p.a(declaredField.get(null), str)) {
                String strValueOf = String.valueOf(declaredField.get(null));
                StringBuilder sb2 = new StringBuilder(String.valueOf(strValueOf).length() + 51 + String.valueOf(str).length());
                sb2.append("Module descriptor id '");
                sb2.append(strValueOf);
                sb2.append("' didn't match expected id '");
                sb2.append(str);
                sb2.append("'");
                Log.e("DynamiteModule", sb2.toString());
                return 0;
            }
            return declaredField2.getInt(null);
        } catch (ClassNotFoundException unused) {
            StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 45);
            sb3.append("Local module descriptor class for ");
            sb3.append(str);
            sb3.append(" not found.");
            Log.w("DynamiteModule", sb3.toString());
            return 0;
        } catch (Exception e2) {
            String strValueOf2 = String.valueOf(e2.getMessage());
            Log.e("DynamiteModule", strValueOf2.length() != 0 ? "Failed to load module descriptor class: ".concat(strValueOf2) : new String("Failed to load module descriptor class: "));
            return 0;
        }
    }

    public static int a(Context context, String str, boolean z) {
        Field declaredField;
        ClassLoader iVar;
        try {
            synchronized (DynamiteModule.class) {
                Boolean bool = g;
                if (bool == null) {
                    try {
                        declaredField = context.getApplicationContext().getClassLoader().loadClass(DynamiteLoaderClassLoader.class.getName()).getDeclaredField("sClassLoader");
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e2) {
                        String strValueOf = String.valueOf(e2);
                        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 30);
                        sb.append("Failed to load module via V2: ");
                        sb.append(strValueOf);
                        Log.w("DynamiteModule", sb.toString());
                        bool = Boolean.FALSE;
                    }
                    synchronized (declaredField.getDeclaringClass()) {
                        ClassLoader classLoader = (ClassLoader) declaredField.get(null);
                        if (classLoader != null) {
                            if (classLoader == ClassLoader.getSystemClassLoader()) {
                                bool = Boolean.FALSE;
                            } else {
                                try {
                                    a(classLoader);
                                } catch (a unused) {
                                }
                                bool = Boolean.TRUE;
                            }
                        } else if ("com.google.android.gms".equals(context.getApplicationContext().getPackageName())) {
                            declaredField.set(null, ClassLoader.getSystemClassLoader());
                            bool = Boolean.FALSE;
                        } else {
                            try {
                                int iC = c(context, str, z);
                                String str2 = j;
                                if (str2 != null && !str2.isEmpty()) {
                                    if (Build.VERSION.SDK_INT >= 29) {
                                        iVar = new DelegateLastClassLoader((String) q.a(j), ClassLoader.getSystemClassLoader());
                                    } else {
                                        iVar = new i((String) q.a(j), ClassLoader.getSystemClassLoader());
                                    }
                                    a(iVar);
                                    declaredField.set(null, iVar);
                                    g = Boolean.TRUE;
                                    return iC;
                                }
                                return iC;
                            } catch (a unused2) {
                                declaredField.set(null, ClassLoader.getSystemClassLoader());
                                bool = Boolean.FALSE;
                            }
                        }
                        g = bool;
                    }
                }
                if (bool.booleanValue()) {
                    try {
                        return c(context, str, z);
                    } catch (a e3) {
                        String strValueOf2 = String.valueOf(e3.getMessage());
                        Log.w("DynamiteModule", strValueOf2.length() != 0 ? "Failed to retrieve remote module version: ".concat(strValueOf2) : new String("Failed to retrieve remote module version: "));
                        return 0;
                    }
                }
                return b(context, str, z);
            }
        } catch (Throwable th) {
            com.google.android.gms.common.util.h.a(context, th);
            throw th;
        }
    }

    private static int b(Context context, String str, boolean z) throws Throwable {
        k kVarA = a(context);
        if (kVarA == null) {
            return 0;
        }
        try {
            try {
                int iA = kVarA.a();
                if (iA < 3) {
                    if (iA == 2) {
                        Log.w("DynamiteModule", "IDynamite loader version = 2, no high precision latency measurement.");
                        return kVarA.b(com.google.android.gms.e.d.a(context), str, z);
                    }
                    Log.w("DynamiteModule", "IDynamite loader version < 2, falling back to getModuleVersion2");
                    return kVarA.a(com.google.android.gms.e.d.a(context), str, z);
                }
                Cursor cursor = (Cursor) com.google.android.gms.e.d.a(kVarA.c(com.google.android.gms.e.d.a(context), str, z));
                if (cursor != null) {
                    try {
                        if (cursor.moveToFirst()) {
                            int i2 = cursor.getInt(0);
                            cursor = (i2 <= 0 || !a(cursor)) ? cursor : null;
                            if (cursor != null) {
                                cursor.close();
                            }
                            return i2;
                        }
                    } catch (RemoteException e2) {
                        e = e2;
                        cursor = cursor;
                        String strValueOf = String.valueOf(e.getMessage());
                        Log.w("DynamiteModule", strValueOf.length() != 0 ? "Failed to retrieve remote module version: ".concat(strValueOf) : new String("Failed to retrieve remote module version: "));
                        if (cursor != null) {
                            cursor.close();
                        }
                        return 0;
                    } catch (Throwable th) {
                        th = th;
                        cursor = cursor;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                }
                Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                if (cursor != null) {
                    cursor.close();
                }
                return 0;
            } catch (RemoteException e3) {
                e = e3;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00aa  */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.dynamite.b] */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int c(android.content.Context r8, java.lang.String r9, boolean r10) throws java.lang.Throwable {
        /*
            r0 = 0
            android.content.ContentResolver r1 = r8.getContentResolver()     // Catch: java.lang.Throwable -> L95 java.lang.Exception -> L97
            if (r10 == 0) goto La
            java.lang.String r8 = "api_force_staging"
            goto Lc
        La:
            java.lang.String r8 = "api"
        Lc:
            java.lang.String r10 = java.lang.String.valueOf(r8)     // Catch: java.lang.Throwable -> L95 java.lang.Exception -> L97
            int r10 = r10.length()     // Catch: java.lang.Throwable -> L95 java.lang.Exception -> L97
            int r10 = r10 + 42
            java.lang.String r2 = java.lang.String.valueOf(r9)     // Catch: java.lang.Throwable -> L95 java.lang.Exception -> L97
            int r2 = r2.length()     // Catch: java.lang.Throwable -> L95 java.lang.Exception -> L97
            int r10 = r10 + r2
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L95 java.lang.Exception -> L97
            r2.<init>(r10)     // Catch: java.lang.Throwable -> L95 java.lang.Exception -> L97
            java.lang.String r10 = "content://com.google.android.gms.chimera/"
            r2.append(r10)     // Catch: java.lang.Throwable -> L95 java.lang.Exception -> L97
            r2.append(r8)     // Catch: java.lang.Throwable -> L95 java.lang.Exception -> L97
            java.lang.String r8 = "/"
            r2.append(r8)     // Catch: java.lang.Throwable -> L95 java.lang.Exception -> L97
            r2.append(r9)     // Catch: java.lang.Throwable -> L95 java.lang.Exception -> L97
            java.lang.String r8 = r2.toString()     // Catch: java.lang.Throwable -> L95 java.lang.Exception -> L97
            android.net.Uri r2 = android.net.Uri.parse(r8)     // Catch: java.lang.Throwable -> L95 java.lang.Exception -> L97
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            android.database.Cursor r8 = r1.query(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L95 java.lang.Exception -> L97
            if (r8 == 0) goto L7d
            boolean r9 = r8.moveToFirst()     // Catch: java.lang.Throwable -> L8c java.lang.Exception -> L90
            if (r9 == 0) goto L7d
            r9 = 0
            int r9 = r8.getInt(r9)     // Catch: java.lang.Throwable -> L8c java.lang.Exception -> L90
            if (r9 <= 0) goto L76
            java.lang.Class<com.google.android.gms.dynamite.DynamiteModule> r10 = com.google.android.gms.dynamite.DynamiteModule.class
            monitor-enter(r10)     // Catch: java.lang.Throwable -> L8c java.lang.Exception -> L90
            r1 = 2
            java.lang.String r1 = r8.getString(r1)     // Catch: java.lang.Throwable -> L73
            com.google.android.gms.dynamite.DynamiteModule.j = r1     // Catch: java.lang.Throwable -> L73
            java.lang.String r1 = "loaderVersion"
            int r1 = r8.getColumnIndex(r1)     // Catch: java.lang.Throwable -> L73
            if (r1 < 0) goto L6b
            int r1 = r8.getInt(r1)     // Catch: java.lang.Throwable -> L73
            com.google.android.gms.dynamite.DynamiteModule.k = r1     // Catch: java.lang.Throwable -> L73
        L6b:
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L73
            boolean r10 = a(r8)     // Catch: java.lang.Throwable -> L8c java.lang.Exception -> L90
            if (r10 == 0) goto L76
            goto L77
        L73:
            r9 = move-exception
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L73
            throw r9     // Catch: java.lang.Throwable -> L8c java.lang.Exception -> L90
        L76:
            r0 = r8
        L77:
            if (r0 == 0) goto L7c
            r0.close()
        L7c:
            return r9
        L7d:
            java.lang.String r9 = "DynamiteModule"
            java.lang.String r10 = "Failed to retrieve remote module version."
            android.util.Log.w(r9, r10)     // Catch: java.lang.Throwable -> L8c java.lang.Exception -> L90
            com.google.android.gms.dynamite.DynamiteModule$a r9 = new com.google.android.gms.dynamite.DynamiteModule$a     // Catch: java.lang.Throwable -> L8c java.lang.Exception -> L90
            java.lang.String r10 = "Failed to connect to dynamite module ContentResolver."
            r9.<init>(r10, r0)     // Catch: java.lang.Throwable -> L8c java.lang.Exception -> L90
            throw r9     // Catch: java.lang.Throwable -> L8c java.lang.Exception -> L90
        L8c:
            r9 = move-exception
            r0 = r8
            r8 = r9
            goto La8
        L90:
            r9 = move-exception
            r7 = r9
            r9 = r8
            r8 = r7
            goto L99
        L95:
            r8 = move-exception
            goto La8
        L97:
            r8 = move-exception
            r9 = r0
        L99:
            boolean r10 = r8 instanceof com.google.android.gms.dynamite.DynamiteModule.a     // Catch: java.lang.Throwable -> La6
            if (r10 == 0) goto L9e
            throw r8     // Catch: java.lang.Throwable -> La6
        L9e:
            com.google.android.gms.dynamite.DynamiteModule$a r10 = new com.google.android.gms.dynamite.DynamiteModule$a     // Catch: java.lang.Throwable -> La6
            java.lang.String r1 = "V2 version check failed"
            r10.<init>(r1, r8, r0)     // Catch: java.lang.Throwable -> La6
            throw r10     // Catch: java.lang.Throwable -> La6
        La6:
            r8 = move-exception
            r0 = r9
        La8:
            if (r0 == 0) goto Lad
            r0.close()
        Lad:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.dynamite.DynamiteModule.c(android.content.Context, java.lang.String, boolean):int");
    }

    private static boolean a(Cursor cursor) {
        c cVar = l.get();
        if (cVar == null || cVar.f5318a != null) {
            return false;
        }
        cVar.f5318a = cursor;
        return true;
    }

    public static int b(Context context, String str) {
        return a(context, str, false);
    }

    private static DynamiteModule c(Context context, String str) {
        String strValueOf = String.valueOf(str);
        Log.i("DynamiteModule", strValueOf.length() != 0 ? "Selected local version of ".concat(strValueOf) : new String("Selected local version of "));
        return new DynamiteModule(context.getApplicationContext());
    }

    private static DynamiteModule a(Context context, String str, int i2) throws a {
        Boolean bool;
        com.google.android.gms.e.b bVarA;
        com.google.android.gms.dynamite.b bVar = null;
        try {
            synchronized (DynamiteModule.class) {
                bool = g;
            }
            if (bool == null) {
                throw new a("Failed to determine which loading route to use.", bVar);
            }
            if (bool.booleanValue()) {
                return b(context, str, i2);
            }
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 51);
            sb.append("Selected remote version of ");
            sb.append(str);
            sb.append(", version >= ");
            sb.append(i2);
            Log.i("DynamiteModule", sb.toString());
            k kVarA = a(context);
            if (kVarA == null) {
                throw new a("Failed to create IDynamiteLoader.", bVar);
            }
            int iA = kVarA.a();
            if (iA >= 3) {
                c cVar = l.get();
                if (cVar == null) {
                    throw new a("No cached result cursor holder", bVar);
                }
                bVarA = kVarA.a(com.google.android.gms.e.d.a(context), str, i2, com.google.android.gms.e.d.a(cVar.f5318a));
            } else if (iA == 2) {
                Log.w("DynamiteModule", "IDynamite loader version = 2");
                bVarA = kVarA.b(com.google.android.gms.e.d.a(context), str, i2);
            } else {
                Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                bVarA = kVarA.a(com.google.android.gms.e.d.a(context), str, i2);
            }
            if (com.google.android.gms.e.d.a(bVarA) == null) {
                throw new a("Failed to load remote module.", bVar);
            }
            return new DynamiteModule((Context) com.google.android.gms.e.d.a(bVarA));
        } catch (RemoteException e2) {
            throw new a("Failed to load remote module.", e2, bVar);
        } catch (a e3) {
            throw e3;
        } catch (Throwable th) {
            com.google.android.gms.common.util.h.a(context, th);
            throw new a("Failed to load remote module.", th, bVar);
        }
    }

    private static k a(Context context) {
        k jVar;
        synchronized (DynamiteModule.class) {
            k kVar = h;
            if (kVar != null) {
                return kVar;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    jVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    if (iInterfaceQueryLocalInterface instanceof k) {
                        jVar = (k) iInterfaceQueryLocalInterface;
                    } else {
                        jVar = new j(iBinder);
                    }
                }
                if (jVar != null) {
                    h = jVar;
                    return jVar;
                }
            } catch (Exception e2) {
                String strValueOf = String.valueOf(e2.getMessage());
                Log.e("DynamiteModule", strValueOf.length() != 0 ? "Failed to load IDynamiteLoader from GmsCore: ".concat(strValueOf) : new String("Failed to load IDynamiteLoader from GmsCore: "));
            }
            return null;
        }
    }

    public final Context a() {
        return this.o;
    }

    private static DynamiteModule b(Context context, String str, int i2) throws RemoteException, a {
        m mVar;
        com.google.android.gms.e.b bVarA;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 51);
        sb.append("Selected remote version of ");
        sb.append(str);
        sb.append(", version >= ");
        sb.append(i2);
        Log.i("DynamiteModule", sb.toString());
        synchronized (DynamiteModule.class) {
            mVar = i;
        }
        com.google.android.gms.dynamite.b bVar = null;
        if (mVar == null) {
            throw new a("DynamiteLoaderV2 was not cached.", bVar);
        }
        c cVar = l.get();
        if (cVar == null || cVar.f5318a == null) {
            throw new a("No result cursor", bVar);
        }
        Context applicationContext = context.getApplicationContext();
        Cursor cursor = cVar.f5318a;
        com.google.android.gms.e.d.a((Object) null);
        if (b().booleanValue()) {
            Log.v("DynamiteModule", "Dynamite loader version >= 2, using loadModule2NoCrashUtils");
            bVarA = mVar.b(com.google.android.gms.e.d.a(applicationContext), str, i2, com.google.android.gms.e.d.a(cursor));
        } else {
            Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to loadModule2");
            bVarA = mVar.a(com.google.android.gms.e.d.a(applicationContext), str, i2, com.google.android.gms.e.d.a(cursor));
        }
        Context context2 = (Context) com.google.android.gms.e.d.a(bVarA);
        if (context2 == null) {
            throw new a("Failed to get module context", bVar);
        }
        return new DynamiteModule(context2);
    }

    private static Boolean b() {
        Boolean boolValueOf;
        synchronized (DynamiteModule.class) {
            boolValueOf = Boolean.valueOf(k >= 2);
        }
        return boolValueOf;
    }

    private static void a(ClassLoader classLoader) throws a {
        m lVar;
        com.google.android.gms.dynamite.b bVar = null;
        try {
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(new Class[0]).newInstance(new Object[0]);
            if (iBinder == null) {
                lVar = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                if (iInterfaceQueryLocalInterface instanceof m) {
                    lVar = (m) iInterfaceQueryLocalInterface;
                } else {
                    lVar = new l(iBinder);
                }
            }
            i = lVar;
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e2) {
            throw new a("Failed to instantiate dynamite loader", e2, bVar);
        }
    }

    public final IBinder a(String str) throws a {
        try {
            return (IBinder) this.o.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e2) {
            String strValueOf = String.valueOf(str);
            throw new a(strValueOf.length() != 0 ? "Failed to instantiate module class: ".concat(strValueOf) : new String("Failed to instantiate module class: "), e2, null);
        }
    }

    private DynamiteModule(Context context) {
        this.o = (Context) q.a(context);
    }
}
