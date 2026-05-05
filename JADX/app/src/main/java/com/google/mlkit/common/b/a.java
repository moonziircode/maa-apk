package com.google.mlkit.common.b;

import java.lang.ref.ReferenceQueue;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ReferenceQueue<Object> f10812a = new ReferenceQueue<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<s> f10813b = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: com.google.mlkit.common.b.a$a, reason: collision with other inner class name */
    public interface InterfaceC0235a {
        void a();
    }

    private a() {
    }

    public static a a() {
        a aVar = new a();
        aVar.a(aVar, p.f10858a);
        final ReferenceQueue<Object> referenceQueue = aVar.f10812a;
        final Set<s> set = aVar.f10813b;
        Thread thread = new Thread(new Runnable(referenceQueue, set) { // from class: com.google.mlkit.common.b.q

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final ReferenceQueue f10859a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final Set f10860b;

            {
                this.f10859a = referenceQueue;
                this.f10860b = set;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ReferenceQueue referenceQueue2 = this.f10859a;
                Set set2 = this.f10860b;
                while (!set2.isEmpty()) {
                    try {
                        ((s) referenceQueue2.remove()).a();
                    } catch (InterruptedException unused) {
                    }
                }
            }
        }, "MlKitCleaner");
        thread.setDaemon(true);
        thread.start();
        return aVar;
    }

    public InterfaceC0235a a(Object obj, Runnable runnable) {
        s sVar = new s(obj, this.f10812a, this.f10813b, runnable, null);
        this.f10813b.add(sVar);
        return sVar;
    }
}
