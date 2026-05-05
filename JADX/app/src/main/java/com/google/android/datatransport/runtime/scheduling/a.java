package com.google.android.datatransport.runtime.scheduling;

import com.google.android.datatransport.runtime.d.b;
import com.google.android.datatransport.runtime.h;
import com.google.android.datatransport.runtime.m;
import com.google.android.datatransport.runtime.q;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.j;
import java.util.concurrent.Executor;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f4775a = Logger.getLogger(q.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j f4776b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f4777c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.datatransport.runtime.backends.e f4778d;
    private final com.google.android.datatransport.runtime.scheduling.a.c e;
    private final com.google.android.datatransport.runtime.d.b f;

    public a(Executor executor, com.google.android.datatransport.runtime.backends.e eVar, j jVar, com.google.android.datatransport.runtime.scheduling.a.c cVar, com.google.android.datatransport.runtime.d.b bVar) {
        this.f4777c = executor;
        this.f4778d = eVar;
        this.f4776b = jVar;
        this.e = cVar;
        this.f = bVar;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.c
    public void a(final m mVar, final h hVar, final com.google.android.datatransport.h hVar2) {
        this.f4777c.execute(new Runnable() { // from class: com.google.android.datatransport.runtime.scheduling.-$$Lambda$a$qTsig2CeS90j4-10_kycIrlpLYs
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(mVar, hVar2, hVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(final m mVar, com.google.android.datatransport.h hVar, h hVar2) {
        try {
            com.google.android.datatransport.runtime.backends.m mVarA = this.f4778d.a(mVar.a());
            if (mVarA == null) {
                String str = String.format("Transport backend '%s' is not registered", mVar.a());
                f4775a.warning(str);
                hVar.onSchedule(new IllegalArgumentException(str));
            } else {
                final h hVarA = mVarA.a(hVar2);
                this.f.a(new b.a() { // from class: com.google.android.datatransport.runtime.scheduling.-$$Lambda$a$psr1GvtTD3Dnht0GeeMd--oEo-Q
                    @Override // com.google.android.datatransport.runtime.d.b.a
                    public final Object execute() {
                        return this.f$0.a(mVar, hVarA);
                    }
                });
                hVar.onSchedule(null);
            }
        } catch (Exception e) {
            f4775a.warning("Error scheduling event " + e.getMessage());
            hVar.onSchedule(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object a(m mVar, h hVar) {
        this.e.a(mVar, hVar);
        this.f4776b.a(mVar, 1);
        return null;
    }
}
