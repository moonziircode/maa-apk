package androidx.camera.view;

import androidx.c.a.b;
import androidx.camera.a.a.ap;
import androidx.camera.a.a.o;
import androidx.camera.a.a.p;
import androidx.camera.a.ai;
import androidx.camera.view.PreviewView;
import androidx.lifecycle.w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class d implements ap.a<p.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    com.google.a.a.a.a<Void> f1643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f1644b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final w<PreviewView.d> f1645c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private PreviewView.d f1646d;
    private final f e;
    private boolean f = false;

    d(o oVar, w<PreviewView.d> wVar, f fVar) {
        this.f1644b = oVar;
        this.f1645c = wVar;
        this.e = fVar;
        synchronized (this) {
            this.f1646d = wVar.a();
        }
    }

    @Override // androidx.camera.a.a.ap.a
    public void a(p.a aVar) {
        if (aVar == p.a.CLOSING || aVar == p.a.CLOSED || aVar == p.a.RELEASING || aVar == p.a.RELEASED) {
            a(PreviewView.d.IDLE);
            if (this.f) {
                this.f = false;
                b();
                return;
            }
            return;
        }
        if ((aVar == p.a.OPENING || aVar == p.a.OPEN || aVar == p.a.PENDING_OPEN) && !this.f) {
            a((androidx.camera.a.l) this.f1644b);
            this.f = true;
        }
    }

    @Override // androidx.camera.a.a.ap.a
    public void a(Throwable th) {
        a();
        a(PreviewView.d.IDLE);
    }

    void a() {
        b();
    }

    private void b() {
        com.google.a.a.a.a<Void> aVar = this.f1643a;
        if (aVar != null) {
            aVar.cancel(false);
            this.f1643a = null;
        }
    }

    private void a(final androidx.camera.a.l lVar) {
        a(PreviewView.d.IDLE);
        final ArrayList arrayList = new ArrayList();
        androidx.camera.a.a.a.b.d dVarA = androidx.camera.a.a.a.b.d.a((com.google.a.a.a.a) a(lVar, arrayList)).a(new androidx.camera.a.a.a.b.a() { // from class: androidx.camera.view.-$$Lambda$d$hjyrlgfdMKtFdfmgGtFzy0FVSe8
            @Override // androidx.camera.a.a.a.b.a
            public final com.google.a.a.a.a apply(Object obj) {
                return this.f$0.b((Void) obj);
            }
        }, androidx.camera.a.a.a.a.a.c()).a(new androidx.a.a.c.a() { // from class: androidx.camera.view.-$$Lambda$d$mRwRt-cBvKfbkmQzUDp7_lxQejE
            @Override // androidx.a.a.c.a
            public final Object apply(Object obj) {
                return this.f$0.a((Void) obj);
            }
        }, androidx.camera.a.a.a.a.a.c());
        this.f1643a = dVarA;
        androidx.camera.a.a.a.b.e.a(dVarA, new androidx.camera.a.a.a.b.c<Void>() { // from class: androidx.camera.view.d.1
            @Override // androidx.camera.a.a.a.b.c
            public void a(Void r2) {
                d.this.f1643a = null;
            }

            @Override // androidx.camera.a.a.a.b.c
            public void a(Throwable th) {
                d.this.f1643a = null;
                if (arrayList.isEmpty()) {
                    return;
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((o) lVar).a((androidx.camera.a.a.e) it.next());
                }
                arrayList.clear();
            }
        }, androidx.camera.a.a.a.a.a.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ com.google.a.a.a.a b(Void r1) throws Exception {
        return this.e.g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Void a(Void r1) {
        a(PreviewView.d.STREAMING);
        return null;
    }

    void a(PreviewView.d dVar) {
        synchronized (this) {
            if (this.f1646d.equals(dVar)) {
                return;
            }
            this.f1646d = dVar;
            ai.a("StreamStateObserver", "Update Preview stream state to " + dVar);
            this.f1645c.a(dVar);
        }
    }

    private com.google.a.a.a.a<Void> a(final androidx.camera.a.l lVar, final List<androidx.camera.a.a.e> list) {
        return androidx.c.a.b.a(new b.c() { // from class: androidx.camera.view.-$$Lambda$d$CfSsbRBTx-6UWM8ZI41T2RacsRs
            @Override // androidx.c.a.b.c
            public final Object attachCompleter(b.a aVar) {
                return this.f$0.a(lVar, list, aVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object a(final androidx.camera.a.l lVar, List list, final b.a aVar) throws Exception {
        androidx.camera.a.a.e eVar = new androidx.camera.a.a.e() { // from class: androidx.camera.view.d.2
            @Override // androidx.camera.a.a.e
            public void a(androidx.camera.a.a.i iVar) {
                aVar.a((Object) null);
                ((o) lVar).a(this);
            }
        };
        list.add(eVar);
        ((o) lVar).a(androidx.camera.a.a.a.a.a.c(), eVar);
        return "waitForCaptureResult";
    }
}
