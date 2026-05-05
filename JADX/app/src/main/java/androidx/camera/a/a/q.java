package androidx.camera.a.a;

import androidx.c.a.b;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f1058a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, p> f1059b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<p> f1060c = new HashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.a.a.a.a<Void> f1061d;
    private b.a<Void> e;

    public void a(n nVar) throws androidx.camera.a.ah {
        synchronized (this.f1058a) {
            try {
                try {
                    for (String str : nVar.a()) {
                        androidx.camera.a.ai.a("CameraRepository", "Added camera: " + str);
                        this.f1059b.put(str, nVar.a(str));
                    }
                } catch (androidx.camera.a.n e) {
                    throw new androidx.camera.a.ah(e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public com.google.a.a.a.a<Void> a() {
        synchronized (this.f1058a) {
            if (this.f1059b.isEmpty()) {
                com.google.a.a.a.a<Void> aVarA = this.f1061d;
                if (aVarA == null) {
                    aVarA = androidx.camera.a.a.a.b.e.a((Object) null);
                }
                return aVarA;
            }
            com.google.a.a.a.a<Void> aVarA2 = this.f1061d;
            if (aVarA2 == null) {
                aVarA2 = androidx.c.a.b.a(new b.c() { // from class: androidx.camera.a.a.-$$Lambda$q$wAa3oFrHIzZB7pGdDBIrhpzuwxU
                    @Override // androidx.c.a.b.c
                    public final Object attachCompleter(b.a aVar) {
                        return this.f$0.a(aVar);
                    }
                });
                this.f1061d = aVarA2;
            }
            this.f1060c.addAll(this.f1059b.values());
            for (final p pVar : this.f1059b.values()) {
                pVar.c().a(new Runnable() { // from class: androidx.camera.a.a.-$$Lambda$q$9VUxXvgOeaQEjv4tN4SHR0ZelOc
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.a(pVar);
                    }
                }, androidx.camera.a.a.a.a.a.c());
            }
            this.f1059b.clear();
            return aVarA2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object a(b.a aVar) throws Exception {
        synchronized (this.f1058a) {
            this.e = aVar;
        }
        return "CameraRepository-deinit";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(p pVar) {
        synchronized (this.f1058a) {
            this.f1060c.remove(pVar);
            if (this.f1060c.isEmpty()) {
                androidx.core.f.f.a(this.e);
                this.e.a((Void) null);
                this.e = null;
                this.f1061d = null;
            }
        }
    }

    public LinkedHashSet<p> b() {
        LinkedHashSet<p> linkedHashSet;
        synchronized (this.f1058a) {
            linkedHashSet = new LinkedHashSet<>(this.f1059b.values());
        }
        return linkedHashSet;
    }
}
