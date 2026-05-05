package id.anteraja.maa.agent.view.ui.claimbulky;

import android.app.Activity;
import android.content.Context;
import android.media.Image;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.camera.a.ab;
import androidx.camera.a.ac;
import androidx.camera.a.am;
import androidx.camera.a.aw;
import androidx.camera.a.m;
import androidx.camera.a.v;
import androidx.camera.view.PreviewView;
import androidx.fragment.app.ae;
import androidx.lifecycle.ah;
import androidx.lifecycle.ai;
import androidx.lifecycle.aj;
import androidx.lifecycle.x;
import androidx.navigation.v;
import com.google.android.material.textfield.TextInputEditText;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.gu;
import id.anteraja.maa.agent.model.response.TaskBulkyDetail;
import id.anteraja.maa.agent.viewmodel.ClaimBulkyViewModel;
import id.anteraja.maa.agent.viewmodel.ScanClaimBulkyViewModel;
import id.anteraja.maa.common.utils.Button;
import id.anteraja.maa.common.utils.CustomDialogListener;
import id.anteraja.maa.common.utils.CustomNoIconDialogListener;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.b.internal.DebugMetadata;
import kotlin.coroutines.b.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.at;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0002\u0017\u001a\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u000fH\u0003J\b\u0010*\u001a\u00020(H\u0002J\u0006\u0010+\u001a\u00020(J\b\u0010,\u001a\u00020(H\u0002J\b\u0010-\u001a\u00020(H\u0002J\b\u0010.\u001a\u00020/H\u0002J\u0010\u00100\u001a\u00020(2\u0006\u00101\u001a\u000202H\u0016J&\u00103\u001a\u0004\u0018\u0001042\u0006\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u0001082\b\u00109\u001a\u0004\u0018\u00010:H\u0016J\b\u0010;\u001a\u00020(H\u0016J-\u0010<\u001a\u00020(2\u0006\u0010=\u001a\u00020>2\u000e\u0010?\u001a\n\u0012\u0006\b\u0001\u0012\u00020A0@2\u0006\u0010B\u001a\u00020CH\u0016¢\u0006\u0002\u0010DJ\b\u0010E\u001a\u00020(H\u0016J\u001a\u0010F\u001a\u00020(2\u0006\u0010G\u001a\u0002042\b\u00109\u001a\u0004\u0018\u00010:H\u0016J\u0018\u0010H\u001a\u00020(2\u0006\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020LH\u0003J\u000e\u0010M\u001a\u00020(2\u0006\u0010N\u001a\u00020AJ\b\u0010O\u001a\u00020(H\u0002J\b\u0010P\u001a\u00020(H\u0002J\b\u0010Q\u001a\u00020(H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n \r*\u0004\u0018\u00010\f0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u00020\u0011X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0010\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0018R\u0010\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001bR\u001b\u0010\u001c\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010\"\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010!\u001a\u0004\b$\u0010%¨\u0006R"}, d2 = {"Lid/anteraja/maa/agent/view/ui/claimbulky/ClaimBulkyScanFragment;", "Landroidx/fragment/app/Fragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentClaimBulkyScanBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentClaimBulkyScanBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/FragmentClaimBulkyScanBinding;)V", "camera", "Landroidx/camera/core/Camera;", "cameraExecutor", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "cameraProvider", "Landroidx/camera/lifecycle/ProcessCameraProvider;", "dialog", "Landroidx/appcompat/app/AlertDialog;", "getDialog", "()Landroidx/appcompat/app/AlertDialog;", "setDialog", "(Landroidx/appcompat/app/AlertDialog;)V", "exitListener", "id/anteraja/maa/agent/view/ui/claimbulky/ClaimBulkyScanFragment$exitListener$1", "Lid/anteraja/maa/agent/view/ui/claimbulky/ClaimBulkyScanFragment$exitListener$1;", "infoListener", "id/anteraja/maa/agent/view/ui/claimbulky/ClaimBulkyScanFragment$infoListener$1", "Lid/anteraja/maa/agent/view/ui/claimbulky/ClaimBulkyScanFragment$infoListener$1;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/ClaimBulkyViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/ClaimBulkyViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "viewModelScan", "Lid/anteraja/maa/agent/viewmodel/ScanClaimBulkyViewModel;", "getViewModelScan", "()Lid/anteraja/maa/agent/viewmodel/ScanClaimBulkyViewModel;", "viewModelScan$delegate", "bindPreview", BuildConfig.FLAVOR, "camProvider", "bindViewEvent", "bindViewModel", "createExitDialog", "initView", "isCameraPermissionGranted", BuildConfig.FLAVOR, "onAttach", "context", "Landroid/content/Context;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onRequestPermissionsResult", "requestCode", BuildConfig.FLAVOR, "permissions", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "grantResults", BuildConfig.FLAVOR, "(I[Ljava/lang/String;[I)V", "onResume", "onViewCreated", "view", "processImageProxy", "barcodeScanner", "Lcom/google/mlkit/vision/barcode/BarcodeScanner;", "imageProxy", "Landroidx/camera/core/ImageProxy;", "showErrDialog", "msg", "startCamera", "syncList", "unknownCode", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class ClaimBulkyScanFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f14757a = {kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(ClaimBulkyScanFragment.class), "viewModelScan", "getViewModelScan()Lid/anteraja/maa/agent/viewmodel/ScanClaimBulkyViewModel;")), kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(ClaimBulkyScanFragment.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/ClaimBulkyViewModel;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public gu f14758b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.appcompat.app.c f14759c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Lazy f14760d;
    private final Lazy e;
    private androidx.camera.a.g f;
    private androidx.camera.lifecycle.b g;
    private final ExecutorService h;
    private final o i;
    private final n j;
    private HashMap k;

    /* JADX INFO: Access modifiers changed from: private */
    public final ScanClaimBulkyViewModel e() {
        Lazy lazy = this.f14760d;
        KProperty kProperty = f14757a[0];
        return (ScanClaimBulkyViewModel) lazy.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ClaimBulkyViewModel f() {
        Lazy lazy = this.e;
        KProperty kProperty = f14757a[1];
        return (ClaimBulkyViewModel) lazy.b();
    }

    public void d() {
        HashMap map = this.k;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        d();
    }

    public ClaimBulkyScanFragment() {
        c cVar = new c(this);
        this.f14760d = ae.a(this, kotlin.jvm.internal.t.b(ScanClaimBulkyViewModel.class), new d(cVar), (Function0) null);
        this.e = ae.a(this, kotlin.jvm.internal.t.b(ClaimBulkyViewModel.class), new a(this), new b(this));
        this.h = Executors.newSingleThreadExecutor();
        this.i = new o();
        this.j = new n();
    }

    public static final /* synthetic */ androidx.camera.lifecycle.b c(ClaimBulkyScanFragment claimBulkyScanFragment) {
        androidx.camera.lifecycle.b bVar = claimBulkyScanFragment.g;
        if (bVar == null) {
            kotlin.jvm.internal.j.b("cameraProvider");
        }
        return bVar;
    }

    public final gu a() {
        gu guVar = this.f14758b;
        if (guVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return guVar;
    }

    public final androidx.appcompat.app.c b() {
        androidx.appcompat.app.c cVar = this.f14759c;
        if (cVar == null) {
            kotlin.jvm.internal.j.b("dialog");
        }
        return cVar;
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/fragment/app/Fragment;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class c extends Lambda implements Function0<androidx.fragment.app.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f14763a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(androidx.fragment.app.e eVar) {
            super(0);
            this.f14763a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final androidx.fragment.app.e a() {
            return this.f14763a;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class d extends Lambda implements Function0<ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0 f14764a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Function0 function0) {
            super(0);
            this.f14764a = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ai a() {
            ai viewModelStore = ((aj) this.f14764a.a()).getViewModelStore();
            kotlin.jvm.internal.j.a((Object) viewModelStore, "ownerProducer().viewModelStore");
            return viewModelStore;
        }
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        gu guVarA = gu.a(inflater, container, false);
        kotlin.jvm.internal.j.a((Object) guVarA, "FragmentClaimBulkyScanBi…flater, container, false)");
        this.f14758b = guVarA;
        if (guVarA == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        guVarA.a(e());
        gu guVar = this.f14758b;
        if (guVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        guVar.a((androidx.lifecycle.p) this);
        gu guVar2 = this.f14758b;
        if (guVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return guVar2.d();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) throws InterruptedException {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        g();
        h();
        c();
        i();
        Thread.sleep(100L);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f14761a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.fragment.app.e eVar) {
            super(0);
            this.f14761a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ai a() {
            androidx.fragment.app.f fVarRequireActivity = this.f14761a.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            ai viewModelStore = fVarRequireActivity.getViewModelStore();
            kotlin.jvm.internal.j.a((Object) viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<ah.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f14762a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(androidx.fragment.app.e eVar) {
            super(0);
            this.f14762a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ah.b a() {
            androidx.fragment.app.f fVarRequireActivity = this.f14762a.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            ah.b defaultViewModelProviderFactory = fVarRequireActivity.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.j.a((Object) defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    private final void g() {
        UiHelper uiHelper = UiHelper.f16652a;
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        this.f14759c = uiHelper.b(fVarRequireActivity, "Mohon Tunggu,", "Request Anda sedang diproses");
        gu guVar = this.f14758b;
        if (guVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        FontTextView fontTextView = guVar.h;
        kotlin.jvm.internal.j.a((Object) fontTextView, "binding.ftvTitle");
        fontTextView.setText(getString(b.l.aA));
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            UiHelper uiHelper = UiHelper.f16652a;
            androidx.fragment.app.f fVarRequireActivity = ClaimBulkyScanFragment.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            uiHelper.a((Activity) fVarRequireActivity);
            ClaimBulkyScanFragment.this.requireActivity().onBackPressed();
        }
    }

    private final void h() {
        gu guVar = this.f14758b;
        if (guVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        guVar.f11506c.setOnClickListener(new f());
        gu guVar2 = this.f14758b;
        if (guVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        guVar2.f11507d.setOnClickListener(new g());
        gu guVar3 = this.f14758b;
        if (guVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        guVar3.e.setOnClickListener(new h());
        gu guVar4 = this.f14758b;
        if (guVar4 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        guVar4.g.setOnKeyListener(new i());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ScanClaimBulkyViewModel scanClaimBulkyViewModelE = ClaimBulkyScanFragment.this.e();
            TextInputEditText textInputEditText = ClaimBulkyScanFragment.this.a().g;
            kotlin.jvm.internal.j.a((Object) textInputEditText, "binding.etScanValue");
            if (scanClaimBulkyViewModelE.a(String.valueOf(textInputEditText.getText()))) {
                ClaimBulkyScanFragment.this.e().i();
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "view", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class h implements View.OnClickListener {
        h() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ArrayList<TaskBulkyDetail> arrayListA = ClaimBulkyScanFragment.this.e().c().a();
            if (arrayListA != null) {
                if (arrayListA.size() != 0) {
                    ClaimBulkyScanFragment.this.f().b().b(ClaimBulkyScanFragment.this.e().c().a());
                    ClaimBulkyScanFragment.this.f().B();
                    ClaimBulkyScanFragment.this.e().k();
                    androidx.navigation.o oVarA = id.anteraja.maa.agent.view.ui.claimbulky.c.a();
                    kotlin.jvm.internal.j.a((Object) oVarA, "ClaimBulkyScanFragmentDi…nFragmentToTaskFragment()");
                    v.a(view).a(oVarA);
                    return;
                }
                ClaimBulkyScanFragment.this.a("Order masih kosong");
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u000e\u0010\u0007\u001a\n \u0004*\u0004\u0018\u00010\b0\bH\n¢\u0006\u0002\b\t"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "<anonymous parameter 0>", "Landroid/view/View;", "kotlin.jvm.PlatformType", "keyCode", BuildConfig.FLAVOR, "event", "Landroid/view/KeyEvent;", "onKey"}, k = 3, mv = {1, 1, 15})
    static final class i implements View.OnKeyListener {
        i() {
        }

        @Override // android.view.View.OnKeyListener
        public final boolean onKey(View view, int i, KeyEvent keyEvent) {
            if (i != 66) {
                return false;
            }
            kotlin.jvm.internal.j.a((Object) keyEvent, "event");
            if (keyEvent.getAction() != 1) {
                return false;
            }
            ScanClaimBulkyViewModel scanClaimBulkyViewModelE = ClaimBulkyScanFragment.this.e();
            TextInputEditText textInputEditText = ClaimBulkyScanFragment.this.a().g;
            kotlin.jvm.internal.j.a((Object) textInputEditText, "binding.etScanValue");
            if (scanClaimBulkyViewModelE.a(String.valueOf(textInputEditText.getText()))) {
                ClaimBulkyScanFragment.c(ClaimBulkyScanFragment.this).a();
                ClaimBulkyScanFragment.this.e().i();
            }
            return true;
        }
    }

    public final void c() {
        e().c().a(getViewLifecycleOwner(), new j());
        e().b().a(getViewLifecycleOwner(), new k());
        e().b().a(getViewLifecycleOwner(), new l());
        e().f().a(getViewLifecycleOwner(), new m());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u000120\u0010\u0002\u001a,\u0012\u0004\u0012\u00020\u0004 \u0006*\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00050\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "result", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/response/TaskBulkyDetail;", "Lkotlin/collections/ArrayList;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class j<T> implements x<ArrayList<TaskBulkyDetail>> {
        j() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(ArrayList<TaskBulkyDetail> arrayList) {
            if (arrayList != null) {
                FontTextView fontTextView = ClaimBulkyScanFragment.this.a().p;
                kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvLabelCount");
                fontTextView.setText("Total Order Berhasil : " + arrayList.size() + " Order");
                FontButton fontButton = ClaimBulkyScanFragment.this.a().e;
                kotlin.jvm.internal.j.a((Object) fontButton, "binding.btnSubmit");
                fontButton.setText("Submit " + arrayList.size() + " Order");
                if (arrayList.size() > 0) {
                    kotlinx.coroutines.f.a(kotlinx.coroutines.aj.a(Dispatchers.c()), null, null, new a(null, this, arrayList), 3, null);
                }
            }
        }

        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "id/anteraja/maa/agent/view/ui/claimbulky/ClaimBulkyScanFragment$bindViewModel$1$1$1"}, k = 3, mv = {1, 1, 15})
        static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super kotlin.v>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f14772a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f14773b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ j f14774c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ ArrayList f14775d;
            private CoroutineScope e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Continuation continuation, j jVar, ArrayList arrayList) {
                super(2, continuation);
                this.f14774c = jVar;
                this.f14775d = arrayList;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object a(CoroutineScope coroutineScope, Continuation<? super kotlin.v> continuation) {
                return ((a) a((Object) coroutineScope, (Continuation<?>) continuation)).a(kotlin.v.f17480a);
            }

            @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
            public final Continuation<kotlin.v> a(Object obj, Continuation<?> continuation) {
                kotlin.jvm.internal.j.c(continuation, "completion");
                a aVar = new a(continuation, this.f14774c, this.f14775d);
                aVar.e = (CoroutineScope) obj;
                return aVar;
            }

            @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
            public final Object a(Object obj) {
                Object objA = kotlin.coroutines.intrinsics.b.a();
                int i = this.f14773b;
                if (i == 0) {
                    kotlin.p.a(obj);
                    this.f14772a = this.e;
                    this.f14773b = 1;
                    if (at.a(2000L, this) == objA) {
                        return objA;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.p.a(obj);
                }
                ClaimBulkyScanFragment.this.l();
                return kotlin.v.f17480a;
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "result", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class k<T> implements x<Boolean> {
        k() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "result");
            if (bool.booleanValue()) {
                ClaimBulkyScanFragment.this.b().show();
            } else {
                ClaimBulkyScanFragment.this.b().dismiss();
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "result", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class l<T> implements x<Boolean> {
        l() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "result");
            if (bool.booleanValue()) {
                ClaimBulkyScanFragment.this.e().h().b(0);
            } else {
                ClaimBulkyScanFragment.this.e().h().b(8);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "error", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class m<T> implements x<String> {
        m() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            ClaimBulkyScanFragment.this.a(str);
        }
    }

    private final void i() {
        e().c().b(f().b().a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        androidx.camera.lifecycle.b bVar = this.g;
        if (bVar == null) {
            kotlin.jvm.internal.j.b("cameraProvider");
        }
        bVar.a();
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        androidx.fragment.app.f fVar = fVarRequireActivity;
        SpannableString spannableString = new SpannableString(getString(b.l.bG));
        spannableString.setSpan(new StyleSpan(2), 31, spannableString.length(), 33);
        String string = getString(b.l.C);
        kotlin.jvm.internal.j.a((Object) string, "getString(R.string.maa_btn_yes)");
        String string2 = getString(b.l.z);
        kotlin.jvm.internal.j.a((Object) string2, "getString(R.string.maa_btn_no)");
        id.anteraja.maa.common.utils.m.b(fVar, true, (32 & 4) != 0 ? (Integer) null : null, spannableString, (32 & 16) != 0 ? "Yes" : string, (32 & 32) != 0 ? "No" : string2, (32 & 64) != 0, this.j);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/claimbulky/ClaimBulkyScanFragment$infoListener$1", "Lid/anteraja/maa/common/utils/CustomNoIconDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "btn", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class o implements CustomNoIconDialogListener {
        o() {
        }

        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 1, 15})
        @DebugMetadata(b = "ClaimBulkyScanFragment.kt", c = {}, d = "invokeSuspend", e = "id.anteraja.maa.agent.view.ui.claimbulky.ClaimBulkyScanFragment$infoListener$1$onButtonClicked$1")
        static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super kotlin.v>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f14784a;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private CoroutineScope f14786c;

            a(Continuation continuation) {
                super(2, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object a(CoroutineScope coroutineScope, Continuation<? super kotlin.v> continuation) {
                return ((a) a((Object) coroutineScope, (Continuation<?>) continuation)).a(kotlin.v.f17480a);
            }

            @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
            public final Continuation<kotlin.v> a(Object obj, Continuation<?> continuation) {
                kotlin.jvm.internal.j.c(continuation, "completion");
                a aVar = o.this.new a(continuation);
                aVar.f14786c = (CoroutineScope) obj;
                return aVar;
            }

            @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
            public final Object a(Object obj) {
                kotlin.coroutines.intrinsics.b.a();
                if (this.f14784a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.p.a(obj);
                ClaimBulkyScanFragment.this.l();
                return kotlin.v.f17480a;
            }
        }

        @Override // id.anteraja.maa.common.utils.CustomNoIconDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "btn");
            if (button == Button.YES) {
                kotlinx.coroutines.f.a(kotlinx.coroutines.aj.a(Dispatchers.c()), null, null, new a(null), 3, null);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/claimbulky/ClaimBulkyScanFragment$exitListener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class n implements CustomDialogListener {
        n() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (button != Button.YES) {
                kotlinx.coroutines.f.a(kotlinx.coroutines.aj.a(Dispatchers.c()), null, null, new a(null), 3, null);
            } else {
                ClaimBulkyScanFragment.this.requireActivity().finish();
            }
        }

        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 1, 15})
        @DebugMetadata(b = "ClaimBulkyScanFragment.kt", c = {}, d = "invokeSuspend", e = "id.anteraja.maa.agent.view.ui.claimbulky.ClaimBulkyScanFragment$exitListener$1$onButtonClicked$1")
        static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super kotlin.v>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f14780a;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private CoroutineScope f14782c;

            a(Continuation continuation) {
                super(2, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object a(CoroutineScope coroutineScope, Continuation<? super kotlin.v> continuation) {
                return ((a) a((Object) coroutineScope, (Continuation<?>) continuation)).a(kotlin.v.f17480a);
            }

            @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
            public final Continuation<kotlin.v> a(Object obj, Continuation<?> continuation) {
                kotlin.jvm.internal.j.c(continuation, "completion");
                a aVar = n.this.new a(continuation);
                aVar.f14782c = (CoroutineScope) obj;
                return aVar;
            }

            @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
            public final Object a(Object obj) {
                kotlin.coroutines.intrinsics.b.a();
                if (this.f14780a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.p.a(obj);
                ClaimBulkyScanFragment.this.l();
                return kotlin.v.f17480a;
            }
        }
    }

    @Override // androidx.fragment.app.e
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
            requireActivity().finish();
        }
    }

    private final boolean k() {
        return androidx.core.content.a.b(requireActivity(), "android.permission.CAMERA") == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l() {
        com.google.a.a.a.a<androidx.camera.lifecycle.b> aVarA = androidx.camera.lifecycle.b.a(requireActivity());
        kotlin.jvm.internal.j.a((Object) aVarA, "ProcessCameraProvider.ge…stance(requireActivity())");
        aVarA.a(new t(aVarA), androidx.core.content.a.d(requireActivity()));
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "run"}, k = 3, mv = {1, 1, 15})
    static final class t implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.a.a.a.a f14800b;

        t(com.google.a.a.a.a aVar) {
            this.f14800b = aVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            try {
                androidx.camera.lifecycle.b bVar = (androidx.camera.lifecycle.b) this.f14800b.get();
                ClaimBulkyScanFragment claimBulkyScanFragment = ClaimBulkyScanFragment.this;
                kotlin.jvm.internal.j.a((Object) bVar, "cameraProvider");
                claimBulkyScanFragment.a(bVar);
            } catch (RuntimeException unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(androidx.camera.lifecycle.b bVar) {
        this.g = bVar;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        gu guVar = this.f14758b;
        if (guVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        PreviewView previewView = guVar.m;
        kotlin.jvm.internal.j.a((Object) previewView, "binding.previewView");
        previewView.getDisplay().getRealMetrics(displayMetrics);
        int iA = id.anteraja.maa.common.utils.b.a.a(displayMetrics);
        am.a aVar = new am.a();
        gu guVar2 = this.f14758b;
        if (guVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        PreviewView previewView2 = guVar2.m;
        kotlin.jvm.internal.j.a((Object) previewView2, "binding.previewView");
        Display display = previewView2.getDisplay();
        kotlin.jvm.internal.j.a((Object) display, "binding.previewView.display");
        am amVarC = aVar.d(display.getRotation()).a(iA).c();
        gu guVar3 = this.f14758b;
        if (guVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        PreviewView previewView3 = guVar3.m;
        kotlin.jvm.internal.j.a((Object) previewView3, "binding.previewView");
        amVarC.a(previewView3.getSurfaceProvider());
        kotlin.jvm.internal.j.a((Object) amVarC, "Preview.Builder()\n      …ceProvider)\n            }");
        com.google.mlkit.vision.barcode.b bVarA = com.google.mlkit.vision.barcode.d.a();
        kotlin.jvm.internal.j.a((Object) bVarA, "BarcodeScanning.getClient()");
        v.c cVar = new v.c();
        gu guVar4 = this.f14758b;
        if (guVar4 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        PreviewView previewView4 = guVar4.m;
        kotlin.jvm.internal.j.a((Object) previewView4, "binding.previewView");
        Display display2 = previewView4.getDisplay();
        kotlin.jvm.internal.j.a((Object) display2, "binding.previewView.display");
        androidx.camera.a.v vVarC = cVar.d(display2.getRotation()).a(iA).c();
        vVarC.a(this.h, new e(bVarA));
        kotlin.jvm.internal.j.a((Object) vVarC, "ImageAnalysis.Builder()\n…         })\n            }");
        aw awVarA = new aw.a().a(amVarC).a(vVarC).a();
        kotlin.jvm.internal.j.a((Object) awVarA, "UseCaseGroup.Builder().a…UseCase\n        ).build()");
        try {
            androidx.camera.lifecycle.b bVar2 = this.g;
            if (bVar2 == null) {
                kotlin.jvm.internal.j.b("cameraProvider");
            }
            bVar2.a();
            androidx.camera.lifecycle.b bVar3 = this.g;
            if (bVar3 == null) {
                kotlin.jvm.internal.j.b("cameraProvider");
            }
            androidx.camera.a.g gVarA = bVar3.a(this, new m.a().a(1).a(), awVarA);
            kotlin.jvm.internal.j.a((Object) gVarA, "cameraProvider.bindToLif…seCaseGroup\n            )");
            this.f = gVarA;
        } catch (Exception unused) {
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "imageProxy", "Landroidx/camera/core/ImageProxy;", "analyze", "id/anteraja/maa/agent/view/ui/claimbulky/ClaimBulkyScanFragment$bindPreview$analysisUseCase$1$1"}, k = 3, mv = {1, 1, 15})
    static final class e implements v.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.mlkit.vision.barcode.b f14766b;

        e(com.google.mlkit.vision.barcode.b bVar) {
            this.f14766b = bVar;
        }

        @Override // androidx.camera.a.v.a
        public final void analyze(ac acVar) {
            kotlin.jvm.internal.j.c(acVar, "imageProxy");
            ClaimBulkyScanFragment.this.a(this.f14766b, acVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(com.google.mlkit.vision.barcode.b bVar, ac acVar) {
        Image imageG = acVar.g();
        if (imageG != null) {
            ab abVarF = acVar.f();
            kotlin.jvm.internal.j.a((Object) abVarF, "imageProxy.imageInfo");
            com.google.mlkit.vision.common.a aVarA = com.google.mlkit.vision.common.a.a(imageG, abVarF.c());
            kotlin.jvm.internal.j.a((Object) aVarA, "InputImage.fromMediaImag…mageInfo.rotationDegrees)");
            bVar.a(aVarA).a(new q(acVar, bVar)).a(new r(imageG, this, acVar, bVar)).a(new s(imageG, this, acVar, bVar));
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00060\u0003H\n¢\u0006\u0002\b\u0007¨\u0006\b"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "barcodeList", BuildConfig.FLAVOR, "Lcom/google/mlkit/vision/barcode/Barcode;", "kotlin.jvm.PlatformType", BuildConfig.FLAVOR, "onSuccess", "id/anteraja/maa/agent/view/ui/claimbulky/ClaimBulkyScanFragment$processImageProxy$1$1"}, k = 3, mv = {1, 1, 15})
    static final class q<TResult> implements com.google.android.gms.j.h<List<com.google.mlkit.vision.barcode.a>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ac f14789b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.google.mlkit.vision.barcode.b f14790c;

        q(ac acVar, com.google.mlkit.vision.barcode.b bVar) {
            this.f14789b = acVar;
            this.f14790c = bVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:30:0x006f  */
        @Override // com.google.android.gms.j.h
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void onSuccess(java.util.List<com.google.mlkit.vision.barcode.a> r6) {
            /*
                r5 = this;
                r0 = r6
                java.util.Collection r0 = (java.util.Collection) r0
                r1 = 1
                r2 = 0
                if (r0 == 0) goto L10
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto Le
                goto L10
            Le:
                r0 = 0
                goto L11
            L10:
                r0 = 1
            L11:
                if (r0 != 0) goto Lb4
                java.lang.Object r0 = r6.get(r2)
                java.lang.String r3 = "barcodeList[0]"
                kotlin.jvm.internal.j.a(r0, r3)
                com.google.mlkit.vision.barcode.a r0 = (com.google.mlkit.vision.barcode.a) r0
                java.lang.String r0 = r0.a()
                java.lang.CharSequence r0 = (java.lang.CharSequence) r0
                if (r0 == 0) goto L2f
                int r0 = r0.length()
                if (r0 != 0) goto L2d
                goto L2f
            L2d:
                r0 = 0
                goto L30
            L2f:
                r0 = 1
            L30:
                if (r0 != 0) goto Lb4
                id.anteraja.maa.agent.view.ui.claimbulky.ClaimBulkyScanFragment r0 = id.anteraja.maa.agent.view.ui.claimbulky.ClaimBulkyScanFragment.this
                androidx.camera.lifecycle.b r0 = id.anteraja.maa.agent.view.ui.claimbulky.ClaimBulkyScanFragment.c(r0)
                r0.a()
                java.lang.Object r0 = r6.get(r2)     // Catch: java.lang.Exception -> La7
                kotlin.jvm.internal.j.a(r0, r3)     // Catch: java.lang.Exception -> La7
                com.google.mlkit.vision.barcode.a r0 = (com.google.mlkit.vision.barcode.a) r0     // Catch: java.lang.Exception -> La7
                int r0 = r0.b()     // Catch: java.lang.Exception -> La7
                java.lang.Object r6 = r6.get(r2)     // Catch: java.lang.Exception -> La7
                com.google.mlkit.vision.barcode.a r6 = (com.google.mlkit.vision.barcode.a) r6     // Catch: java.lang.Exception -> La7
                java.lang.String r3 = ""
                if (r6 == 0) goto L6f
                java.lang.String r6 = r6.a()     // Catch: java.lang.Exception -> La7
                if (r6 == 0) goto L6f
                if (r6 == 0) goto L67
                java.lang.CharSequence r6 = (java.lang.CharSequence) r6     // Catch: java.lang.Exception -> La7
                java.lang.CharSequence r6 = kotlin.text.n.b(r6)     // Catch: java.lang.Exception -> La7
                java.lang.String r6 = r6.toString()     // Catch: java.lang.Exception -> La7
                if (r6 == 0) goto L6f
                goto L70
            L67:
                java.lang.NullPointerException r6 = new java.lang.NullPointerException     // Catch: java.lang.Exception -> La7
                java.lang.String r0 = "null cannot be cast to non-null type kotlin.CharSequence"
                r6.<init>(r0)     // Catch: java.lang.Exception -> La7
                throw r6     // Catch: java.lang.Exception -> La7
            L6f:
                r6 = r3
            L70:
                if (r0 == r1) goto L76
                r4 = 2
                if (r0 == r4) goto L76
                goto L77
            L76:
                r3 = r6
            L77:
                r6 = r3
                java.lang.CharSequence r6 = (java.lang.CharSequence) r6     // Catch: java.lang.Exception -> La7
                int r6 = r6.length()     // Catch: java.lang.Exception -> La7
                if (r6 <= 0) goto L81
                goto L82
            L81:
                r1 = 0
            L82:
                if (r1 == 0) goto Lb4
                id.anteraja.maa.agent.view.ui.claimbulky.ClaimBulkyScanFragment r6 = id.anteraja.maa.agent.view.ui.claimbulky.ClaimBulkyScanFragment.this     // Catch: java.lang.Exception -> La7
                id.anteraja.maa.agent.f.dc r6 = id.anteraja.maa.agent.view.ui.claimbulky.ClaimBulkyScanFragment.a(r6)     // Catch: java.lang.Exception -> La7
                boolean r6 = r6.a(r3)     // Catch: java.lang.Exception -> La7
                if (r6 == 0) goto Lb4
                id.anteraja.maa.agent.view.ui.claimbulky.ClaimBulkyScanFragment r6 = id.anteraja.maa.agent.view.ui.claimbulky.ClaimBulkyScanFragment.this     // Catch: java.lang.Exception -> La7
                id.anteraja.maa.agent.f.dc r6 = id.anteraja.maa.agent.view.ui.claimbulky.ClaimBulkyScanFragment.a(r6)     // Catch: java.lang.Exception -> La7
                androidx.lifecycle.w r6 = r6.e()     // Catch: java.lang.Exception -> La7
                r6.b(r3)     // Catch: java.lang.Exception -> La7
                id.anteraja.maa.agent.view.ui.claimbulky.ClaimBulkyScanFragment r6 = id.anteraja.maa.agent.view.ui.claimbulky.ClaimBulkyScanFragment.this     // Catch: java.lang.Exception -> La7
                id.anteraja.maa.agent.f.dc r6 = id.anteraja.maa.agent.view.ui.claimbulky.ClaimBulkyScanFragment.a(r6)     // Catch: java.lang.Exception -> La7
                r6.i()     // Catch: java.lang.Exception -> La7
                goto Lb4
            La7:
                r6 = move-exception
                r6.printStackTrace()
                id.anteraja.maa.agent.view.ui.claimbulky.ClaimBulkyScanFragment r6 = id.anteraja.maa.agent.view.ui.claimbulky.ClaimBulkyScanFragment.this
                id.anteraja.maa.agent.f.dc r6 = id.anteraja.maa.agent.view.ui.claimbulky.ClaimBulkyScanFragment.a(r6)
                r6.f()
            Lb4:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.view.ui.claimbulky.ClaimBulkyScanFragment.q.onSuccess(java.util.List):void");
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/lang/Exception;", "onFailure", "id/anteraja/maa/agent/view/ui/claimbulky/ClaimBulkyScanFragment$processImageProxy$1$2"}, k = 3, mv = {1, 1, 15})
    static final class r implements com.google.android.gms.j.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Image f14791a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ClaimBulkyScanFragment f14792b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ac f14793c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ com.google.mlkit.vision.barcode.b f14794d;

        r(Image image, ClaimBulkyScanFragment claimBulkyScanFragment, ac acVar, com.google.mlkit.vision.barcode.b bVar) {
            this.f14791a = image;
            this.f14792b = claimBulkyScanFragment;
            this.f14793c = acVar;
            this.f14794d = bVar;
        }

        @Override // com.google.android.gms.j.g
        public final void onFailure(Exception exc) {
            kotlin.jvm.internal.j.c(exc, "it");
            this.f14791a.close();
            this.f14793c.close();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0000\u001a\u00020\u000120\u0010\u0002\u001a,\u0012(\u0012&\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005 \u0006*\u0012\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u00070\u00040\u0003H\n¢\u0006\u0002\b\b¨\u0006\t"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lcom/google/android/gms/tasks/Task;", BuildConfig.FLAVOR, "Lcom/google/mlkit/vision/barcode/Barcode;", "kotlin.jvm.PlatformType", BuildConfig.FLAVOR, "onComplete", "id/anteraja/maa/agent/view/ui/claimbulky/ClaimBulkyScanFragment$processImageProxy$1$3"}, k = 3, mv = {1, 1, 15})
    static final class s<TResult> implements com.google.android.gms.j.f<List<com.google.mlkit.vision.barcode.a>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Image f14795a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ClaimBulkyScanFragment f14796b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ac f14797c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ com.google.mlkit.vision.barcode.b f14798d;

        s(Image image, ClaimBulkyScanFragment claimBulkyScanFragment, ac acVar, com.google.mlkit.vision.barcode.b bVar) {
            this.f14795a = image;
            this.f14796b = claimBulkyScanFragment;
            this.f14797c = acVar;
            this.f14798d = bVar;
        }

        @Override // com.google.android.gms.j.f
        public final void onComplete(com.google.android.gms.j.l<List<com.google.mlkit.vision.barcode.a>> lVar) {
            kotlin.jvm.internal.j.c(lVar, "it");
            this.f14795a.close();
            this.f14797c.close();
        }
    }

    public final void a(String str) {
        kotlin.jvm.internal.j.c(str, "msg");
        androidx.camera.lifecycle.b bVar = this.g;
        if (bVar == null) {
            kotlin.jvm.internal.j.b("cameraProvider");
        }
        bVar.a();
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        id.anteraja.maa.common.utils.m.a((Activity) fVarRequireActivity, false, (CharSequence) BuildConfig.FLAVOR, (CharSequence) str, "OK", BuildConfig.FLAVOR, false, (CustomNoIconDialogListener) this.i);
    }

    @Override // androidx.fragment.app.e
    public void onResume() {
        super.onResume();
        if (k()) {
            l();
        } else {
            androidx.core.app.a.a(requireActivity(), new String[]{"android.permission.CAMERA"}, 1011);
        }
    }

    @Override // androidx.fragment.app.e
    public void onDestroy() {
        this.h.shutdown();
        super.onDestroy();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"id/anteraja/maa/agent/view/ui/claimbulky/ClaimBulkyScanFragment$onAttach$callback$1", "Landroidx/activity/OnBackPressedCallback;", "handleOnBackPressed", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class p extends androidx.activity.c {
        p(boolean z) {
            super(z);
        }

        @Override // androidx.activity.c
        public void c() {
            ClaimBulkyScanFragment.this.j();
        }
    }

    @Override // androidx.fragment.app.e
    public void onAttach(Context context) {
        kotlin.jvm.internal.j.c(context, "context");
        super.onAttach(context);
        p pVar = new p(true);
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        fVarRequireActivity.getOnBackPressedDispatcher().a(this, pVar);
    }
}
