package androidx.camera.camera2.c;

import android.hardware.camera2.TotalCaptureResult;
import androidx.c.a.b;
import androidx.camera.a.a.a.b.e;
import androidx.camera.a.a.y;
import androidx.camera.a.i;
import androidx.camera.camera2.a.a;
import androidx.camera.camera2.b.d;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Executor f1592a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    b.a<Void> f1594c;
    private final d f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f1595d = false;
    private boolean e = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object f1593b = new Object();
    private a.C0028a g = new a.C0028a();
    private final d.c h = new d.c() { // from class: androidx.camera.camera2.c.-$$Lambda$a$4AVtzXiDqciwUZBrEfRqn0EgwZw
        @Override // androidx.camera.camera2.b.d.c
        public final boolean onCaptureResult(TotalCaptureResult totalCaptureResult) {
            return this.f$0.a(totalCaptureResult);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public /* synthetic */ boolean a(android.hardware.camera2.TotalCaptureResult r3) {
        /*
            r2 = this;
            androidx.c.a.b$a<java.lang.Void> r0 = r2.f1594c
            r1 = 0
            if (r0 == 0) goto L30
            android.hardware.camera2.CaptureRequest r3 = r3.getRequest()
            java.lang.Object r3 = r3.getTag()
            boolean r0 = r3 instanceof androidx.camera.a.a.ba
            if (r0 == 0) goto L30
            androidx.camera.a.a.ba r3 = (androidx.camera.a.a.ba) r3
            java.lang.String r0 = "Camera2CameraControl"
            java.lang.Integer r3 = r3.a(r0)
            if (r3 == 0) goto L30
            androidx.c.a.b$a<java.lang.Void> r0 = r2.f1594c
            int r0 = r0.hashCode()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L30
            androidx.c.a.b$a<java.lang.Void> r3 = r2.f1594c
            r2.f1594c = r1
            goto L31
        L30:
            r3 = r1
        L31:
            if (r3 == 0) goto L36
            r3.a(r1)
        L36:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.camera2.c.a.a(android.hardware.camera2.TotalCaptureResult):boolean");
    }

    public a(d dVar, Executor executor) {
        this.f = dVar;
        this.f1592a = executor;
    }

    public d.c a() {
        return this.h;
    }

    public com.google.a.a.a.a<Void> a(c cVar) {
        b(cVar);
        return e.a(androidx.c.a.b.a(new b.c() { // from class: androidx.camera.camera2.c.-$$Lambda$a$RO_LNcDSwlMa4oEBasRoiADR8Qc
            @Override // androidx.c.a.b.c
            public final Object attachCompleter(b.a aVar) {
                return this.f$0.d(aVar);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object d(final b.a aVar) throws Exception {
        this.f1592a.execute(new Runnable() { // from class: androidx.camera.camera2.c.-$$Lambda$a$CSeSVigjg8blP4TbMxhzy2cv-kM
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.e(aVar);
            }
        });
        return "addCaptureRequestOptions";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(b.a aVar) {
        a((b.a<Void>) aVar);
    }

    public com.google.a.a.a.a<Void> b() {
        d();
        return e.a(androidx.c.a.b.a(new b.c() { // from class: androidx.camera.camera2.c.-$$Lambda$a$b6FgRU5v8dz46j4kB7u8dsKiK-U
            @Override // androidx.c.a.b.c
            public final Object attachCompleter(b.a aVar) {
                return this.f$0.b(aVar);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object b(final b.a aVar) throws Exception {
        this.f1592a.execute(new Runnable() { // from class: androidx.camera.camera2.c.-$$Lambda$a$tTOIGNwQUbTgV_2mYMbOjPeZTnc
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.c(aVar);
            }
        });
        return "clearCaptureRequestOptions";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(b.a aVar) {
        a((b.a<Void>) aVar);
    }

    public androidx.camera.camera2.a.a c() {
        androidx.camera.camera2.a.a aVarB;
        synchronized (this.f1593b) {
            if (this.f1594c != null) {
                this.g.a().b(androidx.camera.camera2.a.a.f, Integer.valueOf(this.f1594c.hashCode()));
            }
            aVarB = this.g.b();
        }
        return aVarB;
    }

    private void b(c cVar) {
        synchronized (this.f1593b) {
            for (y.a aVar : cVar.c()) {
                this.g.a().b(aVar, cVar.b(aVar));
            }
        }
    }

    private void d() {
        synchronized (this.f1593b) {
            this.g = new a.C0028a();
        }
    }

    private void a(b.a<Void> aVar) {
        this.e = true;
        b.a<Void> aVar2 = this.f1594c;
        if (aVar2 == null) {
            aVar2 = null;
        }
        this.f1594c = aVar;
        if (this.f1595d) {
            e();
        }
        if (aVar2 != null) {
            aVar2.a(new i.a("Camera2CameraControl was updated with new options."));
        }
    }

    private void e() {
        this.f.k();
        this.e = false;
    }

    public void a(final boolean z) {
        this.f1592a.execute(new Runnable() { // from class: androidx.camera.camera2.c.-$$Lambda$a$bSI1wk9zG0voXmZ3d2t6qsKre_I
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.c(z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void c(boolean z) {
        if (this.f1595d == z) {
            return;
        }
        this.f1595d = z;
        if (z) {
            if (this.e) {
                e();
            }
        } else {
            d();
            b.a<Void> aVar = this.f1594c;
            if (aVar != null) {
                aVar.a(new i.a("The camera control has became inactive."));
                this.f1594c = null;
            }
        }
    }
}
