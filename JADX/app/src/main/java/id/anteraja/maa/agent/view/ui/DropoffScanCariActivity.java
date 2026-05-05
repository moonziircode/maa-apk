package id.anteraja.maa.agent.view.ui;

import android.content.Intent;
import android.media.Image;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import androidx.camera.a.am;
import androidx.camera.a.aw;
import androidx.camera.a.m;
import androidx.camera.a.v;
import androidx.camera.view.PreviewView;
import androidx.databinding.ViewDataBinding;
import com.karumi.dexter.BuildConfig;
import d.a.a;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.fd;
import id.anteraja.maa.agent.viewmodel.MaaDropoffScanCariViewModel;
import id.anteraja.maa.common.model.DataQrCode;
import id.anteraja.maa.common.utils.Button;
import id.anteraja.maa.common.utils.CustomDialogListener;
import id.anteraja.maa.common.utils.UiHelper;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.b.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000y\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0011\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u000fH\u0003J\u0006\u0010$\u001a\u00020\"J\u0006\u0010%\u001a\u00020\"J\b\u0010&\u001a\u00020'H\u0002J\u0010\u0010(\u001a\u00020\"2\u0006\u0010)\u001a\u00020\u0014H\u0002J\u0012\u0010*\u001a\u00020\"2\b\u0010+\u001a\u0004\u0018\u00010,H\u0014J\b\u0010-\u001a\u00020\"H\u0014J-\u0010.\u001a\u00020\"2\u0006\u0010/\u001a\u00020\u001a2\u000e\u00100\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u0014012\u0006\u00102\u001a\u000203H\u0016¢\u0006\u0002\u00104J\b\u00105\u001a\u00020\"H\u0014J\u0018\u00106\u001a\u00020\"2\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:H\u0003J\u0010\u0010;\u001a\u00020\"2\u0006\u0010<\u001a\u00020\u0014H\u0002J\b\u0010=\u001a\u00020\"H\u0002J\b\u0010>\u001a\u00020\"H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n \r*\u0004\u0018\u00010\f0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001b\u0010\u0019\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001cR\u000e\u0010\u001f\u001a\u00020 X\u0082.¢\u0006\u0002\n\u0000¨\u0006?"}, d2 = {"Lid/anteraja/maa/agent/view/ui/DropoffScanCariActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityRevampDropoffScanCariRevampBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityRevampDropoffScanCariRevampBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/ActivityRevampDropoffScanCariRevampBinding;)V", "camera", "Landroidx/camera/core/Camera;", "cameraExecutor", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "cameraProvider", "Landroidx/camera/lifecycle/ProcessCameraProvider;", "rescanListener", "id/anteraja/maa/agent/view/ui/DropoffScanCariActivity$rescanListener$1", "Lid/anteraja/maa/agent/view/ui/DropoffScanCariActivity$rescanListener$1;", "scanResult", BuildConfig.FLAVOR, "getScanResult", "()Ljava/lang/String;", "setScanResult", "(Ljava/lang/String;)V", "screenAspectRatio", BuildConfig.FLAVOR, "getScreenAspectRatio", "()I", "screenAspectRatio$delegate", "Lkotlin/Lazy;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaDropoffScanCariViewModel;", "bindPreview", BuildConfig.FLAVOR, "camProvider", "bindViewEvent", "bindViewModel", "isCameraPermissionGranted", BuildConfig.FLAVOR, "navigateToSearchOrderScreen", "code", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onRequestPermissionsResult", "requestCode", "permissions", BuildConfig.FLAVOR, "grantResults", BuildConfig.FLAVOR, "(I[Ljava/lang/String;[I)V", "onResume", "processImageProxy", "barcodeScanner", "Lcom/google/mlkit/vision/barcode/BarcodeScanner;", "imageProxy", "Landroidx/camera/core/ImageProxy;", "rescanDialog", "message", "startCamera", "unknownQrCode", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class DropoffScanCariActivity extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f13280a = {kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(DropoffScanCariActivity.class), "screenAspectRatio", "getScreenAspectRatio()I"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public fd f13281b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MaaDropoffScanCariViewModel f13282c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private androidx.camera.a.g f13283d;
    private androidx.camera.lifecycle.b e;
    private final Lazy f = kotlin.i.a(new i());
    private final ExecutorService g = Executors.newSingleThreadExecutor();
    private final h h = new h();

    private final int d() {
        Lazy lazy = this.f;
        KProperty kProperty = f13280a[0];
        return ((Number) lazy.b()).intValue();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "invoke"}, k = 3, mv = {1, 1, 15})
    static final class i extends Lambda implements Function0<Integer> {
        i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* synthetic */ Integer a() {
            return Integer.valueOf(b());
        }

        public final int b() {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            PreviewView previewView = DropoffScanCariActivity.this.a().i;
            kotlin.jvm.internal.j.a((Object) previewView, "binding.previewView");
            previewView.getDisplay().getRealMetrics(displayMetrics);
            return id.anteraja.maa.common.utils.b.a.a(displayMetrics);
        }
    }

    public static final /* synthetic */ MaaDropoffScanCariViewModel a(DropoffScanCariActivity dropoffScanCariActivity) {
        MaaDropoffScanCariViewModel maaDropoffScanCariViewModel = dropoffScanCariActivity.f13282c;
        if (maaDropoffScanCariViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaDropoffScanCariViewModel;
    }

    public static final /* synthetic */ androidx.camera.lifecycle.b b(DropoffScanCariActivity dropoffScanCariActivity) {
        androidx.camera.lifecycle.b bVar = dropoffScanCariActivity.e;
        if (bVar == null) {
            kotlin.jvm.internal.j.b("cameraProvider");
        }
        return bVar;
    }

    public final fd a() {
        fd fdVar = this.f13281b;
        if (fdVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return fdVar;
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) throws InterruptedException {
        super.onCreate(savedInstanceState);
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(this, b.g.aM);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte…can_cari_revamp\n        )");
        this.f13281b = (fd) viewDataBindingA;
        androidx.lifecycle.ae aeVarA = new androidx.lifecycle.ah(this).a(MaaDropoffScanCariViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(this).…ariViewModel::class.java)");
        this.f13282c = (MaaDropoffScanCariViewModel) aeVarA;
        fd fdVar = this.f13281b;
        if (fdVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        MaaDropoffScanCariViewModel maaDropoffScanCariViewModel = this.f13282c;
        if (maaDropoffScanCariViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        fdVar.a(maaDropoffScanCariViewModel);
        fd fdVar2 = this.f13281b;
        if (fdVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        fdVar2.a((androidx.lifecycle.p) this);
        b();
        c();
        Thread.sleep(100L);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            DropoffScanCariActivity.this.onBackPressed();
        }
    }

    public final void b() {
        fd fdVar = this.f13281b;
        if (fdVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        fdVar.f11406c.setOnClickListener(new b());
        fd fdVar2 = this.f13281b;
        if (fdVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        fdVar2.f11407d.setOnClickListener(new c());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            String strA = DropoffScanCariActivity.a(DropoffScanCariActivity.this).c().a();
            if (!(strA == null || strA.length() == 0)) {
                DropoffScanCariActivity dropoffScanCariActivity = DropoffScanCariActivity.this;
                String strA2 = DropoffScanCariActivity.a(dropoffScanCariActivity).c().a();
                if (strA2 == null) {
                    strA2 = BuildConfig.FLAVOR;
                }
                dropoffScanCariActivity.b(strA2);
                return;
            }
            DropoffScanCariActivity.a(DropoffScanCariActivity.this).e().b("Kolom input harus diisi");
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "error", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements androidx.lifecycle.x<String> {
        d() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            DropoffScanCariActivity.this.a(str);
        }
    }

    public final void c() {
        MaaDropoffScanCariViewModel maaDropoffScanCariViewModel = this.f13282c;
        if (maaDropoffScanCariViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaDropoffScanCariViewModel.b().a(this, new d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str) {
        Integer numValueOf = Integer.valueOf(b.e.u);
        String string = getString(b.l.B);
        kotlin.jvm.internal.j.a((Object) string, "getString(R.string.maa_btn_rescan)");
        id.anteraja.maa.common.utils.m.b(this, false, (32 & 4) != 0 ? (Integer) null : numValueOf, str, (32 & 16) != 0 ? "Yes" : string, (32 & 32) != 0 ? "No" : null, (32 & 64) != 0, this.h);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/DropoffScanCariActivity$rescanListener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class h implements CustomDialogListener {
        h() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (m.$EnumSwitchMapping$0[button.ordinal()] != 1) {
                return;
            }
            DropoffScanCariActivity.this.e();
        }
    }

    @Override // androidx.fragment.app.f, androidx.activity.b, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        kotlin.jvm.internal.j.c(permissions, "permissions");
        kotlin.jvm.internal.j.c(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 1011) {
            boolean z = true;
            if (!(grantResults.length == 0)) {
                int length = grantResults.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        z = false;
                        break;
                    } else {
                        if (grantResults[i2] == -1) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
                if (!z) {
                    return;
                }
            }
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        DropoffScanCariActivity dropoffScanCariActivity = this;
        com.google.a.a.a.a<androidx.camera.lifecycle.b> aVarA = androidx.camera.lifecycle.b.a(dropoffScanCariActivity);
        kotlin.jvm.internal.j.a((Object) aVarA, "ProcessCameraProvider.getInstance(this)");
        aVarA.a(new j(aVarA), androidx.core.content.a.d(dropoffScanCariActivity));
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "run"}, k = 3, mv = {1, 1, 15})
    static final class j implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.a.a.a.a f13307b;

        j(com.google.a.a.a.a aVar) {
            this.f13307b = aVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            try {
                androidx.camera.lifecycle.b bVar = (androidx.camera.lifecycle.b) this.f13307b.get();
                DropoffScanCariActivity dropoffScanCariActivity = DropoffScanCariActivity.this;
                kotlin.jvm.internal.j.a((Object) bVar, "cameraProvider");
                dropoffScanCariActivity.a(bVar);
            } catch (RuntimeException unused) {
                UiHelper uiHelper = UiHelper.f16652a;
                View viewD = DropoffScanCariActivity.this.a().d();
                kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
                uiHelper.a(viewD, "Scanner tidak didukung, mohon input manual");
            }
        }
    }

    private final boolean f() {
        return androidx.core.content.a.b(getBaseContext(), "android.permission.CAMERA") == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(androidx.camera.lifecycle.b bVar) {
        this.e = bVar;
        try {
            am.a aVar = new am.a();
            fd fdVar = this.f13281b;
            if (fdVar == null) {
                kotlin.jvm.internal.j.b("binding");
            }
            PreviewView previewView = fdVar.i;
            kotlin.jvm.internal.j.a((Object) previewView, "binding.previewView");
            Display display = previewView.getDisplay();
            kotlin.jvm.internal.j.a((Object) display, "binding.previewView.display");
            androidx.camera.a.am amVarC = aVar.d(display.getRotation()).a(d()).c();
            fd fdVar2 = this.f13281b;
            if (fdVar2 == null) {
                kotlin.jvm.internal.j.b("binding");
            }
            PreviewView previewView2 = fdVar2.i;
            kotlin.jvm.internal.j.a((Object) previewView2, "binding.previewView");
            amVarC.a(previewView2.getSurfaceProvider());
            kotlin.jvm.internal.j.a((Object) amVarC, "Preview.Builder()\n      …ovider)\n                }");
            com.google.mlkit.vision.barcode.b bVarA = com.google.mlkit.vision.barcode.d.a();
            kotlin.jvm.internal.j.a((Object) bVarA, "BarcodeScanning.getClient()");
            v.c cVar = new v.c();
            fd fdVar3 = this.f13281b;
            if (fdVar3 == null) {
                kotlin.jvm.internal.j.b("binding");
            }
            PreviewView previewView3 = fdVar3.i;
            kotlin.jvm.internal.j.a((Object) previewView3, "binding.previewView");
            Display display2 = previewView3.getDisplay();
            kotlin.jvm.internal.j.a((Object) display2, "binding.previewView.display");
            androidx.camera.a.v vVarC = cVar.d(display2.getRotation()).a(d()).c();
            vVarC.a(this.g, new a(bVarA));
            kotlin.jvm.internal.j.a((Object) vVarC, "ImageAnalysis.Builder()\n…     })\n                }");
            androidx.camera.a.aw awVarA = new aw.a().a(amVarC).a(vVarC).a();
            kotlin.jvm.internal.j.a((Object) awVarA, "UseCaseGroup.Builder().a…ase\n            ).build()");
            androidx.camera.lifecycle.b bVar2 = this.e;
            if (bVar2 == null) {
                kotlin.jvm.internal.j.b("cameraProvider");
            }
            androidx.camera.a.g gVarA = bVar2.a(this, new m.a().a(1).a(), awVarA);
            kotlin.jvm.internal.j.a((Object) gVarA, "cameraProvider.bindToLif…seCaseGroup\n            )");
            this.f13283d = gVarA;
        } catch (Exception e2) {
            a.b bVarA2 = d.a.a.a(">>bindPreview");
            String message = e2.getMessage();
            if (message == null) {
                message = "error unknown";
            }
            bVarA2.c(message, new Object[0]);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "imageProxy", "Landroidx/camera/core/ImageProxy;", "analyze", "id/anteraja/maa/agent/view/ui/DropoffScanCariActivity$bindPreview$analysisUseCase$1$1"}, k = 3, mv = {1, 1, 15})
    static final class a implements v.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.mlkit.vision.barcode.b f13285b;

        a(com.google.mlkit.vision.barcode.b bVar) {
            this.f13285b = bVar;
        }

        @Override // androidx.camera.a.v.a
        public final void analyze(androidx.camera.a.ac acVar) {
            kotlin.jvm.internal.j.c(acVar, "imageProxy");
            DropoffScanCariActivity.this.a(this.f13285b, acVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(com.google.mlkit.vision.barcode.b bVar, androidx.camera.a.ac acVar) {
        Image imageG = acVar.g();
        if (imageG != null) {
            androidx.camera.a.ab abVarF = acVar.f();
            kotlin.jvm.internal.j.a((Object) abVarF, "imageProxy.imageInfo");
            com.google.mlkit.vision.common.a aVarA = com.google.mlkit.vision.common.a.a(imageG, abVarF.c());
            kotlin.jvm.internal.j.a((Object) aVarA, "InputImage.fromMediaImag…mageInfo.rotationDegrees)");
            bVar.a(aVarA).a(new e(acVar, bVar)).a(new f(imageG, this, acVar, bVar)).a(new g(imageG, this, acVar, bVar));
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00060\u0003H\n¢\u0006\u0002\b\u0007¨\u0006\b"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "barcodeList", BuildConfig.FLAVOR, "Lcom/google/mlkit/vision/barcode/Barcode;", "kotlin.jvm.PlatformType", BuildConfig.FLAVOR, "onSuccess", "id/anteraja/maa/agent/view/ui/DropoffScanCariActivity$processImageProxy$1$1"}, k = 3, mv = {1, 1, 15})
    static final class e<TResult> implements com.google.android.gms.j.h<List<com.google.mlkit.vision.barcode.a>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.camera.a.ac f13290b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.google.mlkit.vision.barcode.b f13291c;

        e(androidx.camera.a.ac acVar, com.google.mlkit.vision.barcode.b bVar) {
            this.f13290b = acVar;
            this.f13291c = bVar;
        }

        @Override // com.google.android.gms.j.h
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onSuccess(List<com.google.mlkit.vision.barcode.a> list) {
            List<com.google.mlkit.vision.barcode.a> list2 = list;
            boolean z = true;
            if (list2 == null || list2.isEmpty()) {
                return;
            }
            com.google.mlkit.vision.barcode.a aVar = list.get(0);
            kotlin.jvm.internal.j.a((Object) aVar, "barcodeList[0]");
            String strA = aVar.a();
            if (strA == null || strA.length() == 0) {
                return;
            }
            DropoffScanCariActivity.b(DropoffScanCariActivity.this).a();
            try {
                com.google.mlkit.vision.barcode.a aVar2 = list.get(0);
                kotlin.jvm.internal.j.a((Object) aVar2, "barcodeList[0]");
                int iB = aVar2.b();
                com.google.mlkit.vision.barcode.a aVar3 = list.get(0);
                kotlin.jvm.internal.j.a((Object) aVar3, "barcodeList[0]");
                String strA2 = aVar3.a();
                kotlin.jvm.internal.j.a((Object) strA2, "barcodeList[0].rawValue");
                if (strA2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
                }
                String string = kotlin.text.n.b((CharSequence) strA2).toString();
                if (iB == 1 || iB == 2) {
                    if (string == null) {
                        string = BuildConfig.FLAVOR;
                    }
                } else if (iB != 256) {
                    string = BuildConfig.FLAVOR;
                } else {
                    try {
                        String k5 = ((DataQrCode) new com.google.gson.f().a((String) kotlin.text.n.a((CharSequence) string, new char[]{'='}, false, 0, 6, (Object) null).get(1), DataQrCode.class)).getK5();
                        if (k5 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
                        }
                        string = kotlin.text.n.b((CharSequence) k5).toString();
                    } catch (Exception unused) {
                    }
                }
                if (string.length() <= 0) {
                    z = false;
                }
                if (z) {
                    DropoffScanCariActivity.a(DropoffScanCariActivity.this).a(string);
                    kotlinx.coroutines.f.a(kotlinx.coroutines.aj.a(Dispatchers.b()), null, null, new AnonymousClass1(null), 3, null);
                }
            } catch (Exception e) {
                e.printStackTrace();
                DropoffScanCariActivity.a(DropoffScanCariActivity.this).b();
            }
        }

        /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.DropoffScanCariActivity$e$1, reason: invalid class name */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "id/anteraja/maa/agent/view/ui/DropoffScanCariActivity$processImageProxy$1$1$2"}, k = 3, mv = {1, 1, 15})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super kotlin.v>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f13292a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f13293b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private CoroutineScope f13295d;

            AnonymousClass1(Continuation continuation) {
                super(2, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object a(CoroutineScope coroutineScope, Continuation<? super kotlin.v> continuation) {
                return ((AnonymousClass1) a((Object) coroutineScope, (Continuation<?>) continuation)).a(kotlin.v.f17480a);
            }

            @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
            public final Continuation<kotlin.v> a(Object obj, Continuation<?> continuation) {
                kotlin.jvm.internal.j.c(continuation, "completion");
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
                anonymousClass1.f13295d = (CoroutineScope) obj;
                return anonymousClass1;
            }

            @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
            public final Object a(Object obj) {
                Object objA = kotlin.coroutines.intrinsics.b.a();
                int i = this.f13293b;
                if (i == 0) {
                    kotlin.p.a(obj);
                    this.f13292a = this.f13295d;
                    this.f13293b = 1;
                    if (kotlinx.coroutines.at.a(1000L, this) == objA) {
                        return objA;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.p.a(obj);
                }
                DropoffScanCariActivity.this.e();
                return kotlin.v.f17480a;
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/lang/Exception;", "onFailure", "id/anteraja/maa/agent/view/ui/DropoffScanCariActivity$processImageProxy$1$2"}, k = 3, mv = {1, 1, 15})
    static final class f implements com.google.android.gms.j.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Image f13296a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ DropoffScanCariActivity f13297b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.camera.a.ac f13298c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ com.google.mlkit.vision.barcode.b f13299d;

        f(Image image, DropoffScanCariActivity dropoffScanCariActivity, androidx.camera.a.ac acVar, com.google.mlkit.vision.barcode.b bVar) {
            this.f13296a = image;
            this.f13297b = dropoffScanCariActivity;
            this.f13298c = acVar;
            this.f13299d = bVar;
        }

        @Override // com.google.android.gms.j.g
        public final void onFailure(Exception exc) {
            kotlin.jvm.internal.j.c(exc, "it");
            this.f13296a.close();
            this.f13298c.close();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0000\u001a\u00020\u000120\u0010\u0002\u001a,\u0012(\u0012&\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005 \u0006*\u0012\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u00070\u00040\u0003H\n¢\u0006\u0002\b\b¨\u0006\t"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lcom/google/android/gms/tasks/Task;", BuildConfig.FLAVOR, "Lcom/google/mlkit/vision/barcode/Barcode;", "kotlin.jvm.PlatformType", BuildConfig.FLAVOR, "onComplete", "id/anteraja/maa/agent/view/ui/DropoffScanCariActivity$processImageProxy$1$3"}, k = 3, mv = {1, 1, 15})
    static final class g<TResult> implements com.google.android.gms.j.f<List<com.google.mlkit.vision.barcode.a>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Image f13300a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ DropoffScanCariActivity f13301b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.camera.a.ac f13302c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ com.google.mlkit.vision.barcode.b f13303d;

        g(Image image, DropoffScanCariActivity dropoffScanCariActivity, androidx.camera.a.ac acVar, com.google.mlkit.vision.barcode.b bVar) {
            this.f13300a = image;
            this.f13301b = dropoffScanCariActivity;
            this.f13302c = acVar;
            this.f13303d = bVar;
        }

        @Override // com.google.android.gms.j.f
        public final void onComplete(com.google.android.gms.j.l<List<com.google.mlkit.vision.barcode.a>> lVar) {
            kotlin.jvm.internal.j.c(lVar, "it");
            this.f13300a.close();
            this.f13302c.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(String str) {
        Intent intent = new Intent(this, (Class<?>) MaaDropoffCariOrderActivity.class);
        intent.putExtra("code", str);
        startActivity(intent);
        finish();
    }

    @Override // androidx.fragment.app.f, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (f()) {
            e();
        } else {
            androidx.core.app.a.a(this, new String[]{"android.permission.CAMERA"}, 1011);
        }
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.g.shutdown();
    }
}
