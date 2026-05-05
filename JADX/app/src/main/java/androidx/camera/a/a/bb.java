package androidx.camera.a.a;

import androidx.camera.a.a.av;
import androidx.camera.a.a.bb;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class bb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f1005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, b> f1006b = new HashMap();

    /* JADX INFO: Access modifiers changed from: private */
    interface a {
        boolean filter(b bVar);
    }

    public bb(String str) {
        this.f1005a = str;
    }

    public void a(String str, av avVar) {
        d(str, avVar).b(true);
    }

    public void a(String str) {
        if (this.f1006b.containsKey(str)) {
            b bVar = this.f1006b.get(str);
            bVar.b(false);
            if (bVar.b()) {
                return;
            }
            this.f1006b.remove(str);
        }
    }

    public void b(String str, av avVar) {
        d(str, avVar).a(true);
    }

    public void b(String str) {
        if (this.f1006b.containsKey(str)) {
            b bVar = this.f1006b.get(str);
            bVar.a(false);
            if (bVar.c()) {
                return;
            }
            this.f1006b.remove(str);
        }
    }

    public boolean c(String str) {
        if (this.f1006b.containsKey(str)) {
            return this.f1006b.get(str).b();
        }
        return false;
    }

    public Collection<av> a() {
        return Collections.unmodifiableCollection(a(new a() { // from class: androidx.camera.a.a.-$$Lambda$bb$MDxpRptutDrfg0wyiYLSAZzy7xU
            @Override // androidx.camera.a.a.bb.a
            public final boolean filter(bb.b bVar) {
                return bVar.b();
            }
        }));
    }

    public Collection<av> b() {
        return Collections.unmodifiableCollection(a(new a() { // from class: androidx.camera.a.a.-$$Lambda$bb$-Nyt6tPP-SbAGdSYvaKvpIjqies
            @Override // androidx.camera.a.a.bb.a
            public final boolean filter(bb.b bVar) {
                return bb.a(bVar);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean a(b bVar) {
        return bVar.c() && bVar.b();
    }

    public void c(String str, av avVar) {
        if (this.f1006b.containsKey(str)) {
            b bVar = new b(avVar);
            b bVar2 = this.f1006b.get(str);
            bVar.a(bVar2.b());
            bVar.b(bVar2.c());
            this.f1006b.put(str, bVar);
        }
    }

    public void d(String str) {
        this.f1006b.remove(str);
    }

    public av.f c() {
        av.f fVar = new av.f();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, b> entry : this.f1006b.entrySet()) {
            b value = entry.getValue();
            if (value.c() && value.b()) {
                String key = entry.getKey();
                fVar.a(value.a());
                arrayList.add(key);
            }
        }
        androidx.camera.a.ai.a("UseCaseAttachState", "Active and attached use case: " + arrayList + " for camera: " + this.f1005a);
        return fVar;
    }

    public av.f d() {
        av.f fVar = new av.f();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, b> entry : this.f1006b.entrySet()) {
            b value = entry.getValue();
            if (value.b()) {
                fVar.a(value.a());
                arrayList.add(entry.getKey());
            }
        }
        androidx.camera.a.ai.a("UseCaseAttachState", "All use case: " + arrayList + " for camera: " + this.f1005a);
        return fVar;
    }

    private b d(String str, av avVar) {
        b bVar = this.f1006b.get(str);
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b(avVar);
        this.f1006b.put(str, bVar2);
        return bVar2;
    }

    private Collection<av> a(a aVar) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, b> entry : this.f1006b.entrySet()) {
            if (aVar == null || aVar.filter(entry.getValue())) {
                arrayList.add(entry.getValue().a());
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final av f1007a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f1008b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f1009c = false;

        b(av avVar) {
            this.f1007a = avVar;
        }

        av a() {
            return this.f1007a;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean b() {
            return this.f1008b;
        }

        void a(boolean z) {
            this.f1008b = z;
        }

        boolean c() {
            return this.f1009c;
        }

        void b(boolean z) {
            this.f1009c = z;
        }
    }
}
