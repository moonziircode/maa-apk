package id.anteraja.maa.agent.view.ui.claimrevamp;

import android.content.Context;
import android.content.DialogInterface;
import android.location.Location;
import android.media.AudioManager;
import android.media.Image;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.Toast;
import androidx.camera.a.ac;
import androidx.camera.a.am;
import androidx.camera.a.aw;
import androidx.camera.a.m;
import androidx.camera.a.v;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.ae;
import androidx.lifecycle.ah;
import androidx.lifecycle.ai;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.b;
import com.google.android.material.textfield.TextInputEditText;
import com.karumi.dexter.BuildConfig;
import com.karumi.dexter.R;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.kx;
import id.anteraja.maa.agent.model.LocationCache;
import id.anteraja.maa.agent.model.MaaTask;
import id.anteraja.maa.agent.view.adapter.ViewPager2ClaimDropoffAdapter;
import id.anteraja.maa.agent.view.ui.claimrevamp.SummaryClaimBsdFragment;
import id.anteraja.maa.agent.view.ui.claimrevamp.e;
import id.anteraja.maa.agent.viewmodel.DropoffClaimViewModel;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.utils.Button;
import id.anteraja.maa.common.utils.CustomDialogListener;
import id.anteraja.maa.common.utils.ui.FontButton;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.b.internal.DebugMetadata;
import kotlin.coroutines.b.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.aj;
import kotlinx.coroutines.at;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0002\u0013\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010$\u001a\u00020%H\u0003J\u0010\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\u0011H\u0003J\b\u0010(\u001a\u00020%H\u0002J\b\u0010)\u001a\u00020%H\u0002J\b\u0010*\u001a\u00020+H\u0002J\u0006\u0010,\u001a\u00020%J\b\u0010-\u001a\u00020%H\u0002J\b\u0010.\u001a\u00020%H\u0002J\b\u0010/\u001a\u00020+H\u0002J$\u00100\u001a\u0002012\u0006\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u0001052\b\u00106\u001a\u0004\u0018\u000107H\u0016J\b\u00108\u001a\u00020%H\u0016J\b\u00109\u001a\u00020%H\u0016J-\u0010:\u001a\u00020%2\u0006\u0010;\u001a\u00020\u00052\u000e\u0010<\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001c0\u001b2\u0006\u0010=\u001a\u00020>H\u0016¢\u0006\u0002\u0010?J\b\u0010@\u001a\u00020%H\u0016J\u001a\u0010A\u001a\u00020%2\u0006\u0010B\u001a\u0002012\b\u00106\u001a\u0004\u0018\u000107H\u0016J\u0018\u0010C\u001a\u00020%2\u0006\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020GH\u0003J\u0010\u0010H\u001a\u00020%2\u0006\u0010I\u001a\u00020\u0005H\u0002J\b\u0010J\u001a\u00020%H\u0002J\u0010\u0010K\u001a\u00020%2\u0006\u0010L\u001a\u00020+H\u0002J\b\u0010M\u001a\u00020%H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0014R\u0010\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082.¢\u0006\u0002\n\u0000R\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001dR\u001b\u0010\u001e\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b \u0010!¨\u0006N"}, d2 = {"Lid/anteraja/maa/agent/view/ui/claimrevamp/ScanClaimFragment;", "Landroidx/fragment/app/Fragment;", "Lid/anteraja/maa/agent/view/ui/claimrevamp/SummaryClaimBsdFragment$OnDialogActionListener;", "()V", "LOCATION_PERMISSION_REQUEST_CODE", BuildConfig.FLAVOR, "_binding", "Lid/anteraja/maa/agent/databinding/FragmentScanClaimBinding;", "binding", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentScanClaimBinding;", "camera", "Landroidx/camera/core/Camera;", "cameraExecutor", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "cameraProvider", "Landroidx/camera/lifecycle/ProcessCameraProvider;", "delOrderListener", "id/anteraja/maa/agent/view/ui/claimrevamp/ScanClaimFragment$delOrderListener$1", "Lid/anteraja/maa/agent/view/ui/claimrevamp/ScanClaimFragment$delOrderListener$1;", "exitListener", "id/anteraja/maa/agent/view/ui/claimrevamp/ScanClaimFragment$exitListener$1", "Lid/anteraja/maa/agent/view/ui/claimrevamp/ScanClaimFragment$exitListener$1;", "fusedLocationClient", "Lcom/google/android/gms/location/FusedLocationProviderClient;", "tabTitles", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "[Ljava/lang/String;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/DropoffClaimViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/DropoffClaimViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "ambilLokasiSekali", BuildConfig.FLAVOR, "bindPreview", "camProvider", "bindViewEvent", "bindViewModel", "checkPermission", BuildConfig.FLAVOR, "confirmRemove", "createExitDialog", "initViewPager", "isCameraPermissionGranted", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onDialogConfirmed", "onRequestPermissionsResult", "requestCode", "permissions", "grantResults", BuildConfig.FLAVOR, "(I[Ljava/lang/String;[I)V", "onResume", "onViewCreated", "view", "processImageProxy", "barcodeScanner", "Lcom/google/mlkit/vision/barcode/BarcodeScanner;", "imageProxy", "Landroidx/camera/core/ImageProxy;", "selectTab", "key", "startCamera", "startSound", "isSuccess", "unknownCode", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class ScanClaimFragment extends androidx.fragment.app.e implements SummaryClaimBsdFragment.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f14926a = {kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(ScanClaimFragment.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/DropoffClaimViewModel;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private kx f14927b;
    private androidx.camera.lifecycle.b e;
    private androidx.camera.a.g f;
    private com.google.android.gms.location.b h;
    private HashMap l;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f14928c = ae.a(this, kotlin.jvm.internal.t.b(DropoffClaimViewModel.class), new a(this), new b(this));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String[] f14929d = {"Valid", "Anteraja Apps"};
    private final ExecutorService g = Executors.newSingleThreadExecutor();
    private final int i = R.styleable.AppCompatTheme_textAppearanceListItem;
    private final r j = new r();
    private final s k = new s();

    /* JADX INFO: Access modifiers changed from: private */
    public final DropoffClaimViewModel e() {
        Lazy lazy = this.f14928c;
        KProperty kProperty = f14926a[0];
        return (DropoffClaimViewModel) lazy.b();
    }

    public void c() {
        HashMap map = this.l;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        c();
    }

    public ScanClaimFragment() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final kx d() {
        kx kxVar = this.f14927b;
        if (kxVar == null) {
            kotlin.jvm.internal.j.a();
        }
        return kxVar;
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f14930a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.fragment.app.e eVar) {
            super(0);
            this.f14930a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ai a() {
            androidx.fragment.app.f fVarRequireActivity = this.f14930a.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            ai viewModelStore = fVarRequireActivity.getViewModelStore();
            kotlin.jvm.internal.j.a((Object) viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<ah.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f14937a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(androidx.fragment.app.e eVar) {
            super(0);
            this.f14937a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ah.b a() {
            androidx.fragment.app.f fVarRequireActivity = this.f14937a.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            ah.b defaultViewModelProviderFactory = fVarRequireActivity.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.j.a((Object) defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        this.f14927b = kx.a(inflater, container, false);
        f();
        e().t();
        h();
        ConstraintLayout constraintLayoutA = d().a();
        kotlin.jvm.internal.j.a((Object) constraintLayoutA, "binding.root");
        return constraintLayoutA;
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        g();
        com.google.android.gms.location.b bVarA = com.google.android.gms.location.f.a(requireContext());
        kotlin.jvm.internal.j.a((Object) bVarA, "LocationServices.getFuse…rClient(requireContext())");
        this.h = bVarA;
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        fVarRequireActivity.getOnBackPressedDispatcher().a(getViewLifecycleOwner(), new x(true));
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"id/anteraja/maa/agent/view/ui/claimrevamp/ScanClaimFragment$onViewCreated$1", "Landroidx/activity/OnBackPressedCallback;", "handleOnBackPressed", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class x extends androidx.activity.c {
        x(boolean z) {
            super(z);
        }

        @Override // androidx.activity.c
        public void c() {
            if (ScanClaimFragment.this.e().w()) {
                ScanClaimFragment.this.requireActivity().finish();
            } else {
                ScanClaimFragment.this.l();
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (ScanClaimFragment.this.e().w()) {
                ScanClaimFragment.this.requireActivity().finish();
            } else {
                ScanClaimFragment.this.l();
            }
        }
    }

    private final void f() {
        d().f11810b.setOnClickListener(new e());
        ViewPager2 viewPager2 = d().m;
        androidx.fragment.app.n childFragmentManager = getChildFragmentManager();
        kotlin.jvm.internal.j.a((Object) childFragmentManager, "childFragmentManager");
        androidx.lifecycle.i lifecycle = getLifecycle();
        kotlin.jvm.internal.j.a((Object) lifecycle, "lifecycle");
        viewPager2.setAdapter(new ViewPager2ClaimDropoffAdapter(childFragmentManager, lifecycle));
        d().f11809a.setOnClickListener(new f());
        d().f11812d.setOnClickListener(new g());
        d().f11811c.setOnClickListener(new h());
        d().k.a((TabLayout.c) new i());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            DropoffClaimViewModel dropoffClaimViewModelE = ScanClaimFragment.this.e();
            TextInputEditText textInputEditText = ScanClaimFragment.this.d().f;
            kotlin.jvm.internal.j.a((Object) textInputEditText, "binding.etAwb");
            dropoffClaimViewModelE.a(String.valueOf(textInputEditText.getText()));
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (ScanClaimFragment.this.m()) {
                ScanClaimFragment.this.n();
            } else {
                ScanClaimFragment scanClaimFragment = ScanClaimFragment.this;
                scanClaimFragment.requestPermissions(new String[]{"android.permission.ACCESS_FINE_LOCATION"}, scanClaimFragment.i);
            }
            new SummaryClaimBsdFragment().a(ScanClaimFragment.this.getChildFragmentManager(), "SummaryClaimBsdFragment");
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class h implements View.OnClickListener {
        h() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (ScanClaimFragment.this.e().g().a() != null) {
                ScanClaimFragment.this.e().v();
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\b"}, d2 = {"id/anteraja/maa/agent/view/ui/claimrevamp/ScanClaimFragment$bindViewEvent$6", "Lcom/google/android/material/tabs/TabLayout$OnTabSelectedListener;", "onTabReselected", BuildConfig.FLAVOR, "tab", "Lcom/google/android/material/tabs/TabLayout$Tab;", "onTabSelected", "onTabUnselected", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class i implements TabLayout.c {
        @Override // com.google.android.material.tabs.TabLayout.b
        public void b(TabLayout.f fVar) {
        }

        @Override // com.google.android.material.tabs.TabLayout.b
        public void c(TabLayout.f fVar) {
        }

        i() {
        }

        @Override // com.google.android.material.tabs.TabLayout.b
        public void a(TabLayout.f fVar) {
            if (fVar == null || fVar.c() != 1) {
                ImageView imageView = ScanClaimFragment.this.d().f11811c;
                kotlin.jvm.internal.j.a((Object) imageView, "binding.btnRefresh");
                imageView.setVisibility(8);
            } else {
                ImageView imageView2 = ScanClaimFragment.this.d().f11811c;
                kotlin.jvm.internal.j.a((Object) imageView2, "binding.btnRefresh");
                imageView2.setVisibility(0);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Integer;)V"}, k = 3, mv = {1, 1, 15})
    static final class j<T> implements androidx.lifecycle.x<Integer> {
        j() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Integer num) {
            ScanClaimFragment scanClaimFragment = ScanClaimFragment.this;
            Integer numA = scanClaimFragment.e().i().a();
            if (numA == null) {
                numA = 0;
            }
            scanClaimFragment.a(numA.intValue());
        }
    }

    private final void g() {
        e().i().a(getViewLifecycleOwner(), new j());
        e().f().a(getViewLifecycleOwner(), new k());
        e().m().a(getViewLifecycleOwner(), new l());
        e().n().a(getViewLifecycleOwner(), new m());
        e().b().a(getViewLifecycleOwner(), new n());
        e().c().a(getViewLifecycleOwner(), new o());
        e().l().a(getViewLifecycleOwner(), new p());
        e().k().a(getViewLifecycleOwner(), new q());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u000120\u0010\u0002\u001a,\u0012\u0004\u0012\u00020\u0004 \u0006*\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00050\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaTask;", "Lkotlin/collections/ArrayList;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class k<T> implements androidx.lifecycle.x<ArrayList<MaaTask>> {
        k() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(ArrayList<MaaTask> arrayList) {
            kotlin.jvm.internal.j.a((Object) arrayList, "it");
            if (!arrayList.isEmpty()) {
                try {
                    TextInputEditText textInputEditText = ScanClaimFragment.this.d().f;
                    kotlin.jvm.internal.j.a((Object) textInputEditText, "binding.etAwb");
                    e.a aVarA = id.anteraja.maa.agent.view.ui.claimrevamp.e.a(String.valueOf(textInputEditText.getText()));
                    kotlin.jvm.internal.j.a((Object) aVarA, "ScanClaimFragmentDirecti…ng.etAwb.text.toString())");
                    androidx.navigation.v.a(ScanClaimFragment.this.d().a()).a(aVarA);
                } catch (Exception e) {
                    d.a.a.a("Exception").a(e);
                }
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012.\u0010\u0002\u001a*\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005 \u0006*\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lkotlin/Pair;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class l<T> implements androidx.lifecycle.x<Pair<? extends String, ? extends Boolean>> {
        l() {
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x0064  */
        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void onChanged(kotlin.Pair<java.lang.String, java.lang.Boolean> r8) {
            /*
                r7 = this;
                java.lang.Object r0 = r8.b()
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                if (r0 == 0) goto La9
                boolean r0 = r0.booleanValue()
                java.lang.String r1 = ""
                java.lang.String r2 = "binding.clToast"
                java.lang.String r3 = "requireContext()"
                r4 = 0
                if (r0 == 0) goto L64
                java.lang.Object r5 = r8.a()
                java.lang.CharSequence r5 = (java.lang.CharSequence) r5
                if (r5 == 0) goto L26
                boolean r5 = kotlin.text.n.a(r5)
                if (r5 == 0) goto L24
                goto L26
            L24:
                r5 = 0
                goto L27
            L26:
                r5 = 1
            L27:
                if (r5 != 0) goto L64
                id.anteraja.maa.common.utils.y r0 = id.anteraja.maa.common.utils.UiHelper.f16652a
                id.anteraja.maa.agent.view.ui.claimrevamp.ScanClaimFragment r4 = id.anteraja.maa.agent.view.ui.claimrevamp.ScanClaimFragment.this
                android.content.Context r4 = r4.requireContext()
                kotlin.jvm.internal.j.a(r4, r3)
                id.anteraja.maa.agent.view.ui.claimrevamp.ScanClaimFragment r3 = id.anteraja.maa.agent.view.ui.claimrevamp.ScanClaimFragment.this
                id.anteraja.maa.agent.b.kx r3 = id.anteraja.maa.agent.view.ui.claimrevamp.ScanClaimFragment.c(r3)
                androidx.coordinatorlayout.widget.CoordinatorLayout r3 = r3.e
                kotlin.jvm.internal.j.a(r3, r2)
                android.view.View r3 = (android.view.View) r3
                java.lang.Object r2 = r8.a()
                java.lang.String r2 = (java.lang.String) r2
                if (r2 == 0) goto L4a
                r1 = r2
            L4a:
                r0.a(r4, r3, r1)
                id.anteraja.maa.agent.view.ui.claimrevamp.ScanClaimFragment r0 = id.anteraja.maa.agent.view.ui.claimrevamp.ScanClaimFragment.this
                id.anteraja.maa.agent.b.kx r0 = id.anteraja.maa.agent.view.ui.claimrevamp.ScanClaimFragment.c(r0)
                com.google.android.material.textfield.TextInputEditText r0 = r0.f
                java.lang.String r1 = "binding.etAwb"
                kotlin.jvm.internal.j.a(r0, r1)
                android.text.Editable r0 = r0.getText()
                if (r0 == 0) goto L8f
                r0.clear()
                goto L8f
            L64:
                if (r0 != 0) goto L8f
                id.anteraja.maa.agent.view.ui.claimrevamp.ScanClaimFragment r0 = id.anteraja.maa.agent.view.ui.claimrevamp.ScanClaimFragment.this
                id.anteraja.maa.agent.view.ui.claimrevamp.ScanClaimFragment.a(r0, r4)
                id.anteraja.maa.common.utils.y r0 = id.anteraja.maa.common.utils.UiHelper.f16652a
                id.anteraja.maa.agent.view.ui.claimrevamp.ScanClaimFragment r4 = id.anteraja.maa.agent.view.ui.claimrevamp.ScanClaimFragment.this
                android.content.Context r4 = r4.requireContext()
                kotlin.jvm.internal.j.a(r4, r3)
                id.anteraja.maa.agent.view.ui.claimrevamp.ScanClaimFragment r3 = id.anteraja.maa.agent.view.ui.claimrevamp.ScanClaimFragment.this
                id.anteraja.maa.agent.b.kx r3 = id.anteraja.maa.agent.view.ui.claimrevamp.ScanClaimFragment.c(r3)
                androidx.coordinatorlayout.widget.CoordinatorLayout r3 = r3.e
                kotlin.jvm.internal.j.a(r3, r2)
                android.view.View r3 = (android.view.View) r3
                java.lang.Object r2 = r8.a()
                java.lang.String r2 = (java.lang.String) r2
                if (r2 == 0) goto L8c
                r1 = r2
            L8c:
                r0.b(r4, r3, r1)
            L8f:
                kotlinx.coroutines.ad r0 = kotlinx.coroutines.Dispatchers.c()
                kotlin.c.g r0 = (kotlin.coroutines.CoroutineContext) r0
                kotlinx.coroutines.ai r1 = kotlinx.coroutines.aj.a(r0)
                r2 = 0
                r3 = 0
                id.anteraja.maa.agent.view.ui.claimrevamp.ScanClaimFragment$l$a r0 = new id.anteraja.maa.agent.view.ui.claimrevamp.ScanClaimFragment$l$a
                r4 = 0
                r0.<init>(r4, r7, r8)
                r4 = r0
                kotlin.f.a.m r4 = (kotlin.jvm.functions.Function2) r4
                r5 = 3
                r6 = 0
                kotlinx.coroutines.e.a(r1, r2, r3, r4, r5, r6)
            La9:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.view.ui.claimrevamp.ScanClaimFragment.l.onChanged(kotlin.n):void");
        }

        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "id/anteraja/maa/agent/view/ui/claimrevamp/ScanClaimFragment$bindViewModel$3$1$1"}, k = 3, mv = {1, 1, 15})
        static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super kotlin.v>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f14949a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f14950b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ l f14951c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Pair f14952d;
            private CoroutineScope e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Continuation continuation, l lVar, Pair pair) {
                super(2, continuation);
                this.f14951c = lVar;
                this.f14952d = pair;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object a(CoroutineScope coroutineScope, Continuation<? super kotlin.v> continuation) {
                return ((a) a((Object) coroutineScope, (Continuation<?>) continuation)).a(kotlin.v.f17480a);
            }

            @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
            public final Continuation<kotlin.v> a(Object obj, Continuation<?> continuation) {
                kotlin.jvm.internal.j.c(continuation, "completion");
                a aVar = new a(continuation, this.f14951c, this.f14952d);
                aVar.e = (CoroutineScope) obj;
                return aVar;
            }

            @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
            public final Object a(Object obj) {
                Object objA = kotlin.coroutines.intrinsics.b.a();
                int i = this.f14950b;
                if (i == 0) {
                    kotlin.p.a(obj);
                    this.f14949a = this.e;
                    this.f14950b = 1;
                    if (at.a(2000L, this) == objA) {
                        return objA;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.p.a(obj);
                }
                ScanClaimFragment.this.j();
                return kotlin.v.f17480a;
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012.\u0010\u0002\u001a*\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005 \u0006*\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lkotlin/Pair;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class m<T> implements androidx.lifecycle.x<Pair<? extends Boolean, ? extends String>> {
        m() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Pair<Boolean, String> pair) {
            Boolean boolA;
            if (pair == null || (boolA = pair.a()) == null) {
                return;
            }
            boolA.booleanValue();
            ScanClaimFragment.this.a();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Integer;)V"}, k = 3, mv = {1, 1, 15})
    static final class n<T> implements androidx.lifecycle.x<Integer> {
        n() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Integer num) {
            TabLayout.f fVarA = ScanClaimFragment.this.d().k.a(0);
            if (fVarA != null) {
                Context contextA = CommonLib.f16471b.a();
                int i = b.l.co;
                Object[] objArr = new Object[1];
                objArr[0] = num != null ? num : num;
                fVarA.a(contextA.getString(i, objArr));
            }
            FontButton fontButton = ScanClaimFragment.this.d().f11812d;
            kotlin.jvm.internal.j.a((Object) fontButton, "binding.btnSubmit");
            int iIntValue = num != null ? num.intValue() : 0;
            Integer numA = ScanClaimFragment.this.e().c().a();
            fontButton.setEnabled(iIntValue + (numA != null ? numA : 0).intValue() > 0);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Integer;)V"}, k = 3, mv = {1, 1, 15})
    static final class o<T> implements androidx.lifecycle.x<Integer> {
        o() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Integer num) {
            TabLayout.f fVarA = ScanClaimFragment.this.d().k.a(1);
            if (fVarA != null) {
                Context contextA = CommonLib.f16471b.a();
                int i = b.l.cn;
                Object[] objArr = new Object[1];
                objArr[0] = num != null ? num : num;
                fVarA.a(contextA.getString(i, objArr));
            }
            FontButton fontButton = ScanClaimFragment.this.d().f11812d;
            kotlin.jvm.internal.j.a((Object) fontButton, "binding.btnSubmit");
            int iIntValue = num != null ? num.intValue() : 0;
            Integer numA = ScanClaimFragment.this.e().b().a();
            fontButton.setEnabled(iIntValue + (numA != null ? numA : 0).intValue() > 0);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class p<T> implements androidx.lifecycle.x<Boolean> {
        p() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                FontButton fontButton = ScanClaimFragment.this.d().f11809a;
                kotlin.jvm.internal.j.a((Object) fontButton, "binding.btnAdd");
                fontButton.setText(BuildConfig.FLAVOR);
                FontButton fontButton2 = ScanClaimFragment.this.d().f11809a;
                kotlin.jvm.internal.j.a((Object) fontButton2, "binding.btnAdd");
                fontButton2.setEnabled(false);
                ProgressBar progressBar = ScanClaimFragment.this.d().h;
                kotlin.jvm.internal.j.a((Object) progressBar, "binding.loading");
                progressBar.setVisibility(0);
                return;
            }
            FontButton fontButton3 = ScanClaimFragment.this.d().f11809a;
            kotlin.jvm.internal.j.a((Object) fontButton3, "binding.btnAdd");
            fontButton3.setText("Tambahkan");
            FontButton fontButton4 = ScanClaimFragment.this.d().f11809a;
            kotlin.jvm.internal.j.a((Object) fontButton4, "binding.btnAdd");
            fontButton4.setEnabled(true);
            ProgressBar progressBar2 = ScanClaimFragment.this.d().h;
            kotlin.jvm.internal.j.a((Object) progressBar2, "binding.loading");
            progressBar2.setVisibility(8);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class q<T> implements androidx.lifecycle.x<Boolean> {
        q() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                ImageView imageView = ScanClaimFragment.this.d().f11811c;
                kotlin.jvm.internal.j.a((Object) imageView, "binding.btnRefresh");
                imageView.setVisibility(8);
            } else {
                ImageView imageView2 = ScanClaimFragment.this.d().f11811c;
                kotlin.jvm.internal.j.a((Object) imageView2, "binding.btnRefresh");
                imageView2.setVisibility(0);
            }
        }
    }

    private final void h() {
        Integer[] numArr = new Integer[2];
        Integer numA = e().b().a();
        if (numA == null) {
            numA = num;
        }
        numArr[0] = numA;
        Integer numA2 = e().c().a();
        if (numA2 == null) {
            numA2 = num;
        }
        numArr[1] = numA2;
        new com.google.android.material.tabs.b(d().k, d().m, new t(numArr)).a();
        Integer numA3 = e().i().a();
        a((numA3 != null ? numA3 : 0).intValue());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "tab", "Lcom/google/android/material/tabs/TabLayout$Tab;", "position", BuildConfig.FLAVOR, "onConfigureTab"}, k = 3, mv = {1, 1, 15})
    static final class t implements b.InterfaceC0189b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Integer[] f14967b;

        t(Integer[] numArr) {
            this.f14967b = numArr;
        }

        @Override // com.google.android.material.tabs.b.InterfaceC0189b
        public final void a(TabLayout.f fVar, int i) {
            kotlin.jvm.internal.j.c(fVar, "tab");
            fVar.a(ScanClaimFragment.this.f14929d[i] + " (" + this.f14967b[i] + ')');
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i2) {
        TabLayout.f fVarA = d().k.a(i2);
        TabLayout tabLayout = d().k;
        kotlin.jvm.internal.j.a((Object) tabLayout, "binding.tlTask");
        tabLayout.setTabGravity(0);
        if (fVarA == null) {
            kotlin.jvm.internal.j.a();
        }
        fVarA.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0031  */
    @Override // androidx.fragment.app.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onRequestPermissionsResult(int r6, java.lang.String[] r7, int[] r8) {
        /*
            Method dump skipped, instruction units count: 205
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.view.ui.claimrevamp.ScanClaimFragment.onRequestPermissionsResult(int, java.lang.String[], int[]):void");
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "<anonymous parameter 0>", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", BuildConfig.FLAVOR, "onClick"}, k = 3, mv = {1, 1, 15})
    static final class v implements DialogInterface.OnClickListener {
        v() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            androidx.core.app.a.a(ScanClaimFragment.this.requireActivity(), new String[]{"android.permission.ACCESS_FINE_LOCATION"}, 100);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "<anonymous parameter 0>", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", BuildConfig.FLAVOR, "onClick"}, k = 3, mv = {1, 1, 15})
    static final class w implements DialogInterface.OnClickListener {
        w() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            Toast.makeText(ScanClaimFragment.this.requireContext(), "Izin lokasi ditolak.", 0).show();
            Toast.makeText(ScanClaimFragment.this.requireContext(), "Aplikasi membutuhkan izin lokasi untuk membuat order.", 0).show();
            ScanClaimFragment.this.requireActivity().finish();
        }
    }

    private final boolean i() {
        return androidx.core.content.a.b(requireActivity(), "android.permission.CAMERA") == 0;
    }

    @Override // androidx.fragment.app.e
    public void onResume() {
        super.onResume();
        if (i()) {
            j();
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
    public final void j() {
        com.google.a.a.a.a<androidx.camera.lifecycle.b> aVarA = androidx.camera.lifecycle.b.a(requireActivity());
        kotlin.jvm.internal.j.a((Object) aVarA, "ProcessCameraProvider.ge…stance(requireActivity())");
        aVarA.a(new ab(aVarA), androidx.core.content.a.d(requireActivity()));
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "run"}, k = 3, mv = {1, 1, 15})
    static final class ab implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.a.a.a.a f14936b;

        ab(com.google.a.a.a.a aVar) {
            this.f14936b = aVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            try {
                androidx.camera.lifecycle.b bVar = (androidx.camera.lifecycle.b) this.f14936b.get();
                ScanClaimFragment scanClaimFragment = ScanClaimFragment.this;
                kotlin.jvm.internal.j.a((Object) bVar, "cameraProvider");
                scanClaimFragment.a(bVar);
            } catch (RuntimeException unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(androidx.camera.lifecycle.b bVar) {
        this.e = bVar;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        PreviewView previewView = d().i;
        kotlin.jvm.internal.j.a((Object) previewView, "binding.previewView");
        previewView.getDisplay().getRealMetrics(displayMetrics);
        int iA = id.anteraja.maa.common.utils.b.a.a(displayMetrics);
        am.a aVar = new am.a();
        PreviewView previewView2 = d().i;
        kotlin.jvm.internal.j.a((Object) previewView2, "binding.previewView");
        Display display = previewView2.getDisplay();
        kotlin.jvm.internal.j.a((Object) display, "binding.previewView.display");
        am amVarC = aVar.d(display.getRotation()).a(iA).c();
        PreviewView previewView3 = d().i;
        kotlin.jvm.internal.j.a((Object) previewView3, "binding.previewView");
        amVarC.a(previewView3.getSurfaceProvider());
        kotlin.jvm.internal.j.a((Object) amVarC, "Preview.Builder()\n      …ceProvider)\n            }");
        com.google.mlkit.vision.barcode.b bVarA = com.google.mlkit.vision.barcode.d.a();
        kotlin.jvm.internal.j.a((Object) bVarA, "BarcodeScanning.getClient()");
        v.c cVar = new v.c();
        PreviewView previewView4 = d().i;
        kotlin.jvm.internal.j.a((Object) previewView4, "binding.previewView");
        Display display2 = previewView4.getDisplay();
        kotlin.jvm.internal.j.a((Object) display2, "binding.previewView.display");
        androidx.camera.a.v vVarC = cVar.d(display2.getRotation()).a(iA).c();
        vVarC.a(this.g, new d(bVarA));
        kotlin.jvm.internal.j.a((Object) vVarC, "ImageAnalysis.Builder()\n…         })\n            }");
        aw awVarA = new aw.a().a(amVarC).a(vVarC).a();
        kotlin.jvm.internal.j.a((Object) awVarA, "UseCaseGroup.Builder().a…UseCase\n        ).build()");
        try {
            androidx.camera.lifecycle.b bVar2 = this.e;
            if (bVar2 != null) {
                bVar2.a();
            }
            androidx.camera.lifecycle.b bVar3 = this.e;
            this.f = bVar3 != null ? bVar3.a(getViewLifecycleOwner(), new m.a().a(1).a(), awVarA) : null;
        } catch (Exception unused) {
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "imageProxy", "Landroidx/camera/core/ImageProxy;", "analyze", "id/anteraja/maa/agent/view/ui/claimrevamp/ScanClaimFragment$bindPreview$analysisUseCase$1$1"}, k = 3, mv = {1, 1, 15})
    static final class d implements v.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.mlkit.vision.barcode.b f14940b;

        d(com.google.mlkit.vision.barcode.b bVar) {
            this.f14940b = bVar;
        }

        @Override // androidx.camera.a.v.a
        public final void analyze(ac acVar) {
            kotlin.jvm.internal.j.c(acVar, "imageProxy");
            ScanClaimFragment.this.a(this.f14940b, acVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(com.google.mlkit.vision.barcode.b bVar, ac acVar) {
        Image imageG = acVar.g();
        if (imageG != null) {
            androidx.camera.a.ab abVarF = acVar.f();
            kotlin.jvm.internal.j.a((Object) abVarF, "imageProxy.imageInfo");
            com.google.mlkit.vision.common.a aVarA = com.google.mlkit.vision.common.a.a(imageG, abVarF.c());
            kotlin.jvm.internal.j.a((Object) aVarA, "InputImage.fromMediaImag…mageInfo.rotationDegrees)");
            bVar.a(aVarA).a(new y(acVar, bVar)).a(new z(imageG, this, acVar, bVar)).a(new aa(imageG, this, acVar, bVar));
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00060\u0003H\n¢\u0006\u0002\b\u0007¨\u0006\b"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "image", BuildConfig.FLAVOR, "Lcom/google/mlkit/vision/barcode/Barcode;", "kotlin.jvm.PlatformType", BuildConfig.FLAVOR, "onSuccess", "id/anteraja/maa/agent/view/ui/claimrevamp/ScanClaimFragment$processImageProxy$1$1"}, k = 3, mv = {1, 1, 15})
    static final class y<TResult> implements com.google.android.gms.j.h<List<com.google.mlkit.vision.barcode.a>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ac f14975b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.google.mlkit.vision.barcode.b f14976c;

        y(ac acVar, com.google.mlkit.vision.barcode.b bVar) {
            this.f14975b = acVar;
            this.f14976c = bVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:32:0x006f  */
        @Override // com.google.android.gms.j.h
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void onSuccess(java.util.List<com.google.mlkit.vision.barcode.a> r12) {
            /*
                Method dump skipped, instruction units count: 297
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.view.ui.claimrevamp.ScanClaimFragment.y.onSuccess(java.util.List):void");
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/lang/Exception;", "onFailure", "id/anteraja/maa/agent/view/ui/claimrevamp/ScanClaimFragment$processImageProxy$1$2"}, k = 3, mv = {1, 1, 15})
    static final class z implements com.google.android.gms.j.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Image f14977a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ScanClaimFragment f14978b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ac f14979c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ com.google.mlkit.vision.barcode.b f14980d;

        z(Image image, ScanClaimFragment scanClaimFragment, ac acVar, com.google.mlkit.vision.barcode.b bVar) {
            this.f14977a = image;
            this.f14978b = scanClaimFragment;
            this.f14979c = acVar;
            this.f14980d = bVar;
        }

        @Override // com.google.android.gms.j.g
        public final void onFailure(Exception exc) {
            kotlin.jvm.internal.j.c(exc, "it");
            this.f14977a.close();
            this.f14979c.close();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0000\u001a\u00020\u000120\u0010\u0002\u001a,\u0012(\u0012&\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005 \u0006*\u0012\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u00070\u00040\u0003H\n¢\u0006\u0002\b\b¨\u0006\t"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lcom/google/android/gms/tasks/Task;", BuildConfig.FLAVOR, "Lcom/google/mlkit/vision/barcode/Barcode;", "kotlin.jvm.PlatformType", BuildConfig.FLAVOR, "onComplete", "id/anteraja/maa/agent/view/ui/claimrevamp/ScanClaimFragment$processImageProxy$1$3"}, k = 3, mv = {1, 1, 15})
    static final class aa<TResult> implements com.google.android.gms.j.f<List<com.google.mlkit.vision.barcode.a>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Image f14931a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ScanClaimFragment f14932b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ac f14933c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ com.google.mlkit.vision.barcode.b f14934d;

        aa(Image image, ScanClaimFragment scanClaimFragment, ac acVar, com.google.mlkit.vision.barcode.b bVar) {
            this.f14931a = image;
            this.f14932b = scanClaimFragment;
            this.f14933c = acVar;
            this.f14934d = bVar;
        }

        @Override // com.google.android.gms.j.f
        public final void onComplete(com.google.android.gms.j.l<List<com.google.mlkit.vision.barcode.a>> lVar) {
            kotlin.jvm.internal.j.c(lVar, "it");
            this.f14931a.close();
            this.f14933c.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k() {
        DropoffClaimViewModel dropoffClaimViewModelE = e();
        String string = getString(b.l.am);
        kotlin.jvm.internal.j.a((Object) string, "getString(R.string.maa_error_unknown_barcode)");
        dropoffClaimViewModelE.a(string, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean z2) {
        Context context = getContext();
        Object systemService = context != null ? context.getSystemService("audio") : null;
        if (systemService == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.media.AudioManager");
        }
        ((AudioManager) systemService).adjustVolume(1, 4);
        MediaPlayer mediaPlayerCreate = MediaPlayer.create(requireContext(), b.k.f11214a);
        MediaPlayer mediaPlayerCreate2 = MediaPlayer.create(requireContext(), b.k.f11214a);
        if (z2) {
            mediaPlayerCreate2.start();
        } else {
            mediaPlayerCreate.start();
        }
    }

    public final void a() {
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        id.anteraja.maa.common.utils.m.c(fVarRequireActivity, true, null, "Apakah anda yakin untuk menghapus order\"" + e().o().a() + "\" ?", "Yes", "No", false, this.j);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/claimrevamp/ScanClaimFragment$delOrderListener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class r implements CustomDialogListener {
        r() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            int i = id.anteraja.maa.agent.view.ui.claimrevamp.d.$EnumSwitchMapping$0[button.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    return;
                }
                ScanClaimFragment.this.e().n().b(new Pair<>(null, null));
                ScanClaimFragment.this.e().l().b(false);
                kotlinx.coroutines.f.a(aj.a(Dispatchers.c()), null, null, new b(null), 3, null);
                return;
            }
            ScanClaimFragment.this.e().n().b(new Pair<>(null, null));
            ScanClaimFragment.this.e().u();
            TextInputEditText textInputEditText = ScanClaimFragment.this.d().f;
            kotlin.jvm.internal.j.a((Object) textInputEditText, "binding.etAwb");
            Editable text = textInputEditText.getText();
            if (text != null) {
                text.clear();
            }
            kotlinx.coroutines.f.a(aj.a(Dispatchers.c()), null, null, new a(null), 3, null);
        }

        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 1, 15})
        @DebugMetadata(b = "ScanClaimFragment.kt", c = {}, d = "invokeSuspend", e = "id.anteraja.maa.agent.view.ui.claimrevamp.ScanClaimFragment$delOrderListener$1$onButtonClicked$1")
        static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super kotlin.v>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f14959a;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private CoroutineScope f14961c;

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
                a aVar = r.this.new a(continuation);
                aVar.f14961c = (CoroutineScope) obj;
                return aVar;
            }

            @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
            public final Object a(Object obj) {
                kotlin.coroutines.intrinsics.b.a();
                if (this.f14959a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.p.a(obj);
                ScanClaimFragment.this.j();
                return kotlin.v.f17480a;
            }
        }

        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 1, 15})
        @DebugMetadata(b = "ScanClaimFragment.kt", c = {}, d = "invokeSuspend", e = "id.anteraja.maa.agent.view.ui.claimrevamp.ScanClaimFragment$delOrderListener$1$onButtonClicked$2")
        static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super kotlin.v>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f14962a;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private CoroutineScope f14964c;

            b(Continuation continuation) {
                super(2, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object a(CoroutineScope coroutineScope, Continuation<? super kotlin.v> continuation) {
                return ((b) a((Object) coroutineScope, (Continuation<?>) continuation)).a(kotlin.v.f17480a);
            }

            @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
            public final Continuation<kotlin.v> a(Object obj, Continuation<?> continuation) {
                kotlin.jvm.internal.j.c(continuation, "completion");
                b bVar = r.this.new b(continuation);
                bVar.f14964c = (CoroutineScope) obj;
                return bVar;
            }

            @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
            public final Object a(Object obj) {
                kotlin.coroutines.intrinsics.b.a();
                if (this.f14962a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.p.a(obj);
                ScanClaimFragment.this.j();
                return kotlin.v.f17480a;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l() {
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        androidx.fragment.app.f fVar = fVarRequireActivity;
        SpannableString spannableString = new SpannableString(getString(b.l.bE));
        spannableString.setSpan(new StyleSpan(2), 31, spannableString.length(), 33);
        String string = getString(b.l.C);
        kotlin.jvm.internal.j.a((Object) string, "getString(R.string.maa_btn_yes)");
        String string2 = getString(b.l.z);
        kotlin.jvm.internal.j.a((Object) string2, "getString(R.string.maa_btn_no)");
        id.anteraja.maa.common.utils.m.b(fVar, true, (32 & 4) != 0 ? (Integer) null : null, spannableString, (32 & 16) != 0 ? "Yes" : string, (32 & 32) != 0 ? "No" : string2, (32 & 64) != 0, this.k);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/claimrevamp/ScanClaimFragment$exitListener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class s implements CustomDialogListener {
        s() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (button == Button.YES) {
                ScanClaimFragment.this.requireActivity().finish();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean m() {
        return androidx.core.content.a.b(requireContext(), "android.permission.ACCESS_FINE_LOCATION") == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n() {
        com.google.android.gms.location.b bVar = this.h;
        if (bVar == null) {
            kotlin.jvm.internal.j.b("fusedLocationClient");
        }
        bVar.a().a(c.f14938a);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "location", "Landroid/location/Location;", "onSuccess"}, k = 3, mv = {1, 1, 15})
    static final class c<TResult> implements com.google.android.gms.j.h<Location> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f14938a = new c();

        c() {
        }

        @Override // com.google.android.gms.j.h
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onSuccess(Location location) {
            if (location != null) {
                LocationCache.INSTANCE.setLatitude(Double.valueOf(location.getLatitude()));
                LocationCache.INSTANCE.setLongitude(Double.valueOf(location.getLongitude()));
                Log.d("LOKASI", "Lat: " + LocationCache.INSTANCE.getLatitude() + ", Lng: " + LocationCache.INSTANCE.getLongitude());
                return;
            }
            Log.e("LOKASI", "Lokasi tidak tersedia");
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 1, 15})
    @DebugMetadata(b = "ScanClaimFragment.kt", c = {}, d = "invokeSuspend", e = "id.anteraja.maa.agent.view.ui.claimrevamp.ScanClaimFragment$onDialogConfirmed$1")
    static final class u extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super kotlin.v>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f14968a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private CoroutineScope f14970c;

        u(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object a(CoroutineScope coroutineScope, Continuation<? super kotlin.v> continuation) {
            return ((u) a((Object) coroutineScope, (Continuation<?>) continuation)).a(kotlin.v.f17480a);
        }

        @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
        public final Continuation<kotlin.v> a(Object obj, Continuation<?> continuation) {
            kotlin.jvm.internal.j.c(continuation, "completion");
            u uVar = ScanClaimFragment.this.new u(continuation);
            uVar.f14970c = (CoroutineScope) obj;
            return uVar;
        }

        @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
        public final Object a(Object obj) {
            kotlin.coroutines.intrinsics.b.a();
            if (this.f14968a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.p.a(obj);
            androidx.navigation.fragment.b.a(ScanClaimFragment.this).a(id.anteraja.maa.agent.view.ui.claimrevamp.e.a());
            return kotlin.v.f17480a;
        }
    }

    @Override // id.anteraja.maa.agent.view.ui.claimrevamp.SummaryClaimBsdFragment.c
    public void b() {
        androidx.lifecycle.q.a(this).a(new u(null));
    }
}
