package id.anteraja.maa.agent.view.ui.delivery;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.ae;
import androidx.lifecycle.ah;
import androidx.lifecycle.ai;
import androidx.lifecycle.x;
import androidx.navigation.v;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.hh;
import id.anteraja.maa.agent.model.response.GeolocInfo;
import id.anteraja.maa.agent.model.response.UmaxDlvDetails;
import id.anteraja.maa.agent.viewmodel.DeliveryViewModel;
import id.anteraja.maa.common.utils.Button;
import id.anteraja.maa.common.utils.CustomDialogContactListener;
import id.anteraja.maa.common.utils.CustomDialogListener;
import id.anteraja.maa.common.utils.CustomDialogScanListener;
import id.anteraja.maa.common.utils.StringUtils;
import id.anteraja.maa.common.utils.UiHelper;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.t;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e*\u0003\n\r\u0010\u0018\u00002\u00020\u0001:\u0001EB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010#\u001a\u00020$H\u0002J\b\u0010%\u001a\u00020$H\u0002J\u0018\u0010&\u001a\u00020$2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020(H\u0002J\b\u0010*\u001a\u00020$H\u0002J\u0010\u0010+\u001a\u00020\u00132\u0006\u0010,\u001a\u00020(H\u0002J\u0010\u0010-\u001a\u00020(2\u0006\u0010)\u001a\u00020(H\u0002J\u0012\u0010.\u001a\u00020$2\b\u0010/\u001a\u0004\u0018\u000100H\u0002J&\u00101\u001a\u0004\u0018\u0001022\u0006\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u0001062\b\u00107\u001a\u0004\u0018\u000108H\u0016J\u001a\u00109\u001a\u00020$2\u0006\u0010:\u001a\u0002022\b\u00107\u001a\u0004\u0018\u000108H\u0016J\u000e\u0010;\u001a\u00020$2\u0006\u0010<\u001a\u00020(J\u001a\u0010=\u001a\u00020$2\b\u0010>\u001a\u0004\u0018\u00010(2\u0006\u0010?\u001a\u00020(H\u0002J\u0018\u0010@\u001a\u00020$2\u0006\u0010<\u001a\u00020(2\u0006\u0010A\u001a\u00020(H\u0002J\u0018\u0010B\u001a\u00020$2\u0006\u0010C\u001a\u00020(2\u0006\u0010D\u001a\u00020(H\u0002R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u0010\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000eR\u0010\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R\u001a\u0010\u001a\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0015\"\u0004\b\u001b\u0010\u0017R\u001a\u0010\u001c\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0015\"\u0004\b\u001d\u0010\u0017R\u001b\u0010\u001e\u001a\u00020\u001f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\b\u001a\u0004\b \u0010!¨\u0006F"}, d2 = {"Lid/anteraja/maa/agent/view/ui/delivery/DetailDeliveryFragment;", "Landroidx/fragment/app/Fragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentDetailDeliveryBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentDetailDeliveryBinding;", "binding$delegate", "Lkotlin/Lazy;", "confirmContactDialogListener", "id/anteraja/maa/agent/view/ui/delivery/DetailDeliveryFragment$confirmContactDialogListener$1", "Lid/anteraja/maa/agent/view/ui/delivery/DetailDeliveryFragment$confirmContactDialogListener$1;", "dialogListener", "id/anteraja/maa/agent/view/ui/delivery/DetailDeliveryFragment$dialogListener$1", "Lid/anteraja/maa/agent/view/ui/delivery/DetailDeliveryFragment$dialogListener$1;", "failedMapsDialogListener", "id/anteraja/maa/agent/view/ui/delivery/DetailDeliveryFragment$failedMapsDialogListener$1", "Lid/anteraja/maa/agent/view/ui/delivery/DetailDeliveryFragment$failedMapsDialogListener$1;", "initDetails", BuildConfig.FLAVOR, "getInitDetails", "()Z", "setInitDetails", "(Z)V", "isUnmaskContact", "setUnmaskContact", "isUnmaskCopyPhone", "setUnmaskCopyPhone", "isUnmaskDisplay", "setUnmaskDisplay", "viewModel", "Lid/anteraja/maa/agent/viewmodel/DeliveryViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/DeliveryViewModel;", "viewModel$delegate", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "copyToClipBoard", "label", BuildConfig.FLAVOR, "text", "initView", "isValidLatLng", "value", "maskPersonalInfo", "navigateGeoloc", "geoloc", "Lid/anteraja/maa/agent/model/response/GeolocInfo;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "openDialer", "phoneNumber", "sendWhatsappMessage", "phone", "awb", "showContactConfirmDialog", "waybill", "showFailedInfoDialog", "errMsg", "addressInfo", "WhatsAppSendException", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class DetailDeliveryFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f15540a = {t.a(new r(t.b(DetailDeliveryFragment.class), "binding", "getBinding()Lid/anteraja/maa/agent/databinding/FragmentDetailDeliveryBinding;")), t.a(new r(t.b(DetailDeliveryFragment.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/DeliveryViewModel;"))};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f15543d;
    private boolean f;
    private boolean g;
    private HashMap k;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lazy f15541b = kotlin.i.a(new n());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f15542c = ae.a(this, t.b(DeliveryViewModel.class), new a(this), new b(this));
    private boolean e = true;
    private final q h = new q();
    private final o i = new o();
    private final p j = new p();

    /* JADX INFO: Access modifiers changed from: private */
    public final hh g() {
        Lazy lazy = this.f15541b;
        KProperty kProperty = f15540a[0];
        return (hh) lazy.b();
    }

    public final DeliveryViewModel a() {
        Lazy lazy = this.f15542c;
        KProperty kProperty = f15540a[1];
        return (DeliveryViewModel) lazy.b();
    }

    public void f() {
        HashMap map = this.k;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        f();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/agent/databinding/FragmentDetailDeliveryBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class n extends Lambda implements Function0<hh> {
        n() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final hh a() {
            return hh.a(DetailDeliveryFragment.this.getLayoutInflater());
        }
    }

    public DetailDeliveryFragment() {
    }

    public final void a(boolean z) {
        this.f15543d = z;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getF15543d() {
        return this.f15543d;
    }

    public final void b(boolean z) {
        this.e = z;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getE() {
        return this.e;
    }

    public final void c(boolean z) {
        this.f = z;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getF() {
        return this.f;
    }

    public final void d(boolean z) {
        this.g = z;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getG() {
        return this.g;
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        h();
        hh hhVarG = g();
        kotlin.jvm.internal.j.a((Object) hhVarG, "binding");
        return hhVarG.a();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        if (a().b().a() == null && a().c().a() != null) {
            FrameLayout frameLayout = g().t;
            kotlin.jvm.internal.j.a((Object) frameLayout, "binding.loadingOverlay");
            frameLayout.setVisibility(0);
            a().A();
        }
        a().C();
        i();
        j();
    }

    private final void h() {
        if (a().c() != null) {
            FrameLayout frameLayout = g().t;
            kotlin.jvm.internal.j.a((Object) frameLayout, "binding.loadingOverlay");
            frameLayout.setVisibility(0);
            a().A();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f15544a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.fragment.app.e eVar) {
            super(0);
            this.f15544a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ai a() {
            androidx.fragment.app.f fVarRequireActivity = this.f15544a.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            ai viewModelStore = fVarRequireActivity.getViewModelStore();
            kotlin.jvm.internal.j.a((Object) viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<ah.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f15545a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(androidx.fragment.app.e eVar) {
            super(0);
            this.f15545a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ah.b a() {
            androidx.fragment.app.f fVarRequireActivity = this.f15545a.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            ah.b defaultViewModelProviderFactory = fVarRequireActivity.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.j.a((Object) defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            DetailDeliveryFragment.this.a(true);
            DeliveryViewModel deliveryViewModelA = DetailDeliveryFragment.this.a();
            String strA = DetailDeliveryFragment.this.a().c().a();
            if (strA == null) {
                strA = BuildConfig.FLAVOR;
            }
            deliveryViewModelA.e(strA);
        }
    }

    private final void i() {
        g().r.setOnClickListener(new d());
        g().f11530a.setOnClickListener(new e());
        g().f11533d.setOnClickListener(new f());
        g().G.setOnClickListener(new g());
        g().f11531b.setOnClickListener(new h());
        a().e().a(getViewLifecycleOwner(), new i());
        g().f11532c.setOnClickListener(new j());
        g().q.setOnClickListener(new k());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            DetailDeliveryFragment.this.a().z();
            DetailDeliveryFragment.this.requireActivity().finish();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            androidx.navigation.o oVarA = id.anteraja.maa.agent.view.ui.delivery.b.a();
            kotlin.jvm.internal.j.a((Object) oVarA, "DetailDeliveryFragmentDi…ragmentToSubmitDelivery()");
            hh hhVarG = DetailDeliveryFragment.this.g();
            kotlin.jvm.internal.j.a((Object) hhVarG, "binding");
            v.a(hhVarG.a()).a(oVarA);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            androidx.navigation.o oVarB = id.anteraja.maa.agent.view.ui.delivery.b.b();
            kotlin.jvm.internal.j.a((Object) oVarB, "DetailDeliveryFragmentDi…mentToExceptionDelivery()");
            hh hhVarG = DetailDeliveryFragment.this.g();
            kotlin.jvm.internal.j.a((Object) hhVarG, "binding");
            v.a(hhVarG.a()).a(oVarB);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class h implements View.OnClickListener {
        h() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            String receiverPhone;
            String waybillNo;
            boolean f15543d = DetailDeliveryFragment.this.getF15543d();
            String str = BuildConfig.FLAVOR;
            if (f15543d) {
                DetailDeliveryFragment detailDeliveryFragment = DetailDeliveryFragment.this;
                UmaxDlvDetails umaxDlvDetailsA = detailDeliveryFragment.a().b().a();
                if (umaxDlvDetailsA == null || (receiverPhone = umaxDlvDetailsA.getReceiverPhone()) == null) {
                    receiverPhone = BuildConfig.FLAVOR;
                }
                UmaxDlvDetails umaxDlvDetailsA2 = DetailDeliveryFragment.this.a().b().a();
                if (umaxDlvDetailsA2 != null && (waybillNo = umaxDlvDetailsA2.getWaybillNo()) != null) {
                    str = waybillNo;
                }
                detailDeliveryFragment.a(receiverPhone, str);
                return;
            }
            DetailDeliveryFragment.this.c(true);
            DeliveryViewModel deliveryViewModelA = DetailDeliveryFragment.this.a();
            String strA = DetailDeliveryFragment.this.a().c().a();
            if (strA != null) {
                str = strA;
            }
            deliveryViewModelA.e(str);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class i<T> implements x<Boolean> {
        i() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                LinearLayout linearLayout = DetailDeliveryFragment.this.g().f11531b;
                kotlin.jvm.internal.j.a((Object) linearLayout, "binding.btnContact");
                linearLayout.setClickable(false);
                TextView textView = DetailDeliveryFragment.this.g().E;
                kotlin.jvm.internal.j.a((Object) textView, "binding.tvContact");
                textView.setText((CharSequence) null);
                ProgressBar progressBar = DetailDeliveryFragment.this.g().s;
                kotlin.jvm.internal.j.a((Object) progressBar, "binding.loading");
                progressBar.setVisibility(0);
                ImageView imageView = DetailDeliveryFragment.this.g().p;
                kotlin.jvm.internal.j.a((Object) imageView, "binding.ivContact");
                imageView.setVisibility(8);
                return;
            }
            LinearLayout linearLayout2 = DetailDeliveryFragment.this.g().f11531b;
            kotlin.jvm.internal.j.a((Object) linearLayout2, "binding.btnContact");
            linearLayout2.setClickable(true);
            TextView textView2 = DetailDeliveryFragment.this.g().E;
            kotlin.jvm.internal.j.a((Object) textView2, "binding.tvContact");
            textView2.setText("Hubungi");
            ProgressBar progressBar2 = DetailDeliveryFragment.this.g().s;
            kotlin.jvm.internal.j.a((Object) progressBar2, "binding.loading");
            progressBar2.setVisibility(8);
            ImageView imageView2 = DetailDeliveryFragment.this.g().p;
            kotlin.jvm.internal.j.a((Object) imageView2, "binding.ivContact");
            imageView2.setVisibility(0);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class j implements View.OnClickListener {
        j() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            DetailDeliveryFragment detailDeliveryFragment = DetailDeliveryFragment.this;
            detailDeliveryFragment.a(detailDeliveryFragment.a().getW());
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class k implements View.OnClickListener {
        k() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            String receiverPhone;
            boolean f15543d = DetailDeliveryFragment.this.getF15543d();
            String str = BuildConfig.FLAVOR;
            if (f15543d) {
                DetailDeliveryFragment detailDeliveryFragment = DetailDeliveryFragment.this;
                UmaxDlvDetails umaxDlvDetailsA = detailDeliveryFragment.a().b().a();
                if (umaxDlvDetailsA != null && (receiverPhone = umaxDlvDetailsA.getReceiverPhone()) != null) {
                    str = receiverPhone;
                }
                detailDeliveryFragment.c("Telepon berhasil disalin ", str);
                return;
            }
            DetailDeliveryFragment.this.d(true);
            DeliveryViewModel deliveryViewModelA = DetailDeliveryFragment.this.a();
            String strA = DetailDeliveryFragment.this.a().c().a();
            if (strA != null) {
                str = strA;
            }
            deliveryViewModelA.e(str);
        }
    }

    private final void j() {
        a().f().a(getViewLifecycleOwner(), new l());
        a().b().a(getViewLifecycleOwner(), new m());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class l<T> implements x<String> {
        l() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            if (str != null) {
                androidx.fragment.app.f fVarRequireActivity = DetailDeliveryFragment.this.requireActivity();
                kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
                id.anteraja.maa.common.utils.m.a((Activity) fVarRequireActivity, true, Integer.valueOf(b.e.p), (CharSequence) str, "Coba lagi", "Tutup", false, (CustomDialogListener) DetailDeliveryFragment.this.j);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/UmaxDlvDetails;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class m<T> implements x<UmaxDlvDetails> {
        m() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(UmaxDlvDetails umaxDlvDetails) {
            if (DetailDeliveryFragment.this.getE()) {
                TextView textView = DetailDeliveryFragment.this.g().z;
                kotlin.jvm.internal.j.a((Object) textView, "binding.tvAwb");
                textView.setText(": " + StringUtils.f16651a.a(umaxDlvDetails.getWaybillNo()));
                TextView textView2 = DetailDeliveryFragment.this.g().B;
                kotlin.jvm.internal.j.a((Object) textView2, "binding.tvBooking");
                textView2.setText(": " + umaxDlvDetails.getBookingid());
                TextView textView3 = DetailDeliveryFragment.this.g().S;
                kotlin.jvm.internal.j.a((Object) textView3, "binding.tvService");
                textView3.setText(": " + umaxDlvDetails.getServiceCode());
                TextView textView4 = DetailDeliveryFragment.this.g().M;
                kotlin.jvm.internal.j.a((Object) textView4, "binding.tvRec");
                textView4.setText(": " + umaxDlvDetails.getReceiverName());
                TextView textView5 = DetailDeliveryFragment.this.g().K;
                kotlin.jvm.internal.j.a((Object) textView5, "binding.tvPhone");
                textView5.setText(": " + umaxDlvDetails.getReceiverPhone());
                TextView textView6 = DetailDeliveryFragment.this.g().y;
                kotlin.jvm.internal.j.a((Object) textView6, "binding.tvAddress");
                textView6.setText(BuildConfig.FLAVOR + umaxDlvDetails.getAddress());
                TextView textView7 = DetailDeliveryFragment.this.g().H;
                kotlin.jvm.internal.j.a((Object) textView7, "binding.tvHub");
                textView7.setText(": " + umaxDlvDetails.getHub());
                TextView textView8 = DetailDeliveryFragment.this.g().P;
                kotlin.jvm.internal.j.a((Object) textView8, "binding.tvSender");
                textView8.setText(": " + umaxDlvDetails.getShipperName());
                TextView textView9 = DetailDeliveryFragment.this.g().U;
                kotlin.jvm.internal.j.a((Object) textView9, "binding.tvWeight");
                textView9.setText(": " + umaxDlvDetails.getWeight() + " kg");
                ImageView imageView = DetailDeliveryFragment.this.g().r;
                kotlin.jvm.internal.j.a((Object) imageView, "binding.ivVisibility");
                imageView.setVisibility(0);
                DetailDeliveryFragment.this.b(false);
            } else if (DetailDeliveryFragment.this.getF15543d()) {
                TextView textView10 = DetailDeliveryFragment.this.g().z;
                kotlin.jvm.internal.j.a((Object) textView10, "binding.tvAwb");
                textView10.setText(": " + StringUtils.f16651a.a(umaxDlvDetails.getWaybillNo()));
                TextView textView11 = DetailDeliveryFragment.this.g().B;
                kotlin.jvm.internal.j.a((Object) textView11, "binding.tvBooking");
                textView11.setText(": " + umaxDlvDetails.getBookingid());
                TextView textView12 = DetailDeliveryFragment.this.g().S;
                kotlin.jvm.internal.j.a((Object) textView12, "binding.tvService");
                textView12.setText(": " + umaxDlvDetails.getServiceCode());
                TextView textView13 = DetailDeliveryFragment.this.g().M;
                kotlin.jvm.internal.j.a((Object) textView13, "binding.tvRec");
                textView13.setText(": " + umaxDlvDetails.getReceiverName());
                TextView textView14 = DetailDeliveryFragment.this.g().K;
                kotlin.jvm.internal.j.a((Object) textView14, "binding.tvPhone");
                textView14.setText(": " + umaxDlvDetails.getReceiverPhone());
                TextView textView15 = DetailDeliveryFragment.this.g().y;
                kotlin.jvm.internal.j.a((Object) textView15, "binding.tvAddress");
                textView15.setText(BuildConfig.FLAVOR + umaxDlvDetails.getAddress());
                TextView textView16 = DetailDeliveryFragment.this.g().H;
                kotlin.jvm.internal.j.a((Object) textView16, "binding.tvHub");
                textView16.setText(": " + umaxDlvDetails.getHub());
                TextView textView17 = DetailDeliveryFragment.this.g().P;
                kotlin.jvm.internal.j.a((Object) textView17, "binding.tvSender");
                textView17.setText(": " + umaxDlvDetails.getShipperName());
                TextView textView18 = DetailDeliveryFragment.this.g().U;
                kotlin.jvm.internal.j.a((Object) textView18, "binding.tvWeight");
                textView18.setText(": " + umaxDlvDetails.getWeight() + " kg");
                ImageView imageView2 = DetailDeliveryFragment.this.g().r;
                kotlin.jvm.internal.j.a((Object) imageView2, "binding.ivVisibility");
                imageView2.setVisibility(8);
            } else {
                ImageView imageView3 = DetailDeliveryFragment.this.g().r;
                kotlin.jvm.internal.j.a((Object) imageView3, "binding.ivVisibility");
                imageView3.setVisibility(0);
            }
            FrameLayout frameLayout = DetailDeliveryFragment.this.g().t;
            kotlin.jvm.internal.j.a((Object) frameLayout, "binding.loadingOverlay");
            frameLayout.setVisibility(8);
            if (DetailDeliveryFragment.this.getF()) {
                DetailDeliveryFragment.this.c(false);
                DetailDeliveryFragment.this.a(umaxDlvDetails.getReceiverPhone(), umaxDlvDetails.getWaybillNo());
            } else if (DetailDeliveryFragment.this.getG()) {
                DetailDeliveryFragment.this.d(false);
                DetailDeliveryFragment.this.c("Telepon berhasil disalin ", umaxDlvDetails.getReceiverPhone());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(GeolocInfo geolocInfo) {
        String str;
        String address;
        String address2;
        String str2 = BuildConfig.FLAVOR;
        if (geolocInfo == null) {
            str = "Tidak dapat membuka Google Maps";
            UmaxDlvDetails umaxDlvDetailsA = a().b().a();
            if (umaxDlvDetailsA == null || (address2 = umaxDlvDetailsA.getAddress()) == null) {
                address2 = BuildConfig.FLAVOR;
            }
            b("Tidak dapat membuka Google Maps", address2);
        } else {
            str = BuildConfig.FLAVOR;
        }
        if (geolocInfo != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(geolocInfo.getLatitude());
            sb.append(',');
            sb.append(geolocInfo.getLongitude());
            String string = sb.toString();
            String str3 = string;
            if (!(str3 == null || kotlin.text.n.a((CharSequence) str3)) && b(string)) {
                Toast.makeText(getContext(), "Membuka Google Maps...", 0).show();
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("geo:" + string + "?q=" + string));
                intent.setPackage("com.google.android.apps.maps");
                try {
                    startActivity(intent);
                } catch (PackageManager.NameNotFoundException unused) {
                    str = "Google Maps belum terinstall di perangkat ini.";
                } catch (Exception unused2) {
                    str = "Gagal membuka Google Maps.";
                }
                if (str.length() > 0) {
                    UmaxDlvDetails umaxDlvDetailsA2 = a().b().a();
                    if (umaxDlvDetailsA2 != null && (address = umaxDlvDetailsA2.getAddress()) != null) {
                        str2 = address;
                    }
                    b(str, str2);
                }
            }
        }
    }

    private final boolean b(String str) {
        try {
            List listB = kotlin.text.n.b((CharSequence) str, new String[]{","}, false, 0, 6, (Object) null);
            if (listB.size() != 2) {
                return false;
            }
            double d2 = Double.parseDouble((String) listB.get(0));
            double d3 = Double.parseDouble((String) listB.get(1));
            return d2 >= -90.0d && d2 <= 90.0d && d3 >= -180.0d && d3 <= 180.0d;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, String str2) {
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        id.anteraja.maa.common.utils.m.a((Activity) fVarRequireActivity, (CharSequence) "Hubungi Penerima?", "Call", "Whatsapp", "Batal", true, str, str2, (CustomDialogContactListener) this.i);
    }

    private final void b(String str, String str2) {
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        id.anteraja.maa.common.utils.m.a((Activity) fVarRequireActivity, true, (CharSequence) str, (CharSequence) "Alamat:", (CharSequence) str2, "Copy Alamat", "Tutup", true, (CustomDialogScanListener) this.h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(String str, String str2) {
        Context context = getContext();
        Object systemService = context != null ? context.getSystemService("clipboard") : null;
        if (systemService == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.content.ClipboardManager");
        }
        ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("copied_text", str2));
        UiHelper uiHelper = UiHelper.f16652a;
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        CoordinatorLayout coordinatorLayout = g().j;
        kotlin.jvm.internal.j.a((Object) coordinatorLayout, "binding.clToast");
        uiHelper.a(fVarRequireActivity, coordinatorLayout, str + str2);
    }

    public final void a(String str) {
        kotlin.jvm.internal.j.c(str, "phoneNumber");
        Pair<Boolean, String> pairL = StringUtils.f16651a.l(str);
        if (pairL.a().booleanValue()) {
            Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + Uri.encode(pairL.b())));
            Context contextRequireContext = requireContext();
            kotlin.jvm.internal.j.a((Object) contextRequireContext, "requireContext()");
            if (intent.resolveActivity(contextRequireContext.getPackageManager()) != null) {
                startActivity(intent);
                return;
            } else {
                Toast.makeText(requireContext(), "No dialer app found", 0).show();
                return;
            }
        }
        UiHelper uiHelper = UiHelper.f16652a;
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        androidx.fragment.app.f fVar = fVarRequireActivity;
        CoordinatorLayout coordinatorLayout = g().j;
        kotlin.jvm.internal.j.a((Object) coordinatorLayout, "binding.clToast");
        CoordinatorLayout coordinatorLayout2 = coordinatorLayout;
        String strB = pairL.b();
        if (strB == null) {
            strB = BuildConfig.FLAVOR;
        }
        uiHelper.b(fVar, coordinatorLayout2, strB);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d(String str, String str2) {
        StringUtils stringUtils = StringUtils.f16651a;
        String str3 = BuildConfig.FLAVOR;
        Pair<Boolean, String> pairK = stringUtils.k(str != null ? str : BuildConfig.FLAVOR);
        if (pairK.a().booleanValue()) {
            String strA = kotlin.text.n.a("\nHalo, saya kurir Anteraja,\nSaya akan mengirimkan paket Anda dengan detail AWB: " + str2 + "\n\nMohon konfirmasi ketersediaan Anda untuk menerima paket.\nTerima kasih.\n");
            try {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse("https://wa.me/" + pairK.b() + "?text=" + URLEncoder.encode(strA, "UTF-8")));
                intent.setPackage("com.whatsapp");
                Context contextRequireContext = requireContext();
                kotlin.jvm.internal.j.a((Object) contextRequireContext, "requireContext()");
                if (intent.resolveActivity(contextRequireContext.getPackageManager()) != null) {
                    startActivity(intent);
                } else {
                    UiHelper uiHelper = UiHelper.f16652a;
                    androidx.fragment.app.f fVarRequireActivity = requireActivity();
                    kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
                    CoordinatorLayout coordinatorLayout = g().j;
                    kotlin.jvm.internal.j.a((Object) coordinatorLayout, "binding.clToast");
                    uiHelper.b(fVarRequireActivity, coordinatorLayout, "Gagal membuka WhatsApp");
                }
                return;
            } catch (Exception e2) {
                com.google.firebase.crashlytics.c cVarA = com.google.firebase.crashlytics.c.a();
                kotlin.jvm.internal.j.a((Object) cVarA, "FirebaseCrashlytics.getInstance()");
                cVarA.a("WhatsApp send failed | type: " + e2.getClass().getSimpleName() + ", message: " + e2.getMessage());
                cVarA.a("exception_type", e2.getClass().getSimpleName());
                if (str == null) {
                    str = "null";
                }
                cVarA.a("phone_number", str);
                cVarA.a("awb", str2);
                String message = e2.getMessage();
                cVarA.a("exception_message", message != null ? message : "null");
                Throwable cause = e2.getCause();
                if (cause != null) {
                    cVarA.a("cause", cause.toString());
                }
                cVarA.a(new c("Failed to send WhatsApp message: " + e2.getMessage()));
                d.a.a.a("Crashlytics").b("Exception recorded successfully", new Object[0]);
                UiHelper uiHelper2 = UiHelper.f16652a;
                androidx.fragment.app.f fVarRequireActivity2 = requireActivity();
                kotlin.jvm.internal.j.a((Object) fVarRequireActivity2, "requireActivity()");
                CoordinatorLayout coordinatorLayout2 = g().j;
                kotlin.jvm.internal.j.a((Object) coordinatorLayout2, "binding.clToast");
                uiHelper2.b(fVarRequireActivity2, coordinatorLayout2, "Gagal membuka WhatsApp - Exception");
                return;
            }
        }
        UiHelper uiHelper3 = UiHelper.f16652a;
        androidx.fragment.app.f fVarRequireActivity3 = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity3, "requireActivity()");
        androidx.fragment.app.f fVar = fVarRequireActivity3;
        CoordinatorLayout coordinatorLayout3 = g().j;
        kotlin.jvm.internal.j.a((Object) coordinatorLayout3, "binding.clToast");
        CoordinatorLayout coordinatorLayout4 = coordinatorLayout3;
        String strB = pairK.b();
        if (strB != null) {
            str3 = strB;
        }
        uiHelper3.b(fVar, coordinatorLayout4, str3);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/delivery/DetailDeliveryFragment$failedMapsDialogListener$1", "Lid/anteraja/maa/common/utils/CustomDialogScanListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class q implements CustomDialogScanListener {
        q() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogScanListener
        public void a(Button button) {
            String address;
            kotlin.jvm.internal.j.c(button, "button");
            if (button == Button.YES) {
                DetailDeliveryFragment detailDeliveryFragment = DetailDeliveryFragment.this;
                UmaxDlvDetails umaxDlvDetailsA = detailDeliveryFragment.a().b().a();
                if (umaxDlvDetailsA == null || (address = umaxDlvDetailsA.getAddress()) == null) {
                    address = BuildConfig.FLAVOR;
                }
                detailDeliveryFragment.c("Alamat berhasil disalin: ", address);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\t"}, d2 = {"id/anteraja/maa/agent/view/ui/delivery/DetailDeliveryFragment$confirmContactDialogListener$1", "Lid/anteraja/maa/common/utils/CustomDialogContactListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "phone", BuildConfig.FLAVOR, "waybill", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class o implements CustomDialogContactListener {
        o() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogContactListener
        public void a(Button button, String str, String str2) {
            kotlin.jvm.internal.j.c(button, "button");
            kotlin.jvm.internal.j.c(str, "phone");
            kotlin.jvm.internal.j.c(str2, "waybill");
            int i = id.anteraja.maa.agent.view.ui.delivery.a.$EnumSwitchMapping$0[button.ordinal()];
            if (i == 1) {
                DetailDeliveryFragment.this.a(str);
            } else {
                if (i != 2) {
                    return;
                }
                DetailDeliveryFragment.this.d(str, str2);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/delivery/DetailDeliveryFragment$dialogListener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class p implements CustomDialogListener {
        p() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (button == Button.YES) {
                UmaxDlvDetails umaxDlvDetailsA = DetailDeliveryFragment.this.a().b().a();
                String waybillNo = umaxDlvDetailsA != null ? umaxDlvDetailsA.getWaybillNo() : null;
                String str = waybillNo;
                if (str == null || str.length() == 0) {
                    DetailDeliveryFragment.this.a().A();
                    return;
                } else {
                    DetailDeliveryFragment.this.a().e(waybillNo);
                    return;
                }
            }
            DetailDeliveryFragment.this.requireActivity().finish();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"Lid/anteraja/maa/agent/view/ui/delivery/DetailDeliveryFragment$WhatsAppSendException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", BuildConfig.FLAVOR, "(Ljava/lang/String;)V", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class c extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str) {
            super(str);
            kotlin.jvm.internal.j.c(str, "message");
        }
    }
}
