package androidx.camera.camera2.b;

import android.graphics.Rect;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.util.ArrayMap;
import android.util.Rational;
import androidx.c.a.b;
import androidx.camera.a.a.at;
import androidx.camera.a.a.av;
import androidx.camera.a.a.l;
import androidx.camera.a.a.v;
import androidx.camera.a.i;
import androidx.camera.camera2.a.a;
import androidx.camera.camera2.c.c;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
public class d implements androidx.camera.a.a.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final b f1510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Executor f1511b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    volatile Rational f1512c;
    private final Object e = new Object();
    private final androidx.camera.camera2.b.a.e f;
    private final l.b g;
    private final av.b h;
    private final aa i;
    private final ak j;
    private final aj k;
    private final y l;
    private final androidx.camera.camera2.c.a m;
    private final androidx.camera.camera2.b.a.c.a n;
    private int o;
    private volatile boolean p;
    private volatile int q;
    private final androidx.camera.camera2.b.a.c.b r;
    private final a s;

    public interface c {
        boolean onCaptureResult(TotalCaptureResult totalCaptureResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void t() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void u() {
    }

    int j() {
        return 1;
    }

    d(androidx.camera.camera2.b.a.e eVar, ScheduledExecutorService scheduledExecutorService, Executor executor, l.b bVar, at atVar) {
        av.b bVar2 = new av.b();
        this.h = bVar2;
        this.f1512c = null;
        this.o = 0;
        this.p = false;
        this.q = 2;
        this.r = new androidx.camera.camera2.b.a.c.b();
        a aVar = new a();
        this.s = aVar;
        this.f = eVar;
        this.g = bVar;
        this.f1511b = executor;
        b bVar3 = new b(executor);
        this.f1510a = bVar3;
        bVar2.a(j());
        bVar2.a(t.a(bVar3));
        bVar2.a(aVar);
        this.l = new y(this, eVar, executor);
        this.i = new aa(this, scheduledExecutorService, executor);
        this.j = new ak(this, eVar, executor);
        this.k = new aj(this, eVar, executor);
        this.n = new androidx.camera.camera2.b.a.c.a(atVar);
        this.m = new androidx.camera.camera2.c.a(this, executor);
        executor.execute(new Runnable() { // from class: androidx.camera.camera2.b.-$$Lambda$d$0Ao1VlPTItv651zXC5OeU9Q1YVs
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.v();
            }
        });
        k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v() {
        b(this.m.a());
    }

    void a() {
        synchronized (this.e) {
            this.o++;
        }
    }

    void b() {
        synchronized (this.e) {
            int i = this.o;
            if (i == 0) {
                throw new IllegalStateException("Decrementing use count occurs more times than incrementing");
            }
            this.o = i - 1;
        }
    }

    int c() {
        int i;
        synchronized (this.e) {
            i = this.o;
        }
        return i;
    }

    public ak d() {
        return this.j;
    }

    public aj e() {
        return this.k;
    }

    @Override // androidx.camera.a.a.l
    public void a(androidx.camera.a.a.y yVar) {
        this.m.a(c.a.a(yVar).b()).a(new Runnable() { // from class: androidx.camera.camera2.b.-$$Lambda$d$mQlpaCpb7U9D8ABQm82YUhuicD8
            @Override // java.lang.Runnable
            public final void run() {
                d.u();
            }
        }, androidx.camera.a.a.a.a.a.c());
    }

    @Override // androidx.camera.a.a.l
    public void f() {
        this.m.b().a(new Runnable() { // from class: androidx.camera.camera2.b.-$$Lambda$d$NwgyR_7VlA9qDNy215WW-CWIM2s
            @Override // java.lang.Runnable
            public final void run() {
                d.t();
            }
        }, androidx.camera.a.a.a.a.a.c());
    }

    @Override // androidx.camera.a.a.l
    public androidx.camera.a.a.y g() {
        return this.m.c();
    }

    void a(boolean z) {
        this.i.a(z);
        this.j.a(z);
        this.k.a(z);
        this.l.a(z);
        this.m.a(z);
    }

    public void a(Rational rational) {
        this.f1512c = rational;
    }

    public void a(CaptureRequest.Builder builder) {
        this.i.a(builder);
    }

    @Override // androidx.camera.a.i
    public com.google.a.a.a.a<androidx.camera.a.t> a(androidx.camera.a.s sVar) {
        if (!s()) {
            return androidx.camera.a.a.a.b.e.a((Throwable) new i.a("Camera is not active."));
        }
        return androidx.camera.a.a.a.b.e.a((com.google.a.a.a.a) this.i.a(sVar, this.f1512c));
    }

    @Override // androidx.camera.a.i
    public com.google.a.a.a.a<Void> a(float f) {
        if (!s()) {
            return androidx.camera.a.a.a.b.e.a((Throwable) new i.a("Camera is not active."));
        }
        return androidx.camera.a.a.a.b.e.a((com.google.a.a.a.a) this.j.a(f));
    }

    @Override // androidx.camera.a.a.l
    public void a(int i) {
        if (!s()) {
            androidx.camera.a.ai.c("Camera2CameraControlImp", "Camera is not active.");
        } else {
            this.q = i;
            k();
        }
    }

    @Override // androidx.camera.a.a.l
    public com.google.a.a.a.a<androidx.camera.a.a.i> h() {
        if (!s()) {
            return androidx.camera.a.a.a.b.e.a((Throwable) new i.a("Camera is not active."));
        }
        return androidx.camera.a.a.a.b.e.a(androidx.c.a.b.a(new b.c() { // from class: androidx.camera.camera2.b.-$$Lambda$d$XyH3ksy7Gslf1XgNTXZy3zYFxLM
            @Override // androidx.c.a.b.c
            public final Object attachCompleter(b.a aVar) {
                return this.f$0.c(aVar);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object c(final b.a aVar) throws Exception {
        this.f1511b.execute(new Runnable() { // from class: androidx.camera.camera2.b.-$$Lambda$d$_eZ85J9JgAaHq8dlEbBEMko-0zo
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.d(aVar);
            }
        });
        return "triggerAf";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(b.a aVar) {
        this.i.a((b.a<androidx.camera.a.a.i>) aVar);
    }

    @Override // androidx.camera.a.a.l
    public com.google.a.a.a.a<androidx.camera.a.a.i> i() {
        if (!s()) {
            return androidx.camera.a.a.a.b.e.a((Throwable) new i.a("Camera is not active."));
        }
        return androidx.camera.a.a.a.b.e.a(androidx.c.a.b.a(new b.c() { // from class: androidx.camera.camera2.b.-$$Lambda$d$7uVm-eAzSdpxOCk9qV87ZPp0_HY
            @Override // androidx.c.a.b.c
            public final Object attachCompleter(b.a aVar) {
                return this.f$0.a(aVar);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object a(final b.a aVar) throws Exception {
        this.f1511b.execute(new Runnable() { // from class: androidx.camera.camera2.b.-$$Lambda$d$lukS9wLrxNiX16VBQZUT0vTJtTY
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.b(aVar);
            }
        });
        return "triggerAePrecapture";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(b.a aVar) {
        this.i.b((b.a<androidx.camera.a.a.i>) aVar);
    }

    @Override // androidx.camera.a.a.l
    public void a(final boolean z, final boolean z2) {
        if (!s()) {
            androidx.camera.a.ai.c("Camera2CameraControlImp", "Camera is not active.");
        } else {
            this.f1511b.execute(new Runnable() { // from class: androidx.camera.camera2.b.-$$Lambda$d$voERrpMlsw22zuYThS-DI7YITns
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.b(z, z2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(boolean z, boolean z2) {
        this.i.a(z, z2);
    }

    @Override // androidx.camera.a.a.l
    public void a(final List<androidx.camera.a.a.v> list) {
        if (!s()) {
            androidx.camera.a.ai.c("Camera2CameraControlImp", "Camera is not active.");
        } else {
            this.f1511b.execute(new Runnable() { // from class: androidx.camera.camera2.b.-$$Lambda$d$kkOksmNewcBQTqRNp8iI1x2pBdI
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.c(list);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(List list) {
        b((List<androidx.camera.a.a.v>) list);
    }

    private boolean s() {
        return c() > 0;
    }

    public void k() {
        this.f1511b.execute(new Runnable() { // from class: androidx.camera.camera2.b.-$$Lambda$YndVNIhvgRsqKzCcvA80SsKh3_U
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.l();
            }
        });
    }

    void l() {
        this.h.a(o());
        Object objA = this.m.c().a((Object) null);
        if (objA != null && (objA instanceof Integer)) {
            this.h.a("Camera2CameraControl", (Integer) objA);
        }
        this.g.a(this.h.b());
    }

    Rect m() {
        return this.j.a();
    }

    @Override // androidx.camera.a.a.l
    public Rect n() {
        return (Rect) androidx.core.f.f.a((Rect) this.f.a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE));
    }

    void a(c cVar) {
        this.f1510a.b(cVar);
    }

    void b(c cVar) {
        this.f1510a.a(cVar);
    }

    void a(final Executor executor, final androidx.camera.a.a.e eVar) {
        this.f1511b.execute(new Runnable() { // from class: androidx.camera.camera2.b.-$$Lambda$d$bD9PAigVFWA3RS45hPH8gSr7dJo
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.b(executor, eVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(Executor executor, androidx.camera.a.a.e eVar) {
        this.s.a(executor, eVar);
    }

    void a(final androidx.camera.a.a.e eVar) {
        this.f1511b.execute(new Runnable() { // from class: androidx.camera.camera2.b.-$$Lambda$d$nUmjzWC4gViumPNaXHPy-c7KWL0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.b(eVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(androidx.camera.a.a.e eVar) {
        this.s.a(eVar);
    }

    void b(boolean z) {
        this.p = z;
        if (!z) {
            v.a aVar = new v.a();
            aVar.a(j());
            aVar.a(true);
            a.C0028a c0028a = new a.C0028a();
            c0028a.a(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(c(1)));
            c0028a.a(CaptureRequest.FLASH_MODE, 0);
            aVar.b(c0028a.b());
            b(Collections.singletonList(aVar.c()));
        }
        l();
    }

    void b(List<androidx.camera.a.a.v> list) {
        this.g.a(list);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0070 A[LOOP:0: B:12:0x006a->B:14:0x0070, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    androidx.camera.a.a.y o() {
        /*
            r7 = this;
            androidx.camera.camera2.a.a$a r0 = new androidx.camera.camera2.a.a$a
            r0.<init>()
            android.hardware.camera2.CaptureRequest$Key r1 = android.hardware.camera2.CaptureRequest.CONTROL_MODE
            r2 = 1
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            r0.a(r1, r3)
            androidx.camera.camera2.b.aa r1 = r7.i
            r1.a(r0)
            androidx.camera.camera2.b.a.c.a r1 = r7.n
            r1.a(r0)
            androidx.camera.camera2.b.ak r1 = r7.j
            r1.a(r0)
            boolean r1 = r7.p
            r3 = 2
            if (r1 == 0) goto L2d
            android.hardware.camera2.CaptureRequest$Key r1 = android.hardware.camera2.CaptureRequest.FLASH_MODE
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r0.a(r1, r3)
            goto L33
        L2d:
            int r1 = r7.q
            if (r1 == 0) goto L37
            if (r1 == r2) goto L35
        L33:
            r1 = 1
            goto L3d
        L35:
            r1 = 3
            goto L3d
        L37:
            androidx.camera.camera2.b.a.c.b r1 = r7.r
            int r1 = r1.a(r3)
        L3d:
            android.hardware.camera2.CaptureRequest$Key r3 = android.hardware.camera2.CaptureRequest.CONTROL_AE_MODE
            int r1 = r7.c(r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.a(r3, r1)
            android.hardware.camera2.CaptureRequest$Key r1 = android.hardware.camera2.CaptureRequest.CONTROL_AWB_MODE
            int r2 = r7.d(r2)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.a(r1, r2)
            androidx.camera.camera2.b.y r1 = r7.l
            r1.a(r0)
            androidx.camera.camera2.c.a r1 = r7.m
            androidx.camera.camera2.a.a r1 = r1.c()
            java.util.Set r2 = r1.c()
            java.util.Iterator r2 = r2.iterator()
        L6a:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L84
            java.lang.Object r3 = r2.next()
            androidx.camera.a.a.y$a r3 = (androidx.camera.a.a.y.a) r3
            androidx.camera.a.a.am r4 = r0.a()
            androidx.camera.a.a.y$c r5 = androidx.camera.a.a.y.c.ALWAYS_OVERRIDE
            java.lang.Object r6 = r1.b(r3)
            r4.a(r3, r5, r6)
            goto L6a
        L84:
            androidx.camera.camera2.a.a r0 = r0.b()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.camera2.b.d.o():androidx.camera.a.a.y");
    }

    int b(int i) {
        int[] iArr = (int[]) this.f.a(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        if (a(i, iArr)) {
            return i;
        }
        if (a(4, iArr)) {
            return 4;
        }
        return a(1, iArr) ? 1 : 0;
    }

    private int c(int i) {
        int[] iArr = (int[]) this.f.a(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        return a(i, iArr) ? i : a(1, iArr) ? 1 : 0;
    }

    private int d(int i) {
        int[] iArr = (int[]) this.f.a(CameraCharacteristics.CONTROL_AWB_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        return a(i, iArr) ? i : a(1, iArr) ? 1 : 0;
    }

    private boolean a(int i, int[] iArr) {
        for (int i2 : iArr) {
            if (i == i2) {
                return true;
            }
        }
        return false;
    }

    int p() {
        Integer num = (Integer) this.f.a(CameraCharacteristics.CONTROL_MAX_REGIONS_AF);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    int q() {
        Integer num = (Integer) this.f.a(CameraCharacteristics.CONTROL_MAX_REGIONS_AE);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    int r() {
        Integer num = (Integer) this.f.a(CameraCharacteristics.CONTROL_MAX_REGIONS_AWB);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    static final class b extends CameraCaptureSession.CaptureCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Set<c> f1515a = new HashSet();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Executor f1516b;

        b(Executor executor) {
            this.f1516b = executor;
        }

        void a(c cVar) {
            this.f1515a.add(cVar);
        }

        void b(c cVar) {
            this.f1515a.remove(cVar);
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, final TotalCaptureResult totalCaptureResult) {
            this.f1516b.execute(new Runnable() { // from class: androidx.camera.camera2.b.-$$Lambda$d$b$BBu-CEW3WjWm7iuDa5gfeVJL2Sc
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.a(totalCaptureResult);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(TotalCaptureResult totalCaptureResult) {
            HashSet hashSet = new HashSet();
            for (c cVar : this.f1515a) {
                if (cVar.onCaptureResult(totalCaptureResult)) {
                    hashSet.add(cVar);
                }
            }
            if (hashSet.isEmpty()) {
                return;
            }
            this.f1515a.removeAll(hashSet);
        }
    }

    static final class a extends androidx.camera.a.a.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Set<androidx.camera.a.a.e> f1513a = new HashSet();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Map<androidx.camera.a.a.e, Executor> f1514b = new ArrayMap();

        a() {
        }

        void a(Executor executor, androidx.camera.a.a.e eVar) {
            this.f1513a.add(eVar);
            this.f1514b.put(eVar, executor);
        }

        void a(androidx.camera.a.a.e eVar) {
            this.f1513a.remove(eVar);
            this.f1514b.remove(eVar);
        }

        @Override // androidx.camera.a.a.e
        public void a(final androidx.camera.a.a.i iVar) {
            for (final androidx.camera.a.a.e eVar : this.f1513a) {
                try {
                    this.f1514b.get(eVar).execute(new Runnable() { // from class: androidx.camera.camera2.b.-$$Lambda$d$a$28T7XHAiB32Aiz1MaDCDyH70ssg
                        @Override // java.lang.Runnable
                        public final void run() {
                            eVar.a(iVar);
                        }
                    });
                } catch (RejectedExecutionException e) {
                    androidx.camera.a.ai.d("Camera2CameraControlImp", "Executor rejected to invoke onCaptureCompleted.", e);
                }
            }
        }

        @Override // androidx.camera.a.a.e
        public void a(final androidx.camera.a.a.g gVar) {
            for (final androidx.camera.a.a.e eVar : this.f1513a) {
                try {
                    this.f1514b.get(eVar).execute(new Runnable() { // from class: androidx.camera.camera2.b.-$$Lambda$d$a$14N66pv2UgBric0iGYWvVWi75uw
                        @Override // java.lang.Runnable
                        public final void run() {
                            eVar.a(gVar);
                        }
                    });
                } catch (RejectedExecutionException e) {
                    androidx.camera.a.ai.d("Camera2CameraControlImp", "Executor rejected to invoke onCaptureFailed.", e);
                }
            }
        }

        @Override // androidx.camera.a.a.e
        public void a() {
            for (final androidx.camera.a.a.e eVar : this.f1513a) {
                try {
                    this.f1514b.get(eVar).execute(new Runnable() { // from class: androidx.camera.camera2.b.-$$Lambda$d$a$rgrjwCvqFHYhBrvBKNQrct8WHMk
                        @Override // java.lang.Runnable
                        public final void run() {
                            eVar.a();
                        }
                    });
                } catch (RejectedExecutionException e) {
                    androidx.camera.a.ai.d("Camera2CameraControlImp", "Executor rejected to invoke onCaptureCancelled.", e);
                }
            }
        }
    }
}
