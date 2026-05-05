package androidx.camera.lifecycle;

import android.content.Context;
import androidx.camera.a.a.a.b.e;
import androidx.camera.a.a.a.j;
import androidx.camera.a.av;
import androidx.camera.a.aw;
import androidx.camera.a.ay;
import androidx.camera.a.b.c;
import androidx.camera.a.g;
import androidx.camera.a.k;
import androidx.camera.a.m;
import androidx.camera.a.o;
import androidx.core.f.f;
import androidx.lifecycle.p;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final b f1611a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LifecycleCameraRepository f1612b = new LifecycleCameraRepository();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private o f1613c;

    public static com.google.a.a.a.a<b> a(Context context) {
        f.a(context);
        return e.a(o.a(context), new androidx.a.a.c.a() { // from class: androidx.camera.lifecycle.-$$Lambda$b$7U4GREpn7BILH6gz3-XgpOBkEDk
            @Override // androidx.a.a.c.a
            public final Object apply(Object obj) {
                return b.b((o) obj);
            }
        }, androidx.camera.a.a.a.a.a.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ b b(o oVar) {
        b bVar = f1611a;
        bVar.a(oVar);
        return bVar;
    }

    private void a(o oVar) {
        this.f1613c = oVar;
    }

    public g a(p pVar, m mVar, av... avVarArr) {
        return a(pVar, mVar, null, avVarArr);
    }

    public g a(p pVar, m mVar, aw awVar) {
        return a(pVar, mVar, awVar.a(), (av[]) awVar.b().toArray(new av[0]));
    }

    public g a(p pVar, m mVar, ay ayVar, av... avVarArr) {
        j.b();
        m.a aVarA = m.a.a(mVar);
        for (av avVar : avVarArr) {
            m mVarA = avVar.p().a((m) null);
            if (mVarA != null) {
                Iterator<k> it = mVarA.a().iterator();
                while (it.hasNext()) {
                    aVarA.a(it.next());
                }
            }
        }
        LinkedHashSet<androidx.camera.a.a.p> linkedHashSetB = aVarA.a().b(this.f1613c.c().b());
        LifecycleCamera lifecycleCameraA = this.f1612b.a(pVar, c.a(linkedHashSetB));
        Collection<LifecycleCamera> collectionA = this.f1612b.a();
        for (av avVar2 : avVarArr) {
            for (LifecycleCamera lifecycleCamera : collectionA) {
                if (lifecycleCamera.a(avVar2) && lifecycleCamera != lifecycleCameraA) {
                    throw new IllegalStateException(String.format("Use case %s already bound to a different lifecycle.", avVar2));
                }
            }
        }
        if (lifecycleCameraA == null) {
            lifecycleCameraA = this.f1612b.a(pVar, new c(linkedHashSetB, this.f1613c.b(), this.f1613c.d()));
        }
        if (avVarArr.length == 0) {
            return lifecycleCameraA;
        }
        this.f1612b.a(lifecycleCameraA, ayVar, Arrays.asList(avVarArr));
        return lifecycleCameraA;
    }

    public boolean a(av avVar) {
        Iterator<LifecycleCamera> it = this.f1612b.a().iterator();
        while (it.hasNext()) {
            if (it.next().a(avVar)) {
                return true;
            }
        }
        return false;
    }

    public void a(av... avVarArr) {
        j.b();
        this.f1612b.a(Arrays.asList(avVarArr));
    }

    public void a() {
        j.b();
        this.f1612b.b();
    }

    private b() {
    }
}
