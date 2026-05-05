package androidx.camera.camera2.b;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.view.Surface;
import androidx.c.a.b;
import androidx.camera.a.a.z;
import androidx.camera.camera2.b.ae;
import androidx.camera.camera2.b.ah;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
class af extends ae.a implements ae, ah.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final w f1482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Handler f1483c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Executor f1484d;
    ae.a e;
    androidx.camera.camera2.b.a.b f;
    com.google.a.a.a.a<Void> g;
    b.a<Void> h;
    private final ScheduledExecutorService i;
    private com.google.a.a.a.a<List<Surface>> j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f1481a = new Object();
    private boolean k = false;
    private boolean l = false;

    @Override // androidx.camera.camera2.b.ae
    public ae.a b() {
        return this;
    }

    af(w wVar, Executor executor, ScheduledExecutorService scheduledExecutorService, Handler handler) {
        this.f1482b = wVar;
        this.f1483c = handler;
        this.f1484d = executor;
        this.i = scheduledExecutorService;
    }

    @Override // androidx.camera.camera2.b.ae
    public com.google.a.a.a.a<Void> a(String str) {
        return androidx.camera.a.a.a.b.e.a((Object) null);
    }

    @Override // androidx.camera.camera2.b.ah.b
    public com.google.a.a.a.a<Void> a(CameraDevice cameraDevice, final androidx.camera.camera2.b.a.a.g gVar) {
        synchronized (this.f1481a) {
            if (this.l) {
                return androidx.camera.a.a.a.b.e.a((Throwable) new CancellationException("Opener is disabled"));
            }
            this.f1482b.b(this);
            final androidx.camera.camera2.b.a.f fVarA = androidx.camera.camera2.b.a.f.a(cameraDevice, this.f1483c);
            com.google.a.a.a.a<Void> aVarA = androidx.c.a.b.a(new b.c() { // from class: androidx.camera.camera2.b.-$$Lambda$af$SroUm1DbccIRXSjc_dh34Wk1DQA
                @Override // androidx.c.a.b.c
                public final Object attachCompleter(b.a aVar) {
                    return this.f$0.a(fVarA, gVar, aVar);
                }
            });
            this.g = aVarA;
            return androidx.camera.a.a.a.b.e.a((com.google.a.a.a.a) aVarA);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object a(androidx.camera.camera2.b.a.f fVar, androidx.camera.camera2.b.a.a.g gVar, b.a aVar) throws Exception {
        String str;
        synchronized (this.f1481a) {
            androidx.core.f.f.a(this.h == null, "The openCaptureSessionCompleter can only set once!");
            this.h = aVar;
            fVar.a(gVar);
            str = "openCaptureSession[session=" + this + "]";
        }
        return str;
    }

    boolean g() {
        boolean z;
        synchronized (this.f1481a) {
            z = this.g != null;
        }
        return z;
    }

    @Override // androidx.camera.camera2.b.ah.b
    public androidx.camera.camera2.b.a.a.g a(int i, List<androidx.camera.camera2.b.a.a.b> list, ae.a aVar) {
        this.e = aVar;
        return new androidx.camera.camera2.b.a.a.g(i, list, h(), new CameraCaptureSession.StateCallback() { // from class: androidx.camera.camera2.b.af.1
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
            public void onReady(CameraCaptureSession cameraCaptureSession) {
                af.this.a(cameraCaptureSession);
                af afVar = af.this;
                afVar.b(afVar);
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
            public void onActive(CameraCaptureSession cameraCaptureSession) {
                af.this.a(cameraCaptureSession);
                af afVar = af.this;
                afVar.e(afVar);
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
            public void onCaptureQueueEmpty(CameraCaptureSession cameraCaptureSession) {
                af.this.a(cameraCaptureSession);
                af afVar = af.this;
                afVar.f(afVar);
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
            public void onSurfacePrepared(CameraCaptureSession cameraCaptureSession, Surface surface) {
                af.this.a(cameraCaptureSession);
                af afVar = af.this;
                afVar.a(afVar, surface);
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
            public void onConfigured(CameraCaptureSession cameraCaptureSession) {
                b.a<Void> aVar2;
                try {
                    af.this.a(cameraCaptureSession);
                    af afVar = af.this;
                    afVar.a(afVar);
                    synchronized (af.this.f1481a) {
                        androidx.core.f.f.a(af.this.h, "OpenCaptureSession completer should not null");
                        aVar2 = af.this.h;
                        af.this.h = null;
                    }
                    aVar2.a((Void) null);
                } catch (Throwable th) {
                    synchronized (af.this.f1481a) {
                        androidx.core.f.f.a(af.this.h, "OpenCaptureSession completer should not null");
                        b.a<Void> aVar3 = af.this.h;
                        af.this.h = null;
                        aVar3.a((Void) null);
                        throw th;
                    }
                }
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
            public void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
                b.a<Void> aVar2;
                try {
                    af.this.a(cameraCaptureSession);
                    af afVar = af.this;
                    afVar.d(afVar);
                    synchronized (af.this.f1481a) {
                        androidx.core.f.f.a(af.this.h, "OpenCaptureSession completer should not null");
                        aVar2 = af.this.h;
                        af.this.h = null;
                    }
                    aVar2.a(new IllegalStateException("onConfigureFailed"));
                } catch (Throwable th) {
                    synchronized (af.this.f1481a) {
                        androidx.core.f.f.a(af.this.h, "OpenCaptureSession completer should not null");
                        b.a<Void> aVar3 = af.this.h;
                        af.this.h = null;
                        aVar3.a(new IllegalStateException("onConfigureFailed"));
                        throw th;
                    }
                }
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
            public void onClosed(CameraCaptureSession cameraCaptureSession) {
                af.this.a(cameraCaptureSession);
                af afVar = af.this;
                afVar.c(afVar);
            }
        });
    }

    @Override // androidx.camera.camera2.b.ah.b
    public Executor h() {
        return this.f1484d;
    }

    void a(CameraCaptureSession cameraCaptureSession) {
        if (this.f == null) {
            this.f = androidx.camera.camera2.b.a.b.a(cameraCaptureSession, this.f1483c);
        }
    }

    @Override // androidx.camera.camera2.b.ah.b
    public com.google.a.a.a.a<List<Surface>> a(final List<androidx.camera.a.a.z> list, long j) {
        synchronized (this.f1481a) {
            if (this.l) {
                return androidx.camera.a.a.a.b.e.a((Throwable) new CancellationException("Opener is disabled"));
            }
            androidx.camera.a.a.a.b.d dVarA = androidx.camera.a.a.a.b.d.a((com.google.a.a.a.a) androidx.camera.a.a.aa.a(list, false, j, h(), this.i)).a(new androidx.camera.a.a.a.b.a() { // from class: androidx.camera.camera2.b.-$$Lambda$af$OelVMfvz1NNIQDbjKibLq3DIdR4
                @Override // androidx.camera.a.a.a.b.a
                public final com.google.a.a.a.a apply(Object obj) {
                    return this.f$0.a(list, (List) obj);
                }
            }, h());
            this.j = dVarA;
            return androidx.camera.a.a.a.b.e.a((com.google.a.a.a.a) dVarA);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ com.google.a.a.a.a a(List list, List list2) throws Exception {
        b("getSurface...done");
        if (list2.contains(null)) {
            return androidx.camera.a.a.a.b.e.a((Throwable) new z.a("Surface closed", (androidx.camera.a.a.z) list.get(list2.indexOf(null))));
        }
        if (list2.isEmpty()) {
            return androidx.camera.a.a.a.b.e.a((Throwable) new IllegalArgumentException("Unable to open capture session without surfaces"));
        }
        return androidx.camera.a.a.a.b.e.a(list2);
    }

    @Override // androidx.camera.camera2.b.ah.b
    public boolean i() {
        boolean z;
        try {
            synchronized (this.f1481a) {
                if (!this.l) {
                    com.google.a.a.a.a<List<Surface>> aVar = this.j;
                    aVar = aVar != null ? aVar : null;
                    this.l = true;
                }
                z = !g();
            }
            return z;
        } finally {
            if (aVar != null) {
                aVar.cancel(true);
            }
        }
    }

    @Override // androidx.camera.camera2.b.ae
    public androidx.camera.camera2.b.a.b c() {
        androidx.core.f.f.a(this.f);
        return this.f;
    }

    @Override // androidx.camera.camera2.b.ae
    public CameraDevice a() {
        androidx.core.f.f.a(this.f);
        return this.f.a().getDevice();
    }

    @Override // androidx.camera.camera2.b.ae
    public int a(List<CaptureRequest> list, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        androidx.core.f.f.a(this.f, "Need to call openCaptureSession before using this API.");
        return this.f.a(list, h(), captureCallback);
    }

    @Override // androidx.camera.camera2.b.ae
    public int a(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        androidx.core.f.f.a(this.f, "Need to call openCaptureSession before using this API.");
        return this.f.a(captureRequest, h(), captureCallback);
    }

    @Override // androidx.camera.camera2.b.ae
    public void d() throws CameraAccessException {
        androidx.core.f.f.a(this.f, "Need to call openCaptureSession before using this API.");
        this.f.a().stopRepeating();
    }

    @Override // androidx.camera.camera2.b.ae
    public void e() throws CameraAccessException {
        androidx.core.f.f.a(this.f, "Need to call openCaptureSession before using this API.");
        this.f.a().abortCaptures();
    }

    @Override // androidx.camera.camera2.b.ae
    public void f() {
        androidx.core.f.f.a(this.f, "Need to call openCaptureSession before using this API.");
        this.f1482b.f(this);
        this.f.a().close();
    }

    @Override // androidx.camera.camera2.b.ae.a
    public void b(ae aeVar) {
        this.e.b(aeVar);
    }

    @Override // androidx.camera.camera2.b.ae.a
    public void e(ae aeVar) {
        this.e.e(aeVar);
    }

    @Override // androidx.camera.camera2.b.ae.a
    public void f(ae aeVar) {
        this.e.f(aeVar);
    }

    @Override // androidx.camera.camera2.b.ae.a
    public void a(ae aeVar, Surface surface) {
        this.e.a(aeVar, surface);
    }

    @Override // androidx.camera.camera2.b.ae.a
    public void a(ae aeVar) {
        this.f1482b.d(this);
        this.e.a(aeVar);
    }

    @Override // androidx.camera.camera2.b.ae.a
    public void d(ae aeVar) {
        this.f1482b.c(this);
        this.e.d(aeVar);
    }

    @Override // androidx.camera.camera2.b.ae.a
    public void c(final ae aeVar) {
        com.google.a.a.a.a<Void> aVar;
        synchronized (this.f1481a) {
            if (this.k) {
                aVar = null;
            } else {
                this.k = true;
                androidx.core.f.f.a(this.g, "Need to call openCaptureSession before using this API.");
                aVar = this.g;
            }
        }
        if (aVar != null) {
            aVar.a(new Runnable() { // from class: androidx.camera.camera2.b.-$$Lambda$af$GIMQ2Sh5OmLPqJgxMSfPOSXhk7o
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.g(aeVar);
                }
            }, androidx.camera.a.a.a.a.a.c());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(ae aeVar) {
        this.f1482b.e(this);
        this.e.c(aeVar);
    }

    private void b(String str) {
        androidx.camera.a.ai.a("SyncCaptureSessionBase", "[" + this + "] " + str);
    }
}
