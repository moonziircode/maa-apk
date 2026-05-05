package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes.dex */
public final class i<L> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f5039a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile L f5040b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile a<L> f5041c;

    public interface b<L> {
        void a();

        void a(L l);
    }

    i(Looper looper, L l, String str) {
        this.f5039a = new c(looper);
        this.f5040b = (L) com.google.android.gms.common.internal.q.a(l, "Listener must not be null");
        this.f5041c = new a<>(l, com.google.android.gms.common.internal.q.a(str));
    }

    private final class c extends com.google.android.gms.f.c.e {
        public c(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            com.google.android.gms.common.internal.q.b(message.what == 1);
            i.this.b((b) message.obj);
        }
    }

    public static final class a<L> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final L f5042a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f5043b;

        a(L l, String str) {
            this.f5042a = l;
            this.f5043b = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f5042a == aVar.f5042a && this.f5043b.equals(aVar.f5043b);
        }

        public final int hashCode() {
            return (System.identityHashCode(this.f5042a) * 31) + this.f5043b.hashCode();
        }
    }

    public final void a(b<? super L> bVar) {
        com.google.android.gms.common.internal.q.a(bVar, "Notifier must not be null");
        this.f5039a.sendMessage(this.f5039a.obtainMessage(1, bVar));
    }

    public final void a() {
        this.f5040b = null;
        this.f5041c = null;
    }

    public final a<L> b() {
        return this.f5041c;
    }

    final void b(b<? super L> bVar) {
        L l = this.f5040b;
        if (l == null) {
            bVar.a();
            return;
        }
        try {
            bVar.a(l);
        } catch (RuntimeException e) {
            bVar.a();
            throw e;
        }
    }
}
