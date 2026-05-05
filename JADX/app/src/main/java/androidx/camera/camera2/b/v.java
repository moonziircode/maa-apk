package androidx.camera.camera2.b;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.view.Surface;
import androidx.c.a.b;
import androidx.camera.a.a.an;
import androidx.camera.a.a.aq;
import androidx.camera.a.a.av;
import androidx.camera.a.a.v;
import androidx.camera.a.a.y;
import androidx.camera.a.a.z;
import androidx.camera.camera2.b.ae;
import androidx.camera.camera2.b.ai;
import androidx.camera.camera2.b.n;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
final class v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    ah f1565b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ae f1566c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    volatile av f1567d;
    a h;
    com.google.a.a.a.a<Void> i;
    b.a<Void> j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f1564a = new Object();
    private final List<androidx.camera.a.a.v> l = new ArrayList();
    private final CameraCaptureSession.CaptureCallback m = new CameraCaptureSession.CaptureCallback() { // from class: androidx.camera.camera2.b.v.1
        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        }
    };
    volatile androidx.camera.a.a.y e = aq.b();
    androidx.camera.camera2.a.c f = androidx.camera.camera2.a.c.b();
    private Map<androidx.camera.a.a.z, Surface> o = new HashMap();
    List<androidx.camera.a.a.z> g = Collections.emptyList();
    final androidx.camera.camera2.b.a.c.f k = new androidx.camera.camera2.b.a.c.f();
    private final b n = new b();

    enum a {
        UNINITIALIZED,
        INITIALIZED,
        GET_SURFACE,
        OPENING,
        OPENED,
        CLOSED,
        RELEASING,
        RELEASED
    }

    v() {
        this.h = a.UNINITIALIZED;
        this.h = a.INITIALIZED;
    }

    av a() {
        av avVar;
        synchronized (this.f1564a) {
            avVar = this.f1567d;
        }
        return avVar;
    }

    /* JADX INFO: renamed from: androidx.camera.camera2.b.v$3, reason: invalid class name */
    static /* synthetic */ class AnonymousClass3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f1570a;

        static {
            int[] iArr = new int[a.values().length];
            f1570a = iArr;
            try {
                iArr[a.UNINITIALIZED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1570a[a.INITIALIZED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1570a[a.GET_SURFACE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1570a[a.OPENING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f1570a[a.OPENED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f1570a[a.CLOSED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f1570a[a.RELEASING.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f1570a[a.RELEASED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    void a(av avVar) {
        synchronized (this.f1564a) {
            switch (AnonymousClass3.f1570a[this.h.ordinal()]) {
                case 1:
                    throw new IllegalStateException("setSessionConfig() should not be possible in state: " + this.h);
                case 2:
                case 3:
                case 4:
                    this.f1567d = avVar;
                    break;
                case 5:
                    this.f1567d = avVar;
                    if (!this.o.keySet().containsAll(avVar.b())) {
                        androidx.camera.a.ai.d("CaptureSession", "Does not have the proper configured lists");
                        return;
                    } else {
                        androidx.camera.a.ai.a("CaptureSession", "Attempting to submit CaptureRequest after setting");
                        f();
                    }
                    break;
                case 6:
                case 7:
                case 8:
                    throw new IllegalStateException("Session configuration cannot be set on a closed/released session.");
            }
        }
    }

    com.google.a.a.a.a<Void> a(final av avVar, final CameraDevice cameraDevice, ah ahVar) {
        synchronized (this.f1564a) {
            if (AnonymousClass3.f1570a[this.h.ordinal()] == 2) {
                this.h = a.GET_SURFACE;
                ArrayList arrayList = new ArrayList(avVar.b());
                this.g = arrayList;
                this.f1565b = ahVar;
                androidx.camera.a.a.a.b.d dVarA = androidx.camera.a.a.a.b.d.a((com.google.a.a.a.a) ahVar.a(arrayList, 5000L)).a(new androidx.camera.a.a.a.b.a() { // from class: androidx.camera.camera2.b.-$$Lambda$v$gPt6lgvohOFFW9SfR39Tq7G055I
                    @Override // androidx.camera.a.a.a.b.a
                    public final com.google.a.a.a.a apply(Object obj) {
                        return this.f$0.a(avVar, cameraDevice, (List) obj);
                    }
                }, this.f1565b.b());
                androidx.camera.a.a.a.b.e.a(dVarA, new androidx.camera.a.a.a.b.c<Void>() { // from class: androidx.camera.camera2.b.v.2
                    @Override // androidx.camera.a.a.a.b.c
                    public void a(Void r1) {
                    }

                    @Override // androidx.camera.a.a.a.b.c
                    public void a(Throwable th) {
                        v.this.f1565b.a();
                        synchronized (v.this.f1564a) {
                            int i = AnonymousClass3.f1570a[v.this.h.ordinal()];
                            if ((i == 4 || i == 6 || i == 7) && !(th instanceof CancellationException)) {
                                androidx.camera.a.ai.c("CaptureSession", "Opening session with fail " + v.this.h, th);
                                v.this.e();
                            }
                        }
                    }
                }, this.f1565b.b());
                return androidx.camera.a.a.a.b.e.a((com.google.a.a.a.a) dVarA);
            }
            androidx.camera.a.ai.d("CaptureSession", "Open not allowed in state: " + this.h);
            return androidx.camera.a.a.a.b.e.a((Throwable) new IllegalStateException("open() should not allow the state: " + this.h));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ com.google.a.a.a.a a(av avVar, CameraDevice cameraDevice, List list) throws Exception {
        return a((List<Surface>) list, avVar, cameraDevice);
    }

    private com.google.a.a.a.a<Void> a(List<Surface> list, av avVar, CameraDevice cameraDevice) {
        synchronized (this.f1564a) {
            int i = AnonymousClass3.f1570a[this.h.ordinal()];
            if (i != 1 && i != 2) {
                if (i == 3) {
                    try {
                        androidx.camera.a.a.aa.a(this.g);
                        this.o.clear();
                        for (int i2 = 0; i2 < list.size(); i2++) {
                            this.o.put(this.g.get(i2), list.get(i2));
                        }
                        ArrayList arrayList = new ArrayList(new HashSet(list));
                        this.h = a.OPENING;
                        androidx.camera.a.ai.a("CaptureSession", "Opening capture session.");
                        ae.a aVarA = ai.a(this.n, new ai.a(avVar.f()));
                        androidx.camera.camera2.a.c cVarA = new androidx.camera.camera2.a.a(avVar.c()).a(androidx.camera.camera2.a.c.b());
                        this.f = cVarA;
                        List<androidx.camera.a.a.v> listA = cVarA.a().a();
                        v.a aVarA2 = v.a.a(avVar.j());
                        Iterator<androidx.camera.a.a.v> it = listA.iterator();
                        while (it.hasNext()) {
                            aVarA2.b(it.next().c());
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(new androidx.camera.camera2.b.a.a.b((Surface) it2.next()));
                        }
                        androidx.camera.camera2.b.a.a.g gVarA = this.f1565b.a(0, arrayList2, aVarA);
                        try {
                            CaptureRequest captureRequestA = j.a(aVarA2.c(), cameraDevice);
                            if (captureRequestA != null) {
                                gVarA.a(captureRequestA);
                            }
                            return this.f1565b.a(cameraDevice, gVarA);
                        } catch (CameraAccessException e) {
                            return androidx.camera.a.a.a.b.e.a((Throwable) e);
                        }
                    } catch (z.a e2) {
                        this.g.clear();
                        return androidx.camera.a.a.a.b.e.a((Throwable) e2);
                    }
                }
                if (i != 5) {
                    return androidx.camera.a.a.a.b.e.a((Throwable) new CancellationException("openCaptureSession() not execute in state: " + this.h));
                }
            }
            return androidx.camera.a.a.a.b.e.a((Throwable) new IllegalStateException("openCaptureSession() should not be possible in state: " + this.h));
        }
    }

    void b() {
        synchronized (this.f1564a) {
            int i = AnonymousClass3.f1570a[this.h.ordinal()];
            if (i == 1) {
                throw new IllegalStateException("close() should not be possible in state: " + this.h);
            }
            if (i == 2) {
                this.h = a.RELEASED;
            } else if (i == 3) {
                androidx.core.f.f.a(this.f1565b, "The Opener shouldn't null in state:" + this.h);
                this.f1565b.a();
                this.h = a.RELEASED;
            } else if (i == 4) {
                androidx.core.f.f.a(this.f1565b, "The Opener shouldn't null in state:" + this.h);
                this.f1565b.a();
                this.h = a.CLOSED;
                this.f1567d = null;
            } else if (i == 5) {
                if (this.f1567d != null) {
                    List<androidx.camera.a.a.v> listD = this.f.a().d();
                    if (!listD.isEmpty()) {
                        try {
                            a(c(listD));
                        } catch (IllegalStateException e) {
                            androidx.camera.a.ai.d("CaptureSession", "Unable to issue the request before close the capture session", e);
                        }
                    }
                }
                androidx.core.f.f.a(this.f1565b, "The Opener shouldn't null in state:" + this.h);
                this.f1565b.a();
                this.h = a.CLOSED;
                this.f1567d = null;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004d A[Catch: all -> 0x00a6, TryCatch #1 {, blocks: (B:4:0x0003, B:5:0x000d, B:28:0x009f, B:7:0x0012, B:10:0x0018, B:14:0x0024, B:13:0x001d, B:15:0x0029, B:17:0x004d, B:18:0x0051, B:20:0x0055, B:21:0x0060, B:22:0x0062, B:24:0x0064, B:25:0x0081, B:26:0x0086, B:27:0x009e), top: B:36:0x0003, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0055 A[Catch: all -> 0x00a6, TryCatch #1 {, blocks: (B:4:0x0003, B:5:0x000d, B:28:0x009f, B:7:0x0012, B:10:0x0018, B:14:0x0024, B:13:0x001d, B:15:0x0029, B:17:0x004d, B:18:0x0051, B:20:0x0055, B:21:0x0060, B:22:0x0062, B:24:0x0064, B:25:0x0081, B:26:0x0086, B:27:0x009e), top: B:36:0x0003, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    com.google.a.a.a.a<java.lang.Void> a(boolean r4) {
        /*
            r3 = this;
            java.lang.Object r0 = r3.f1564a
            monitor-enter(r0)
            int[] r1 = androidx.camera.camera2.b.v.AnonymousClass3.f1570a     // Catch: java.lang.Throwable -> La6
            androidx.camera.camera2.b.v$a r2 = r3.h     // Catch: java.lang.Throwable -> La6
            int r2 = r2.ordinal()     // Catch: java.lang.Throwable -> La6
            r1 = r1[r2]     // Catch: java.lang.Throwable -> La6
            switch(r1) {
                case 1: goto L86;
                case 2: goto L81;
                case 3: goto L64;
                case 4: goto L29;
                case 5: goto L12;
                case 6: goto L12;
                case 7: goto L51;
                default: goto L10;
            }     // Catch: java.lang.Throwable -> La6
        L10:
            goto L9f
        L12:
            androidx.camera.camera2.b.ae r1 = r3.f1566c     // Catch: java.lang.Throwable -> La6
            if (r1 == 0) goto L29
            if (r4 == 0) goto L24
            r1.e()     // Catch: android.hardware.camera2.CameraAccessException -> L1c java.lang.Throwable -> La6
            goto L24
        L1c:
            r4 = move-exception
            java.lang.String r1 = "CaptureSession"
            java.lang.String r2 = "Unable to abort captures."
            androidx.camera.a.ai.d(r1, r2, r4)     // Catch: java.lang.Throwable -> La6
        L24:
            androidx.camera.camera2.b.ae r4 = r3.f1566c     // Catch: java.lang.Throwable -> La6
            r4.f()     // Catch: java.lang.Throwable -> La6
        L29:
            androidx.camera.camera2.b.v$a r4 = androidx.camera.camera2.b.v.a.RELEASING     // Catch: java.lang.Throwable -> La6
            r3.h = r4     // Catch: java.lang.Throwable -> La6
            androidx.camera.camera2.b.ah r4 = r3.f1565b     // Catch: java.lang.Throwable -> La6
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> La6
            r1.<init>()     // Catch: java.lang.Throwable -> La6
            java.lang.String r2 = "The Opener shouldn't null in state:"
            r1.append(r2)     // Catch: java.lang.Throwable -> La6
            androidx.camera.camera2.b.v$a r2 = r3.h     // Catch: java.lang.Throwable -> La6
            r1.append(r2)     // Catch: java.lang.Throwable -> La6
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> La6
            androidx.core.f.f.a(r4, r1)     // Catch: java.lang.Throwable -> La6
            androidx.camera.camera2.b.ah r4 = r3.f1565b     // Catch: java.lang.Throwable -> La6
            boolean r4 = r4.a()     // Catch: java.lang.Throwable -> La6
            if (r4 == 0) goto L51
            r3.e()     // Catch: java.lang.Throwable -> La6
            goto L9f
        L51:
            com.google.a.a.a.a<java.lang.Void> r4 = r3.i     // Catch: java.lang.Throwable -> La6
            if (r4 != 0) goto L60
            androidx.camera.camera2.b.-$$Lambda$v$6RlM4KAhbFdqJirbj0cFVN-v7rA r4 = new androidx.camera.camera2.b.-$$Lambda$v$6RlM4KAhbFdqJirbj0cFVN-v7rA     // Catch: java.lang.Throwable -> La6
            r4.<init>()     // Catch: java.lang.Throwable -> La6
            com.google.a.a.a.a r4 = androidx.c.a.b.a(r4)     // Catch: java.lang.Throwable -> La6
            r3.i = r4     // Catch: java.lang.Throwable -> La6
        L60:
            com.google.a.a.a.a<java.lang.Void> r4 = r3.i     // Catch: java.lang.Throwable -> La6
            monitor-exit(r0)     // Catch: java.lang.Throwable -> La6
            return r4
        L64:
            androidx.camera.camera2.b.ah r4 = r3.f1565b     // Catch: java.lang.Throwable -> La6
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> La6
            r1.<init>()     // Catch: java.lang.Throwable -> La6
            java.lang.String r2 = "The Opener shouldn't null in state:"
            r1.append(r2)     // Catch: java.lang.Throwable -> La6
            androidx.camera.camera2.b.v$a r2 = r3.h     // Catch: java.lang.Throwable -> La6
            r1.append(r2)     // Catch: java.lang.Throwable -> La6
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> La6
            androidx.core.f.f.a(r4, r1)     // Catch: java.lang.Throwable -> La6
            androidx.camera.camera2.b.ah r4 = r3.f1565b     // Catch: java.lang.Throwable -> La6
            r4.a()     // Catch: java.lang.Throwable -> La6
        L81:
            androidx.camera.camera2.b.v$a r4 = androidx.camera.camera2.b.v.a.RELEASED     // Catch: java.lang.Throwable -> La6
            r3.h = r4     // Catch: java.lang.Throwable -> La6
            goto L9f
        L86:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> La6
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> La6
            r1.<init>()     // Catch: java.lang.Throwable -> La6
            java.lang.String r2 = "release() should not be possible in state: "
            r1.append(r2)     // Catch: java.lang.Throwable -> La6
            androidx.camera.camera2.b.v$a r2 = r3.h     // Catch: java.lang.Throwable -> La6
            r1.append(r2)     // Catch: java.lang.Throwable -> La6
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> La6
            r4.<init>(r1)     // Catch: java.lang.Throwable -> La6
            throw r4     // Catch: java.lang.Throwable -> La6
        L9f:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> La6
            r4 = 0
            com.google.a.a.a.a r4 = androidx.camera.a.a.a.b.e.a(r4)
            return r4
        La6:
            r4 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> La6
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.camera2.b.v.a(boolean):com.google.a.a.a.a");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object a(b.a aVar) throws Exception {
        String str;
        synchronized (this.f1564a) {
            androidx.core.f.f.a(this.j == null, "Release completer expected to be null");
            this.j = aVar;
            str = "Release[session=" + this + "]";
        }
        return str;
    }

    void c() {
        androidx.camera.a.a.aa.b(this.g);
        this.g.clear();
    }

    void a(List<androidx.camera.a.a.v> list) {
        synchronized (this.f1564a) {
            switch (AnonymousClass3.f1570a[this.h.ordinal()]) {
                case 1:
                    throw new IllegalStateException("issueCaptureRequests() should not be possible in state: " + this.h);
                case 2:
                case 3:
                case 4:
                    this.l.addAll(list);
                    break;
                case 5:
                    this.l.addAll(list);
                    g();
                    break;
                case 6:
                case 7:
                case 8:
                    throw new IllegalStateException("Cannot issue capture request on a closed/released session.");
            }
        }
    }

    List<androidx.camera.a.a.v> d() {
        List<androidx.camera.a.a.v> listUnmodifiableList;
        synchronized (this.f1564a) {
            listUnmodifiableList = Collections.unmodifiableList(this.l);
        }
        return listUnmodifiableList;
    }

    void e() {
        if (this.h == a.RELEASED) {
            androidx.camera.a.ai.a("CaptureSession", "Skipping finishClose due to being state RELEASED.");
            return;
        }
        this.h = a.RELEASED;
        this.f1566c = null;
        c();
        b.a<Void> aVar = this.j;
        if (aVar != null) {
            aVar.a((Void) null);
            this.j = null;
        }
    }

    void f() {
        if (this.f1567d == null) {
            androidx.camera.a.ai.a("CaptureSession", "Skipping issueRepeatingCaptureRequests for no configuration case.");
            return;
        }
        androidx.camera.a.a.v vVarJ = this.f1567d.j();
        if (vVarJ.b().isEmpty()) {
            androidx.camera.a.ai.a("CaptureSession", "Skipping issueRepeatingCaptureRequests for no surface.");
            try {
                this.f1566c.d();
                return;
            } catch (CameraAccessException e) {
                androidx.camera.a.ai.d("CaptureSession", "Unable to access camera: " + e.getMessage());
                Thread.dumpStack();
                return;
            }
        }
        try {
            androidx.camera.a.ai.a("CaptureSession", "Issuing request for session.");
            v.a aVarA = v.a.a(vVarJ);
            this.e = d(this.f.a().c());
            aVarA.b(this.e);
            CaptureRequest captureRequestA = j.a(aVarA.c(), this.f1566c.a(), this.o);
            if (captureRequestA == null) {
                androidx.camera.a.ai.a("CaptureSession", "Skipping issuing empty request for session.");
            } else {
                this.f1566c.a(captureRequestA, a(vVarJ.f(), this.m));
            }
        } catch (CameraAccessException e2) {
            androidx.camera.a.ai.d("CaptureSession", "Unable to access camera: " + e2.getMessage());
            Thread.dumpStack();
        }
    }

    void g() {
        if (this.l.isEmpty()) {
            return;
        }
        try {
            b(this.l);
        } finally {
            this.l.clear();
        }
    }

    void b(List<androidx.camera.a.a.v> list) {
        boolean z;
        if (list.isEmpty()) {
            return;
        }
        try {
            n nVar = new n();
            ArrayList arrayList = new ArrayList();
            androidx.camera.a.ai.a("CaptureSession", "Issuing capture request.");
            boolean z2 = false;
            for (androidx.camera.a.a.v vVar : list) {
                if (vVar.b().isEmpty()) {
                    androidx.camera.a.ai.a("CaptureSession", "Skipping issuing empty capture request.");
                } else {
                    Iterator<androidx.camera.a.a.z> it = vVar.b().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z = true;
                            break;
                        }
                        androidx.camera.a.a.z next = it.next();
                        if (!this.o.containsKey(next)) {
                            androidx.camera.a.ai.a("CaptureSession", "Skipping capture request with invalid surface: " + next);
                            z = false;
                            break;
                        }
                    }
                    if (z) {
                        if (vVar.d() == 2) {
                            z2 = true;
                        }
                        v.a aVarA = v.a.a(vVar);
                        if (this.f1567d != null) {
                            aVarA.b(this.f1567d.j().c());
                        }
                        aVarA.b(this.e);
                        aVarA.b(vVar.c());
                        CaptureRequest captureRequestA = j.a(aVarA.c(), this.f1566c.a(), this.o);
                        if (captureRequestA == null) {
                            androidx.camera.a.ai.a("CaptureSession", "Skipping issuing request without surface.");
                            return;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Iterator<androidx.camera.a.a.e> it2 = vVar.f().iterator();
                        while (it2.hasNext()) {
                            u.a(it2.next(), arrayList2);
                        }
                        nVar.a(captureRequestA, arrayList2);
                        arrayList.add(captureRequestA);
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                if (this.k.a(arrayList, z2)) {
                    this.f1566c.d();
                    nVar.a(new n.a() { // from class: androidx.camera.camera2.b.-$$Lambda$v$yfWxIiGaqQlUWdufb7mMwpmea-g
                        @Override // androidx.camera.camera2.b.n.a
                        public final void onCaptureSequenceCompletedOrAborted(CameraCaptureSession cameraCaptureSession, int i, boolean z3) {
                            this.f$0.a(cameraCaptureSession, i, z3);
                        }
                    });
                }
                this.f1566c.a(arrayList, nVar);
                return;
            }
            androidx.camera.a.ai.a("CaptureSession", "Skipping issuing burst request due to no valid request elements");
        } catch (CameraAccessException e) {
            androidx.camera.a.ai.d("CaptureSession", "Unable to access camera: " + e.getMessage());
            Thread.dumpStack();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(CameraCaptureSession cameraCaptureSession, int i, boolean z) {
        synchronized (this.f1564a) {
            if (this.h == a.OPENED) {
                f();
            }
        }
    }

    void h() {
        if (this.l.isEmpty()) {
            return;
        }
        Iterator<androidx.camera.a.a.v> it = this.l.iterator();
        while (it.hasNext()) {
            Iterator<androidx.camera.a.a.e> it2 = it.next().f().iterator();
            while (it2.hasNext()) {
                it2.next().a();
            }
        }
        this.l.clear();
    }

    private CameraCaptureSession.CaptureCallback a(List<androidx.camera.a.a.e> list, CameraCaptureSession.CaptureCallback... captureCallbackArr) {
        ArrayList arrayList = new ArrayList(list.size() + captureCallbackArr.length);
        Iterator<androidx.camera.a.a.e> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(u.a(it.next()));
        }
        Collections.addAll(arrayList, captureCallbackArr);
        return h.a(arrayList);
    }

    private static androidx.camera.a.a.y d(List<androidx.camera.a.a.v> list) {
        an anVarA = an.a();
        Iterator<androidx.camera.a.a.v> it = list.iterator();
        while (it.hasNext()) {
            androidx.camera.a.a.y yVarC = it.next().c();
            for (y.a<?> aVar : yVarC.c()) {
                Object objA = yVarC.a(aVar, (Object) null);
                if (anVarA.a(aVar)) {
                    Object objA2 = anVarA.a(aVar, (Object) null);
                    if (!Objects.equals(objA2, objA)) {
                        androidx.camera.a.ai.a("CaptureSession", "Detect conflicting option " + aVar.a() + " : " + objA + " != " + objA2);
                    }
                } else {
                    anVarA.b(aVar, objA);
                }
            }
        }
        return anVarA;
    }

    final class b extends ae.a {
        b() {
        }

        @Override // androidx.camera.camera2.b.ae.a
        public void a(ae aeVar) {
            synchronized (v.this.f1564a) {
                switch (AnonymousClass3.f1570a[v.this.h.ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                    case 5:
                    case 8:
                        throw new IllegalStateException("onConfigured() should not be possible in state: " + v.this.h);
                    case 4:
                        v.this.h = a.OPENED;
                        v.this.f1566c = aeVar;
                        if (v.this.f1567d != null) {
                            List<androidx.camera.a.a.v> listB = v.this.f.a().b();
                            if (!listB.isEmpty()) {
                                v vVar = v.this;
                                vVar.b(vVar.c(listB));
                            }
                        }
                        androidx.camera.a.ai.a("CaptureSession", "Attempting to send capture request onConfigured");
                        v.this.f();
                        v.this.g();
                        break;
                    case 6:
                        v.this.f1566c = aeVar;
                        break;
                    case 7:
                        aeVar.f();
                        break;
                }
                androidx.camera.a.ai.a("CaptureSession", "CameraCaptureSession.onConfigured() mState=" + v.this.h);
            }
        }

        @Override // androidx.camera.camera2.b.ae.a
        public void b(ae aeVar) {
            synchronized (v.this.f1564a) {
                if (AnonymousClass3.f1570a[v.this.h.ordinal()] == 1) {
                    throw new IllegalStateException("onReady() should not be possible in state: " + v.this.h);
                }
                androidx.camera.a.ai.a("CaptureSession", "CameraCaptureSession.onReady() " + v.this.h);
            }
        }

        @Override // androidx.camera.camera2.b.ae.a
        public void c(ae aeVar) {
            synchronized (v.this.f1564a) {
                if (v.this.h == a.UNINITIALIZED) {
                    throw new IllegalStateException("onClosed() should not be possible in state: " + v.this.h);
                }
                androidx.camera.a.ai.a("CaptureSession", "CameraCaptureSession.onClosed()");
                v.this.e();
            }
        }

        @Override // androidx.camera.camera2.b.ae.a
        public void d(ae aeVar) {
            synchronized (v.this.f1564a) {
                switch (AnonymousClass3.f1570a[v.this.h.ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                    case 5:
                    case 8:
                        throw new IllegalStateException("onConfigureFailed() should not be possible in state: " + v.this.h);
                    case 4:
                    case 6:
                    case 7:
                        v.this.e();
                        break;
                }
                androidx.camera.a.ai.d("CaptureSession", "CameraCaptureSession.onConfigureFailed() " + v.this.h);
            }
        }
    }

    List<androidx.camera.a.a.v> c(List<androidx.camera.a.a.v> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<androidx.camera.a.a.v> it = list.iterator();
        while (it.hasNext()) {
            v.a aVarA = v.a.a(it.next());
            aVarA.a(1);
            Iterator<androidx.camera.a.a.z> it2 = this.f1567d.j().b().iterator();
            while (it2.hasNext()) {
                aVarA.a(it2.next());
            }
            arrayList.add(aVarA.c());
        }
        return arrayList;
    }
}
