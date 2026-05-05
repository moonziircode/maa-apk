package androidx.camera.camera2.b;

import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import android.util.Size;
import android.view.Surface;
import androidx.camera.a.a.an;
import androidx.camera.a.a.av;
import androidx.camera.a.a.bc;
import androidx.camera.a.a.v;
import androidx.camera.a.a.y;
import androidx.camera.a.av;
import androidx.camera.a.b.f;
import androidx.camera.a.b.h;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
class ac {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private androidx.camera.a.a.z f1469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final av f1470b;

    String b() {
        return "MeteringRepeating";
    }

    ac(androidx.camera.camera2.b.a.e eVar) {
        a aVar = new a();
        final SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        Size sizeA = a(eVar);
        androidx.camera.a.ai.a("MeteringRepeating", "MerteringSession SurfaceTexture size: " + sizeA);
        surfaceTexture.setDefaultBufferSize(sizeA.getWidth(), sizeA.getHeight());
        final Surface surface = new Surface(surfaceTexture);
        av.b bVarA = av.b.a((bc<?>) aVar);
        bVarA.a(1);
        androidx.camera.a.a.ai aiVar = new androidx.camera.a.a.ai(surface);
        this.f1469a = aiVar;
        androidx.camera.a.a.a.b.e.a(aiVar.d(), new androidx.camera.a.a.a.b.c<Void>() { // from class: androidx.camera.camera2.b.ac.1
            @Override // androidx.camera.a.a.a.b.c
            public void a(Void r1) {
                surface.release();
                surfaceTexture.release();
            }

            @Override // androidx.camera.a.a.a.b.c
            public void a(Throwable th) {
                throw new IllegalStateException("Future should never fail. Did it get completed by GC?", th);
            }
        }, androidx.camera.a.a.a.a.a.c());
        bVarA.a(this.f1469a);
        this.f1470b = bVarA.b();
    }

    av a() {
        return this.f1470b;
    }

    void c() {
        androidx.camera.a.ai.a("MeteringRepeating", "MeteringRepeating clear!");
        androidx.camera.a.a.z zVar = this.f1469a;
        if (zVar != null) {
            zVar.f();
        }
        this.f1469a = null;
    }

    private static class a implements bc<androidx.camera.a.av> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final androidx.camera.a.a.y f1474a;

        @Override // androidx.camera.a.a.bc
        public /* synthetic */ av.d a(av.d dVar) {
            return bc.CC.$default$a(this, dVar);
        }

        @Override // androidx.camera.a.a.bc
        public /* synthetic */ av a(av avVar) {
            return bc.CC.$default$a(this, avVar);
        }

        @Override // androidx.camera.a.a.bc
        public /* synthetic */ v.b a(v.b bVar) {
            return bc.CC.$default$a(this, bVar);
        }

        @Override // androidx.camera.a.a.bc
        public /* synthetic */ androidx.camera.a.a.v a(androidx.camera.a.a.v vVar) {
            return bc.CC.$default$a(this, vVar);
        }

        @Override // androidx.camera.a.b.h
        public /* synthetic */ av.a a(av.a aVar) {
            return h.CC.$default$a(this, aVar);
        }

        @Override // androidx.camera.a.a.bc
        public /* synthetic */ androidx.camera.a.m a(androidx.camera.a.m mVar) {
            return bc.CC.$default$a(this, mVar);
        }

        @Override // androidx.camera.a.a.bc
        public /* synthetic */ androidx.core.f.a a(androidx.core.f.a aVar) {
            return bc.CC.$default$a(this, aVar);
        }

        @Override // androidx.camera.a.a.au, androidx.camera.a.a.y
        public /* synthetic */ Object a(y.a aVar, y.c cVar) {
            return b_().a(aVar, cVar);
        }

        @Override // androidx.camera.a.a.au, androidx.camera.a.a.y
        public /* synthetic */ Object a(y.a aVar, Object obj) {
            return b_().a((y.a<Object>) aVar, obj);
        }

        @Override // androidx.camera.a.b.f
        public /* synthetic */ String a(String str) {
            return f.CC.$default$a(this, str);
        }

        @Override // androidx.camera.a.a.au, androidx.camera.a.a.y
        public /* synthetic */ void a(String str, y.b bVar) {
            b_().a(str, bVar);
        }

        @Override // androidx.camera.a.a.au, androidx.camera.a.a.y
        public /* synthetic */ boolean a(y.a aVar) {
            return b_().a(aVar);
        }

        @Override // androidx.camera.a.a.au, androidx.camera.a.a.y
        public /* synthetic */ Object b(y.a aVar) {
            return b_().b(aVar);
        }

        @Override // androidx.camera.a.a.bc
        public /* synthetic */ int c(int i) {
            return ((Integer) a(bc.f_, Integer.valueOf(i))).intValue();
        }

        @Override // androidx.camera.a.a.au, androidx.camera.a.a.y
        public /* synthetic */ y.c c(y.a aVar) {
            return b_().c(aVar);
        }

        @Override // androidx.camera.a.a.au, androidx.camera.a.a.y
        public /* synthetic */ Set c() {
            return b_().c();
        }

        @Override // androidx.camera.a.a.ae
        public /* synthetic */ int d() {
            return ((Integer) b(androidx.camera.a.a.ae.g_)).intValue();
        }

        @Override // androidx.camera.a.a.au, androidx.camera.a.a.y
        public /* synthetic */ Set d(y.a aVar) {
            return b_().d(aVar);
        }

        a() {
            an anVarA = an.a();
            anVarA.b(bc.c_, new l());
            this.f1474a = anVarA;
        }

        @Override // androidx.camera.a.a.au
        public androidx.camera.a.a.y b_() {
            return this.f1474a;
        }
    }

    private Size a(androidx.camera.camera2.b.a.e eVar) {
        Size[] outputSizes;
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) eVar.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        if (streamConfigurationMap == null) {
            androidx.camera.a.ai.d("MeteringRepeating", "Can not retrieve SCALER_STREAM_CONFIGURATION_MAP.");
            return new Size(0, 0);
        }
        if (Build.VERSION.SDK_INT < 23) {
            outputSizes = streamConfigurationMap.getOutputSizes(SurfaceTexture.class);
        } else {
            outputSizes = streamConfigurationMap.getOutputSizes(34);
        }
        if (outputSizes == null) {
            androidx.camera.a.ai.d("MeteringRepeating", "Can not get output size list.");
            return new Size(0, 0);
        }
        return (Size) Collections.min(Arrays.asList(outputSizes), new Comparator() { // from class: androidx.camera.camera2.b.-$$Lambda$ac$eNaH8tExPGfg3sVhhvIzIuzTb6g
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ac.a((Size) obj, (Size) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int a(Size size, Size size2) {
        return Long.signum((((long) size.getWidth()) * ((long) size.getHeight())) - (((long) size2.getWidth()) * ((long) size2.getHeight())));
    }
}
