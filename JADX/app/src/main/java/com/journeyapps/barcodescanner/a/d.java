package com.journeyapps.barcodescanner.a;

import android.content.Context;
import android.hardware.Camera;
import android.os.Build;
import android.util.Log;
import com.journeyapps.barcodescanner.o;
import com.journeyapps.barcodescanner.p;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f10984a = "d";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Camera f10985b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Camera.CameraInfo f10986c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.journeyapps.barcodescanner.a.a f10987d;
    private com.google.c.b.a.a e;
    private boolean f;
    private String g;
    private i i;
    private o j;
    private o k;
    private Context m;
    private e h = new e();
    private int l = -1;
    private final a n = new a();

    private final class a implements Camera.PreviewCallback {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private l f10989b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private o f10990c;

        public a() {
        }

        public void a(o oVar) {
            this.f10990c = oVar;
        }

        public void a(l lVar) {
            this.f10989b = lVar;
        }

        @Override // android.hardware.Camera.PreviewCallback
        public void onPreviewFrame(byte[] bArr, Camera camera) {
            o oVar = this.f10990c;
            l lVar = this.f10989b;
            if (oVar == null || lVar == null) {
                Log.d(d.f10984a, "Got preview callback, but no handler or resolution available");
                if (lVar != null) {
                    lVar.a(new Exception("No resolution available"));
                    return;
                }
                return;
            }
            try {
                if (bArr == null) {
                    throw new NullPointerException("No preview data received");
                }
                p pVar = new p(bArr, oVar.f11055a, oVar.f11056b, camera.getParameters().getPreviewFormat(), d.this.g());
                if (d.this.f10986c.facing == 1) {
                    pVar.a(true);
                }
                lVar.a(pVar);
            } catch (RuntimeException e) {
                Log.e(d.f10984a, "Camera preview failed", e);
                lVar.a(e);
            }
        }
    }

    public d(Context context) {
        this.m = context;
    }

    public void a() {
        Camera cameraB = com.google.c.b.a.a.a.a.b(this.h.a());
        this.f10985b = cameraB;
        if (cameraB == null) {
            throw new RuntimeException("Failed to open camera");
        }
        int iA = com.google.c.b.a.a.a.a.a(this.h.a());
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        this.f10986c = cameraInfo;
        Camera.getCameraInfo(iA, cameraInfo);
    }

    public void b() {
        if (this.f10985b == null) {
            throw new RuntimeException("Camera not open");
        }
        m();
    }

    public void a(f fVar) throws IOException {
        fVar.a(this.f10985b);
    }

    public void c() {
        Camera camera = this.f10985b;
        if (camera == null || this.f) {
            return;
        }
        camera.startPreview();
        this.f = true;
        this.f10987d = new com.journeyapps.barcodescanner.a.a(this.f10985b, this.h);
        com.google.c.b.a.a aVar = new com.google.c.b.a.a(this.m, this, this.h);
        this.e = aVar;
        aVar.a();
    }

    public void d() {
        com.journeyapps.barcodescanner.a.a aVar = this.f10987d;
        if (aVar != null) {
            aVar.b();
            this.f10987d = null;
        }
        com.google.c.b.a.a aVar2 = this.e;
        if (aVar2 != null) {
            aVar2.b();
            this.e = null;
        }
        Camera camera = this.f10985b;
        if (camera == null || !this.f) {
            return;
        }
        camera.stopPreview();
        this.n.a((l) null);
        this.f = false;
    }

    public void e() {
        Camera camera = this.f10985b;
        if (camera != null) {
            camera.release();
            this.f10985b = null;
        }
    }

    public boolean f() {
        int i = this.l;
        if (i != -1) {
            return i % 180 != 0;
        }
        throw new IllegalStateException("Rotation not calculated yet. Call configure() first.");
    }

    public int g() {
        return this.l;
    }

    private Camera.Parameters k() {
        Camera.Parameters parameters = this.f10985b.getParameters();
        String str = this.g;
        if (str == null) {
            this.g = parameters.flatten();
        } else {
            parameters.unflatten(str);
        }
        return parameters;
    }

    private void b(boolean z) {
        Camera.Parameters parametersK = k();
        if (parametersK == null) {
            Log.w(f10984a, "Device error: no camera parameters are available. Proceeding without configuration.");
            return;
        }
        String str = f10984a;
        Log.i(str, "Initial camera parameters: " + parametersK.flatten());
        if (z) {
            Log.w(str, "In camera config safe mode -- most settings will not be honored");
        }
        b.a(parametersK, this.h.g(), z);
        if (!z) {
            b.a(parametersK, false);
            if (this.h.b()) {
                b.f(parametersK);
            }
            if (this.h.c()) {
                b.e(parametersK);
            }
            if (this.h.e()) {
                b.d(parametersK);
                b.b(parametersK);
                b.c(parametersK);
            }
        }
        List<o> listA = a(parametersK);
        if (listA.size() == 0) {
            this.j = null;
        } else {
            o oVarA = this.i.a(listA, f());
            this.j = oVarA;
            parametersK.setPreviewSize(oVarA.f11055a, this.j.f11056b);
        }
        if (Build.DEVICE.equals("glass-1")) {
            b.a(parametersK);
        }
        Log.i(str, "Final camera parameters: " + parametersK.flatten());
        this.f10985b.setParameters(parametersK);
    }

    private static List<o> a(Camera.Parameters parameters) {
        List<Camera.Size> supportedPreviewSizes = parameters.getSupportedPreviewSizes();
        ArrayList arrayList = new ArrayList();
        if (supportedPreviewSizes == null) {
            Camera.Size previewSize = parameters.getPreviewSize();
            if (previewSize != null) {
                new o(previewSize.width, previewSize.height);
                arrayList.add(new o(previewSize.width, previewSize.height));
            }
            return arrayList;
        }
        for (Camera.Size size : supportedPreviewSizes) {
            arrayList.add(new o(size.width, size.height));
        }
        return arrayList;
    }

    private int l() {
        int i;
        int iA = this.i.a();
        int i2 = 0;
        if (iA != 0) {
            if (iA == 1) {
                i2 = 90;
            } else if (iA == 2) {
                i2 = 180;
            } else if (iA == 3) {
                i2 = 270;
            }
        }
        if (this.f10986c.facing == 1) {
            i = (360 - ((this.f10986c.orientation + i2) % 360)) % 360;
        } else {
            i = ((this.f10986c.orientation - i2) + 360) % 360;
        }
        Log.i(f10984a, "Camera Display Orientation: " + i);
        return i;
    }

    private void a(int i) {
        this.f10985b.setDisplayOrientation(i);
    }

    private void m() {
        try {
            int iL = l();
            this.l = iL;
            a(iL);
        } catch (Exception unused) {
            Log.w(f10984a, "Failed to set rotation.");
        }
        try {
            b(false);
        } catch (Exception unused2) {
            try {
                b(true);
            } catch (Exception unused3) {
                Log.w(f10984a, "Camera rejected even safe-mode parameters! No configuration");
            }
        }
        Camera.Size previewSize = this.f10985b.getParameters().getPreviewSize();
        if (previewSize == null) {
            this.k = this.j;
        } else {
            this.k = new o(previewSize.width, previewSize.height);
        }
        this.n.a(this.k);
    }

    public o h() {
        if (this.k == null) {
            return null;
        }
        if (f()) {
            return this.k.a();
        }
        return this.k;
    }

    public void a(l lVar) {
        Camera camera = this.f10985b;
        if (camera == null || !this.f) {
            return;
        }
        this.n.a(lVar);
        camera.setOneShotPreviewCallback(this.n);
    }

    public void a(e eVar) {
        this.h = eVar;
    }

    public void a(i iVar) {
        this.i = iVar;
    }

    public void a(boolean z) {
        if (this.f10985b != null) {
            try {
                if (z != i()) {
                    com.journeyapps.barcodescanner.a.a aVar = this.f10987d;
                    if (aVar != null) {
                        aVar.b();
                    }
                    Camera.Parameters parameters = this.f10985b.getParameters();
                    b.a(parameters, z);
                    if (this.h.d()) {
                        b.b(parameters, z);
                    }
                    this.f10985b.setParameters(parameters);
                    com.journeyapps.barcodescanner.a.a aVar2 = this.f10987d;
                    if (aVar2 != null) {
                        aVar2.a();
                    }
                }
            } catch (RuntimeException e) {
                Log.e(f10984a, "Failed to set torch", e);
            }
        }
    }

    public boolean i() {
        String flashMode;
        Camera.Parameters parameters = this.f10985b.getParameters();
        if (parameters == null || (flashMode = parameters.getFlashMode()) == null) {
            return false;
        }
        return "on".equals(flashMode) || "torch".equals(flashMode);
    }
}
