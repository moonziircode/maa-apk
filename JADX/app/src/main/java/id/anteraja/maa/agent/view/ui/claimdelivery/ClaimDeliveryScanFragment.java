package id.anteraja.maa.agent.view.ui.claimdelivery;

import android.content.Context;
import android.media.AudioManager;
import android.media.Image;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.Editable;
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
import androidx.fragment.app.ae;
import androidx.lifecycle.ah;
import androidx.lifecycle.ai;
import androidx.lifecycle.x;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.gy;
import id.anteraja.maa.agent.model.request.ValidateDeliveryReq;
import id.anteraja.maa.agent.view.adapter.ClaimDeliveryAdapter;
import id.anteraja.maa.agent.view.adapter.TitipTaskAdapter;
import id.anteraja.maa.agent.viewmodel.DeliveryClaimViewModel;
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
import kotlin.TypeCastException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.b.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.t;
import kotlin.reflect.KProperty;
import kotlin.v;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.at;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000¡\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0011\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u000fH\u0003J\b\u0010'\u001a\u00020%H\u0002J\b\u0010(\u001a\u00020%H\u0002J\b\u0010)\u001a\u00020%H\u0002J\b\u0010*\u001a\u00020+H\u0002J&\u0010,\u001a\u0004\u0018\u00010-2\u0006\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u0001012\b\u00102\u001a\u0004\u0018\u000103H\u0016J\b\u00104\u001a\u00020%H\u0016J-\u00105\u001a\u00020%2\u0006\u00106\u001a\u0002072\u000e\u00108\u001a\n\u0012\u0006\b\u0001\u0012\u00020:092\u0006\u0010;\u001a\u00020<H\u0016¢\u0006\u0002\u0010=J\b\u0010>\u001a\u00020%H\u0016J\u001a\u0010?\u001a\u00020%2\u0006\u0010@\u001a\u00020-2\b\u00102\u001a\u0004\u0018\u000103H\u0016J\u0018\u0010A\u001a\u00020%2\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020EH\u0003J\b\u0010F\u001a\u00020%H\u0002J\u0010\u0010G\u001a\u00020%2\u0006\u0010H\u001a\u00020+H\u0002J\b\u0010I\u001a\u00020%H\u0002J\"\u0010J\u001a\u00020%*\u00020-2\b\b\u0002\u0010K\u001a\u00020L2\f\u0010M\u001a\b\u0012\u0004\u0012\u00020%0NR\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n \r*\u0004\u0018\u00010\f0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0014X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u001aX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001b\u0010\u001f\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\b\u001a\u0004\b!\u0010\"¨\u0006O"}, d2 = {"Lid/anteraja/maa/agent/view/ui/claimdelivery/ClaimDeliveryScanFragment;", "Landroidx/fragment/app/Fragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentClaimDeliveryScanBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentClaimDeliveryScanBinding;", "binding$delegate", "Lkotlin/Lazy;", "camera", "Landroidx/camera/core/Camera;", "cameraExecutor", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "cameraProvider", "Landroidx/camera/lifecycle/ProcessCameraProvider;", "itemListener", "id/anteraja/maa/agent/view/ui/claimdelivery/ClaimDeliveryScanFragment$itemListener$1", "Lid/anteraja/maa/agent/view/ui/claimdelivery/ClaimDeliveryScanFragment$itemListener$1;", "lManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "getLManager", "()Landroidx/recyclerview/widget/LinearLayoutManager;", "setLManager", "(Landroidx/recyclerview/widget/LinearLayoutManager;)V", "listAdapter", "Lid/anteraja/maa/agent/view/adapter/ClaimDeliveryAdapter;", "getListAdapter", "()Lid/anteraja/maa/agent/view/adapter/ClaimDeliveryAdapter;", "setListAdapter", "(Lid/anteraja/maa/agent/view/adapter/ClaimDeliveryAdapter;)V", "viewModel", "Lid/anteraja/maa/agent/viewmodel/DeliveryClaimViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/DeliveryClaimViewModel;", "viewModel$delegate", "bindPreview", BuildConfig.FLAVOR, "camProvider", "bindViewEvent", "bindViewModel", "initView", "isCameraPermissionGranted", BuildConfig.FLAVOR, "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onRequestPermissionsResult", "requestCode", BuildConfig.FLAVOR, "permissions", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "grantResults", BuildConfig.FLAVOR, "(I[Ljava/lang/String;[I)V", "onResume", "onViewCreated", "view", "processImageProxy", "barcodeScanner", "Lcom/google/mlkit/vision/barcode/BarcodeScanner;", "imageProxy", "Landroidx/camera/core/ImageProxy;", "startCamera", "startSound", "isSuccess", "unknownCode", "blockingClickListener", "debounceTime", BuildConfig.FLAVOR, "action", "Lkotlin/Function0;", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class ClaimDeliveryScanFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f14851a = {t.a(new r(t.b(ClaimDeliveryScanFragment.class), "binding", "getBinding()Lid/anteraja/maa/agent/databinding/FragmentClaimDeliveryScanBinding;")), t.a(new r(t.b(ClaimDeliveryScanFragment.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/DeliveryClaimViewModel;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ClaimDeliveryAdapter f14852b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LinearLayoutManager f14853c;
    private androidx.camera.a.g f;
    private androidx.camera.lifecycle.b g;
    private HashMap j;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Lazy f14854d = kotlin.i.a(new j());
    private final Lazy e = ae.a(this, t.b(DeliveryClaimViewModel.class), new a(this), new b(this));
    private final ExecutorService h = Executors.newSingleThreadExecutor();
    private final l i = new l();

    /* JADX INFO: Access modifiers changed from: private */
    public final gy c() {
        Lazy lazy = this.f14854d;
        KProperty kProperty = f14851a[0];
        return (gy) lazy.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DeliveryClaimViewModel d() {
        Lazy lazy = this.e;
        KProperty kProperty = f14851a[1];
        return (DeliveryClaimViewModel) lazy.b();
    }

    public void b() {
        HashMap map = this.j;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        b();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "invoke"}, k = 3, mv = {1, 1, 15})
    static final class d extends Lambda implements Function0<v> {
        d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* synthetic */ v a() {
            b();
            return v.f17480a;
        }

        public final void b() {
            FontEditText fontEditText = ClaimDeliveryScanFragment.this.c().h;
            kotlin.jvm.internal.j.a((Object) fontEditText, "binding.etAwb");
            Editable text = fontEditText.getText();
            if (text == null || kotlin.text.n.a(text)) {
                return;
            }
            DeliveryClaimViewModel deliveryClaimViewModelD = ClaimDeliveryScanFragment.this.d();
            FontEditText fontEditText2 = ClaimDeliveryScanFragment.this.c().h;
            kotlin.jvm.internal.j.a((Object) fontEditText2, "binding.etAwb");
            deliveryClaimViewModelD.a(String.valueOf(fontEditText2.getText()));
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/agent/databinding/FragmentClaimDeliveryScanBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class j extends Lambda implements Function0<gy> {
        j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final gy a() {
            return gy.a(ClaimDeliveryScanFragment.this.getLayoutInflater());
        }
    }

    public ClaimDeliveryScanFragment() {
    }

    public static final /* synthetic */ androidx.camera.lifecycle.b d(ClaimDeliveryScanFragment claimDeliveryScanFragment) {
        androidx.camera.lifecycle.b bVar = claimDeliveryScanFragment.g;
        if (bVar == null) {
            kotlin.jvm.internal.j.b("cameraProvider");
        }
        return bVar;
    }

    public final ClaimDeliveryAdapter a() {
        ClaimDeliveryAdapter claimDeliveryAdapter = this.f14852b;
        if (claimDeliveryAdapter == null) {
            kotlin.jvm.internal.j.b("listAdapter");
        }
        return claimDeliveryAdapter;
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        g();
        gy gyVarC = c();
        kotlin.jvm.internal.j.a((Object) gyVarC, "binding");
        return gyVarC.a();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        e();
        f();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f14855a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.fragment.app.e eVar) {
            super(0);
            this.f14855a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ai a() {
            androidx.fragment.app.f fVarRequireActivity = this.f14855a.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            ai viewModelStore = fVarRequireActivity.getViewModelStore();
            kotlin.jvm.internal.j.a((Object) viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    private final void e() {
        c().m.setText(" : " + d().getJ());
        this.f14852b = new ClaimDeliveryAdapter(this.i);
        this.f14853c = new LinearLayoutManager(requireActivity(), 1, false);
        RecyclerView recyclerView = c().k;
        LinearLayoutManager linearLayoutManager = this.f14853c;
        if (linearLayoutManager == null) {
            kotlin.jvm.internal.j.b("lManager");
        }
        recyclerView.setLayoutManager(linearLayoutManager);
        ClaimDeliveryAdapter claimDeliveryAdapter = this.f14852b;
        if (claimDeliveryAdapter == null) {
            kotlin.jvm.internal.j.b("listAdapter");
        }
        recyclerView.setAdapter(claimDeliveryAdapter);
        recyclerView.setHasFixedSize(true);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<ah.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f14856a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(androidx.fragment.app.e eVar) {
            super(0);
            this.f14856a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ah.b a() {
            androidx.fragment.app.f fVarRequireActivity = this.f14856a.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            ah.b defaultViewModelProviderFactory = fVarRequireActivity.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.j.a((Object) defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u000120\u0010\u0002\u001a,\u0012\u0004\u0012\u00020\u0004 \u0006*\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00050\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/request/ValidateDeliveryReq;", "Lkotlin/collections/ArrayList;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements x<ArrayList<ValidateDeliveryReq>> {
        g() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(ArrayList<ValidateDeliveryReq> arrayList) {
            ClaimDeliveryAdapter claimDeliveryAdapterA = ClaimDeliveryScanFragment.this.a();
            kotlin.jvm.internal.j.a((Object) arrayList, "it");
            claimDeliveryAdapterA.a(arrayList);
        }
    }

    private final void f() {
        d().e().a(getViewLifecycleOwner(), new g());
        d().f().a(getViewLifecycleOwner(), new h());
        d().c().a(getViewLifecycleOwner(), new i());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Integer;)V"}, k = 3, mv = {1, 1, 15})
    static final class h<T> implements x<Integer> {
        h() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Integer num) {
            FontButton fontButton;
            ClaimDeliveryScanFragment.this.c().o.setText(" : " + String.valueOf(ClaimDeliveryScanFragment.this.d().f().a()));
            boolean z = false;
            if (kotlin.jvm.internal.j.a(num.intValue(), 0) > 0) {
                fontButton = ClaimDeliveryScanFragment.this.c().f11513c;
                z = true;
            } else {
                fontButton = ClaimDeliveryScanFragment.this.c().f11513c;
            }
            fontButton.setEnabled(z);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012.\u0010\u0002\u001a*\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005 \u0006*\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lkotlin/Pair;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class i<T> implements x<Pair<? extends String, ? extends Boolean>> {
        i() {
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
                id.anteraja.maa.agent.view.ui.claimdelivery.ClaimDeliveryScanFragment r4 = id.anteraja.maa.agent.view.ui.claimdelivery.ClaimDeliveryScanFragment.this
                android.content.Context r4 = r4.requireContext()
                kotlin.jvm.internal.j.a(r4, r3)
                id.anteraja.maa.agent.view.ui.claimdelivery.ClaimDeliveryScanFragment r3 = id.anteraja.maa.agent.view.ui.claimdelivery.ClaimDeliveryScanFragment.this
                id.anteraja.maa.agent.b.gy r3 = id.anteraja.maa.agent.view.ui.claimdelivery.ClaimDeliveryScanFragment.a(r3)
                androidx.coordinatorlayout.widget.CoordinatorLayout r3 = r3.g
                kotlin.jvm.internal.j.a(r3, r2)
                android.view.View r3 = (android.view.View) r3
                java.lang.Object r2 = r8.a()
                java.lang.String r2 = (java.lang.String) r2
                if (r2 == 0) goto L4a
                r1 = r2
            L4a:
                r0.a(r4, r3, r1)
                id.anteraja.maa.agent.view.ui.claimdelivery.ClaimDeliveryScanFragment r0 = id.anteraja.maa.agent.view.ui.claimdelivery.ClaimDeliveryScanFragment.this
                id.anteraja.maa.agent.b.gy r0 = id.anteraja.maa.agent.view.ui.claimdelivery.ClaimDeliveryScanFragment.a(r0)
                id.anteraja.maa.common.utils.ui.FontEditText r0 = r0.h
                java.lang.String r1 = "binding.etAwb"
                kotlin.jvm.internal.j.a(r0, r1)
                android.text.Editable r0 = r0.getText()
                if (r0 == 0) goto L8f
                r0.clear()
                goto L8f
            L64:
                if (r0 != 0) goto L8f
                id.anteraja.maa.agent.view.ui.claimdelivery.ClaimDeliveryScanFragment r0 = id.anteraja.maa.agent.view.ui.claimdelivery.ClaimDeliveryScanFragment.this
                id.anteraja.maa.agent.view.ui.claimdelivery.ClaimDeliveryScanFragment.a(r0, r4)
                id.anteraja.maa.common.utils.y r0 = id.anteraja.maa.common.utils.UiHelper.f16652a
                id.anteraja.maa.agent.view.ui.claimdelivery.ClaimDeliveryScanFragment r4 = id.anteraja.maa.agent.view.ui.claimdelivery.ClaimDeliveryScanFragment.this
                android.content.Context r4 = r4.requireContext()
                kotlin.jvm.internal.j.a(r4, r3)
                id.anteraja.maa.agent.view.ui.claimdelivery.ClaimDeliveryScanFragment r3 = id.anteraja.maa.agent.view.ui.claimdelivery.ClaimDeliveryScanFragment.this
                id.anteraja.maa.agent.b.gy r3 = id.anteraja.maa.agent.view.ui.claimdelivery.ClaimDeliveryScanFragment.a(r3)
                androidx.coordinatorlayout.widget.CoordinatorLayout r3 = r3.g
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
                id.anteraja.maa.agent.view.ui.claimdelivery.ClaimDeliveryScanFragment$i$a r0 = new id.anteraja.maa.agent.view.ui.claimdelivery.ClaimDeliveryScanFragment$i$a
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
            throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.view.ui.claimdelivery.ClaimDeliveryScanFragment.i.onChanged(kotlin.n):void");
        }

        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "id/anteraja/maa/agent/view/ui/claimdelivery/ClaimDeliveryScanFragment$bindViewModel$3$1$1"}, k = 3, mv = {1, 1, 15})
        static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super v>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f14865a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f14866b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ i f14867c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Pair f14868d;
            private CoroutineScope e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Continuation continuation, i iVar, Pair pair) {
                super(2, continuation);
                this.f14867c = iVar;
                this.f14868d = pair;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object a(CoroutineScope coroutineScope, Continuation<? super v> continuation) {
                return ((a) a((Object) coroutineScope, (Continuation<?>) continuation)).a(v.f17480a);
            }

            @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
            public final Continuation<v> a(Object obj, Continuation<?> continuation) {
                kotlin.jvm.internal.j.c(continuation, "completion");
                a aVar = new a(continuation, this.f14867c, this.f14868d);
                aVar.e = (CoroutineScope) obj;
                return aVar;
            }

            @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
            public final Object a(Object obj) {
                Object objA = kotlin.coroutines.intrinsics.b.a();
                int i = this.f14866b;
                if (i == 0) {
                    kotlin.p.a(obj);
                    this.f14865a = this.e;
                    this.f14866b = 1;
                    if (at.a(2000L, this) == objA) {
                        return objA;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.p.a(obj);
                }
                ClaimDeliveryScanFragment.this.i();
                return v.f17480a;
            }
        }
    }

    private final void g() {
        FontTextView fontTextView = c().f11512b;
        kotlin.jvm.internal.j.a((Object) fontTextView, "binding.btnScan");
        a(this, fontTextView, 0L, new d(), 1, null);
        c().f11511a.setOnClickListener(new e());
        c().f11513c.setOnClickListener(new f());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ClaimDeliveryScanFragment.this.requireActivity().finish();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ClaimDeliveryScanFragment.this.d().k();
            androidx.navigation.o oVarA = id.anteraja.maa.agent.view.ui.claimdelivery.b.a();
            kotlin.jvm.internal.j.a((Object) oVarA, "ClaimDeliveryScanFragmen…FragmentToSummaryDialog()");
            androidx.navigation.v.a(view).a(oVarA);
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

    private final boolean h() {
        return androidx.core.content.a.b(requireActivity(), "android.permission.CAMERA") == 0;
    }

    @Override // androidx.fragment.app.e
    public void onResume() {
        super.onResume();
        if (h()) {
            i();
        } else {
            androidx.core.app.a.a(requireActivity(), new String[]{"android.permission.CAMERA"}, 1011);
        }
    }

    @Override // androidx.fragment.app.e
    public void onDestroy() {
        this.h.shutdown();
        super.onDestroy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        com.google.a.a.a.a<androidx.camera.lifecycle.b> aVarA = androidx.camera.lifecycle.b.a(requireActivity());
        kotlin.jvm.internal.j.a((Object) aVarA, "ProcessCameraProvider.ge…stance(requireActivity())");
        aVarA.a(new p(aVarA), androidx.core.content.a.d(requireActivity()));
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "run"}, k = 3, mv = {1, 1, 15})
    static final class p implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.a.a.a.a f14885b;

        p(com.google.a.a.a.a aVar) {
            this.f14885b = aVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            try {
                androidx.camera.lifecycle.b bVar = (androidx.camera.lifecycle.b) this.f14885b.get();
                ClaimDeliveryScanFragment claimDeliveryScanFragment = ClaimDeliveryScanFragment.this;
                kotlin.jvm.internal.j.a((Object) bVar, "cameraProvider");
                claimDeliveryScanFragment.a(bVar);
            } catch (RuntimeException unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(androidx.camera.lifecycle.b bVar) {
        this.g = bVar;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        PreviewView previewView = c().j;
        kotlin.jvm.internal.j.a((Object) previewView, "binding.previewView");
        previewView.getDisplay().getRealMetrics(displayMetrics);
        int iA = id.anteraja.maa.common.utils.b.a.a(displayMetrics);
        am.a aVar = new am.a();
        PreviewView previewView2 = c().j;
        kotlin.jvm.internal.j.a((Object) previewView2, "binding.previewView");
        Display display = previewView2.getDisplay();
        kotlin.jvm.internal.j.a((Object) display, "binding.previewView.display");
        am amVarC = aVar.d(display.getRotation()).a(iA).c();
        PreviewView previewView3 = c().j;
        kotlin.jvm.internal.j.a((Object) previewView3, "binding.previewView");
        amVarC.a(previewView3.getSurfaceProvider());
        kotlin.jvm.internal.j.a((Object) amVarC, "Preview.Builder()\n      …ceProvider)\n            }");
        com.google.mlkit.vision.barcode.b bVarA = com.google.mlkit.vision.barcode.d.a();
        kotlin.jvm.internal.j.a((Object) bVarA, "BarcodeScanning.getClient()");
        v.c cVar = new v.c();
        PreviewView previewView4 = c().j;
        kotlin.jvm.internal.j.a((Object) previewView4, "binding.previewView");
        Display display2 = previewView4.getDisplay();
        kotlin.jvm.internal.j.a((Object) display2, "binding.previewView.display");
        androidx.camera.a.v vVarC = cVar.d(display2.getRotation()).a(iA).c();
        vVarC.a(this.h, new c(bVarA));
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
            androidx.camera.a.g gVarA = bVar3.a(getViewLifecycleOwner(), new m.a().a(1).a(), awVarA);
            kotlin.jvm.internal.j.a((Object) gVarA, "cameraProvider.bindToLif…seCaseGroup\n            )");
            this.f = gVarA;
        } catch (Exception unused) {
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "imageProxy", "Landroidx/camera/core/ImageProxy;", "analyze", "id/anteraja/maa/agent/view/ui/claimdelivery/ClaimDeliveryScanFragment$bindPreview$analysisUseCase$1$1"}, k = 3, mv = {1, 1, 15})
    static final class c implements v.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.mlkit.vision.barcode.b f14858b;

        c(com.google.mlkit.vision.barcode.b bVar) {
            this.f14858b = bVar;
        }

        @Override // androidx.camera.a.v.a
        public final void analyze(ac acVar) {
            kotlin.jvm.internal.j.c(acVar, "imageProxy");
            ClaimDeliveryScanFragment.this.a(this.f14858b, acVar);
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
            bVar.a(aVarA).a(new m(acVar, bVar)).a(new n(imageG, this, acVar, bVar)).a(new o(imageG, this, acVar, bVar));
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00060\u0003H\n¢\u0006\u0002\b\u0007¨\u0006\b"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "image", BuildConfig.FLAVOR, "Lcom/google/mlkit/vision/barcode/Barcode;", "kotlin.jvm.PlatformType", BuildConfig.FLAVOR, "onSuccess", "id/anteraja/maa/agent/view/ui/claimdelivery/ClaimDeliveryScanFragment$processImageProxy$1$1"}, k = 3, mv = {1, 1, 15})
    static final class m<TResult> implements com.google.android.gms.j.h<List<com.google.mlkit.vision.barcode.a>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ac f14874b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.google.mlkit.vision.barcode.b f14875c;

        m(ac acVar, com.google.mlkit.vision.barcode.b bVar) {
            this.f14874b = acVar;
            this.f14875c = bVar;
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
            throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.view.ui.claimdelivery.ClaimDeliveryScanFragment.m.onSuccess(java.util.List):void");
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/lang/Exception;", "onFailure", "id/anteraja/maa/agent/view/ui/claimdelivery/ClaimDeliveryScanFragment$processImageProxy$1$2"}, k = 3, mv = {1, 1, 15})
    static final class n implements com.google.android.gms.j.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Image f14876a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ClaimDeliveryScanFragment f14877b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ac f14878c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ com.google.mlkit.vision.barcode.b f14879d;

        n(Image image, ClaimDeliveryScanFragment claimDeliveryScanFragment, ac acVar, com.google.mlkit.vision.barcode.b bVar) {
            this.f14876a = image;
            this.f14877b = claimDeliveryScanFragment;
            this.f14878c = acVar;
            this.f14879d = bVar;
        }

        @Override // com.google.android.gms.j.g
        public final void onFailure(Exception exc) {
            kotlin.jvm.internal.j.c(exc, "it");
            this.f14876a.close();
            this.f14878c.close();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0000\u001a\u00020\u000120\u0010\u0002\u001a,\u0012(\u0012&\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005 \u0006*\u0012\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u00070\u00040\u0003H\n¢\u0006\u0002\b\b¨\u0006\t"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lcom/google/android/gms/tasks/Task;", BuildConfig.FLAVOR, "Lcom/google/mlkit/vision/barcode/Barcode;", "kotlin.jvm.PlatformType", BuildConfig.FLAVOR, "onComplete", "id/anteraja/maa/agent/view/ui/claimdelivery/ClaimDeliveryScanFragment$processImageProxy$1$3"}, k = 3, mv = {1, 1, 15})
    static final class o<TResult> implements com.google.android.gms.j.f<List<com.google.mlkit.vision.barcode.a>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Image f14880a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ClaimDeliveryScanFragment f14881b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ac f14882c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ com.google.mlkit.vision.barcode.b f14883d;

        o(Image image, ClaimDeliveryScanFragment claimDeliveryScanFragment, ac acVar, com.google.mlkit.vision.barcode.b bVar) {
            this.f14880a = image;
            this.f14881b = claimDeliveryScanFragment;
            this.f14882c = acVar;
            this.f14883d = bVar;
        }

        @Override // com.google.android.gms.j.f
        public final void onComplete(com.google.android.gms.j.l<List<com.google.mlkit.vision.barcode.a>> lVar) {
            kotlin.jvm.internal.j.c(lVar, "it");
            this.f14880a.close();
            this.f14882c.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        DeliveryClaimViewModel deliveryClaimViewModelD = d();
        String string = getString(b.l.am);
        kotlin.jvm.internal.j.a((Object) string, "getString(R.string.maa_error_unknown_barcode)");
        deliveryClaimViewModelD.a(string, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean z) {
        Context context = getContext();
        Object systemService = context != null ? context.getSystemService("audio") : null;
        if (systemService == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.media.AudioManager");
        }
        ((AudioManager) systemService).adjustVolume(1, 4);
        MediaPlayer mediaPlayerCreate = MediaPlayer.create(requireContext(), b.k.f11214a);
        MediaPlayer mediaPlayerCreate2 = MediaPlayer.create(requireContext(), b.k.f11214a);
        if (z) {
            mediaPlayerCreate2.start();
        } else {
            mediaPlayerCreate.start();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"id/anteraja/maa/agent/view/ui/claimdelivery/ClaimDeliveryScanFragment$blockingClickListener$1", "Landroid/view/View$OnClickListener;", "lastClickTime", BuildConfig.FLAVOR, "onClick", BuildConfig.FLAVOR, "v", "Landroid/view/View;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class k implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f14870a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function0 f14871b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f14872c;

        k(long j, Function0 function0) {
            this.f14870a = j;
            this.f14871b = function0;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            kotlin.jvm.internal.j.c(v, "v");
            if (SystemClock.elapsedRealtime() - this.f14872c < this.f14870a) {
                return;
            }
            this.f14871b.a();
            this.f14872c = SystemClock.elapsedRealtime();
        }
    }

    public static /* synthetic */ void a(ClaimDeliveryScanFragment claimDeliveryScanFragment, View view, long j2, Function0 function0, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = 1200;
        }
        claimDeliveryScanFragment.a(view, j2, (Function0<kotlin.v>) function0);
    }

    public final void a(View view, long j2, Function0<kotlin.v> function0) {
        kotlin.jvm.internal.j.c(view, "$this$blockingClickListener");
        kotlin.jvm.internal.j.c(function0, "action");
        view.setOnClickListener(new k(j2, function0));
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"id/anteraja/maa/agent/view/ui/claimdelivery/ClaimDeliveryScanFragment$itemListener$1", "Lid/anteraja/maa/agent/view/adapter/TitipTaskAdapter$ItemListener;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class l implements TitipTaskAdapter.b {
        l() {
        }
    }
}
