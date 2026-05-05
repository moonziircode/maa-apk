package androidx.camera.camera2.b;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.view.Surface;
import androidx.c.a.b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
class ag extends af {
    b.a<Void> i;
    b.a<Void> j;
    com.google.a.a.a.a<Void> k;
    com.google.a.a.a.a<List<Surface>> l;
    private final Object m;
    private final Set<String> n;
    private final com.google.a.a.a.a<Void> o;
    private final com.google.a.a.a.a<Void> p;
    private List<androidx.camera.a.a.z> q;
    private boolean r;
    private final CameraCaptureSession.CaptureCallback s;

    ag(Set<String> set, w wVar, Executor executor, ScheduledExecutorService scheduledExecutorService, Handler handler) {
        super(wVar, executor, scheduledExecutorService, handler);
        this.m = new Object();
        this.s = new CameraCaptureSession.CaptureCallback() { // from class: androidx.camera.camera2.b.ag.1
            @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
            public void onCaptureStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j, long j2) {
                if (ag.this.i != null) {
                    ag.this.i.a((Void) null);
                    ag.this.i = null;
                }
            }

            @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
            public void onCaptureSequenceAborted(CameraCaptureSession cameraCaptureSession, int i) {
                if (ag.this.i != null) {
                    ag.this.i.a();
                    ag.this.i = null;
                }
            }
        };
        this.n = set;
        if (set.contains("wait_for_request")) {
            this.o = androidx.c.a.b.a(new b.c() { // from class: androidx.camera.camera2.b.-$$Lambda$ag$xWiqEzVeNqDECrunIQ5rI-sj--E
                @Override // androidx.c.a.b.c
                public final Object attachCompleter(b.a aVar) {
                    return this.f$0.b(aVar);
                }
            });
        } else {
            this.o = androidx.camera.a.a.a.b.e.a((Object) null);
        }
        if (set.contains("deferrableSurface_close")) {
            this.p = androidx.c.a.b.a(new b.c() { // from class: androidx.camera.camera2.b.-$$Lambda$ag$kGBFMljHbuZYfqq6HQN5O9C6Vmk
                @Override // androidx.c.a.b.c
                public final Object attachCompleter(b.a aVar) {
                    return this.f$0.a(aVar);
                }
            });
        } else {
            this.p = androidx.camera.a.a.a.b.e.a((Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object b(b.a aVar) throws Exception {
        this.i = aVar;
        return "StartStreamingFuture[session=" + this + "]";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object a(b.a aVar) throws Exception {
        this.j = aVar;
        return "ClosingDeferrableSurfaceFuture[session=" + this + "]";
    }

    @Override // androidx.camera.camera2.b.af, androidx.camera.camera2.b.ah.b
    public com.google.a.a.a.a<Void> a(final CameraDevice cameraDevice, final androidx.camera.camera2.b.a.a.g gVar) {
        com.google.a.a.a.a<Void> aVarA;
        synchronized (this.m) {
            androidx.camera.a.a.a.b.d dVarA = androidx.camera.a.a.a.b.d.a(androidx.camera.a.a.a.b.e.a((Collection) a("wait_for_request", this.f1482b.c()))).a(new androidx.camera.a.a.a.b.a() { // from class: androidx.camera.camera2.b.-$$Lambda$ag$CFXzMdw70jqBAJuvSkJjHjFbAKk
                @Override // androidx.camera.a.a.a.b.a
                public final com.google.a.a.a.a apply(Object obj) {
                    return this.f$0.a(cameraDevice, gVar, (List) obj);
                }
            }, androidx.camera.a.a.a.a.a.c());
            this.k = dVarA;
            aVarA = androidx.camera.a.a.a.b.e.a((com.google.a.a.a.a) dVarA);
        }
        return aVarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ com.google.a.a.a.a a(CameraDevice cameraDevice, androidx.camera.camera2.b.a.a.g gVar, List list) throws Exception {
        return super.a(cameraDevice, gVar);
    }

    @Override // androidx.camera.camera2.b.af, androidx.camera.camera2.b.ae
    public com.google.a.a.a.a<Void> a(String str) {
        str.hashCode();
        if (str.equals("wait_for_request")) {
            return androidx.camera.a.a.a.b.e.a((com.google.a.a.a.a) this.o);
        }
        if (str.equals("deferrableSurface_close")) {
            return androidx.camera.a.a.a.b.e.a((com.google.a.a.a.a) this.p);
        }
        return super.a(str);
    }

    private List<com.google.a.a.a.a<Void>> a(String str, List<ae> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<ae> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().a(str));
        }
        return arrayList;
    }

    @Override // androidx.camera.camera2.b.af, androidx.camera.camera2.b.ah.b
    public com.google.a.a.a.a<List<Surface>> a(final List<androidx.camera.a.a.z> list, final long j) {
        com.google.a.a.a.a<List<Surface>> aVarA;
        synchronized (this.m) {
            this.q = list;
            List<com.google.a.a.a.a<Void>> listEmptyList = Collections.emptyList();
            if (this.n.contains("force_close")) {
                Map<ae, List<androidx.camera.a.a.z>> mapA = this.f1482b.a(this, list);
                ArrayList arrayList = new ArrayList();
                for (Map.Entry<ae, List<androidx.camera.a.a.z>> entry : mapA.entrySet()) {
                    if (entry.getKey() != this && !Collections.disjoint(entry.getValue(), this.q)) {
                        arrayList.add(entry.getKey());
                    }
                }
                listEmptyList = a("deferrableSurface_close", arrayList);
            }
            androidx.camera.a.a.a.b.d dVarA = androidx.camera.a.a.a.b.d.a(androidx.camera.a.a.a.b.e.a((Collection) listEmptyList)).a(new androidx.camera.a.a.a.b.a() { // from class: androidx.camera.camera2.b.-$$Lambda$ag$S4VTi2qREw8CJj8F0ZHxEYfEUXM
                @Override // androidx.camera.a.a.a.b.a
                public final com.google.a.a.a.a apply(Object obj) {
                    return this.f$0.a(list, j, (List) obj);
                }
            }, h());
            this.l = dVarA;
            aVarA = androidx.camera.a.a.a.b.e.a((com.google.a.a.a.a) dVarA);
        }
        return aVarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ com.google.a.a.a.a a(List list, long j, List list2) throws Exception {
        return super.a((List<androidx.camera.a.a.z>) list, j);
    }

    @Override // androidx.camera.camera2.b.af, androidx.camera.camera2.b.ah.b
    public boolean i() {
        boolean zI;
        synchronized (this.m) {
            if (g()) {
                j();
            } else {
                com.google.a.a.a.a<Void> aVar = this.k;
                if (aVar != null) {
                    aVar.cancel(true);
                }
                com.google.a.a.a.a<List<Surface>> aVar2 = this.l;
                if (aVar2 != null) {
                    aVar2.cancel(true);
                }
                k();
            }
            zI = super.i();
        }
        return zI;
    }

    @Override // androidx.camera.camera2.b.af, androidx.camera.camera2.b.ae
    public int a(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        int iA;
        if (this.n.contains("wait_for_request")) {
            synchronized (this.m) {
                this.r = true;
                iA = super.a(captureRequest, h.a(this.s, captureCallback));
            }
            return iA;
        }
        return super.a(captureRequest, captureCallback);
    }

    @Override // androidx.camera.camera2.b.af, androidx.camera.camera2.b.ae.a
    public void a(ae aeVar) {
        ae next;
        ae next2;
        b("Session onConfigured()");
        if (this.n.contains("force_close")) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator<ae> it = this.f1482b.d().iterator();
            while (it.hasNext() && (next2 = it.next()) != aeVar) {
                linkedHashSet.add(next2);
            }
            b(linkedHashSet);
        }
        super.a(aeVar);
        if (this.n.contains("force_close")) {
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            Iterator<ae> it2 = this.f1482b.b().iterator();
            while (it2.hasNext() && (next = it2.next()) != aeVar) {
                linkedHashSet2.add(next);
            }
            a(linkedHashSet2);
        }
    }

    @Override // androidx.camera.camera2.b.af, androidx.camera.camera2.b.ae
    public void f() {
        b("Session call close()");
        if (this.n.contains("wait_for_request")) {
            synchronized (this.m) {
                if (!this.r) {
                    this.o.cancel(true);
                }
            }
        }
        this.o.a(new Runnable() { // from class: androidx.camera.camera2.b.-$$Lambda$ag$0ngl3QA4acRrixNCRNHnkPwvLvI
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.l();
            }
        }, h());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l() {
        b("Session call super.close()");
        super.f();
    }

    void j() {
        synchronized (this.m) {
            if (this.q == null) {
                b("deferrableSurface == null, maybe forceClose, skip close");
                return;
            }
            if (this.n.contains("deferrableSurface_close")) {
                Iterator<androidx.camera.a.a.z> it = this.q.iterator();
                while (it.hasNext()) {
                    it.next().f();
                }
                b("deferrableSurface closed");
                k();
            }
        }
    }

    void k() {
        if (this.n.contains("deferrableSurface_close")) {
            this.f1482b.a(this);
            b.a<Void> aVar = this.j;
            if (aVar != null) {
                aVar.a((Void) null);
            }
        }
    }

    @Override // androidx.camera.camera2.b.af, androidx.camera.camera2.b.ae.a
    public void c(ae aeVar) {
        j();
        b("onClosed()");
        super.c(aeVar);
    }

    static void a(Set<ae> set) {
        for (ae aeVar : set) {
            aeVar.b().c(aeVar);
        }
    }

    private void b(Set<ae> set) {
        for (ae aeVar : set) {
            aeVar.b().d(aeVar);
        }
    }

    void b(String str) {
        androidx.camera.a.ai.a("SyncCaptureSessionImpl", "[" + this + "] " + str);
    }
}
