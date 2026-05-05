package com.google.android.gms.j;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class aj<TResult> extends l<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f7433a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final af<TResult> f7434b = new af<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f7435c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile boolean f7436d;
    private TResult e;
    private Exception f;

    aj() {
    }

    @Override // com.google.android.gms.j.l
    public final boolean a() {
        boolean z;
        synchronized (this.f7433a) {
            z = this.f7435c;
        }
        return z;
    }

    @Override // com.google.android.gms.j.l
    public final boolean c() {
        return this.f7436d;
    }

    @Override // com.google.android.gms.j.l
    public final boolean b() {
        boolean z;
        synchronized (this.f7433a) {
            z = this.f7435c && !this.f7436d && this.f == null;
        }
        return z;
    }

    @Override // com.google.android.gms.j.l
    public final TResult d() {
        TResult tresult;
        synchronized (this.f7433a) {
            g();
            i();
            if (this.f != null) {
                throw new j(this.f);
            }
            tresult = this.e;
        }
        return tresult;
    }

    @Override // com.google.android.gms.j.l
    public final <X extends Throwable> TResult a(Class<X> cls) throws Throwable {
        TResult tresult;
        synchronized (this.f7433a) {
            g();
            i();
            if (cls.isInstance(this.f)) {
                throw cls.cast(this.f);
            }
            if (this.f != null) {
                throw new j(this.f);
            }
            tresult = this.e;
        }
        return tresult;
    }

    @Override // com.google.android.gms.j.l
    public final Exception e() {
        Exception exc;
        synchronized (this.f7433a) {
            exc = this.f;
        }
        return exc;
    }

    @Override // com.google.android.gms.j.l
    public final l<TResult> a(h<? super TResult> hVar) {
        return a(n.f7445a, hVar);
    }

    @Override // com.google.android.gms.j.l
    public final l<TResult> a(Executor executor, h<? super TResult> hVar) {
        this.f7434b.a(new ab(ak.a(executor), hVar));
        j();
        return this;
    }

    @Override // com.google.android.gms.j.l
    public final l<TResult> a(g gVar) {
        return a(n.f7445a, gVar);
    }

    @Override // com.google.android.gms.j.l
    public final l<TResult> a(Executor executor, g gVar) {
        this.f7434b.a(new aa(ak.a(executor), gVar));
        j();
        return this;
    }

    @Override // com.google.android.gms.j.l
    public final l<TResult> a(f<TResult> fVar) {
        return a(n.f7445a, fVar);
    }

    @Override // com.google.android.gms.j.l
    public final l<TResult> a(Executor executor, f<TResult> fVar) {
        this.f7434b.a(new x(ak.a(executor), fVar));
        j();
        return this;
    }

    @Override // com.google.android.gms.j.l
    public final <TContinuationResult> l<TContinuationResult> a(c<TResult, TContinuationResult> cVar) {
        return a(n.f7445a, cVar);
    }

    @Override // com.google.android.gms.j.l
    public final <TContinuationResult> l<TContinuationResult> a(Executor executor, c<TResult, TContinuationResult> cVar) {
        aj ajVar = new aj();
        this.f7434b.a(new r(ak.a(executor), cVar, ajVar));
        j();
        return ajVar;
    }

    @Override // com.google.android.gms.j.l
    public final <TContinuationResult> l<TContinuationResult> b(c<TResult, l<TContinuationResult>> cVar) {
        return b(n.f7445a, cVar);
    }

    @Override // com.google.android.gms.j.l
    public final l<TResult> a(Executor executor, e eVar) {
        this.f7434b.a(new w(ak.a(executor), eVar));
        j();
        return this;
    }

    @Override // com.google.android.gms.j.l
    public final <TContinuationResult> l<TContinuationResult> b(Executor executor, c<TResult, l<TContinuationResult>> cVar) {
        aj ajVar = new aj();
        this.f7434b.a(new s(ak.a(executor), cVar, ajVar));
        j();
        return ajVar;
    }

    @Override // com.google.android.gms.j.l
    public final <TContinuationResult> l<TContinuationResult> a(Executor executor, k<TResult, TContinuationResult> kVar) {
        aj ajVar = new aj();
        this.f7434b.a(new ae(ak.a(executor), kVar, ajVar));
        j();
        return ajVar;
    }

    @Override // com.google.android.gms.j.l
    public final <TContinuationResult> l<TContinuationResult> a(k<TResult, TContinuationResult> kVar) {
        return a(n.f7445a, kVar);
    }

    public final void a(TResult tresult) {
        synchronized (this.f7433a) {
            h();
            this.f7435c = true;
            this.e = tresult;
        }
        this.f7434b.a(this);
    }

    public final boolean b(TResult tresult) {
        synchronized (this.f7433a) {
            if (this.f7435c) {
                return false;
            }
            this.f7435c = true;
            this.e = tresult;
            this.f7434b.a(this);
            return true;
        }
    }

    public final void a(Exception exc) {
        com.google.android.gms.common.internal.q.a(exc, "Exception must not be null");
        synchronized (this.f7433a) {
            h();
            this.f7435c = true;
            this.f = exc;
        }
        this.f7434b.a(this);
    }

    public final boolean b(Exception exc) {
        com.google.android.gms.common.internal.q.a(exc, "Exception must not be null");
        synchronized (this.f7433a) {
            if (this.f7435c) {
                return false;
            }
            this.f7435c = true;
            this.f = exc;
            this.f7434b.a(this);
            return true;
        }
    }

    public final boolean f() {
        synchronized (this.f7433a) {
            if (this.f7435c) {
                return false;
            }
            this.f7435c = true;
            this.f7436d = true;
            this.f7434b.a(this);
            return true;
        }
    }

    private final void g() {
        com.google.android.gms.common.internal.q.a(this.f7435c, "Task is not yet complete");
    }

    private final void h() {
        if (this.f7435c) {
            throw d.a(this);
        }
    }

    private final void i() {
        if (this.f7436d) {
            throw new CancellationException("Task is already canceled.");
        }
    }

    private final void j() {
        synchronized (this.f7433a) {
            if (this.f7435c) {
                this.f7434b.a(this);
            }
        }
    }
}
