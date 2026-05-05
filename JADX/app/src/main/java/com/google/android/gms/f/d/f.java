package com.google.android.gms.f.d;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Binder;
import android.os.Build;
import android.os.UserManager;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public abstract class f<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f5569b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Context f5570c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f5571d = false;
    private static volatile Boolean e;
    private static volatile Boolean f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f5572a;
    private final p g;
    private final String h;
    private final T i;
    private T j;
    private volatile c k;
    private volatile SharedPreferences l;

    private f(p pVar, String str, T t) {
        this.j = null;
        this.k = null;
        this.l = null;
        if (pVar.f5696a == null && pVar.f5697b == null) {
            throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
        }
        if (pVar.f5696a != null && pVar.f5697b != null) {
            throw new IllegalArgumentException("Must pass one of SharedPreferences file name or ContentProvider URI");
        }
        this.g = pVar;
        String strValueOf = String.valueOf(pVar.f5698c);
        String strValueOf2 = String.valueOf(str);
        this.h = strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf);
        String strValueOf3 = String.valueOf(pVar.f5699d);
        String strValueOf4 = String.valueOf(str);
        this.f5572a = strValueOf4.length() != 0 ? strValueOf3.concat(strValueOf4) : new String(strValueOf3);
        this.i = t;
    }

    /* synthetic */ f(p pVar, String str, Object obj, j jVar) {
        this(pVar, str, obj);
    }

    private static <V> V a(n<V> nVar) {
        try {
            return nVar.a();
        } catch (SecurityException unused) {
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                return nVar.a();
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        }
    }

    public static void a(Context context) {
        Context applicationContext;
        if (f5570c == null) {
            synchronized (f5569b) {
                if ((Build.VERSION.SDK_INT < 24 || !context.isDeviceProtectedStorage()) && (applicationContext = context.getApplicationContext()) != null) {
                    context = applicationContext;
                }
                if (f5570c != context) {
                    e = null;
                }
                f5570c = context;
            }
            f5571d = false;
        }
    }

    static boolean a(final String str, boolean z) {
        final boolean z2 = false;
        if (e()) {
            return ((Boolean) a(new n(str, z2) { // from class: com.google.android.gms.f.d.i

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                private final String f5691a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                private final boolean f5692b = false;

                {
                    this.f5691a = str;
                }

                @Override // com.google.android.gms.f.d.n
                public final Object a() {
                    return Boolean.valueOf(ha.a(f.f5570c.getContentResolver(), this.f5691a, this.f5692b));
                }
            })).booleanValue();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T> f<T> b(p pVar, String str, T t, o<T> oVar) {
        return new m(pVar, str, t, oVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static f<String> b(p pVar, String str, String str2) {
        return new l(pVar, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static f<Boolean> b(p pVar, String str, boolean z) {
        return new k(pVar, str, Boolean.valueOf(z));
    }

    private final T c() {
        boolean zBooleanValue;
        if (a("gms:phenotype:phenotype_flag:debug_bypass_phenotype", false)) {
            String strValueOf = String.valueOf(this.f5572a);
            Log.w("PhenotypeFlag", strValueOf.length() != 0 ? "Bypass reading Phenotype values for flag: ".concat(strValueOf) : new String("Bypass reading Phenotype values for flag: "));
        } else if (this.g.f5697b != null) {
            if (this.k == null) {
                this.k = c.a(f5570c.getContentResolver(), this.g.f5697b);
            }
            final c cVar = this.k;
            String str = (String) a(new n(this, cVar) { // from class: com.google.android.gms.f.d.g

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                private final f f5646a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                private final c f5647b;

                {
                    this.f5646a = this;
                    this.f5647b = cVar;
                }

                @Override // com.google.android.gms.f.d.n
                public final Object a() {
                    return this.f5647b.a().get(this.f5646a.f5572a);
                }
            });
            if (str != null) {
                return a(str);
            }
        } else if (this.g.f5696a != null) {
            if (Build.VERSION.SDK_INT < 24 || f5570c.isDeviceProtectedStorage()) {
                zBooleanValue = true;
            } else {
                if (f == null || !f.booleanValue()) {
                    f = Boolean.valueOf(((UserManager) f5570c.getSystemService(UserManager.class)).isUserUnlocked());
                }
                zBooleanValue = f.booleanValue();
            }
            if (!zBooleanValue) {
                return null;
            }
            if (this.l == null) {
                this.l = f5570c.getSharedPreferences(this.g.f5696a, 0);
            }
            SharedPreferences sharedPreferences = this.l;
            if (sharedPreferences.contains(this.f5572a)) {
                return a(sharedPreferences);
            }
        }
        return null;
    }

    private final T d() {
        String str;
        if (this.g.e || !e() || (str = (String) a(new n(this) { // from class: com.google.android.gms.f.d.h

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final f f5686a;

            {
                this.f5686a = this;
            }

            @Override // com.google.android.gms.f.d.n
            public final Object a() {
                return this.f5686a.b();
            }
        })) == null) {
            return null;
        }
        return a(str);
    }

    private static boolean e() {
        if (e == null) {
            Context context = f5570c;
            if (context == null) {
                return false;
            }
            e = Boolean.valueOf(androidx.core.content.b.b(context, "com.google.android.providers.gsf.permission.READ_GSERVICES") == 0);
        }
        return e.booleanValue();
    }

    public final T a() {
        if (f5570c == null) {
            throw new IllegalStateException("Must call PhenotypeFlag.init() first");
        }
        if (this.g.f) {
            T tD = d();
            if (tD != null) {
                return tD;
            }
            T tC = c();
            if (tC != null) {
                return tC;
            }
        } else {
            T tC2 = c();
            if (tC2 != null) {
                return tC2;
            }
            T tD2 = d();
            if (tD2 != null) {
                return tD2;
            }
        }
        return this.i;
    }

    protected abstract T a(SharedPreferences sharedPreferences);

    protected abstract T a(String str);

    final /* synthetic */ String b() {
        return ha.a(f5570c.getContentResolver(), this.h, (String) null);
    }
}
