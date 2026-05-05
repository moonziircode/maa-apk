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
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.viewmodel.MaaMultiScanViewModel;
import id.anteraja.maa.common.utils.Button;
import id.anteraja.maa.common.utils.CustomDialogListener;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.common.utils.ui.FontTextView;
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
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0002\u0017\u001a\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u000fH\u0003J\b\u0010!\u001a\u00020\u001fH\u0002J\u0006\u0010\"\u001a\u00020\u001fJ\b\u0010#\u001a\u00020\u001fH\u0002J\b\u0010$\u001a\u00020%H\u0002J\u0010\u0010&\u001a\u00020\u001f2\u0006\u0010'\u001a\u00020(H\u0002J\u0012\u0010)\u001a\u00020\u001f2\b\u0010*\u001a\u0004\u0018\u00010+H\u0014J\b\u0010,\u001a\u00020\u001fH\u0014J-\u0010-\u001a\u00020\u001f2\u0006\u0010.\u001a\u00020/2\u000e\u00100\u001a\n\u0012\u0006\b\u0001\u0012\u00020(012\u0006\u00102\u001a\u000203H\u0016¢\u0006\u0002\u00104J\b\u00105\u001a\u00020\u001fH\u0014J\u0018\u00106\u001a\u00020\u001f2\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:H\u0003J\u0010\u0010;\u001a\u00020\u001f2\u0006\u0010<\u001a\u00020(H\u0002J\b\u0010=\u001a\u00020\u001fH\u0002J\u0010\u0010>\u001a\u00020\u001f2\u0006\u0010<\u001a\u00020(H\u0002J\b\u0010?\u001a\u00020\u001fH\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n \r*\u0004\u0018\u00010\f0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u00020\u0011X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0010\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0018R\u0010\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001bR\u000e\u0010\u001c\u001a\u00020\u001dX\u0082.¢\u0006\u0002\n\u0000¨\u0006@"}, d2 = {"Lid/anteraja/maa/agent/view/ui/ClaimOrderScanActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityClaimOrderScanBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityClaimOrderScanBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/ActivityClaimOrderScanBinding;)V", "camera", "Landroidx/camera/core/Camera;", "cameraExecutor", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "cameraProvider", "Landroidx/camera/lifecycle/ProcessCameraProvider;", "dialog", "Landroidx/appcompat/app/AlertDialog;", "getDialog", "()Landroidx/appcompat/app/AlertDialog;", "setDialog", "(Landroidx/appcompat/app/AlertDialog;)V", "rescanListener", "id/anteraja/maa/agent/view/ui/ClaimOrderScanActivity$rescanListener$1", "Lid/anteraja/maa/agent/view/ui/ClaimOrderScanActivity$rescanListener$1;", "successListener", "id/anteraja/maa/agent/view/ui/ClaimOrderScanActivity$successListener$1", "Lid/anteraja/maa/agent/view/ui/ClaimOrderScanActivity$successListener$1;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaMultiScanViewModel;", "bindPreview", BuildConfig.FLAVOR, "camProvider", "bindViewEvent", "bindViewModel", "initView", "isCameraPermissionGranted", BuildConfig.FLAVOR, "navigateToSearchOrderScreen", "code", BuildConfig.FLAVOR, "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onRequestPermissionsResult", "requestCode", BuildConfig.FLAVOR, "permissions", BuildConfig.FLAVOR, "grantResults", BuildConfig.FLAVOR, "(I[Ljava/lang/String;[I)V", "onResume", "processImageProxy", "barcodeScanner", "Lcom/google/mlkit/vision/barcode/BarcodeScanner;", "imageProxy", "Landroidx/camera/core/ImageProxy;", "rescanDialog", "message", "startCamera", "successDialog", "unknownCode", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class ClaimOrderScanActivity extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public id.anteraja.maa.agent.b.g f13233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.appcompat.app.c f13234b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MaaMultiScanViewModel f13235c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private androidx.camera.a.g f13236d;
    private androidx.camera.lifecycle.b e;
    private final ExecutorService f = Executors.newSingleThreadExecutor();
    private final n g = new n();
    private final l h = new l();

    public static final /* synthetic */ MaaMultiScanViewModel a(ClaimOrderScanActivity claimOrderScanActivity) {
        MaaMultiScanViewModel maaMultiScanViewModel = claimOrderScanActivity.f13235c;
        if (maaMultiScanViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaMultiScanViewModel;
    }

    public static final /* synthetic */ androidx.camera.lifecycle.b c(ClaimOrderScanActivity claimOrderScanActivity) {
        androidx.camera.lifecycle.b bVar = claimOrderScanActivity.e;
        if (bVar == null) {
            kotlin.jvm.internal.j.b("cameraProvider");
        }
        return bVar;
    }

    public final id.anteraja.maa.agent.b.g a() {
        id.anteraja.maa.agent.b.g gVar = this.f13233a;
        if (gVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return gVar;
    }

    public final androidx.appcompat.app.c b() {
        androidx.appcompat.app.c cVar = this.f13234b;
        if (cVar == null) {
            kotlin.jvm.internal.j.b("dialog");
        }
        return cVar;
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) throws InterruptedException {
        super.onCreate(savedInstanceState);
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(this, b.g.e, (androidx.databinding.d) null);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte…           null\n        )");
        this.f13233a = (id.anteraja.maa.agent.b.g) viewDataBindingA;
        androidx.lifecycle.ae aeVarA = new androidx.lifecycle.ah(this).a(MaaMultiScanViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(this).…canViewModel::class.java)");
        this.f13235c = (MaaMultiScanViewModel) aeVarA;
        id.anteraja.maa.agent.b.g gVar = this.f13233a;
        if (gVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        MaaMultiScanViewModel maaMultiScanViewModel = this.f13235c;
        if (maaMultiScanViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        gVar.a(maaMultiScanViewModel);
        id.anteraja.maa.agent.b.g gVar2 = this.f13233a;
        if (gVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        gVar2.a((androidx.lifecycle.p) this);
        d();
        e();
        c();
        Thread.sleep(100L);
    }

    private final void d() {
        this.f13234b = UiHelper.f16652a.b(this, "Mohon Tunggu,", "Request Anda sedang diproses");
        id.anteraja.maa.agent.b.g gVar = this.f13233a;
        if (gVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        FontTextView fontTextView = gVar.g;
        kotlin.jvm.internal.j.a((Object) fontTextView, "binding.ftvTitle");
        fontTextView.setText(getString(b.l.aA));
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ClaimOrderScanActivity.this.onBackPressed();
        }
    }

    private final void e() {
        id.anteraja.maa.agent.b.g gVar = this.f13233a;
        if (gVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        gVar.f11446c.setOnClickListener(new b());
        id.anteraja.maa.agent.b.g gVar2 = this.f13233a;
        if (gVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        gVar2.f11447d.setOnClickListener(new c());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            String strA = ClaimOrderScanActivity.a(ClaimOrderScanActivity.this).h().a();
            if (!(strA == null || strA.length() == 0)) {
                ClaimOrderScanActivity claimOrderScanActivity = ClaimOrderScanActivity.this;
                String strA2 = ClaimOrderScanActivity.a(claimOrderScanActivity).h().a();
                if (strA2 == null) {
                    strA2 = BuildConfig.FLAVOR;
                }
                claimOrderScanActivity.c(strA2);
                return;
            }
            ClaimOrderScanActivity.a(ClaimOrderScanActivity.this).i().b("Kolom input harus diisi");
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012&\u0010\u0002\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005 \u0006*\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lkotlin/Pair;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements androidx.lifecycle.x<Pair<? extends Boolean, ? extends String>> {
        d() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Pair<Boolean, String> pair) {
            if (pair.a().booleanValue()) {
                return;
            }
            ClaimOrderScanActivity claimOrderScanActivity = ClaimOrderScanActivity.this;
            claimOrderScanActivity.setIntent(id.anteraja.maa.common.utils.w.b(claimOrderScanActivity, MaaDropoffCariOrderActivity.class));
            ClaimOrderScanActivity.this.getIntent().putExtra("code", pair.b());
            ClaimOrderScanActivity claimOrderScanActivity2 = ClaimOrderScanActivity.this;
            claimOrderScanActivity2.startActivity(claimOrderScanActivity2.getIntent());
            ClaimOrderScanActivity.this.finish();
        }
    }

    public final void c() {
        MaaMultiScanViewModel maaMultiScanViewModel = this.f13235c;
        if (maaMultiScanViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        ClaimOrderScanActivity claimOrderScanActivity = this;
        maaMultiScanViewModel.f().a(claimOrderScanActivity, new d());
        MaaMultiScanViewModel maaMultiScanViewModel2 = this.f13235c;
        if (maaMultiScanViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaMultiScanViewModel2.g().a(claimOrderScanActivity, new e());
        MaaMultiScanViewModel maaMultiScanViewModel3 = this.f13235c;
        if (maaMultiScanViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaMultiScanViewModel3.b().a(claimOrderScanActivity, new f());
        MaaMultiScanViewModel maaMultiScanViewModel4 = this.f13235c;
        if (maaMultiScanViewModel4 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaMultiScanViewModel4.c().a(claimOrderScanActivity, new g());
        MaaMultiScanViewModel maaMultiScanViewModel5 = this.f13235c;
        if (maaMultiScanViewModel5 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaMultiScanViewModel5.e().a(claimOrderScanActivity, new h());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "result", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements androidx.lifecycle.x<Boolean> {
        e() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "result");
            if (bool.booleanValue()) {
                ClaimOrderScanActivity.this.b().show();
            } else {
                ClaimOrderScanActivity.this.b().dismiss();
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012&\u0010\u0002\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005 \u0006*\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lkotlin/Pair;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements androidx.lifecycle.x<Pair<? extends Boolean, ? extends String>> {
        f() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Pair<Boolean, String> pair) {
            if (pair.a().booleanValue()) {
                ClaimOrderScanActivity.a(ClaimOrderScanActivity.this).f().b(new Pair<>(true, BuildConfig.FLAVOR));
                ClaimOrderScanActivity.this.a(pair.b());
            }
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
            ClaimOrderScanActivity.this.b(str);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "error", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class h<T> implements androidx.lifecycle.x<String> {
        h() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            UiHelper uiHelper = UiHelper.f16652a;
            View viewD = ClaimOrderScanActivity.this.a().d();
            kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
            uiHelper.a(viewD, str);
            ClaimOrderScanActivity.this.g();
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

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/ClaimOrderScanActivity$successListener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class n implements CustomDialogListener {
        n() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (button == Button.YES) {
                ClaimOrderScanActivity.this.finish();
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/ClaimOrderScanActivity$rescanListener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class l implements CustomDialogListener {
        l() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (id.anteraja.maa.agent.view.ui.i.$EnumSwitchMapping$0[button.ordinal()] != 1) {
                return;
            }
            ClaimOrderScanActivity.this.g();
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

    private final boolean f() {
        return androidx.core.content.a.b(getBaseContext(), "android.permission.CAMERA") == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g() {
        ClaimOrderScanActivity claimOrderScanActivity = this;
        com.google.a.a.a.a<androidx.camera.lifecycle.b> aVarA = androidx.camera.lifecycle.b.a(claimOrderScanActivity);
        kotlin.jvm.internal.j.a((Object) aVarA, "ProcessCameraProvider.getInstance(this)");
        aVarA.a(new m(aVarA), androidx.core.content.a.d(claimOrderScanActivity));
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "run"}, k = 3, mv = {1, 1, 15})
    static final class m implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.a.a.a.a f13263b;

        m(com.google.a.a.a.a aVar) {
            this.f13263b = aVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            try {
                androidx.camera.lifecycle.b bVar = (androidx.camera.lifecycle.b) this.f13263b.get();
                ClaimOrderScanActivity claimOrderScanActivity = ClaimOrderScanActivity.this;
                kotlin.jvm.internal.j.a((Object) bVar, "cameraProvider");
                claimOrderScanActivity.a(bVar);
            } catch (RuntimeException unused) {
                UiHelper uiHelper = UiHelper.f16652a;
                View viewD = ClaimOrderScanActivity.this.a().d();
                kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
                uiHelper.a(viewD, "Scanner tidak didukung, mohon input manual");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(androidx.camera.lifecycle.b bVar) {
        this.e = bVar;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        id.anteraja.maa.agent.b.g gVar = this.f13233a;
        if (gVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        PreviewView previewView = gVar.j;
        kotlin.jvm.internal.j.a((Object) previewView, "binding.previewView");
        previewView.getDisplay().getRealMetrics(displayMetrics);
        int iA = id.anteraja.maa.common.utils.b.a.a(displayMetrics);
        am.a aVar = new am.a();
        id.anteraja.maa.agent.b.g gVar2 = this.f13233a;
        if (gVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        PreviewView previewView2 = gVar2.j;
        kotlin.jvm.internal.j.a((Object) previewView2, "binding.previewView");
        Display display = previewView2.getDisplay();
        kotlin.jvm.internal.j.a((Object) display, "binding.previewView.display");
        androidx.camera.a.am amVarC = aVar.d(display.getRotation()).a(iA).c();
        id.anteraja.maa.agent.b.g gVar3 = this.f13233a;
        if (gVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        PreviewView previewView3 = gVar3.j;
        kotlin.jvm.internal.j.a((Object) previewView3, "binding.previewView");
        amVarC.a(previewView3.getSurfaceProvider());
        kotlin.jvm.internal.j.a((Object) amVarC, "Preview.Builder()\n      …ceProvider)\n            }");
        com.google.mlkit.vision.barcode.b bVarA = com.google.mlkit.vision.barcode.d.a();
        kotlin.jvm.internal.j.a((Object) bVarA, "BarcodeScanning.getClient()");
        v.c cVar = new v.c();
        id.anteraja.maa.agent.b.g gVar4 = this.f13233a;
        if (gVar4 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        PreviewView previewView4 = gVar4.j;
        kotlin.jvm.internal.j.a((Object) previewView4, "binding.previewView");
        Display display2 = previewView4.getDisplay();
        kotlin.jvm.internal.j.a((Object) display2, "binding.previewView.display");
        androidx.camera.a.v vVarC = cVar.d(display2.getRotation()).a(iA).c();
        vVarC.a(this.f, new a(bVarA));
        kotlin.jvm.internal.j.a((Object) vVarC, "ImageAnalysis.Builder()\n…         })\n            }");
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
            this.f13236d = gVarA;
        } catch (Exception unused) {
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "imageProxy", "Landroidx/camera/core/ImageProxy;", "analyze", "id/anteraja/maa/agent/view/ui/ClaimOrderScanActivity$bindPreview$analysisUseCase$1$1"}, k = 3, mv = {1, 1, 15})
    static final class a implements v.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.mlkit.vision.barcode.b f13238b;

        a(com.google.mlkit.vision.barcode.b bVar) {
            this.f13238b = bVar;
        }

        @Override // androidx.camera.a.v.a
        public final void analyze(androidx.camera.a.ac acVar) {
            kotlin.jvm.internal.j.c(acVar, "imageProxy");
            ClaimOrderScanActivity.this.a(this.f13238b, acVar);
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
            bVar.a(aVarA).a(new i(acVar, bVar)).a(new j(imageG, this, acVar, bVar)).a(new k(imageG, this, acVar, bVar));
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00060\u0003H\n¢\u0006\u0002\b\u0007¨\u0006\b"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "barcodeList", BuildConfig.FLAVOR, "Lcom/google/mlkit/vision/barcode/Barcode;", "kotlin.jvm.PlatformType", BuildConfig.FLAVOR, "onSuccess", "id/anteraja/maa/agent/view/ui/ClaimOrderScanActivity$processImageProxy$1$1"}, k = 3, mv = {1, 1, 15})
    static final class i<TResult> implements com.google.android.gms.j.h<List<com.google.mlkit.vision.barcode.a>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.camera.a.ac f13247b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.google.mlkit.vision.barcode.b f13248c;

        i(androidx.camera.a.ac acVar, com.google.mlkit.vision.barcode.b bVar) {
            this.f13247b = acVar;
            this.f13248c = bVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:30:0x006f  */
        @Override // com.google.android.gms.j.h
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void onSuccess(java.util.List<com.google.mlkit.vision.barcode.a> r13) {
            /*
                Method dump skipped, instruction units count: 245
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.view.ui.ClaimOrderScanActivity.i.onSuccess(java.util.List):void");
        }

        /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.ClaimOrderScanActivity$i$1, reason: invalid class name */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "id/anteraja/maa/agent/view/ui/ClaimOrderScanActivity$processImageProxy$1$1$2"}, k = 3, mv = {1, 1, 15})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super kotlin.v>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f13249a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f13250b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private CoroutineScope f13252d;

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
                anonymousClass1.f13252d = (CoroutineScope) obj;
                return anonymousClass1;
            }

            @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
            public final Object a(Object obj) {
                Object objA = kotlin.coroutines.intrinsics.b.a();
                int i = this.f13250b;
                if (i == 0) {
                    kotlin.p.a(obj);
                    this.f13249a = this.f13252d;
                    this.f13250b = 1;
                    if (kotlinx.coroutines.at.a(1000L, this) == objA) {
                        return objA;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.p.a(obj);
                }
                ClaimOrderScanActivity.this.g();
                return kotlin.v.f17480a;
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/lang/Exception;", "onFailure", "id/anteraja/maa/agent/view/ui/ClaimOrderScanActivity$processImageProxy$1$2"}, k = 3, mv = {1, 1, 15})
    static final class j implements com.google.android.gms.j.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Image f13253a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ClaimOrderScanActivity f13254b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.camera.a.ac f13255c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ com.google.mlkit.vision.barcode.b f13256d;

        j(Image image, ClaimOrderScanActivity claimOrderScanActivity, androidx.camera.a.ac acVar, com.google.mlkit.vision.barcode.b bVar) {
            this.f13253a = image;
            this.f13254b = claimOrderScanActivity;
            this.f13255c = acVar;
            this.f13256d = bVar;
        }

        @Override // com.google.android.gms.j.g
        public final void onFailure(Exception exc) {
            kotlin.jvm.internal.j.c(exc, "it");
            this.f13253a.close();
            this.f13255c.close();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0000\u001a\u00020\u000120\u0010\u0002\u001a,\u0012(\u0012&\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005 \u0006*\u0012\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u00070\u00040\u0003H\n¢\u0006\u0002\b\b¨\u0006\t"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lcom/google/android/gms/tasks/Task;", BuildConfig.FLAVOR, "Lcom/google/mlkit/vision/barcode/Barcode;", "kotlin.jvm.PlatformType", BuildConfig.FLAVOR, "onComplete", "id/anteraja/maa/agent/view/ui/ClaimOrderScanActivity$processImageProxy$1$3"}, k = 3, mv = {1, 1, 15})
    static final class k<TResult> implements com.google.android.gms.j.f<List<com.google.mlkit.vision.barcode.a>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Image f13257a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ClaimOrderScanActivity f13258b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.camera.a.ac f13259c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ com.google.mlkit.vision.barcode.b f13260d;

        k(Image image, ClaimOrderScanActivity claimOrderScanActivity, androidx.camera.a.ac acVar, com.google.mlkit.vision.barcode.b bVar) {
            this.f13257a = image;
            this.f13258b = claimOrderScanActivity;
            this.f13259c = acVar;
            this.f13260d = bVar;
        }

        @Override // com.google.android.gms.j.f
        public final void onComplete(com.google.android.gms.j.l<List<com.google.mlkit.vision.barcode.a>> lVar) {
            kotlin.jvm.internal.j.c(lVar, "it");
            this.f13257a.close();
            this.f13259c.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(String str) {
        Intent intent = new Intent(this, (Class<?>) MaaDropoffCariOrderActivity.class);
        intent.putExtra("code", str);
        startActivity(intent);
        finish();
    }

    @Override // androidx.fragment.app.f, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (f()) {
            g();
        } else {
            androidx.core.app.a.a(this, new String[]{"android.permission.CAMERA"}, 1011);
        }
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, android.app.Activity
    protected void onDestroy() {
        this.f.shutdown();
        super.onDestroy();
    }
}
