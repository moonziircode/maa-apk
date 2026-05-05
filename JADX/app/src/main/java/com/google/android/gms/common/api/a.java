package com.google.android.gms.common.api;

import android.accounts.Account;
import android.content.Context;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.a.d;
import com.google.android.gms.common.api.f;
import com.google.android.gms.common.internal.c;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class a<O extends d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbstractC0126a<?, O> f4936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g<?> f4937b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f4938c;

    /* JADX INFO: renamed from: com.google.android.gms.common.api.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0126a<T extends f, O> extends e<T, O> {
        @Deprecated
        public T a(Context context, Looper looper, com.google.android.gms.common.internal.e eVar, O o, f.a aVar, f.b bVar) {
            return (T) a(context, looper, eVar, (Object) o, (com.google.android.gms.common.api.internal.e) aVar, (com.google.android.gms.common.api.internal.k) bVar);
        }

        public T a(Context context, Looper looper, com.google.android.gms.common.internal.e eVar, O o, com.google.android.gms.common.api.internal.e eVar2, com.google.android.gms.common.api.internal.k kVar) {
            throw new UnsupportedOperationException("buildClient must be implemented");
        }
    }

    public interface b {
    }

    public static class c<C extends b> {
    }

    public interface d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0128d f4939a = new C0128d();

        /* JADX INFO: renamed from: com.google.android.gms.common.api.a$d$a, reason: collision with other inner class name */
        public interface InterfaceC0127a extends c, e {
            Account a();
        }

        public interface b extends c {
            GoogleSignInAccount a();
        }

        public interface c extends d {
        }

        /* JADX INFO: renamed from: com.google.android.gms.common.api.a$d$d, reason: collision with other inner class name */
        public static final class C0128d implements e {
            private C0128d() {
            }
        }

        public interface e extends d {
        }

        public interface f extends c, e {
        }
    }

    public static abstract class e<T extends b, O> {
    }

    public interface f extends b {
        void a();

        void a(c.InterfaceC0130c interfaceC0130c);

        void a(c.e eVar);

        void a(com.google.android.gms.common.internal.k kVar, Set<Scope> set);

        void a(String str);

        boolean b();

        boolean c();

        boolean d();

        boolean e();

        String f();

        int g();

        com.google.android.gms.common.d[] h();

        Set<Scope> i();

        String j();
    }

    public static final class g<C extends f> extends c<C> {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <C extends f> a(String str, AbstractC0126a<C, O> abstractC0126a, g<C> gVar) {
        com.google.android.gms.common.internal.q.a(abstractC0126a, "Cannot construct an Api with a null ClientBuilder");
        com.google.android.gms.common.internal.q.a(gVar, "Cannot construct an Api with a null ClientKey");
        this.f4938c = str;
        this.f4936a = abstractC0126a;
        this.f4937b = gVar;
    }

    public final AbstractC0126a<?, O> a() {
        return this.f4936a;
    }

    public final c<?> b() {
        return this.f4937b;
    }

    public final String c() {
        return this.f4938c;
    }
}
