package androidx.camera.camera2.b;

import android.graphics.PointF;
import android.graphics.Rect;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.MeteringRectangle;
import android.os.Build;
import android.util.Rational;
import androidx.c.a.b;
import androidx.camera.a.a.l;
import androidx.camera.a.a.v;
import androidx.camera.a.i;
import androidx.camera.camera2.a.a;
import androidx.camera.camera2.b.d;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
class aa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Executor f1459a;
    private final d k;
    private final ScheduledExecutorService l;
    private ScheduledFuture<?> o;
    private volatile boolean m = false;
    private boolean n = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Integer f1460b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    long f1461c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f1462d = false;
    boolean e = false;
    private d.c p = null;
    private d.c q = null;
    private MeteringRectangle[] r = new MeteringRectangle[0];
    private MeteringRectangle[] s = new MeteringRectangle[0];
    private MeteringRectangle[] t = new MeteringRectangle[0];
    MeteringRectangle[] f = new MeteringRectangle[0];
    MeteringRectangle[] g = new MeteringRectangle[0];
    MeteringRectangle[] h = new MeteringRectangle[0];
    b.a<androidx.camera.a.t> i = null;
    b.a<Void> j = null;

    private int b() {
        return 1;
    }

    aa(d dVar, ScheduledExecutorService scheduledExecutorService, Executor executor) {
        this.k = dVar;
        this.f1459a = executor;
        this.l = scheduledExecutorService;
    }

    void a(CaptureRequest.Builder builder) {
        this.f = (MeteringRectangle[]) builder.get(CaptureRequest.CONTROL_AF_REGIONS);
        this.g = (MeteringRectangle[]) builder.get(CaptureRequest.CONTROL_AE_REGIONS);
        this.h = (MeteringRectangle[]) builder.get(CaptureRequest.CONTROL_AWB_REGIONS);
    }

    void a(boolean z) {
        if (z == this.m) {
            return;
        }
        this.m = z;
        if (this.m) {
            return;
        }
        a();
    }

    void a(a.C0028a c0028a) {
        c0028a.a(CaptureRequest.CONTROL_AF_MODE, Integer.valueOf(this.k.b(this.n ? 1 : 4)));
        if (this.r.length != 0) {
            c0028a.a(CaptureRequest.CONTROL_AF_REGIONS, this.r);
        }
        if (this.s.length != 0) {
            c0028a.a(CaptureRequest.CONTROL_AE_REGIONS, this.s);
        }
        if (this.t.length != 0) {
            c0028a.a(CaptureRequest.CONTROL_AWB_REGIONS, this.t);
        }
    }

    private static boolean a(androidx.camera.a.ak akVar) {
        return akVar.a() >= 0.0f && akVar.a() <= 1.0f && akVar.b() >= 0.0f && akVar.b() <= 1.0f;
    }

    private static PointF a(androidx.camera.a.ak akVar, Rational rational, Rational rational2) {
        if (akVar.d() != null) {
            rational2 = akVar.d();
        }
        PointF pointF = new PointF(akVar.a(), akVar.b());
        if (!rational2.equals(rational)) {
            if (rational2.compareTo(rational) > 0) {
                float fDoubleValue = (float) (rational2.doubleValue() / rational.doubleValue());
                pointF.y = (((float) ((((double) fDoubleValue) - 1.0d) / 2.0d)) + pointF.y) * (1.0f / fDoubleValue);
            } else {
                float fDoubleValue2 = (float) (rational.doubleValue() / rational2.doubleValue());
                pointF.x = (((float) ((((double) fDoubleValue2) - 1.0d) / 2.0d)) + pointF.x) * (1.0f / fDoubleValue2);
            }
        }
        return pointF;
    }

    private static MeteringRectangle a(androidx.camera.a.ak akVar, PointF pointF, Rect rect) {
        int iWidth = (int) (rect.left + (pointF.x * rect.width()));
        int iHeight = (int) (rect.top + (pointF.y * rect.height()));
        int iC = ((int) (akVar.c() * rect.width())) / 2;
        int iC2 = ((int) (akVar.c() * rect.height())) / 2;
        Rect rect2 = new Rect(iWidth - iC, iHeight - iC2, iWidth + iC, iHeight + iC2);
        rect2.left = a(rect2.left, rect.right, rect.left);
        rect2.right = a(rect2.right, rect.right, rect.left);
        rect2.top = a(rect2.top, rect.bottom, rect.top);
        rect2.bottom = a(rect2.bottom, rect.bottom, rect.top);
        return new MeteringRectangle(rect2, com.a.a.a.k.DEFAULT_IMAGE_TIMEOUT_MS);
    }

    private static int a(int i, int i2, int i3) {
        return Math.min(Math.max(i, i3), i2);
    }

    com.google.a.a.a.a<androidx.camera.a.t> a(final androidx.camera.a.s sVar, final Rational rational) {
        return androidx.c.a.b.a(new b.c() { // from class: androidx.camera.camera2.b.-$$Lambda$aa$q18CAgiuP7udXNQFyrrYqlv-io8
            @Override // androidx.c.a.b.c
            public final Object attachCompleter(b.a aVar) {
                return this.f$0.a(sVar, rational, aVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object a(final androidx.camera.a.s sVar, final Rational rational, final b.a aVar) throws Exception {
        this.f1459a.execute(new Runnable() { // from class: androidx.camera.camera2.b.-$$Lambda$aa$J7S2jWOsnaw5LJHwWCHtDres4mg
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.b(aVar, sVar, rational);
            }
        });
        return "startFocusAndMetering";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(b.a aVar, androidx.camera.a.s sVar, Rational rational) {
        a((b.a<androidx.camera.a.t>) aVar, sVar, rational);
    }

    void a(b.a<androidx.camera.a.t> aVar, androidx.camera.a.s sVar, Rational rational) {
        if (!this.m) {
            aVar.a(new i.a("Camera is not active."));
            return;
        }
        if (sVar.b().isEmpty() && sVar.c().isEmpty() && sVar.d().isEmpty()) {
            aVar.a(new IllegalArgumentException("No AF/AE/AWB MeteringPoints are added."));
            return;
        }
        int iMin = Math.min(sVar.b().size(), this.k.p());
        int iMin2 = Math.min(sVar.c().size(), this.k.q());
        int iMin3 = Math.min(sVar.d().size(), this.k.r());
        if (iMin + iMin2 + iMin3 <= 0) {
            aVar.a(new IllegalArgumentException("None of the specified AF/AE/AWB MeteringPoints is supported on this camera."));
            return;
        }
        ArrayList<androidx.camera.a.ak> arrayList = new ArrayList();
        ArrayList<androidx.camera.a.ak> arrayList2 = new ArrayList();
        ArrayList<androidx.camera.a.ak> arrayList3 = new ArrayList();
        if (iMin > 0) {
            arrayList.addAll(sVar.b().subList(0, iMin));
        }
        if (iMin2 > 0) {
            arrayList2.addAll(sVar.c().subList(0, iMin2));
        }
        if (iMin3 > 0) {
            arrayList3.addAll(sVar.d().subList(0, iMin3));
        }
        Rect rectM = this.k.m();
        Rational rational2 = new Rational(rectM.width(), rectM.height());
        if (rational == null) {
            rational = rational2;
        }
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        for (androidx.camera.a.ak akVar : arrayList) {
            if (a(akVar)) {
                MeteringRectangle meteringRectangleA = a(akVar, a(akVar, rational2, rational), rectM);
                if (meteringRectangleA.getWidth() != 0 && meteringRectangleA.getHeight() != 0) {
                    arrayList4.add(meteringRectangleA);
                }
            }
        }
        for (androidx.camera.a.ak akVar2 : arrayList2) {
            if (a(akVar2)) {
                MeteringRectangle meteringRectangleA2 = a(akVar2, a(akVar2, rational2, rational), rectM);
                if (meteringRectangleA2.getWidth() != 0 && meteringRectangleA2.getHeight() != 0) {
                    arrayList5.add(meteringRectangleA2);
                }
            }
        }
        for (androidx.camera.a.ak akVar3 : arrayList3) {
            if (a(akVar3)) {
                MeteringRectangle meteringRectangleA3 = a(akVar3, a(akVar3, rational2, rational), rectM);
                if (meteringRectangleA3.getWidth() != 0 && meteringRectangleA3.getHeight() != 0) {
                    arrayList6.add(meteringRectangleA3);
                }
            }
        }
        if (arrayList4.isEmpty() && arrayList5.isEmpty() && arrayList6.isEmpty()) {
            aVar.a(new IllegalArgumentException("None of the specified AF/AE/AWB MeteringPoints are valid."));
            return;
        }
        a("Cancelled by another startFocusAndMetering()");
        b("Cancelled by another startFocusAndMetering()");
        c();
        this.i = aVar;
        a((MeteringRectangle[]) arrayList4.toArray(new MeteringRectangle[0]), (MeteringRectangle[]) arrayList5.toArray(new MeteringRectangle[0]), (MeteringRectangle[]) arrayList6.toArray(new MeteringRectangle[0]), sVar);
    }

    void a(final b.a<androidx.camera.a.a.i> aVar) {
        if (!this.m) {
            if (aVar != null) {
                aVar.a(new i.a("Camera is not active."));
                return;
            }
            return;
        }
        v.a aVar2 = new v.a();
        aVar2.a(b());
        aVar2.a(true);
        a.C0028a c0028a = new a.C0028a();
        c0028a.a(CaptureRequest.CONTROL_AF_TRIGGER, 1);
        aVar2.b(c0028a.b());
        aVar2.a(new androidx.camera.a.a.e() { // from class: androidx.camera.camera2.b.aa.1
            @Override // androidx.camera.a.a.e
            public void a(androidx.camera.a.a.i iVar) {
                b.a aVar3 = aVar;
                if (aVar3 != null) {
                    aVar3.a(iVar);
                }
            }

            @Override // androidx.camera.a.a.e
            public void a(androidx.camera.a.a.g gVar) {
                b.a aVar3 = aVar;
                if (aVar3 != null) {
                    aVar3.a((Throwable) new l.a(gVar));
                }
            }

            @Override // androidx.camera.a.a.e
            public void a() {
                b.a aVar3 = aVar;
                if (aVar3 != null) {
                    aVar3.a((Throwable) new i.a("Camera is closed"));
                }
            }
        });
        this.k.b(Collections.singletonList(aVar2.c()));
    }

    void b(final b.a<androidx.camera.a.a.i> aVar) {
        if (!this.m) {
            if (aVar != null) {
                aVar.a(new i.a("Camera is not active."));
                return;
            }
            return;
        }
        v.a aVar2 = new v.a();
        aVar2.a(b());
        aVar2.a(true);
        a.C0028a c0028a = new a.C0028a();
        c0028a.a(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 1);
        aVar2.b(c0028a.b());
        aVar2.a(new androidx.camera.a.a.e() { // from class: androidx.camera.camera2.b.aa.2
            @Override // androidx.camera.a.a.e
            public void a(androidx.camera.a.a.i iVar) {
                b.a aVar3 = aVar;
                if (aVar3 != null) {
                    aVar3.a(iVar);
                }
            }

            @Override // androidx.camera.a.a.e
            public void a(androidx.camera.a.a.g gVar) {
                b.a aVar3 = aVar;
                if (aVar3 != null) {
                    aVar3.a((Throwable) new l.a(gVar));
                }
            }

            @Override // androidx.camera.a.a.e
            public void a() {
                b.a aVar3 = aVar;
                if (aVar3 != null) {
                    aVar3.a((Throwable) new i.a("Camera is closed"));
                }
            }
        });
        this.k.b(Collections.singletonList(aVar2.c()));
    }

    void a(boolean z, boolean z2) {
        if (this.m) {
            v.a aVar = new v.a();
            aVar.a(true);
            aVar.a(b());
            a.C0028a c0028a = new a.C0028a();
            if (z) {
                c0028a.a(CaptureRequest.CONTROL_AF_TRIGGER, 2);
            }
            if (Build.VERSION.SDK_INT >= 23 && z2) {
                c0028a.a(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 2);
            }
            aVar.b(c0028a.b());
            this.k.b(Collections.singletonList(aVar.c()));
        }
    }

    private void c() {
        ScheduledFuture<?> scheduledFuture = this.o;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.o = null;
        }
    }

    private static int a(MeteringRectangle[] meteringRectangleArr) {
        if (meteringRectangleArr == null) {
            return 0;
        }
        return meteringRectangleArr.length;
    }

    private static boolean a(MeteringRectangle[] meteringRectangleArr, MeteringRectangle[] meteringRectangleArr2) {
        if (a(meteringRectangleArr) == 0 && a(meteringRectangleArr2) == 0) {
            return true;
        }
        if (a(meteringRectangleArr) != a(meteringRectangleArr2)) {
            return false;
        }
        if (meteringRectangleArr != null && meteringRectangleArr2 != null) {
            for (int i = 0; i < meteringRectangleArr.length; i++) {
                if (!meteringRectangleArr[i].equals(meteringRectangleArr2[i])) {
                    return false;
                }
            }
        }
        return true;
    }

    private boolean d() {
        return this.k.b(1) == 1;
    }

    private void b(boolean z) {
        b.a<androidx.camera.a.t> aVar = this.i;
        if (aVar != null) {
            aVar.a(androidx.camera.a.t.a(z));
            this.i = null;
        }
    }

    private void a(String str) {
        this.k.a(this.p);
        b.a<androidx.camera.a.t> aVar = this.i;
        if (aVar != null) {
            aVar.a(new i.a(str));
            this.i = null;
        }
    }

    private void b(String str) {
        this.k.a(this.q);
        b.a<Void> aVar = this.j;
        if (aVar != null) {
            aVar.a(new i.a(str));
            this.j = null;
        }
    }

    private void e() {
        b.a<Void> aVar = this.j;
        if (aVar != null) {
            aVar.a((Void) null);
            this.j = null;
        }
    }

    private void a(final MeteringRectangle[] meteringRectangleArr, final MeteringRectangle[] meteringRectangleArr2, final MeteringRectangle[] meteringRectangleArr3, androidx.camera.a.s sVar) {
        this.k.a(this.p);
        c();
        this.r = meteringRectangleArr;
        this.s = meteringRectangleArr2;
        this.t = meteringRectangleArr3;
        if (f()) {
            this.n = true;
            this.f1462d = false;
            this.e = false;
            this.k.l();
            a((b.a<androidx.camera.a.a.i>) null);
        } else {
            this.n = false;
            this.f1462d = true;
            this.e = false;
            this.k.l();
        }
        this.f1460b = 0;
        final boolean zD = d();
        d.c cVar = new d.c() { // from class: androidx.camera.camera2.b.-$$Lambda$aa$se3scevwlMS9IrAkEus16pwkV2Q
            @Override // androidx.camera.camera2.b.d.c
            public final boolean onCaptureResult(TotalCaptureResult totalCaptureResult) {
                return this.f$0.a(zD, meteringRectangleArr, meteringRectangleArr2, meteringRectangleArr3, totalCaptureResult);
            }
        };
        this.p = cVar;
        this.k.b(cVar);
        if (sVar.e()) {
            final long j = this.f1461c + 1;
            this.f1461c = j;
            this.o = this.l.schedule(new Runnable() { // from class: androidx.camera.camera2.b.-$$Lambda$aa$TomHZACrxpfaJCum5ZkS-kgNYB0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.a(j);
                }
            }, sVar.a(), TimeUnit.MILLISECONDS);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean a(boolean z, MeteringRectangle[] meteringRectangleArr, MeteringRectangle[] meteringRectangleArr2, MeteringRectangle[] meteringRectangleArr3, TotalCaptureResult totalCaptureResult) {
        Integer num = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_STATE);
        if (f()) {
            if (!z || num == null) {
                this.e = true;
                this.f1462d = true;
            } else if (this.f1460b.intValue() == 3) {
                if (num.intValue() == 4) {
                    this.e = true;
                    this.f1462d = true;
                } else if (num.intValue() == 5) {
                    this.e = false;
                    this.f1462d = true;
                }
            }
        }
        if (this.f1462d && totalCaptureResult.getRequest() != null) {
            if (meteringRectangleArr.length == 0) {
                meteringRectangleArr = this.f;
            }
            if (meteringRectangleArr2.length == 0) {
                meteringRectangleArr2 = this.g;
            }
            if (meteringRectangleArr3.length == 0) {
                meteringRectangleArr3 = this.h;
            }
            CaptureRequest request = totalCaptureResult.getRequest();
            if (a((MeteringRectangle[]) request.get(CaptureRequest.CONTROL_AF_REGIONS), meteringRectangleArr) && a((MeteringRectangle[]) request.get(CaptureRequest.CONTROL_AE_REGIONS), meteringRectangleArr2) && a((MeteringRectangle[]) request.get(CaptureRequest.CONTROL_AWB_REGIONS), meteringRectangleArr3)) {
                b(this.e);
                return true;
            }
        }
        if (!this.f1460b.equals(num) && num != null) {
            this.f1460b = num;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(final long j) {
        this.f1459a.execute(new Runnable() { // from class: androidx.camera.camera2.b.-$$Lambda$aa$Hn04_RVAJhvTyjErcR8gncjeRr8
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.b(j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(long j) {
        if (j == this.f1461c) {
            a();
        }
    }

    private boolean f() {
        return this.r.length > 0;
    }

    void a() {
        c(null);
    }

    void c(b.a<Void> aVar) {
        b("Cancelled by another cancelFocusAndMetering()");
        a("Cancelled by cancelFocusAndMetering()");
        this.j = aVar;
        c();
        if (this.j != null) {
            final int iB = this.k.b(4);
            d.c cVar = new d.c() { // from class: androidx.camera.camera2.b.-$$Lambda$aa$k8hgYEZYW4yzg-g_YaTNpCuS2hA
                @Override // androidx.camera.camera2.b.d.c
                public final boolean onCaptureResult(TotalCaptureResult totalCaptureResult) {
                    return this.f$0.a(iB, totalCaptureResult);
                }
            };
            this.q = cVar;
            this.k.b(cVar);
        }
        if (f()) {
            a(true, false);
        }
        this.r = new MeteringRectangle[0];
        this.s = new MeteringRectangle[0];
        this.t = new MeteringRectangle[0];
        this.n = false;
        this.k.l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean a(int i, TotalCaptureResult totalCaptureResult) {
        Integer num = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_MODE);
        CaptureRequest request = totalCaptureResult.getRequest();
        MeteringRectangle[] meteringRectangleArr = (MeteringRectangle[]) request.get(CaptureRequest.CONTROL_AF_REGIONS);
        MeteringRectangle[] meteringRectangleArr2 = (MeteringRectangle[]) request.get(CaptureRequest.CONTROL_AE_REGIONS);
        MeteringRectangle[] meteringRectangleArr3 = (MeteringRectangle[]) request.get(CaptureRequest.CONTROL_AWB_REGIONS);
        if (num.intValue() != i || !a(meteringRectangleArr, this.f) || !a(meteringRectangleArr2, this.g) || !a(meteringRectangleArr3, this.h)) {
            return false;
        }
        e();
        return true;
    }
}
