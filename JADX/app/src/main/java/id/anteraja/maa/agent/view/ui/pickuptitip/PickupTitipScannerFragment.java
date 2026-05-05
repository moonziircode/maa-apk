package id.anteraja.maa.agent.view.ui.pickuptitip;

import android.content.Context;
import android.media.Image;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.Editable;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.util.DisplayMetrics;
import android.view.Display;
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
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.ae;
import androidx.lifecycle.ah;
import androidx.lifecycle.ai;
import androidx.lifecycle.x;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.b;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.lv;
import id.anteraja.maa.agent.view.adapter.ViewPager2TitipPickupAdapter;
import id.anteraja.maa.agent.viewmodel.TitipPickupViewModel;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.utils.Button;
import id.anteraja.maa.common.utils.CustomDialogListener;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontEditText;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.b.internal.DebugMetadata;
import kotlin.coroutines.b.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.t;
import kotlin.reflect.KProperty;
import kotlin.v;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.aj;
import kotlinx.coroutines.at;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u009d\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0017\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u000fH\u0003J\u0006\u0010%\u001a\u00020#J\u0006\u0010&\u001a\u00020#J\u0006\u0010'\u001a\u00020#J\b\u0010(\u001a\u00020#H\u0002J\b\u0010)\u001a\u00020*H\u0002J&\u0010+\u001a\u0004\u0018\u00010,2\u0006\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u0001002\b\u00101\u001a\u0004\u0018\u000102H\u0016J\b\u00103\u001a\u00020#H\u0016J-\u00104\u001a\u00020#2\u0006\u00105\u001a\u0002062\u000e\u00107\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001b0\u001a2\u0006\u00108\u001a\u000209H\u0016¢\u0006\u0002\u0010:J\b\u0010;\u001a\u00020#H\u0016J\u001a\u0010<\u001a\u00020#2\u0006\u0010=\u001a\u00020,2\b\u00101\u001a\u0004\u0018\u000102H\u0016J\u0018\u0010>\u001a\u00020#2\u0006\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020BH\u0003J\b\u0010C\u001a\u00020#H\u0002J\b\u0010D\u001a\u00020#H\u0002J\b\u0010E\u001a\u00020#H\u0002J\b\u0010F\u001a\u00020#H\u0002J\"\u0010G\u001a\u00020#*\u00020,2\b\b\u0002\u0010H\u001a\u00020I2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020#0KR\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n \r*\u0004\u0018\u00010\f0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u00020\u0011X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0010\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0018R\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001cR\u001b\u0010\u001d\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\b\u001a\u0004\b\u001f\u0010 ¨\u0006L"}, d2 = {"Lid/anteraja/maa/agent/view/ui/pickuptitip/PickupTitipScannerFragment;", "Landroidx/fragment/app/Fragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentTitipPickupScannerBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentTitipPickupScannerBinding;", "binding$delegate", "Lkotlin/Lazy;", "camera", "Landroidx/camera/core/Camera;", "cameraExecutor", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "cameraProvider", "Landroidx/camera/lifecycle/ProcessCameraProvider;", "dialog", "Landroidx/appcompat/app/AlertDialog;", "getDialog", "()Landroidx/appcompat/app/AlertDialog;", "setDialog", "(Landroidx/appcompat/app/AlertDialog;)V", "exitListener", "id/anteraja/maa/agent/view/ui/pickuptitip/PickupTitipScannerFragment$exitListener$1", "Lid/anteraja/maa/agent/view/ui/pickuptitip/PickupTitipScannerFragment$exitListener$1;", "tabTitles", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "[Ljava/lang/String;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/TitipPickupViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/TitipPickupViewModel;", "viewModel$delegate", "bindPreview", BuildConfig.FLAVOR, "camProvider", "bindViewEvent", "bindViewModel", "initView", "initViewPager", "isCameraPermissionGranted", BuildConfig.FLAVOR, "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onRequestPermissionsResult", "requestCode", BuildConfig.FLAVOR, "permissions", "grantResults", BuildConfig.FLAVOR, "(I[Ljava/lang/String;[I)V", "onResume", "onViewCreated", "view", "processImageProxy", "barcodeScanner", "Lcom/google/mlkit/vision/barcode/BarcodeScanner;", "imageProxy", "Landroidx/camera/core/ImageProxy;", "selectTab", "showDialogExit", "startCamera", "unknownCode", "blockingClickListener", "debounceTime", BuildConfig.FLAVOR, "action", "Lkotlin/Function0;", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class PickupTitipScannerFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f16074a = {t.a(new kotlin.jvm.internal.r(t.b(PickupTitipScannerFragment.class), "binding", "getBinding()Lid/anteraja/maa/agent/databinding/FragmentTitipPickupScannerBinding;")), t.a(new kotlin.jvm.internal.r(t.b(PickupTitipScannerFragment.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/TitipPickupViewModel;"))};
    private androidx.camera.a.g e;
    private androidx.camera.lifecycle.b f;
    private HashMap i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lazy f16075b = kotlin.i.a(new k());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f16076c = ae.a(this, t.b(TitipPickupViewModel.class), new a(this), new b(this));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String[] f16077d = {"Belum Scan", "Sudah Scan"};
    private final ExecutorService g = Executors.newSingleThreadExecutor();
    private final m h = new m();

    /* JADX INFO: Access modifiers changed from: private */
    public final lv e() {
        Lazy lazy = this.f16075b;
        KProperty kProperty = f16074a[0];
        return (lv) lazy.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TitipPickupViewModel f() {
        Lazy lazy = this.f16076c;
        KProperty kProperty = f16074a[1];
        return (TitipPickupViewModel) lazy.b();
    }

    public void d() {
        HashMap map = this.i;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        d();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "invoke"}, k = 3, mv = {1, 1, 15})
    static final class f extends Lambda implements Function0<v> {
        f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* synthetic */ v a() {
            b();
            return v.f17480a;
        }

        public final void b() {
            androidx.navigation.o oVarA = id.anteraja.maa.agent.view.ui.pickuptitip.a.a();
            kotlin.jvm.internal.j.a((Object) oVarA, "PickupTitipScannerFragme…FragmentToSummaryDialog()");
            lv lvVarE = PickupTitipScannerFragment.this.e();
            kotlin.jvm.internal.j.a((Object) lvVarE, "binding");
            androidx.navigation.v.a(lvVarE.a()).a(oVarA);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/agent/databinding/FragmentTitipPickupScannerBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class k extends Lambda implements Function0<lv> {
        k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final lv a() {
            return lv.a(PickupTitipScannerFragment.this.getLayoutInflater());
        }
    }

    public PickupTitipScannerFragment() {
    }

    public static final /* synthetic */ androidx.camera.lifecycle.b f(PickupTitipScannerFragment pickupTitipScannerFragment) {
        androidx.camera.lifecycle.b bVar = pickupTitipScannerFragment.f;
        if (bVar == null) {
            kotlin.jvm.internal.j.b("cameraProvider");
        }
        return bVar;
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        b();
        g();
        lv lvVarE = e();
        kotlin.jvm.internal.j.a((Object) lvVarE, "binding");
        return lvVarE.a();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        e().g.requestFocus();
        FontEditText fontEditText = e().g;
        kotlin.jvm.internal.j.a((Object) fontEditText, "binding.etAwb");
        fontEditText.setFocusableInTouchMode(true);
        a();
        c();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f16078a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.fragment.app.e eVar) {
            super(0);
            this.f16078a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ai a() {
            androidx.fragment.app.f fVarRequireActivity = this.f16078a.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            ai viewModelStore = fVarRequireActivity.getViewModelStore();
            kotlin.jvm.internal.j.a((Object) viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    public final void a() {
        FontTextView fontTextView = e().l;
        kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvName");
        fontTextView.setText(f().getF12546d());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<ah.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f16079a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(androidx.fragment.app.e eVar) {
            super(0);
            this.f16079a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ah.b a() {
            androidx.fragment.app.f fVarRequireActivity = this.f16079a.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            ah.b defaultViewModelProviderFactory = fVarRequireActivity.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.j.a((Object) defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    public final void b() {
        ViewPager2 viewPager2 = e().o;
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        androidx.fragment.app.n supportFragmentManager = fVarRequireActivity.getSupportFragmentManager();
        kotlin.jvm.internal.j.a((Object) supportFragmentManager, "requireActivity().supportFragmentManager");
        androidx.lifecycle.i lifecycle = getLifecycle();
        kotlin.jvm.internal.j.a((Object) lifecycle, "lifecycle");
        viewPager2.setAdapter(new ViewPager2TitipPickupAdapter(supportFragmentManager, lifecycle));
        e().f11886b.setOnClickListener(new d());
        e().f11885a.setOnClickListener(new e());
        FontButton fontButton = e().f11887c;
        kotlin.jvm.internal.j.a((Object) fontButton, "binding.btnSubmit");
        a(this, fontButton, 0L, new f(), 1, null);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            TitipPickupViewModel titipPickupViewModelF = PickupTitipScannerFragment.this.f();
            FontEditText fontEditText = PickupTitipScannerFragment.this.e().g;
            kotlin.jvm.internal.j.a((Object) fontEditText, "binding.etAwb");
            titipPickupViewModelF.c(String.valueOf(fontEditText.getText()));
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ArrayList<String> arrayListA = PickupTitipScannerFragment.this.f().h().a();
            if (arrayListA == null || arrayListA.isEmpty()) {
                PickupTitipScannerFragment.this.requireActivity().finish();
            } else {
                PickupTitipScannerFragment.this.i();
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Integer;)V"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements x<Integer> {
        g() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Integer num) {
            TabLayout.f fVarA = PickupTitipScannerFragment.this.e().j.a(0);
            if (fVarA != null) {
                Context contextA = CommonLib.f16471b.a();
                int i = b.l.cq;
                Object[] objArr = new Object[1];
                if (num == null) {
                    num = 0;
                }
                objArr[0] = num;
                fVarA.a(contextA.getString(i, objArr));
            }
        }
    }

    public final void c() {
        f().e().a(getViewLifecycleOwner(), new g());
        f().c().a(getViewLifecycleOwner(), new h());
        f().k().a(getViewLifecycleOwner(), new i());
        f().f().a(getViewLifecycleOwner(), new j());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Integer;)V"}, k = 3, mv = {1, 1, 15})
    static final class h<T> implements x<Integer> {
        h() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Integer num) {
            TabLayout.f fVarA = PickupTitipScannerFragment.this.e().j.a(1);
            if (fVarA != null) {
                Context contextA = CommonLib.f16471b.a();
                int i = b.l.cp;
                Object[] objArr = new Object[1];
                objArr[0] = num != null ? num : 0;
                fVarA.a(contextA.getString(i, objArr));
            }
            FontButton fontButton = PickupTitipScannerFragment.this.e().f11887c;
            kotlin.jvm.internal.j.a((Object) fontButton, "binding.btnSubmit");
            fontButton.setEnabled((num != null ? num.intValue() : 0) > 0);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012.\u0010\u0002\u001a*\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005 \u0006*\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lkotlin/Pair;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class i<T> implements x<Pair<? extends String, ? extends Boolean>> {
        i() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Pair<String, Boolean> pair) {
            Boolean boolB = pair.b();
            if (boolB != null) {
                boolean zBooleanValue = boolB.booleanValue();
                String str = BuildConfig.FLAVOR;
                if (zBooleanValue) {
                    UiHelper uiHelper = UiHelper.f16652a;
                    Context contextRequireContext = PickupTitipScannerFragment.this.requireContext();
                    kotlin.jvm.internal.j.a((Object) contextRequireContext, "requireContext()");
                    CoordinatorLayout coordinatorLayout = PickupTitipScannerFragment.this.e().f;
                    kotlin.jvm.internal.j.a((Object) coordinatorLayout, "binding.clToast");
                    CoordinatorLayout coordinatorLayout2 = coordinatorLayout;
                    String strA = pair.a();
                    if (strA != null) {
                        str = strA;
                    }
                    uiHelper.a(contextRequireContext, coordinatorLayout2, str);
                    FontEditText fontEditText = PickupTitipScannerFragment.this.e().g;
                    kotlin.jvm.internal.j.a((Object) fontEditText, "binding.etAwb");
                    Editable text = fontEditText.getText();
                    if (text != null) {
                        text.clear();
                    }
                } else {
                    UiHelper uiHelper2 = UiHelper.f16652a;
                    Context contextRequireContext2 = PickupTitipScannerFragment.this.requireContext();
                    kotlin.jvm.internal.j.a((Object) contextRequireContext2, "requireContext()");
                    CoordinatorLayout coordinatorLayout3 = PickupTitipScannerFragment.this.e().f;
                    kotlin.jvm.internal.j.a((Object) coordinatorLayout3, "binding.clToast");
                    CoordinatorLayout coordinatorLayout4 = coordinatorLayout3;
                    String strA2 = pair.a();
                    if (strA2 != null) {
                        str = strA2;
                    }
                    uiHelper2.b(contextRequireContext2, coordinatorLayout4, str);
                }
                kotlinx.coroutines.f.a(aj.a(Dispatchers.c()), null, null, new a(null, this, pair), 3, null);
            }
        }

        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "id/anteraja/maa/agent/view/ui/pickuptitip/PickupTitipScannerFragment$bindViewModel$3$1$1"}, k = 3, mv = {1, 1, 15})
        static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super v>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f16088a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f16089b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ i f16090c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Pair f16091d;
            private CoroutineScope e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Continuation continuation, i iVar, Pair pair) {
                super(2, continuation);
                this.f16090c = iVar;
                this.f16091d = pair;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object a(CoroutineScope coroutineScope, Continuation<? super v> continuation) {
                return ((a) a((Object) coroutineScope, (Continuation<?>) continuation)).a(v.f17480a);
            }

            @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
            public final Continuation<v> a(Object obj, Continuation<?> continuation) {
                kotlin.jvm.internal.j.c(continuation, "completion");
                a aVar = new a(continuation, this.f16090c, this.f16091d);
                aVar.e = (CoroutineScope) obj;
                return aVar;
            }

            @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
            public final Object a(Object obj) {
                Object objA = kotlin.coroutines.intrinsics.b.a();
                int i = this.f16089b;
                if (i == 0) {
                    kotlin.p.a(obj);
                    this.f16088a = this.e;
                    this.f16089b = 1;
                    if (at.a(2000L, this) == objA) {
                        return objA;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.p.a(obj);
                }
                PickupTitipScannerFragment.this.k();
                return v.f17480a;
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Integer;)V"}, k = 3, mv = {1, 1, 15})
    static final class j<T> implements x<Integer> {
        j() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Integer num) {
            PickupTitipScannerFragment.this.e().m.setText(String.valueOf(PickupTitipScannerFragment.this.f().f().a()));
        }
    }

    private final void g() {
        Integer[] numArr = new Integer[2];
        Integer numA = f().c().a();
        if (numA == null) {
            numA = num;
        }
        numArr[0] = numA;
        Integer numA2 = f().e().a();
        numArr[1] = numA2 != null ? numA2 : 0;
        new com.google.android.material.tabs.b(e().j, e().o, new n(numArr)).a();
        h();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "tab", "Lcom/google/android/material/tabs/TabLayout$Tab;", "position", BuildConfig.FLAVOR, "onConfigureTab"}, k = 3, mv = {1, 1, 15})
    static final class n implements b.InterfaceC0189b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Integer[] f16102b;

        n(Integer[] numArr) {
            this.f16102b = numArr;
        }

        @Override // com.google.android.material.tabs.b.InterfaceC0189b
        public final void a(TabLayout.f fVar, int i) {
            kotlin.jvm.internal.j.c(fVar, "tab");
            fVar.a(PickupTitipScannerFragment.this.f16077d[i] + "/n(" + this.f16102b[i] + ')');
        }
    }

    private final void h() {
        TabLayout.f fVarA = e().j.a(0);
        TabLayout tabLayout = e().j;
        kotlin.jvm.internal.j.a((Object) tabLayout, "binding.tlTask");
        tabLayout.setTabGravity(0);
        if (fVarA == null) {
            kotlin.jvm.internal.j.a();
        }
        fVarA.f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        androidx.fragment.app.f fVar = fVarRequireActivity;
        SpannableString spannableString = new SpannableString(getString(b.l.bE));
        spannableString.setSpan(new StyleSpan(2), 31, spannableString.length(), 33);
        String string = getString(b.l.C);
        kotlin.jvm.internal.j.a((Object) string, "getString(R.string.maa_btn_yes)");
        String string2 = getString(b.l.z);
        kotlin.jvm.internal.j.a((Object) string2, "getString(R.string.maa_btn_no)");
        id.anteraja.maa.common.utils.m.b(fVar, true, (32 & 4) != 0 ? (Integer) null : null, spannableString, (32 & 16) != 0 ? "Yes" : string, (32 & 32) != 0 ? "No" : string2, (32 & 64) != 0, this.h);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/pickuptitip/PickupTitipScannerFragment$exitListener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class m implements CustomDialogListener {
        m() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (button != Button.YES) {
                kotlinx.coroutines.f.a(aj.a(Dispatchers.c()), null, null, new a(null), 3, null);
            } else {
                PickupTitipScannerFragment.this.requireActivity().finish();
            }
        }

        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 1, 15})
        @DebugMetadata(b = "PickupTitipScannerFragment.kt", c = {}, d = "invokeSuspend", e = "id.anteraja.maa.agent.view.ui.pickuptitip.PickupTitipScannerFragment$exitListener$1$onButtonClicked$1")
        static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super v>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f16098a;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private CoroutineScope f16100c;

            a(Continuation continuation) {
                super(2, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object a(CoroutineScope coroutineScope, Continuation<? super v> continuation) {
                return ((a) a((Object) coroutineScope, (Continuation<?>) continuation)).a(v.f17480a);
            }

            @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
            public final Continuation<v> a(Object obj, Continuation<?> continuation) {
                kotlin.jvm.internal.j.c(continuation, "completion");
                a aVar = m.this.new a(continuation);
                aVar.f16100c = (CoroutineScope) obj;
                return aVar;
            }

            @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
            public final Object a(Object obj) {
                kotlin.coroutines.intrinsics.b.a();
                if (this.f16098a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.p.a(obj);
                PickupTitipScannerFragment.this.k();
                return v.f17480a;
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

    private final boolean j() {
        return androidx.core.content.a.b(requireActivity(), "android.permission.CAMERA") == 0;
    }

    @Override // androidx.fragment.app.e
    public void onResume() {
        super.onResume();
        if (j()) {
            k();
        } else {
            androidx.core.app.a.a(requireActivity(), new String[]{"android.permission.CAMERA"}, 1011);
        }
    }

    @Override // androidx.fragment.app.e
    public void onDestroy() {
        this.g.shutdown();
        super.onDestroy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k() {
        com.google.a.a.a.a<androidx.camera.lifecycle.b> aVarA = androidx.camera.lifecycle.b.a(requireActivity());
        kotlin.jvm.internal.j.a((Object) aVarA, "ProcessCameraProvider.ge…stance(requireActivity())");
        aVarA.a(new r(aVarA), androidx.core.content.a.d(requireActivity()));
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "run"}, k = 3, mv = {1, 1, 15})
    static final class r implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.a.a.a.a f16115b;

        r(com.google.a.a.a.a aVar) {
            this.f16115b = aVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            try {
                androidx.camera.lifecycle.b bVar = (androidx.camera.lifecycle.b) this.f16115b.get();
                PickupTitipScannerFragment pickupTitipScannerFragment = PickupTitipScannerFragment.this;
                kotlin.jvm.internal.j.a((Object) bVar, "cameraProvider");
                pickupTitipScannerFragment.a(bVar);
            } catch (RuntimeException unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(androidx.camera.lifecycle.b bVar) {
        this.f = bVar;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        PreviewView previewView = e().i;
        kotlin.jvm.internal.j.a((Object) previewView, "binding.previewView");
        previewView.getDisplay().getRealMetrics(displayMetrics);
        int iA = id.anteraja.maa.common.utils.b.a.a(displayMetrics);
        am.a aVar = new am.a();
        PreviewView previewView2 = e().i;
        kotlin.jvm.internal.j.a((Object) previewView2, "binding.previewView");
        Display display = previewView2.getDisplay();
        kotlin.jvm.internal.j.a((Object) display, "binding.previewView.display");
        am amVarC = aVar.d(display.getRotation()).a(iA).c();
        PreviewView previewView3 = e().i;
        kotlin.jvm.internal.j.a((Object) previewView3, "binding.previewView");
        amVarC.a(previewView3.getSurfaceProvider());
        kotlin.jvm.internal.j.a((Object) amVarC, "Preview.Builder()\n      …ceProvider)\n            }");
        com.google.mlkit.vision.barcode.b bVarA = com.google.mlkit.vision.barcode.d.a();
        kotlin.jvm.internal.j.a((Object) bVarA, "BarcodeScanning.getClient()");
        v.c cVar = new v.c();
        PreviewView previewView4 = e().i;
        kotlin.jvm.internal.j.a((Object) previewView4, "binding.previewView");
        Display display2 = previewView4.getDisplay();
        kotlin.jvm.internal.j.a((Object) display2, "binding.previewView.display");
        androidx.camera.a.v vVarC = cVar.d(display2.getRotation()).a(iA).c();
        vVarC.a(this.g, new c(bVarA));
        kotlin.jvm.internal.j.a((Object) vVarC, "ImageAnalysis.Builder()\n…         })\n            }");
        aw awVarA = new aw.a().a(amVarC).a(vVarC).a();
        kotlin.jvm.internal.j.a((Object) awVarA, "UseCaseGroup.Builder().a…UseCase\n        ).build()");
        try {
            androidx.camera.lifecycle.b bVar2 = this.f;
            if (bVar2 == null) {
                kotlin.jvm.internal.j.b("cameraProvider");
            }
            bVar2.a();
            androidx.camera.lifecycle.b bVar3 = this.f;
            if (bVar3 == null) {
                kotlin.jvm.internal.j.b("cameraProvider");
            }
            androidx.camera.a.g gVarA = bVar3.a(getViewLifecycleOwner(), new m.a().a(1).a(), awVarA);
            kotlin.jvm.internal.j.a((Object) gVarA, "cameraProvider.bindToLif…seCaseGroup\n            )");
            this.e = gVarA;
        } catch (Exception unused) {
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "imageProxy", "Landroidx/camera/core/ImageProxy;", "analyze", "id/anteraja/maa/agent/view/ui/pickuptitip/PickupTitipScannerFragment$bindPreview$analysisUseCase$1$1"}, k = 3, mv = {1, 1, 15})
    static final class c implements v.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.mlkit.vision.barcode.b f16081b;

        c(com.google.mlkit.vision.barcode.b bVar) {
            this.f16081b = bVar;
        }

        @Override // androidx.camera.a.v.a
        public final void analyze(ac acVar) {
            kotlin.jvm.internal.j.c(acVar, "imageProxy");
            PickupTitipScannerFragment.this.a(this.f16081b, acVar);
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
            bVar.a(aVarA).a(new o(acVar, bVar)).a(new p(imageG, this, acVar, bVar)).a(new q(imageG, this, acVar, bVar));
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00060\u0003H\n¢\u0006\u0002\b\u0007¨\u0006\b"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "image", BuildConfig.FLAVOR, "Lcom/google/mlkit/vision/barcode/Barcode;", "kotlin.jvm.PlatformType", BuildConfig.FLAVOR, "onSuccess", "id/anteraja/maa/agent/view/ui/pickuptitip/PickupTitipScannerFragment$processImageProxy$1$1"}, k = 3, mv = {1, 1, 15})
    static final class o<TResult> implements com.google.android.gms.j.h<List<com.google.mlkit.vision.barcode.a>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ac f16104b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.google.mlkit.vision.barcode.b f16105c;

        o(ac acVar, com.google.mlkit.vision.barcode.b bVar) {
            this.f16104b = acVar;
            this.f16105c = bVar;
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
                Method dump skipped, instruction units count: 254
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.view.ui.pickuptitip.PickupTitipScannerFragment.o.onSuccess(java.util.List):void");
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/lang/Exception;", "onFailure", "id/anteraja/maa/agent/view/ui/pickuptitip/PickupTitipScannerFragment$processImageProxy$1$2"}, k = 3, mv = {1, 1, 15})
    static final class p implements com.google.android.gms.j.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Image f16106a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PickupTitipScannerFragment f16107b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ac f16108c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ com.google.mlkit.vision.barcode.b f16109d;

        p(Image image, PickupTitipScannerFragment pickupTitipScannerFragment, ac acVar, com.google.mlkit.vision.barcode.b bVar) {
            this.f16106a = image;
            this.f16107b = pickupTitipScannerFragment;
            this.f16108c = acVar;
            this.f16109d = bVar;
        }

        @Override // com.google.android.gms.j.g
        public final void onFailure(Exception exc) {
            kotlin.jvm.internal.j.c(exc, "it");
            this.f16106a.close();
            this.f16108c.close();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0000\u001a\u00020\u000120\u0010\u0002\u001a,\u0012(\u0012&\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005 \u0006*\u0012\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u00070\u00040\u0003H\n¢\u0006\u0002\b\b¨\u0006\t"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lcom/google/android/gms/tasks/Task;", BuildConfig.FLAVOR, "Lcom/google/mlkit/vision/barcode/Barcode;", "kotlin.jvm.PlatformType", BuildConfig.FLAVOR, "onComplete", "id/anteraja/maa/agent/view/ui/pickuptitip/PickupTitipScannerFragment$processImageProxy$1$3"}, k = 3, mv = {1, 1, 15})
    static final class q<TResult> implements com.google.android.gms.j.f<List<com.google.mlkit.vision.barcode.a>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Image f16110a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PickupTitipScannerFragment f16111b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ac f16112c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ com.google.mlkit.vision.barcode.b f16113d;

        q(Image image, PickupTitipScannerFragment pickupTitipScannerFragment, ac acVar, com.google.mlkit.vision.barcode.b bVar) {
            this.f16110a = image;
            this.f16111b = pickupTitipScannerFragment;
            this.f16112c = acVar;
            this.f16113d = bVar;
        }

        @Override // com.google.android.gms.j.f
        public final void onComplete(com.google.android.gms.j.l<List<com.google.mlkit.vision.barcode.a>> lVar) {
            kotlin.jvm.internal.j.c(lVar, "it");
            this.f16110a.close();
            this.f16112c.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l() {
        TitipPickupViewModel titipPickupViewModelF = f();
        String string = getString(b.l.am);
        kotlin.jvm.internal.j.a((Object) string, "getString(R.string.maa_error_unknown_barcode)");
        titipPickupViewModelF.a(string, false);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"id/anteraja/maa/agent/view/ui/pickuptitip/PickupTitipScannerFragment$blockingClickListener$1", "Landroid/view/View$OnClickListener;", "lastClickTime", BuildConfig.FLAVOR, "onClick", BuildConfig.FLAVOR, "v", "Landroid/view/View;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class l implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f16094a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function0 f16095b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f16096c;

        l(long j, Function0 function0) {
            this.f16094a = j;
            this.f16095b = function0;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            kotlin.jvm.internal.j.c(v, "v");
            if (SystemClock.elapsedRealtime() - this.f16096c < this.f16094a) {
                return;
            }
            this.f16095b.a();
            this.f16096c = SystemClock.elapsedRealtime();
        }
    }

    public static /* synthetic */ void a(PickupTitipScannerFragment pickupTitipScannerFragment, View view, long j2, Function0 function0, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = 1200;
        }
        pickupTitipScannerFragment.a(view, j2, (Function0<kotlin.v>) function0);
    }

    public final void a(View view, long j2, Function0<kotlin.v> function0) {
        kotlin.jvm.internal.j.c(view, "$this$blockingClickListener");
        kotlin.jvm.internal.j.c(function0, "action");
        view.setOnClickListener(new l(j2, function0));
    }
}
