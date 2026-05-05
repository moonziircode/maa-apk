package id.anteraja.maa.agent.view.ui.rsadelivery;

import android.net.Uri;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.camera.a.aa;
import androidx.camera.a.am;
import androidx.camera.a.m;
import androidx.camera.a.z;
import androidx.camera.view.PreviewView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.es;
import id.anteraja.maa.common.utils.ui.FontEditText;
import id.anteraja.maa.common.utils.w;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.i;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.t;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0002J\b\u0010\u0017\u001a\u00020\u0010H\u0002J\u0012\u0010\u0018\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0014J\b\u0010\u001b\u001a\u00020\u0016H\u0014J\b\u0010\u001c\u001a\u00020\u0016H\u0002J\b\u0010\u001d\u001a\u00020\u0016H\u0002R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lid/anteraja/maa/agent/view/ui/rsadelivery/DeliveryPodPicActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityPodPicBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityPodPicBinding;", "binding$delegate", "Lkotlin/Lazy;", "cameraExecutor", "Ljava/util/concurrent/ExecutorService;", "cameraProvider", "Landroidx/camera/lifecycle/ProcessCameraProvider;", "imageCapture", "Landroidx/camera/core/ImageCapture;", "outputDirectory", "Ljava/io/File;", "aspectRatio", BuildConfig.FLAVOR, "width", "height", "bindViewEvent", BuildConfig.FLAVOR, "getOutputDirectory", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "startCamera", "takePhoto", "Companion", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class DeliveryPodPicActivity extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f16157a = {t.a(new r(t.b(DeliveryPodPicActivity.class), "binding", "getBinding()Lid/anteraja/maa/agent/databinding/ActivityPodPicBinding;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f16158b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f16159c = i.a(new f());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private z f16160d;
    private File e;
    private ExecutorService f;
    private androidx.camera.lifecycle.b g;
    private HashMap h;

    /* JADX INFO: Access modifiers changed from: private */
    public final es a() {
        Lazy lazy = this.f16159c;
        KProperty kProperty = f16157a[0];
        return (es) lazy.b();
    }

    public View a(int i) {
        if (this.h == null) {
            this.h = new HashMap();
        }
        View view = (View) this.h.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        this.h.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/agent/databinding/ActivityPodPicBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class f extends Lambda implements Function0<es> {
        f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final es a() {
            return es.a(DeliveryPodPicActivity.this.getLayoutInflater());
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lid/anteraja/maa/agent/view/ui/rsadelivery/DeliveryPodPicActivity$Companion;", BuildConfig.FLAVOR, "()V", "RATIO_16_9_VALUE", BuildConfig.FLAVOR, "RATIO_4_3_VALUE", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        es esVarA = a();
        j.a((Object) esVarA, "binding");
        setContentView(esVarA.d());
        this.e = d();
        c();
        b();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            DeliveryPodPicActivity.this.e();
        }
    }

    private final void b() {
        a().f11391d.setOnClickListener(new b());
        a().e.setOnClickListener(new c());
        a().f.setOnClickListener(new d());
        a().f11390c.setOnClickListener(new e());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            j.a((Object) view, "it");
            view.setVisibility(8);
            FontEditText fontEditText = DeliveryPodPicActivity.this.a().f;
            j.a((Object) fontEditText, "binding.btnNext");
            fontEditText.setEnabled(false);
            DeliveryPodPicActivity.this.c();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            DeliveryPodPicActivity.this.startActivity(w.b(DeliveryPodPicActivity.this, DeliveryPodSignActivity.class));
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            DeliveryPodPicActivity.this.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c() {
        DeliveryPodPicActivity deliveryPodPicActivity = this;
        com.google.a.a.a.a<androidx.camera.lifecycle.b> aVarA = androidx.camera.lifecycle.b.a(deliveryPodPicActivity);
        j.a((Object) aVarA, "ProcessCameraProvider.getInstance(this)");
        aVarA.a(new g(aVarA), androidx.core.content.a.d(deliveryPodPicActivity));
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "run"}, k = 3, mv = {1, 1, 15})
    static final class g implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.a.a.a.a f16167b;

        g(com.google.a.a.a.a aVar) {
            this.f16167b = aVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            PreviewView previewView = DeliveryPodPicActivity.this.a().h;
            j.a((Object) previewView, "binding.viewFinder");
            previewView.getDisplay().getRealMetrics(displayMetrics);
            int iA = DeliveryPodPicActivity.this.a(displayMetrics.widthPixels, displayMetrics.heightPixels);
            PreviewView previewView2 = DeliveryPodPicActivity.this.a().h;
            j.a((Object) previewView2, "binding.viewFinder");
            Display display = previewView2.getDisplay();
            j.a((Object) display, "binding.viewFinder.display");
            am amVarC = new am.a().a(iA).d(display.getRotation()).c();
            PreviewView previewView3 = DeliveryPodPicActivity.this.a().h;
            j.a((Object) previewView3, "binding.viewFinder");
            amVarC.a(previewView3.getSurfaceProvider());
            j.a((Object) amVarC, "Preview.Builder()\n      …ovider)\n                }");
            DeliveryPodPicActivity.this.g = (androidx.camera.lifecycle.b) this.f16167b.get();
            am amVarC2 = new am.a().c();
            PreviewView previewView4 = (PreviewView) DeliveryPodPicActivity.this.a(b.f.ur);
            j.a((Object) previewView4, "viewFinder");
            amVarC2.a(previewView4.getSurfaceProvider());
            j.a((Object) amVarC2, "Preview.Builder()\n      …ovider)\n                }");
            DeliveryPodPicActivity.this.f16160d = new z.a().c();
            m mVar = m.f1227b;
            j.a((Object) mVar, "CameraSelector.DEFAULT_BACK_CAMERA");
            try {
                androidx.camera.lifecycle.b bVar = DeliveryPodPicActivity.this.g;
                if (bVar != null) {
                    bVar.a();
                }
                androidx.camera.lifecycle.b bVar2 = DeliveryPodPicActivity.this.g;
                if (bVar2 != null) {
                    DeliveryPodPicActivity deliveryPodPicActivity = DeliveryPodPicActivity.this;
                    bVar2.a(deliveryPodPicActivity, mVar, amVarC, deliveryPodPicActivity.f16160d);
                }
            } catch (Exception e) {
                Log.e("TAG", "Use case binding failed", e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int a(int i, int i2) {
        double dLog = Math.log(((double) Math.max(i, i2)) / ((double) Math.min(i, i2)));
        return Math.abs(dLog - Math.log(1.3333333333333333d)) <= Math.abs(dLog - Math.log(1.7777777777777777d)) ? 0 : 1;
    }

    private final File d() {
        File file;
        File[] externalMediaDirs = getExternalMediaDirs();
        j.a((Object) externalMediaDirs, "externalMediaDirs");
        File file2 = (File) kotlin.collections.d.b(externalMediaDirs);
        if (file2 != null) {
            file = new File(file2, getPackageName());
            file.mkdirs();
        } else {
            file = null;
        }
        if (file != null && file.exists()) {
            return file;
        }
        File filesDir = getFilesDir();
        j.a((Object) filesDir, "filesDir");
        return filesDir;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        z zVar = this.f16160d;
        if (zVar != null) {
            File file = this.e;
            if (file == null) {
                j.b("outputDirectory");
            }
            File file2 = new File(file, new SimpleDateFormat("maa", Locale.US).format(Long.valueOf(System.currentTimeMillis())) + ".jpg");
            z.j jVarA = new z.j.a(file2).a();
            j.a((Object) jVarA, "ImageCapture.OutputFileO…uilder(photoFile).build()");
            zVar.b(jVarA, androidx.core.content.a.d(this), new h(file2));
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"id/anteraja/maa/agent/view/ui/rsadelivery/DeliveryPodPicActivity$takePhoto$1", "Landroidx/camera/core/ImageCapture$OnImageSavedCallback;", "onError", BuildConfig.FLAVOR, "exc", "Landroidx/camera/core/ImageCaptureException;", "onImageSaved", "output", "Landroidx/camera/core/ImageCapture$OutputFileResults;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class h implements z.i {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ File f16169b;

        h(File file) {
            this.f16169b = file;
        }

        @Override // androidx.camera.a.z.i
        public void a(aa aaVar) {
            j.c(aaVar, "exc");
            Log.e("TAG", "Photo capture failed: " + aaVar.getMessage(), aaVar);
        }

        @Override // androidx.camera.a.z.i
        public void a(z.k kVar) {
            j.c(kVar, "output");
            androidx.camera.lifecycle.b bVar = DeliveryPodPicActivity.this.g;
            if (bVar != null) {
                bVar.a();
            }
            Uri uriFromFile = Uri.fromFile(this.f16169b);
            AppCompatImageView appCompatImageView = DeliveryPodPicActivity.this.a().e;
            j.a((Object) appCompatImageView, "binding.btnClose");
            appCompatImageView.setVisibility(0);
            FontEditText fontEditText = DeliveryPodPicActivity.this.a().f;
            j.a((Object) fontEditText, "binding.btnNext");
            fontEditText.setEnabled(true);
            Log.d("TAG-URI", "Photo capture succeeded: " + uriFromFile);
        }
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        androidx.camera.lifecycle.b bVar = this.g;
        if (bVar != null) {
            bVar.a();
        }
        ExecutorService executorService = this.f;
        if (executorService == null) {
            j.b("cameraExecutor");
        }
        executorService.shutdown();
    }
}
