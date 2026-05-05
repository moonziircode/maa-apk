package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.google.android.datatransport.runtime.backends.g;
import com.google.android.datatransport.runtime.d.b;
import com.google.android.datatransport.runtime.m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f4840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.datatransport.runtime.backends.e f4841b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.datatransport.runtime.scheduling.a.c f4842c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final j f4843d;
    private final Executor e;
    private final com.google.android.datatransport.runtime.d.b f;
    private final com.google.android.datatransport.runtime.e.a g;

    public f(Context context, com.google.android.datatransport.runtime.backends.e eVar, com.google.android.datatransport.runtime.scheduling.a.c cVar, j jVar, Executor executor, com.google.android.datatransport.runtime.d.b bVar, com.google.android.datatransport.runtime.e.a aVar) {
        this.f4840a = context;
        this.f4841b = eVar;
        this.f4842c = cVar;
        this.f4843d = jVar;
        this.e = executor;
        this.f = bVar;
        this.g = aVar;
    }

    boolean a() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f4840a.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public void a(final m mVar, final int i, final Runnable runnable) {
        this.e.execute(new Runnable() { // from class: com.google.android.datatransport.runtime.scheduling.jobscheduling.-$$Lambda$f$bO3ev1Uw7RX-rk9RcqjczqOf4_g
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.b(mVar, i, runnable);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(final m mVar, final int i, Runnable runnable) {
        try {
            try {
                com.google.android.datatransport.runtime.d.b bVar = this.f;
                final com.google.android.datatransport.runtime.scheduling.a.c cVar = this.f4842c;
                Objects.requireNonNull(cVar);
                bVar.a(new b.a() { // from class: com.google.android.datatransport.runtime.scheduling.jobscheduling.-$$Lambda$6Wa6R_5XlLwsgQ8vl0BCELcv0Ko
                    @Override // com.google.android.datatransport.runtime.d.b.a
                    public final Object execute() {
                        return Integer.valueOf(cVar.b());
                    }
                });
                if (!a()) {
                    this.f.a(new b.a() { // from class: com.google.android.datatransport.runtime.scheduling.jobscheduling.-$$Lambda$f$7xnwJcipa5ZmXLUdoK6jHP5tMiM
                        @Override // com.google.android.datatransport.runtime.d.b.a
                        public final Object execute() {
                            return this.f$0.b(mVar, i);
                        }
                    });
                } else {
                    a(mVar, i);
                }
            } catch (com.google.android.datatransport.runtime.d.a unused) {
                this.f4843d.a(mVar, i + 1);
            }
        } finally {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object b(m mVar, int i) {
        this.f4843d.a(mVar, i + 1);
        return null;
    }

    void a(final m mVar, final int i) {
        com.google.android.datatransport.runtime.backends.g gVarA;
        com.google.android.datatransport.runtime.backends.m mVarA = this.f4841b.a(mVar.a());
        final Iterable iterable = (Iterable) this.f.a(new b.a() { // from class: com.google.android.datatransport.runtime.scheduling.jobscheduling.-$$Lambda$f$viR6AhuAmfHpA96A36GSsbqGMXQ
            @Override // com.google.android.datatransport.runtime.d.b.a
            public final Object execute() {
                return this.f$0.a(mVar);
            }
        });
        if (iterable.iterator().hasNext()) {
            if (mVarA == null) {
                com.google.android.datatransport.runtime.b.a.a("Uploader", "Unknown backend for %s, deleting event batch for it...", mVar);
                gVarA = com.google.android.datatransport.runtime.backends.g.d();
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((com.google.android.datatransport.runtime.scheduling.a.i) it.next()).c());
                }
                gVarA = mVarA.a(com.google.android.datatransport.runtime.backends.f.c().a(arrayList).a(mVar.b()).a());
            }
            final com.google.android.datatransport.runtime.backends.g gVar = gVarA;
            this.f.a(new b.a() { // from class: com.google.android.datatransport.runtime.scheduling.jobscheduling.-$$Lambda$f$CqXwJ_L_LzA55W94aYnoq-v8-Bc
                @Override // com.google.android.datatransport.runtime.d.b.a
                public final Object execute() {
                    return this.f$0.a(gVar, iterable, mVar, i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Iterable a(m mVar) {
        return this.f4842c.c(mVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object a(com.google.android.datatransport.runtime.backends.g gVar, Iterable iterable, m mVar, int i) {
        if (gVar.a() == g.a.TRANSIENT_ERROR) {
            this.f4842c.a((Iterable<com.google.android.datatransport.runtime.scheduling.a.i>) iterable);
            this.f4843d.a(mVar, i + 1);
            return null;
        }
        this.f4842c.b((Iterable<com.google.android.datatransport.runtime.scheduling.a.i>) iterable);
        if (gVar.a() == g.a.OK) {
            this.f4842c.a(mVar, this.g.a() + gVar.b());
        }
        if (!this.f4842c.b(mVar)) {
            return null;
        }
        this.f4843d.a(mVar, 1, true);
        return null;
    }
}
