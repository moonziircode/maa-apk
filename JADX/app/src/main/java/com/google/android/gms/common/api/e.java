package com.google.android.gms.common.api;

import android.accounts.Account;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.a.d;
import com.google.android.gms.common.api.f;
import com.google.android.gms.common.api.internal.aa;
import com.google.android.gms.common.api.internal.af;
import com.google.android.gms.common.api.internal.az;
import com.google.android.gms.common.api.internal.d;
import com.google.android.gms.common.api.internal.f;
import com.google.android.gms.common.api.internal.i;
import com.google.android.gms.common.internal.e;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.Set;
import org.checkerframework.checker.initialization.qual.NotOnlyInitialized;

/* JADX INFO: loaded from: classes.dex */
public class e<O extends a.d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f4942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4943b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.gms.common.api.a<O> f4944c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final O f4945d;
    private final com.google.android.gms.common.api.internal.b<O> e;
    private final Looper f;
    private final int g;

    @NotOnlyInitialized
    private final f h;
    private final com.google.android.gms.common.api.internal.m i;
    private final com.google.android.gms.common.api.internal.f j;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f4946a = new C0129a().a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final com.google.android.gms.common.api.internal.m f4947b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Looper f4948c;

        /* JADX INFO: renamed from: com.google.android.gms.common.api.e$a$a, reason: collision with other inner class name */
        public static class C0129a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private com.google.android.gms.common.api.internal.m f4949a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private Looper f4950b;

            public C0129a a(com.google.android.gms.common.api.internal.m mVar) {
                com.google.android.gms.common.internal.q.a(mVar, "StatusExceptionMapper must not be null.");
                this.f4949a = mVar;
                return this;
            }

            public C0129a a(Looper looper) {
                com.google.android.gms.common.internal.q.a(looper, "Looper must not be null.");
                this.f4950b = looper;
                return this;
            }

            public a a() {
                if (this.f4949a == null) {
                    this.f4949a = new com.google.android.gms.common.api.internal.a();
                }
                if (this.f4950b == null) {
                    this.f4950b = Looper.getMainLooper();
                }
                return new a(this.f4949a, this.f4950b);
            }
        }

        private a(com.google.android.gms.common.api.internal.m mVar, Account account, Looper looper) {
            this.f4947b = mVar;
            this.f4948c = looper;
        }
    }

    public e(Activity activity, com.google.android.gms.common.api.a<O> aVar, O o, a aVar2) {
        com.google.android.gms.common.internal.q.a(activity, "Null activity is not permitted.");
        com.google.android.gms.common.internal.q.a(aVar, "Api must not be null.");
        com.google.android.gms.common.internal.q.a(aVar2, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = activity.getApplicationContext();
        this.f4942a = applicationContext;
        this.f4943b = a(activity);
        this.f4944c = aVar;
        this.f4945d = o;
        this.f = aVar2.f4948c;
        com.google.android.gms.common.api.internal.b<O> bVarA = com.google.android.gms.common.api.internal.b.a(aVar, o);
        this.e = bVarA;
        this.h = new aa(this);
        com.google.android.gms.common.api.internal.f fVarA = com.google.android.gms.common.api.internal.f.a(applicationContext);
        this.j = fVarA;
        this.g = fVarA.a();
        this.i = aVar2.f4947b;
        if (!(activity instanceof GoogleApiActivity) && Looper.myLooper() == Looper.getMainLooper()) {
            az.a(activity, fVarA, (com.google.android.gms.common.api.internal.b<?>) bVarA);
        }
        fVarA.a((e<?>) this);
    }

    public e(Context context, com.google.android.gms.common.api.a<O> aVar, O o, a aVar2) {
        com.google.android.gms.common.internal.q.a(context, "Null context is not permitted.");
        com.google.android.gms.common.internal.q.a(aVar, "Api must not be null.");
        com.google.android.gms.common.internal.q.a(aVar2, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        this.f4942a = applicationContext;
        this.f4943b = a(context);
        this.f4944c = aVar;
        this.f4945d = o;
        this.f = aVar2.f4948c;
        this.e = com.google.android.gms.common.api.internal.b.a(aVar, o);
        this.h = new aa(this);
        com.google.android.gms.common.api.internal.f fVarA = com.google.android.gms.common.api.internal.f.a(applicationContext);
        this.j = fVarA;
        this.g = fVarA.a();
        this.i = aVar2.f4947b;
        fVarA.a((e<?>) this);
    }

    @Deprecated
    public e(Activity activity, com.google.android.gms.common.api.a<O> aVar, O o, com.google.android.gms.common.api.internal.m mVar) {
        this(activity, (com.google.android.gms.common.api.a) aVar, (a.d) o, new a.C0129a().a(mVar).a(activity.getMainLooper()).a());
    }

    @Deprecated
    public e(Context context, com.google.android.gms.common.api.a<O> aVar, O o, com.google.android.gms.common.api.internal.m mVar) {
        this(context, aVar, o, new a.C0129a().a(mVar).a());
    }

    private final <A extends a.b, T extends d.a<? extends k, A>> T a(int i, T t) {
        t.b();
        this.j.a(this, i, t);
        return t;
    }

    private final <TResult, A extends a.b> com.google.android.gms.j.l<TResult> a(int i, com.google.android.gms.common.api.internal.o<A, TResult> oVar) {
        com.google.android.gms.j.m mVar = new com.google.android.gms.j.m();
        this.j.a(this, i, oVar, mVar, this.i);
        return mVar.a();
    }

    public <TResult, A extends a.b> com.google.android.gms.j.l<TResult> a(com.google.android.gms.common.api.internal.o<A, TResult> oVar) {
        return a(0, oVar);
    }

    public <TResult, A extends a.b> com.google.android.gms.j.l<TResult> b(com.google.android.gms.common.api.internal.o<A, TResult> oVar) {
        return a(1, oVar);
    }

    public <A extends a.b, T extends d.a<? extends k, A>> T a(T t) {
        return (T) a(2, t);
    }

    @Deprecated
    public <A extends a.b, T extends com.google.android.gms.common.api.internal.l<A, ?>, U extends com.google.android.gms.common.api.internal.q<A, ?>> com.google.android.gms.j.l<Void> a(T t, U u) {
        com.google.android.gms.common.internal.q.a(t);
        com.google.android.gms.common.internal.q.a(u);
        com.google.android.gms.common.internal.q.a(t.a(), "Listener has already been released.");
        com.google.android.gms.common.internal.q.a(u.a(), "Listener has already been released.");
        com.google.android.gms.common.internal.q.b(com.google.android.gms.common.internal.p.a(t.a(), u.a()), "Listener registration and unregistration methods must be constructed with the same ListenerHolder.");
        return this.j.a(this, t, u, p.f5065a);
    }

    public com.google.android.gms.j.l<Boolean> a(i.a<?> aVar) {
        com.google.android.gms.common.internal.q.a(aVar, "Listener key cannot be null.");
        return this.j.a(this, aVar);
    }

    public final a.f a(Looper looper, f.a<O> aVar) {
        return ((a.AbstractC0126a) com.google.android.gms.common.internal.q.a(this.f4944c.a())).a(this.f4942a, looper, f().a(), this.f4945d, (f.a) aVar, (f.b) aVar);
    }

    public com.google.android.gms.common.api.internal.b<O> b() {
        return this.e;
    }

    public final int c() {
        return this.g;
    }

    public f d() {
        return this.h;
    }

    public Looper e() {
        return this.f;
    }

    protected e.a f() {
        Account accountA;
        Set<Scope> setEmptySet;
        GoogleSignInAccount googleSignInAccountA;
        GoogleSignInAccount googleSignInAccountA2;
        e.a aVar = new e.a();
        O o = this.f4945d;
        if ((o instanceof a.d.b) && (googleSignInAccountA2 = ((a.d.b) o).a()) != null) {
            accountA = googleSignInAccountA2.d();
        } else {
            O o2 = this.f4945d;
            accountA = o2 instanceof a.d.InterfaceC0127a ? ((a.d.InterfaceC0127a) o2).a() : null;
        }
        e.a aVarA = aVar.a(accountA);
        O o3 = this.f4945d;
        if ((o3 instanceof a.d.b) && (googleSignInAccountA = ((a.d.b) o3).a()) != null) {
            setEmptySet = googleSignInAccountA.j();
        } else {
            setEmptySet = Collections.emptySet();
        }
        return aVarA.a(setEmptySet).b(this.f4942a.getClass().getName()).a(this.f4942a.getPackageName());
    }

    private static String a(Object obj) {
        if (!com.google.android.gms.common.util.m.k()) {
            return null;
        }
        try {
            return (String) Context.class.getMethod("getAttributionTag", new Class[0]).invoke(obj, new Object[0]);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return null;
        }
    }

    public final af a(Context context, Handler handler) {
        return new af(context, handler, f().a());
    }
}
