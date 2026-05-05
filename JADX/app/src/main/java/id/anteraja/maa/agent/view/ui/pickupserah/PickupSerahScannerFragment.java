package id.anteraja.maa.agent.view.ui.pickupserah;

import android.app.Activity;
import android.content.Context;
import android.media.Image;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.camera.a.ab;
import androidx.camera.a.ac;
import androidx.camera.a.am;
import androidx.camera.a.aw;
import androidx.camera.a.m;
import androidx.camera.a.v;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.ae;
import androidx.lifecycle.ah;
import androidx.lifecycle.ai;
import androidx.lifecycle.w;
import androidx.lifecycle.x;
import androidx.navigation.o;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b.le;
import id.anteraja.maa.agent.viewmodel.SerahPickupViewModel;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.b.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.t;
import kotlin.p;
import kotlin.reflect.KProperty;
import kotlin.v;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.aj;
import kotlinx.coroutines.at;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000{\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u000fH\u0003J\b\u0010 \u001a\u00020\u001eH\u0002J\b\u0010!\u001a\u00020\u001eH\u0002J\b\u0010\"\u001a\u00020#H\u0002J\u0012\u0010$\u001a\u00020\u001e2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J&\u0010'\u001a\u0004\u0018\u00010(2\u0006\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010,2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\b\u0010-\u001a\u00020\u001eH\u0016J\b\u0010.\u001a\u00020\u001eH\u0016J\u001a\u0010/\u001a\u00020\u001e2\u0006\u00100\u001a\u00020(2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\u0018\u00101\u001a\u00020\u001e2\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u000205H\u0003J\b\u00106\u001a\u00020\u001eH\u0002R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n \r*\u0004\u0018\u00010\f0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0010\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0017R\u001b\u0010\u0018\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\b\u001a\u0004\b\u001a\u0010\u001b¨\u00067"}, d2 = {"Lid/anteraja/maa/agent/view/ui/pickupserah/PickupSerahScannerFragment;", "Landroidx/fragment/app/Fragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentSerahPickupScannerBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentSerahPickupScannerBinding;", "binding$delegate", "Lkotlin/Lazy;", "camera", "Landroidx/camera/core/Camera;", "cameraExecutor", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "cameraProvider", "Landroidx/camera/lifecycle/ProcessCameraProvider;", "errMsg", "Landroidx/lifecycle/MutableLiveData;", BuildConfig.FLAVOR, "getErrMsg", "()Landroidx/lifecycle/MutableLiveData;", "qrCodeTextWatcher", "id/anteraja/maa/agent/view/ui/pickupserah/PickupSerahScannerFragment$qrCodeTextWatcher$1", "Lid/anteraja/maa/agent/view/ui/pickupserah/PickupSerahScannerFragment$qrCodeTextWatcher$1;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/SerahPickupViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/SerahPickupViewModel;", "viewModel$delegate", "bindPreview", BuildConfig.FLAVOR, "camProvider", "bindViewEvent", "bindViewModel", "isCameraPermissionGranted", BuildConfig.FLAVOR, "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onDestroy", "onResume", "onViewCreated", "view", "processImageProxy", "barcodeScanner", "Lcom/google/mlkit/vision/barcode/BarcodeScanner;", "imageProxy", "Landroidx/camera/core/ImageProxy;", "startCamera", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class PickupSerahScannerFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f16020a = {t.a(new r(t.b(PickupSerahScannerFragment.class), "binding", "getBinding()Lid/anteraja/maa/agent/databinding/FragmentSerahPickupScannerBinding;")), t.a(new r(t.b(PickupSerahScannerFragment.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/SerahPickupViewModel;"))};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private androidx.camera.a.g f16023d;
    private androidx.camera.lifecycle.b e;
    private HashMap i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lazy f16021b = kotlin.i.a(new h());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f16022c = ae.a(this, t.b(SerahPickupViewModel.class), new a(this), new b(this));
    private final ExecutorService f = Executors.newSingleThreadExecutor();
    private final w<String> g = new w<>(null);
    private final l h = new l();

    /* JADX INFO: Access modifiers changed from: private */
    public final le b() {
        Lazy lazy = this.f16021b;
        KProperty kProperty = f16020a[0];
        return (le) lazy.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SerahPickupViewModel c() {
        Lazy lazy = this.f16022c;
        KProperty kProperty = f16020a[1];
        return (SerahPickupViewModel) lazy.b();
    }

    public void a() {
        HashMap map = this.i;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        a();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/agent/databinding/FragmentSerahPickupScannerBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class h extends Lambda implements Function0<le> {
        h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final le a() {
            return le.a(PickupSerahScannerFragment.this.getLayoutInflater());
        }
    }

    public PickupSerahScannerFragment() {
    }

    public static final /* synthetic */ androidx.camera.lifecycle.b d(PickupSerahScannerFragment pickupSerahScannerFragment) {
        androidx.camera.lifecycle.b bVar = pickupSerahScannerFragment.e;
        if (bVar == null) {
            kotlin.jvm.internal.j.b("cameraProvider");
        }
        return bVar;
    }

    @Override // androidx.fragment.app.e
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        le leVarB = b();
        kotlin.jvm.internal.j.a((Object) leVarB, "binding");
        return leVarB.a();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        b().f.addTextChangedListener(this.h);
        d();
        e();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            SerahPickupViewModel serahPickupViewModelC = PickupSerahScannerFragment.this.c();
            AppCompatEditText appCompatEditText = PickupSerahScannerFragment.this.b().f;
            kotlin.jvm.internal.j.a((Object) appCompatEditText, "binding.etCode");
            serahPickupViewModelC.a(String.valueOf(appCompatEditText.getText()));
            UiHelper uiHelper = UiHelper.f16652a;
            androidx.fragment.app.f fVarRequireActivity = PickupSerahScannerFragment.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            uiHelper.a((Activity) fVarRequireActivity);
        }
    }

    private final void d() {
        b().f11824b.setOnClickListener(new d());
        b().f11823a.setOnClickListener(new e());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f16024a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.fragment.app.e eVar) {
            super(0);
            this.f16024a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ai a() {
            androidx.fragment.app.f fVarRequireActivity = this.f16024a.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            ai viewModelStore = fVarRequireActivity.getViewModelStore();
            kotlin.jvm.internal.j.a((Object) viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<ah.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f16025a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(androidx.fragment.app.e eVar) {
            super(0);
            this.f16025a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ah.b a() {
            androidx.fragment.app.f fVarRequireActivity = this.f16025a.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            ah.b defaultViewModelProviderFactory = fVarRequireActivity.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.j.a((Object) defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PickupSerahScannerFragment.this.requireActivity().onBackPressed();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012.\u0010\u0002\u001a*\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005 \u0006*\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lkotlin/Pair;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements x<Pair<? extends String, ? extends Boolean>> {
        f() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Pair<String, Boolean> pair) {
            Boolean boolB = pair.b();
            if (boolB != null) {
                if (boolB.booleanValue()) {
                    o oVarA = id.anteraja.maa.agent.view.ui.pickupserah.b.a();
                    kotlin.jvm.internal.j.a((Object) oVarA, "PickupSerahScannerFragme…agmentToSummaryFragment()");
                    androidx.navigation.fragment.b.a(PickupSerahScannerFragment.this).a(oVarA);
                } else {
                    UiHelper uiHelper = UiHelper.f16652a;
                    Context contextRequireContext = PickupSerahScannerFragment.this.requireContext();
                    kotlin.jvm.internal.j.a((Object) contextRequireContext, "requireContext()");
                    CoordinatorLayout coordinatorLayout = PickupSerahScannerFragment.this.b().e;
                    kotlin.jvm.internal.j.a((Object) coordinatorLayout, "binding.clToast");
                    CoordinatorLayout coordinatorLayout2 = coordinatorLayout;
                    String strA = pair.a();
                    if (strA == null) {
                        strA = BuildConfig.FLAVOR;
                    }
                    uiHelper.b(contextRequireContext, coordinatorLayout2, strA);
                }
                kotlinx.coroutines.f.a(aj.a(Dispatchers.c()), null, null, new a(null, this, pair), 3, null);
            }
        }

        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "id/anteraja/maa/agent/view/ui/pickupserah/PickupSerahScannerFragment$bindViewModel$1$1$1"}, k = 3, mv = {1, 1, 15})
        static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super v>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f16031a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f16032b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ f f16033c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Pair f16034d;
            private CoroutineScope e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Continuation continuation, f fVar, Pair pair) {
                super(2, continuation);
                this.f16033c = fVar;
                this.f16034d = pair;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object a(CoroutineScope coroutineScope, Continuation<? super v> continuation) {
                return ((a) a((Object) coroutineScope, (Continuation<?>) continuation)).a(v.f17480a);
            }

            @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
            public final Continuation<v> a(Object obj, Continuation<?> continuation) {
                kotlin.jvm.internal.j.c(continuation, "completion");
                a aVar = new a(continuation, this.f16033c, this.f16034d);
                aVar.e = (CoroutineScope) obj;
                return aVar;
            }

            @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
            public final Object a(Object obj) {
                Object objA = kotlin.coroutines.intrinsics.b.a();
                int i = this.f16032b;
                if (i == 0) {
                    p.a(obj);
                    this.f16031a = this.e;
                    this.f16032b = 1;
                    if (at.a(2000L, this) == objA) {
                        return objA;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p.a(obj);
                }
                PickupSerahScannerFragment.this.f();
                return v.f17480a;
            }
        }
    }

    private final void e() {
        c().b().a(getViewLifecycleOwner(), new f());
        c().c().a(getViewLifecycleOwner(), new g());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements x<Boolean> {
        g() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                ProgressBar progressBar = PickupSerahScannerFragment.this.b().i;
                kotlin.jvm.internal.j.a((Object) progressBar, "binding.loading");
                progressBar.setVisibility(0);
                FontTextView fontTextView = PickupSerahScannerFragment.this.b().g;
                kotlin.jvm.internal.j.a((Object) fontTextView, "binding.ftSubmit");
                fontTextView.setVisibility(8);
                return;
            }
            ProgressBar progressBar2 = PickupSerahScannerFragment.this.b().i;
            kotlin.jvm.internal.j.a((Object) progressBar2, "binding.loading");
            progressBar2.setVisibility(8);
            FontTextView fontTextView2 = PickupSerahScannerFragment.this.b().g;
            kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.ftSubmit");
            fontTextView2.setVisibility(0);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J*\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J*\u0010\f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000e"}, d2 = {"id/anteraja/maa/agent/view/ui/pickupserah/PickupSerahScannerFragment$qrCodeTextWatcher$1", "Landroid/text/TextWatcher;", "afterTextChanged", BuildConfig.FLAVOR, "s", "Landroid/text/Editable;", "beforeTextChanged", BuildConfig.FLAVOR, "start", BuildConfig.FLAVOR, "count", "after", "onTextChanged", "before", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class l implements TextWatcher {
        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        l() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            ConstraintLayout constraintLayout = PickupSerahScannerFragment.this.b().f11824b;
            kotlin.jvm.internal.j.a((Object) constraintLayout, "binding.btnScan");
            constraintLayout.setEnabled((s != null ? s.length() : 0) >= 12);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
        com.google.a.a.a.a<androidx.camera.lifecycle.b> aVarA = androidx.camera.lifecycle.b.a(requireActivity());
        kotlin.jvm.internal.j.a((Object) aVarA, "ProcessCameraProvider.ge…stance(requireActivity())");
        aVarA.a(new m(aVarA), androidx.core.content.a.d(requireActivity()));
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "run"}, k = 3, mv = {1, 1, 15})
    static final class m implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.a.a.a.a f16050b;

        m(com.google.a.a.a.a aVar) {
            this.f16050b = aVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            try {
                androidx.camera.lifecycle.b bVar = (androidx.camera.lifecycle.b) this.f16050b.get();
                PickupSerahScannerFragment pickupSerahScannerFragment = PickupSerahScannerFragment.this;
                kotlin.jvm.internal.j.a((Object) bVar, "cameraProvider");
                pickupSerahScannerFragment.a(bVar);
            } catch (RuntimeException unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(androidx.camera.lifecycle.b bVar) {
        this.e = bVar;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        PreviewView previewView = b().k;
        kotlin.jvm.internal.j.a((Object) previewView, "binding.previewView");
        previewView.getDisplay().getRealMetrics(displayMetrics);
        int iA = id.anteraja.maa.common.utils.b.a.a(displayMetrics);
        am.a aVar = new am.a();
        PreviewView previewView2 = b().k;
        kotlin.jvm.internal.j.a((Object) previewView2, "binding.previewView");
        Display display = previewView2.getDisplay();
        kotlin.jvm.internal.j.a((Object) display, "binding.previewView.display");
        am amVarC = aVar.d(display.getRotation()).a(iA).c();
        PreviewView previewView3 = b().k;
        kotlin.jvm.internal.j.a((Object) previewView3, "binding.previewView");
        amVarC.a(previewView3.getSurfaceProvider());
        kotlin.jvm.internal.j.a((Object) amVarC, "Preview.Builder()\n      …ceProvider)\n            }");
        com.google.mlkit.vision.barcode.b bVarA = com.google.mlkit.vision.barcode.d.a();
        kotlin.jvm.internal.j.a((Object) bVarA, "BarcodeScanning.getClient()");
        v.c cVar = new v.c();
        PreviewView previewView4 = b().k;
        kotlin.jvm.internal.j.a((Object) previewView4, "binding.previewView");
        Display display2 = previewView4.getDisplay();
        kotlin.jvm.internal.j.a((Object) display2, "binding.previewView.display");
        androidx.camera.a.v vVarC = cVar.d(display2.getRotation()).a(iA).c();
        vVarC.a(this.f, new c(bVarA));
        kotlin.jvm.internal.j.a((Object) vVarC, "ImageAnalysis.Builder()\n…         })\n            }");
        aw awVarA = new aw.a().a(amVarC).a(vVarC).a();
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
            androidx.camera.a.g gVarA = bVar3.a(getViewLifecycleOwner(), new m.a().a(1).a(), awVarA);
            kotlin.jvm.internal.j.a((Object) gVarA, "cameraProvider.bindToLif…seCaseGroup\n            )");
            this.f16023d = gVarA;
        } catch (Exception unused) {
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "imageProxy", "Landroidx/camera/core/ImageProxy;", "analyze", "id/anteraja/maa/agent/view/ui/pickupserah/PickupSerahScannerFragment$bindPreview$analysisUseCase$1$1"}, k = 3, mv = {1, 1, 15})
    static final class c implements v.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.mlkit.vision.barcode.b f16027b;

        c(com.google.mlkit.vision.barcode.b bVar) {
            this.f16027b = bVar;
        }

        @Override // androidx.camera.a.v.a
        public final void analyze(ac acVar) {
            kotlin.jvm.internal.j.c(acVar, "imageProxy");
            PickupSerahScannerFragment.this.a(this.f16027b, acVar);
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
            bVar.a(aVarA).a(new i(acVar, bVar)).a(new j(imageG, this, acVar, bVar)).a(new k(imageG, this, acVar, bVar));
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00060\u0003H\n¢\u0006\u0002\b\u0007¨\u0006\b"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "barcodeList", BuildConfig.FLAVOR, "Lcom/google/mlkit/vision/barcode/Barcode;", "kotlin.jvm.PlatformType", BuildConfig.FLAVOR, "onSuccess", "id/anteraja/maa/agent/view/ui/pickupserah/PickupSerahScannerFragment$processImageProxy$1$1"}, k = 3, mv = {1, 1, 15})
    static final class i<TResult> implements com.google.android.gms.j.h<List<com.google.mlkit.vision.barcode.a>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ac f16038b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.google.mlkit.vision.barcode.b f16039c;

        i(ac acVar, com.google.mlkit.vision.barcode.b bVar) {
            this.f16038b = acVar;
            this.f16039c = bVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:30:0x006d  */
        @Override // com.google.android.gms.j.h
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void onSuccess(java.util.List<com.google.mlkit.vision.barcode.a> r12) {
            /*
                Method dump skipped, instruction units count: 236
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.view.ui.pickupserah.PickupSerahScannerFragment.i.onSuccess(java.util.List):void");
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/lang/Exception;", "onFailure", "id/anteraja/maa/agent/view/ui/pickupserah/PickupSerahScannerFragment$processImageProxy$1$2"}, k = 3, mv = {1, 1, 15})
    static final class j implements com.google.android.gms.j.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Image f16040a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PickupSerahScannerFragment f16041b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ac f16042c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ com.google.mlkit.vision.barcode.b f16043d;

        j(Image image, PickupSerahScannerFragment pickupSerahScannerFragment, ac acVar, com.google.mlkit.vision.barcode.b bVar) {
            this.f16040a = image;
            this.f16041b = pickupSerahScannerFragment;
            this.f16042c = acVar;
            this.f16043d = bVar;
        }

        @Override // com.google.android.gms.j.g
        public final void onFailure(Exception exc) {
            kotlin.jvm.internal.j.c(exc, "it");
            this.f16040a.close();
            this.f16042c.close();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0000\u001a\u00020\u000120\u0010\u0002\u001a,\u0012(\u0012&\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005 \u0006*\u0012\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u00070\u00040\u0003H\n¢\u0006\u0002\b\b¨\u0006\t"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lcom/google/android/gms/tasks/Task;", BuildConfig.FLAVOR, "Lcom/google/mlkit/vision/barcode/Barcode;", "kotlin.jvm.PlatformType", BuildConfig.FLAVOR, "onComplete", "id/anteraja/maa/agent/view/ui/pickupserah/PickupSerahScannerFragment$processImageProxy$1$3"}, k = 3, mv = {1, 1, 15})
    static final class k<TResult> implements com.google.android.gms.j.f<List<com.google.mlkit.vision.barcode.a>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Image f16044a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PickupSerahScannerFragment f16045b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ac f16046c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ com.google.mlkit.vision.barcode.b f16047d;

        k(Image image, PickupSerahScannerFragment pickupSerahScannerFragment, ac acVar, com.google.mlkit.vision.barcode.b bVar) {
            this.f16044a = image;
            this.f16045b = pickupSerahScannerFragment;
            this.f16046c = acVar;
            this.f16047d = bVar;
        }

        @Override // com.google.android.gms.j.f
        public final void onComplete(com.google.android.gms.j.l<List<com.google.mlkit.vision.barcode.a>> lVar) {
            kotlin.jvm.internal.j.c(lVar, "it");
            this.f16044a.close();
            this.f16046c.close();
        }
    }

    @Override // androidx.fragment.app.e
    public void onResume() {
        super.onResume();
        if (g()) {
            f();
        } else {
            androidx.core.app.a.a(requireActivity(), new String[]{"android.permission.CAMERA"}, 1011);
        }
    }

    @Override // androidx.fragment.app.e
    public void onDestroy() {
        androidx.camera.lifecycle.b bVar = this.e;
        if (bVar == null) {
            kotlin.jvm.internal.j.b("cameraProvider");
        }
        bVar.a();
        this.f.shutdown();
        super.onDestroy();
    }

    private final boolean g() {
        return androidx.core.content.a.b(requireActivity(), "android.permission.CAMERA") == 0;
    }
}
