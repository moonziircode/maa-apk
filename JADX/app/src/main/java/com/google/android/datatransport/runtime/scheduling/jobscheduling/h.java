package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.runtime.d.b;
import com.google.android.datatransport.runtime.m;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f4848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.datatransport.runtime.scheduling.a.c f4849b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final j f4850c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.datatransport.runtime.d.b f4851d;

    h(Executor executor, com.google.android.datatransport.runtime.scheduling.a.c cVar, j jVar, com.google.android.datatransport.runtime.d.b bVar) {
        this.f4848a = executor;
        this.f4849b = cVar;
        this.f4850c = jVar;
        this.f4851d = bVar;
    }

    public void a() {
        this.f4848a.execute(new Runnable() { // from class: com.google.android.datatransport.runtime.scheduling.jobscheduling.-$$Lambda$h$HKCt0AULbVShTYTwY6yhqSvFuAc
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.b();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b() {
        this.f4851d.a(new b.a() { // from class: com.google.android.datatransport.runtime.scheduling.jobscheduling.-$$Lambda$h$8fCyktOgeyLfREVGEo8aO32EUAg
            @Override // com.google.android.datatransport.runtime.d.b.a
            public final Object execute() {
                return this.f$0.c();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object c() {
        Iterator<m> it = this.f4849b.a().iterator();
        while (it.hasNext()) {
            this.f4850c.a(it.next(), 1);
        }
        return null;
    }
}
