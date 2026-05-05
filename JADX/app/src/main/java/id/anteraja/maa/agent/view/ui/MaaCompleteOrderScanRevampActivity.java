package id.anteraja.maa.agent.view.ui;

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
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.viewmodel.MaaMultiScanViewModel;
import id.anteraja.maa.common.utils.Button;
import id.anteraja.maa.common.utils.CustomDialogListener;
import id.anteraja.maa.common.utils.UiHelper;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.b.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0002\u0017\u001a\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u000fH\u0003J\b\u0010!\u001a\u00020\u001fH\u0002J\u0006\u0010\"\u001a\u00020\u001fJ\b\u0010#\u001a\u00020\u001fH\u0002J\b\u0010$\u001a\u00020%H\u0002J\u0012\u0010&\u001a\u00020\u001f2\b\u0010'\u001a\u0004\u0018\u00010(H\u0014J\b\u0010)\u001a\u00020\u001fH\u0014J-\u0010*\u001a\u00020\u001f2\u0006\u0010+\u001a\u00020,2\u000e\u0010-\u001a\n\u0012\u0006\b\u0001\u0012\u00020/0.2\u0006\u00100\u001a\u000201H\u0016¢\u0006\u0002\u00102J\b\u00103\u001a\u00020\u001fH\u0014J\u0018\u00104\u001a\u00020\u001f2\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u000208H\u0003J\u0010\u00109\u001a\u00020\u001f2\u0006\u0010:\u001a\u00020/H\u0002J\b\u0010;\u001a\u00020\u001fH\u0002J\u0010\u0010<\u001a\u00020\u001f2\u0006\u0010:\u001a\u00020/H\u0002J\b\u0010=\u001a\u00020\u001fH\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n \r*\u0004\u0018\u00010\f0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u00020\u0011X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0010\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0018R\u0010\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001bR\u000e\u0010\u001c\u001a\u00020\u001dX\u0082.¢\u0006\u0002\n\u0000¨\u0006>"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaCompleteOrderScanRevampActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityMaaCompleteOrderScanRevampBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityMaaCompleteOrderScanRevampBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/ActivityMaaCompleteOrderScanRevampBinding;)V", "camera", "Landroidx/camera/core/Camera;", "cameraExecutor", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "cameraProvider", "Landroidx/camera/lifecycle/ProcessCameraProvider;", "dialog", "Landroidx/appcompat/app/AlertDialog;", "getDialog", "()Landroidx/appcompat/app/AlertDialog;", "setDialog", "(Landroidx/appcompat/app/AlertDialog;)V", "rescanListener", "id/anteraja/maa/agent/view/ui/MaaCompleteOrderScanRevampActivity$rescanListener$1", "Lid/anteraja/maa/agent/view/ui/MaaCompleteOrderScanRevampActivity$rescanListener$1;", "successListener", "id/anteraja/maa/agent/view/ui/MaaCompleteOrderScanRevampActivity$successListener$1", "Lid/anteraja/maa/agent/view/ui/MaaCompleteOrderScanRevampActivity$successListener$1;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaMultiScanViewModel;", "bindPreview", BuildConfig.FLAVOR, "camProvider", "bindViewEvent", "bindViewModel", "initView", "isCameraPermissionGranted", BuildConfig.FLAVOR, "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onRequestPermissionsResult", "requestCode", BuildConfig.FLAVOR, "permissions", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "grantResults", BuildConfig.FLAVOR, "(I[Ljava/lang/String;[I)V", "onResume", "processImageProxy", "barcodeScanner", "Lcom/google/mlkit/vision/barcode/BarcodeScanner;", "imageProxy", "Landroidx/camera/core/ImageProxy;", "rescanDialog", "message", "startCamera", "successDialog", "unknownCode", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaCompleteOrderScanRevampActivity extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public id.anteraja.maa.agent.b.z f13355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.appcompat.app.c f13356b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MaaMultiScanViewModel f13357c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private androidx.camera.a.g f13358d;
    private androidx.camera.lifecycle.b e;
    private final ExecutorService f = Executors.newSingleThreadExecutor();
    private final m g = new m();
    private final k h = new k();

    public static final /* synthetic */ MaaMultiScanViewModel a(MaaCompleteOrderScanRevampActivity maaCompleteOrderScanRevampActivity) {
        MaaMultiScanViewModel maaMultiScanViewModel = maaCompleteOrderScanRevampActivity.f13357c;
        if (maaMultiScanViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaMultiScanViewModel;
    }

    public static final /* synthetic */ androidx.camera.lifecycle.b d(MaaCompleteOrderScanRevampActivity maaCompleteOrderScanRevampActivity) {
        androidx.camera.lifecycle.b bVar = maaCompleteOrderScanRevampActivity.e;
        if (bVar == null) {
            kotlin.jvm.internal.j.b("cameraProvider");
        }
        return bVar;
    }

    public final id.anteraja.maa.agent.b.z a() {
        id.anteraja.maa.agent.b.z zVar = this.f13355a;
        if (zVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return zVar;
    }

    public final androidx.appcompat.app.c b() {
        androidx.appcompat.app.c cVar = this.f13356b;
        if (cVar == null) {
            kotlin.jvm.internal.j.b("dialog");
        }
        return cVar;
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) throws InterruptedException {
        super.onCreate(savedInstanceState);
        MaaCompleteOrderScanRevampActivity maaCompleteOrderScanRevampActivity = this;
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(maaCompleteOrderScanRevampActivity, b.g.r);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte…mplete_order_scan_revamp)");
        this.f13355a = (id.anteraja.maa.agent.b.z) viewDataBindingA;
        androidx.lifecycle.ae aeVarA = new androidx.lifecycle.ah(this).a(MaaMultiScanViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(this).…canViewModel::class.java)");
        this.f13357c = (MaaMultiScanViewModel) aeVarA;
        id.anteraja.maa.agent.b.z zVar = this.f13355a;
        if (zVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        MaaMultiScanViewModel maaMultiScanViewModel = this.f13357c;
        if (maaMultiScanViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        zVar.a(maaMultiScanViewModel);
        id.anteraja.maa.agent.b.z zVar2 = this.f13355a;
        if (zVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        zVar2.a((androidx.lifecycle.p) this);
        d();
        e();
        c();
        Thread.sleep(100L);
        if (g()) {
            h();
        } else {
            androidx.core.app.a.a(maaCompleteOrderScanRevampActivity, new String[]{"android.permission.CAMERA"}, 1011);
        }
    }

    private final void d() {
        this.f13356b = UiHelper.f16652a.b(this, "Mohon Tunggu,", "Request Anda sedang diproses");
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaCompleteOrderScanRevampActivity.this.onBackPressed();
        }
    }

    private final void e() {
        id.anteraja.maa.agent.b.z zVar = this.f13355a;
        if (zVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        zVar.f12030c.setOnClickListener(new b());
        id.anteraja.maa.agent.b.z zVar2 = this.f13355a;
        if (zVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        zVar2.f12031d.setOnClickListener(new c());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            String strA = MaaCompleteOrderScanRevampActivity.a(MaaCompleteOrderScanRevampActivity.this).h().a();
            if (!(strA == null || strA.length() == 0)) {
                MaaMultiScanViewModel maaMultiScanViewModelA = MaaCompleteOrderScanRevampActivity.a(MaaCompleteOrderScanRevampActivity.this);
                String strA2 = MaaCompleteOrderScanRevampActivity.a(MaaCompleteOrderScanRevampActivity.this).h().a();
                if (strA2 == null) {
                    strA2 = BuildConfig.FLAVOR;
                }
                maaMultiScanViewModelA.c(strA2);
                return;
            }
            MaaCompleteOrderScanRevampActivity.a(MaaCompleteOrderScanRevampActivity.this).i().b("Kolom input harus diisi");
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "result", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements androidx.lifecycle.x<Boolean> {
        d() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "result");
            if (bool.booleanValue()) {
                MaaCompleteOrderScanRevampActivity.this.b().show();
            } else {
                MaaCompleteOrderScanRevampActivity.this.b().dismiss();
            }
        }
    }

    public final void c() {
        MaaMultiScanViewModel maaMultiScanViewModel = this.f13357c;
        if (maaMultiScanViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        MaaCompleteOrderScanRevampActivity maaCompleteOrderScanRevampActivity = this;
        maaMultiScanViewModel.g().a(maaCompleteOrderScanRevampActivity, new d());
        MaaMultiScanViewModel maaMultiScanViewModel2 = this.f13357c;
        if (maaMultiScanViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaMultiScanViewModel2.b().a(maaCompleteOrderScanRevampActivity, new e());
        MaaMultiScanViewModel maaMultiScanViewModel3 = this.f13357c;
        if (maaMultiScanViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaMultiScanViewModel3.c().a(maaCompleteOrderScanRevampActivity, new f());
        MaaMultiScanViewModel maaMultiScanViewModel4 = this.f13357c;
        if (maaMultiScanViewModel4 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaMultiScanViewModel4.e().a(maaCompleteOrderScanRevampActivity, new g());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012&\u0010\u0002\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005 \u0006*\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lkotlin/Pair;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements androidx.lifecycle.x<Pair<? extends Boolean, ? extends String>> {
        e() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Pair<Boolean, String> pair) {
            if (pair.a().booleanValue()) {
                MaaCompleteOrderScanRevampActivity.this.a(pair.b());
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "error", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements androidx.lifecycle.x<String> {
        f() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            MaaCompleteOrderScanRevampActivity.this.b(str);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "error", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements androidx.lifecycle.x<String> {
        g() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            UiHelper uiHelper = UiHelper.f16652a;
            View viewD = MaaCompleteOrderScanRevampActivity.this.a().d();
            kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
            uiHelper.a(viewD, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str) {
        Integer numValueOf = Integer.valueOf(b.e.v);
        String string = getString(b.l.D);
        kotlin.jvm.internal.j.a((Object) string, "getString(R.string.maa_button_close)");
        id.anteraja.maa.common.utils.m.b(this, false, (32 & 4) != 0 ? (Integer) null : numValueOf, str, (32 & 16) != 0 ? "Yes" : string, (32 & 32) != 0 ? "No" : null, (32 & 64) != 0, this.g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(String str) {
        Integer numValueOf = Integer.valueOf(b.e.u);
        String string = getString(b.l.B);
        kotlin.jvm.internal.j.a((Object) string, "getString(R.string.maa_btn_rescan)");
        id.anteraja.maa.common.utils.m.b(this, false, (32 & 4) != 0 ? (Integer) null : numValueOf, str, (32 & 16) != 0 ? "Yes" : string, (32 & 32) != 0 ? "No" : null, (32 & 64) != 0, this.h);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaCompleteOrderScanRevampActivity$successListener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class m implements CustomDialogListener {
        m() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (button == Button.YES) {
                MaaCompleteOrderScanRevampActivity.this.finish();
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaCompleteOrderScanRevampActivity$rescanListener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class k implements CustomDialogListener {
        k() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (o.$EnumSwitchMapping$0[button.ordinal()] != 1) {
                return;
            }
            MaaCompleteOrderScanRevampActivity.d(MaaCompleteOrderScanRevampActivity.this).a();
            MaaCompleteOrderScanRevampActivity.this.h();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
        MaaMultiScanViewModel maaMultiScanViewModel = this.f13357c;
        if (maaMultiScanViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        String string = getString(b.l.am);
        kotlin.jvm.internal.j.a((Object) string, "getString(R.string.maa_error_unknown_barcode)");
        maaMultiScanViewModel.d(string);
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

    private final boolean g() {
        return androidx.core.content.a.b(getBaseContext(), "android.permission.CAMERA") == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        try {
            com.google.a.a.a.a<androidx.camera.lifecycle.b> aVarA = androidx.camera.lifecycle.b.a(this);
            kotlin.jvm.internal.j.a((Object) aVarA, "ProcessCameraProvider.getInstance(this)");
            aVarA.a(new l(aVarA), androidx.core.content.a.d(this));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "run"}, k = 3, mv = {1, 1, 15})
    static final class l implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.a.a.a.a f13384b;

        l(com.google.a.a.a.a aVar) {
            this.f13384b = aVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            try {
                androidx.camera.lifecycle.b bVar = (androidx.camera.lifecycle.b) this.f13384b.get();
                MaaCompleteOrderScanRevampActivity maaCompleteOrderScanRevampActivity = MaaCompleteOrderScanRevampActivity.this;
                kotlin.jvm.internal.j.a((Object) bVar, "cameraProvider");
                maaCompleteOrderScanRevampActivity.a(bVar);
            } catch (RuntimeException unused) {
                UiHelper uiHelper = UiHelper.f16652a;
                View viewD = MaaCompleteOrderScanRevampActivity.this.a().d();
                kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
                uiHelper.a(viewD, "Scanner tidak didukung, mohon input manual");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(androidx.camera.lifecycle.b bVar) {
        this.e = bVar;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        id.anteraja.maa.agent.b.z zVar = this.f13355a;
        if (zVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        PreviewView previewView = zVar.j;
        kotlin.jvm.internal.j.a((Object) previewView, "binding.previewView");
        previewView.getDisplay().getRealMetrics(displayMetrics);
        int iA = id.anteraja.maa.common.utils.b.a.a(displayMetrics);
        am.a aVar = new am.a();
        id.anteraja.maa.agent.b.z zVar2 = this.f13355a;
        if (zVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        PreviewView previewView2 = zVar2.j;
        kotlin.jvm.internal.j.a((Object) previewView2, "binding.previewView");
        Display display = previewView2.getDisplay();
        kotlin.jvm.internal.j.a((Object) display, "binding.previewView.display");
        androidx.camera.a.am amVarC = aVar.d(display.getRotation()).a(iA).c();
        id.anteraja.maa.agent.b.z zVar3 = this.f13355a;
        if (zVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        PreviewView previewView3 = zVar3.j;
        kotlin.jvm.internal.j.a((Object) previewView3, "binding.previewView");
        amVarC.a(previewView3.getSurfaceProvider());
        kotlin.jvm.internal.j.a((Object) amVarC, "Preview.Builder()\n      …ceProvider)\n            }");
        com.google.mlkit.vision.barcode.b bVarA = com.google.mlkit.vision.barcode.d.a();
        kotlin.jvm.internal.j.a((Object) bVarA, "BarcodeScanning.getClient()");
        v.c cVar = new v.c();
        id.anteraja.maa.agent.b.z zVar4 = this.f13355a;
        if (zVar4 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        PreviewView previewView4 = zVar4.j;
        kotlin.jvm.internal.j.a((Object) previewView4, "binding.previewView");
        Display display2 = previewView4.getDisplay();
        kotlin.jvm.internal.j.a((Object) display2, "binding.previewView.display");
        androidx.camera.a.v vVarC = cVar.d(display2.getRotation()).a(iA).c();
        vVarC.a(this.f, new a(bVarA));
        kotlin.jvm.internal.j.a((Object) vVarC, "ImageAnalysis.Builder()\n…geProxy) })\n            }");
        androidx.camera.a.aw awVarA = new aw.a().a(amVarC).a(vVarC).a();
        kotlin.jvm.internal.j.a((Object) awVarA, "UseCaseGroup.Builder().a…UseCase\n        ).build()");
        try {
            androidx.camera.lifecycle.b bVar2 = this.e;
            if (bVar2 == null) {
                kotlin.jvm.internal.j.b("cameraProvider");
            }
            bVar2.a();
            androidx.camera.lifecycle.b bVar3 = this.e;
            if (bVar3 == null) {
                kotlin.jvm.internal.j.b("cameraProvider");
            }
            androidx.camera.a.g gVarA = bVar3.a(this, new m.a().a(1).a(), awVarA);
            kotlin.jvm.internal.j.a((Object) gVarA, "cameraProvider.bindToLif…seCaseGroup\n            )");
            this.f13358d = gVarA;
        } catch (Exception unused) {
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "imageProxy", "Landroidx/camera/core/ImageProxy;", "analyze", "id/anteraja/maa/agent/view/ui/MaaCompleteOrderScanRevampActivity$bindPreview$analysisUseCase$1$1"}, k = 3, mv = {1, 1, 15})
    static final class a implements v.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.mlkit.vision.barcode.b f13360b;

        a(com.google.mlkit.vision.barcode.b bVar) {
            this.f13360b = bVar;
        }

        @Override // androidx.camera.a.v.a
        public final void analyze(androidx.camera.a.ac acVar) {
            kotlin.jvm.internal.j.c(acVar, "imageProxy");
            MaaCompleteOrderScanRevampActivity.this.a(this.f13360b, acVar);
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
            bVar.a(aVarA).a(new h(acVar, bVar)).a(new i(imageG, this, acVar, bVar)).a(new j(imageG, this, acVar, bVar));
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00060\u0003H\n¢\u0006\u0002\b\u0007¨\u0006\b"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "barcodeList", BuildConfig.FLAVOR, "Lcom/google/mlkit/vision/barcode/Barcode;", "kotlin.jvm.PlatformType", BuildConfig.FLAVOR, "onSuccess", "id/anteraja/maa/agent/view/ui/MaaCompleteOrderScanRevampActivity$processImageProxy$1$1"}, k = 3, mv = {1, 1, 15})
    static final class h<TResult> implements com.google.android.gms.j.h<List<com.google.mlkit.vision.barcode.a>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.camera.a.ac f13368b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.google.mlkit.vision.barcode.b f13369c;

        h(androidx.camera.a.ac acVar, com.google.mlkit.vision.barcode.b bVar) {
            this.f13368b = acVar;
            this.f13369c = bVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x0066  */
        @Override // com.google.android.gms.j.h
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void onSuccess(java.util.List<com.google.mlkit.vision.barcode.a> r13) {
            /*
                Method dump skipped, instruction units count: 251
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.view.ui.MaaCompleteOrderScanRevampActivity.h.onSuccess(java.util.List):void");
        }

        /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.MaaCompleteOrderScanRevampActivity$h$1, reason: invalid class name */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "id/anteraja/maa/agent/view/ui/MaaCompleteOrderScanRevampActivity$processImageProxy$1$1$2"}, k = 3, mv = {1, 1, 15})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super kotlin.v>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f13370a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f13371b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private CoroutineScope f13373d;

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
                anonymousClass1.f13373d = (CoroutineScope) obj;
                return anonymousClass1;
            }

            @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
            public final Object a(Object obj) {
                Object objA = kotlin.coroutines.intrinsics.b.a();
                int i = this.f13371b;
                if (i == 0) {
                    kotlin.p.a(obj);
                    this.f13370a = this.f13373d;
                    this.f13371b = 1;
                    if (kotlinx.coroutines.at.a(1000L, this) == objA) {
                        return objA;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.p.a(obj);
                }
                MaaCompleteOrderScanRevampActivity.this.h();
                return kotlin.v.f17480a;
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/lang/Exception;", "onFailure", "id/anteraja/maa/agent/view/ui/MaaCompleteOrderScanRevampActivity$processImageProxy$1$2"}, k = 3, mv = {1, 1, 15})
    static final class i implements com.google.android.gms.j.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Image f13374a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MaaCompleteOrderScanRevampActivity f13375b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.camera.a.ac f13376c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ com.google.mlkit.vision.barcode.b f13377d;

        i(Image image, MaaCompleteOrderScanRevampActivity maaCompleteOrderScanRevampActivity, androidx.camera.a.ac acVar, com.google.mlkit.vision.barcode.b bVar) {
            this.f13374a = image;
            this.f13375b = maaCompleteOrderScanRevampActivity;
            this.f13376c = acVar;
            this.f13377d = bVar;
        }

        @Override // com.google.android.gms.j.g
        public final void onFailure(Exception exc) {
            kotlin.jvm.internal.j.c(exc, "it");
            this.f13374a.close();
            this.f13376c.close();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0000\u001a\u00020\u000120\u0010\u0002\u001a,\u0012(\u0012&\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005 \u0006*\u0012\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u00070\u00040\u0003H\n¢\u0006\u0002\b\b¨\u0006\t"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lcom/google/android/gms/tasks/Task;", BuildConfig.FLAVOR, "Lcom/google/mlkit/vision/barcode/Barcode;", "kotlin.jvm.PlatformType", BuildConfig.FLAVOR, "onComplete", "id/anteraja/maa/agent/view/ui/MaaCompleteOrderScanRevampActivity$processImageProxy$1$3"}, k = 3, mv = {1, 1, 15})
    static final class j<TResult> implements com.google.android.gms.j.f<List<com.google.mlkit.vision.barcode.a>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Image f13378a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MaaCompleteOrderScanRevampActivity f13379b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.camera.a.ac f13380c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ com.google.mlkit.vision.barcode.b f13381d;

        j(Image image, MaaCompleteOrderScanRevampActivity maaCompleteOrderScanRevampActivity, androidx.camera.a.ac acVar, com.google.mlkit.vision.barcode.b bVar) {
            this.f13378a = image;
            this.f13379b = maaCompleteOrderScanRevampActivity;
            this.f13380c = acVar;
            this.f13381d = bVar;
        }

        @Override // com.google.android.gms.j.f
        public final void onComplete(com.google.android.gms.j.l<List<com.google.mlkit.vision.barcode.a>> lVar) {
            kotlin.jvm.internal.j.c(lVar, "it");
            this.f13378a.close();
            this.f13380c.close();
        }
    }

    @Override // androidx.fragment.app.f, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (g()) {
            h();
        } else {
            androidx.core.app.a.a(this, new String[]{"android.permission.CAMERA"}, 1011);
        }
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.f.shutdown();
    }
}
