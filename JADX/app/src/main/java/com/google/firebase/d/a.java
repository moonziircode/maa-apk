package com.google.firebase.d;

import android.content.Context;
import com.google.firebase.components.e;
import com.google.firebase.components.i;
import com.google.firebase.components.n;
import com.google.firebase.d.c;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class a implements c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ThreadFactory f10084d = new ThreadFactory() { // from class: com.google.firebase.d.-$$Lambda$a$64WCqWviwiflCU3d2d_VuKkMD9Y
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return a.a(runnable);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.google.firebase.e.b<d> f10085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<b> f10086b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f10087c;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Thread a(Runnable runnable) {
        return new Thread(runnable, "heartbeat-information-executor");
    }

    private a(final Context context, Set<b> set) {
        this(new n(new com.google.firebase.e.b() { // from class: com.google.firebase.d.-$$Lambda$a$z6vqPNqoPIq6f44FY0Bmf9i_E10
            @Override // com.google.firebase.e.b
            public final Object get() {
                return d.a(context);
            }
        }), set, new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), f10084d));
    }

    a(com.google.firebase.e.b<d> bVar, Set<b> set, Executor executor) {
        this.f10085a = bVar;
        this.f10086b = set;
        this.f10087c = executor;
    }

    @Override // com.google.firebase.d.c
    public c.a a(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zA = this.f10085a.get().a(str, jCurrentTimeMillis);
        boolean zA2 = this.f10085a.get().a(jCurrentTimeMillis);
        if (zA && zA2) {
            return c.a.COMBINED;
        }
        if (zA2) {
            return c.a.GLOBAL;
        }
        if (zA) {
            return c.a.SDK;
        }
        return c.a.NONE;
    }

    public static com.google.firebase.components.b<c> a() {
        return com.google.firebase.components.b.a(c.class).a(i.c(Context.class)).a(i.d(b.class)).a(new e() { // from class: com.google.firebase.d.-$$Lambda$a$orgrml_wzE_GBx-7XPNqKZmLscI
            @Override // com.google.firebase.components.e
            public final Object create(com.google.firebase.components.c cVar) {
                return a.a(cVar);
            }
        }).c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ c a(com.google.firebase.components.c cVar) {
        return new a((Context) cVar.a(Context.class), cVar.b(b.class));
    }
}
