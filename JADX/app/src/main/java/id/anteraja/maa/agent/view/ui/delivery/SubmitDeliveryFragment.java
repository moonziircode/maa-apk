package id.anteraja.maa.agent.view.ui.delivery;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.fragment.app.ae;
import androidx.lifecycle.ah;
import androidx.lifecycle.ai;
import androidx.lifecycle.x;
import androidx.navigation.v;
import com.karumi.dexter.BuildConfig;
import com.karumi.dexter.R;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.lh;
import id.anteraja.maa.agent.model.response.UmaxDlvDetails;
import id.anteraja.maa.agent.view.ui.delivery.e;
import id.anteraja.maa.agent.viewmodel.DeliveryViewModel;
import id.anteraja.maa.common.utils.Button;
import id.anteraja.maa.common.utils.CustomDialogListener;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontEditText;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.io.File;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0003\f\u0011\u0014\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001b\u001a\u00020\u001cH\u0003J\b\u0010\u001d\u001a\u00020\u001cH\u0002J\b\u0010\u001e\u001a\u00020\u001cH\u0002J\b\u0010\u001f\u001a\u00020 H\u0002J\u0010\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u0004H\u0002J\b\u0010#\u001a\u00020\u001cH\u0002J\b\u0010$\u001a\u00020 H\u0002J&\u0010%\u001a\u0004\u0018\u00010&2\u0006\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*2\b\u0010+\u001a\u0004\u0018\u00010,H\u0016J\u001a\u0010-\u001a\u00020\u001c2\u0006\u0010.\u001a\u00020&2\b\u0010+\u001a\u0004\u0018\u00010,H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u0010\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0012R\u0010\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0015R\u001b\u0010\u0016\u001a\u00020\u00178FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\n\u001a\u0004\b\u0018\u0010\u0019¨\u0006/"}, d2 = {"Lid/anteraja/maa/agent/view/ui/delivery/SubmitDeliveryFragment;", "Landroidx/fragment/app/Fragment;", "()V", "LOCATION_PERMISSION_REQUEST_CODE", BuildConfig.FLAVOR, "binding", "Lid/anteraja/maa/agent/databinding/FragmentSubmitDeliveryBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentSubmitDeliveryBinding;", "binding$delegate", "Lkotlin/Lazy;", "dialogListener", "id/anteraja/maa/agent/view/ui/delivery/SubmitDeliveryFragment$dialogListener$1", "Lid/anteraja/maa/agent/view/ui/delivery/SubmitDeliveryFragment$dialogListener$1;", "fusedLocationClient", "Lcom/google/android/gms/location/FusedLocationProviderClient;", "recNameWatcher", "id/anteraja/maa/agent/view/ui/delivery/SubmitDeliveryFragment$recNameWatcher$1", "Lid/anteraja/maa/agent/view/ui/delivery/SubmitDeliveryFragment$recNameWatcher$1;", "recTypeWatcher", "id/anteraja/maa/agent/view/ui/delivery/SubmitDeliveryFragment$recTypeWatcher$1", "Lid/anteraja/maa/agent/view/ui/delivery/SubmitDeliveryFragment$recTypeWatcher$1;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/DeliveryViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/DeliveryViewModel;", "viewModel$delegate", "ambilLokasiSekali", BuildConfig.FLAVOR, "bindViewEvent", "bindViewModel", "checkPermission", BuildConfig.FLAVOR, "dpToPx", "dp", "initView", "isFormValid", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class SubmitDeliveryFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f15631a = {kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(SubmitDeliveryFragment.class), "binding", "getBinding()Lid/anteraja/maa/agent/databinding/FragmentSubmitDeliveryBinding;")), kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(SubmitDeliveryFragment.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/DeliveryViewModel;"))};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.gms.location.b f15634d;
    private HashMap i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lazy f15632b = kotlin.i.a(new r());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f15633c = ae.a(this, kotlin.jvm.internal.t.b(DeliveryViewModel.class), new a(this), new b(this));
    private final int e = R.styleable.AppCompatTheme_textAppearanceListItem;
    private final t f = new t();
    private final u g = new u();
    private final s h = new s();

    /* JADX INFO: Access modifiers changed from: private */
    public final lh c() {
        Lazy lazy = this.f15632b;
        KProperty kProperty = f15631a[0];
        return (lh) lazy.b();
    }

    public final DeliveryViewModel a() {
        Lazy lazy = this.f15633c;
        KProperty kProperty = f15631a[1];
        return (DeliveryViewModel) lazy.b();
    }

    public void b() {
        HashMap map = this.i;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        b();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/agent/databinding/FragmentSubmitDeliveryBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class r extends Lambda implements Function0<lh> {
        r() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final lh a() {
            return lh.a(SubmitDeliveryFragment.this.getLayoutInflater());
        }
    }

    public SubmitDeliveryFragment() {
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        com.google.android.gms.location.b bVarA = com.google.android.gms.location.f.a(requireContext());
        kotlin.jvm.internal.j.a((Object) bVarA, "LocationServices.getFuse…rClient(requireContext())");
        this.f15634d = bVarA;
        a().y();
        a().C();
        d();
        e();
        f();
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        lh lhVarC = c();
        kotlin.jvm.internal.j.a((Object) lhVarC, "binding");
        return lhVarC.a();
    }

    private final void d() {
        String bookingid;
        String waybillNo;
        FontTextView fontTextView = c().q;
        kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvAwb");
        UmaxDlvDetails umaxDlvDetailsA = a().b().a();
        fontTextView.setText((umaxDlvDetailsA == null || (waybillNo = umaxDlvDetailsA.getWaybillNo()) == null) ? "-" : waybillNo);
        FontTextView fontTextView2 = c().s;
        kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.tvBookingId");
        UmaxDlvDetails umaxDlvDetailsA2 = a().b().a();
        fontTextView2.setText((umaxDlvDetailsA2 == null || (bookingid = umaxDlvDetailsA2.getBookingid()) == null) ? "-" : bookingid);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            androidx.navigation.fragment.b.a(SubmitDeliveryFragment.this).d();
        }
    }

    private final void e() {
        c().f11835a.setOnClickListener(new c());
        c().h.setOnClickListener(new d());
        c().l.setOnClickListener(new e());
        c().k.setOnClickListener(new f());
        c().f11838d.setOnClickListener(new g());
        c().f11836b.setOnClickListener(new h());
        c().f11837c.setOnClickListener(new i());
        c().g.addTextChangedListener(this.f);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            androidx.navigation.o oVarA = id.anteraja.maa.agent.view.ui.delivery.e.a();
            kotlin.jvm.internal.j.a((Object) oVarA, "SubmitDeliveryFragmentDi…entToBsdRecTypeSelector()");
            lh lhVarC = SubmitDeliveryFragment.this.c();
            kotlin.jvm.internal.j.a((Object) lhVarC, "binding");
            v.a(lhVarC.a()).a(oVarA);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f15635a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.fragment.app.e eVar) {
            super(0);
            this.f15635a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ai a() {
            androidx.fragment.app.f fVarRequireActivity = this.f15635a.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            ai viewModelStore = fVarRequireActivity.getViewModelStore();
            kotlin.jvm.internal.j.a((Object) viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<ah.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f15636a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(androidx.fragment.app.e eVar) {
            super(0);
            this.f15636a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ah.b a() {
            androidx.fragment.app.f fVarRequireActivity = this.f15636a.requireActivity();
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
            SubmitDeliveryFragment.this.a().l().b((Boolean) null);
            e.a aVarA = id.anteraja.maa.agent.view.ui.delivery.e.a(R.styleable.AppCompatTheme_textAppearanceListItemSmall);
            kotlin.jvm.internal.j.a((Object) aVarA, "SubmitDeliveryFragmentDi…ragmentToPicDelivery(103)");
            lh lhVarC = SubmitDeliveryFragment.this.c();
            kotlin.jvm.internal.j.a((Object) lhVarC, "binding");
            v.a(lhVarC.a()).a(aVarA);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            SubmitDeliveryFragment.this.a().l().b((Boolean) null);
            androidx.navigation.o oVarB = id.anteraja.maa.agent.view.ui.delivery.e.b();
            kotlin.jvm.internal.j.a((Object) oVarB, "SubmitDeliveryFragmentDi…mentToSignatureDelivery()");
            lh lhVarC = SubmitDeliveryFragment.this.c();
            kotlin.jvm.internal.j.a((Object) lhVarC, "binding");
            v.a(lhVarC.a()).a(oVarB);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (SubmitDeliveryFragment.this.g()) {
                DeliveryViewModel deliveryViewModelA = SubmitDeliveryFragment.this.a();
                FontEditText fontEditText = SubmitDeliveryFragment.this.c().g;
                kotlin.jvm.internal.j.a((Object) fontEditText, "binding.etName");
                deliveryViewModelA.a(String.valueOf(fontEditText.getText()));
                DeliveryViewModel deliveryViewModelA2 = SubmitDeliveryFragment.this.a();
                FontTextView fontTextView = SubmitDeliveryFragment.this.c().q;
                kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvAwb");
                deliveryViewModelA2.d(fontTextView.getText().toString());
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class h implements View.OnClickListener {
        h() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            SubmitDeliveryFragment.this.a().u();
            ImageView imageView = SubmitDeliveryFragment.this.c().f11836b;
            kotlin.jvm.internal.j.a((Object) imageView, "binding.btnClearPic");
            imageView.setVisibility(8);
            SubmitDeliveryFragment.this.c().l.setImageResource(b.i.f11212b);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class i implements View.OnClickListener {
        i() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            SubmitDeliveryFragment.this.a().v();
            ImageView imageView = SubmitDeliveryFragment.this.c().f11837c;
            kotlin.jvm.internal.j.a((Object) imageView, "binding.btnClearSign");
            imageView.setVisibility(8);
            SubmitDeliveryFragment.this.c().k.setImageResource(b.i.f11211a);
        }
    }

    private final void f() {
        a().f().a(getViewLifecycleOwner(), new j());
        a().b().a(getViewLifecycleOwner(), new k());
        a().m().a(getViewLifecycleOwner(), new l());
        a().g().a(getViewLifecycleOwner(), new m());
        a().e().a(getViewLifecycleOwner(), new n());
        a().h().a(getViewLifecycleOwner(), new o());
        a().i().a(getViewLifecycleOwner(), new p());
        a().j().a(getViewLifecycleOwner(), new q());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class j<T> implements x<String> {
        j() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            if (str != null) {
                androidx.fragment.app.f fVarRequireActivity = SubmitDeliveryFragment.this.requireActivity();
                kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
                id.anteraja.maa.common.utils.m.a((Activity) fVarRequireActivity, true, Integer.valueOf(b.e.p), (CharSequence) str, "Coba lagi", "Tutup", false, (CustomDialogListener) SubmitDeliveryFragment.this.h);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/UmaxDlvDetails;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class k<T> implements x<UmaxDlvDetails> {
        k() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(UmaxDlvDetails umaxDlvDetails) {
            if (umaxDlvDetails != null) {
                FontTextView fontTextView = SubmitDeliveryFragment.this.c().q;
                kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvAwb");
                fontTextView.setText(umaxDlvDetails.getWaybillNo());
                FontTextView fontTextView2 = SubmitDeliveryFragment.this.c().s;
                kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.tvBookingId");
                fontTextView2.setText(umaxDlvDetails.getBookingid());
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class l<T> implements x<Boolean> {
        l() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            if (kotlin.jvm.internal.j.a((Object) bool, (Object) true)) {
                androidx.navigation.o oVarC = id.anteraja.maa.agent.view.ui.delivery.e.c();
                kotlin.jvm.internal.j.a((Object) oVarC, "SubmitDeliveryFragmentDi…FragmentToStateDelivery()");
                androidx.navigation.fragment.b.a(SubmitDeliveryFragment.this).a(oVarC);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class m<T> implements x<String> {
        m() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            if (str != null) {
                androidx.fragment.app.f fVarRequireActivity = SubmitDeliveryFragment.this.requireActivity();
                kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
                id.anteraja.maa.common.utils.m.a((Activity) fVarRequireActivity, true, Integer.valueOf(b.e.p), (CharSequence) str, "Coba lagi", "Tutup", false, (CustomDialogListener) SubmitDeliveryFragment.this.h);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class n<T> implements x<Boolean> {
        n() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                FontButton fontButton = SubmitDeliveryFragment.this.c().f11838d;
                kotlin.jvm.internal.j.a((Object) fontButton, "binding.btnConfirm");
                fontButton.setEnabled(false);
                FontButton fontButton2 = SubmitDeliveryFragment.this.c().f11838d;
                kotlin.jvm.internal.j.a((Object) fontButton2, "binding.btnConfirm");
                fontButton2.setText((CharSequence) null);
                ProgressBar progressBar = SubmitDeliveryFragment.this.c().m;
                kotlin.jvm.internal.j.a((Object) progressBar, "binding.loading");
                progressBar.setVisibility(0);
                return;
            }
            FontButton fontButton3 = SubmitDeliveryFragment.this.c().f11838d;
            kotlin.jvm.internal.j.a((Object) fontButton3, "binding.btnConfirm");
            fontButton3.setEnabled(SubmitDeliveryFragment.this.g());
            FontButton fontButton4 = SubmitDeliveryFragment.this.c().f11838d;
            kotlin.jvm.internal.j.a((Object) fontButton4, "binding.btnConfirm");
            fontButton4.setText("Konfirmasi Paket");
            ProgressBar progressBar2 = SubmitDeliveryFragment.this.c().m;
            kotlin.jvm.internal.j.a((Object) progressBar2, "binding.loading");
            progressBar2.setVisibility(8);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class o<T> implements x<String> {
        o() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            SubmitDeliveryFragment.this.c().h.setText(str);
            FontButton fontButton = SubmitDeliveryFragment.this.c().f11838d;
            kotlin.jvm.internal.j.a((Object) fontButton, "binding.btnConfirm");
            fontButton.setEnabled(SubmitDeliveryFragment.this.g());
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/io/File;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class p<T> implements x<File> {
        p() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(File file) {
            if (file != null) {
                com.bumptech.glide.b.a(SubmitDeliveryFragment.this.requireActivity()).a(file).a(0.25f).f().a(SubmitDeliveryFragment.this.a(80), SubmitDeliveryFragment.this.a(80)).a(SubmitDeliveryFragment.this.c().k);
            }
            ImageView imageView = SubmitDeliveryFragment.this.c().f11837c;
            kotlin.jvm.internal.j.a((Object) imageView, "binding.btnClearSign");
            imageView.setVisibility(0);
            FontButton fontButton = SubmitDeliveryFragment.this.c().f11838d;
            kotlin.jvm.internal.j.a((Object) fontButton, "binding.btnConfirm");
            fontButton.setEnabled(SubmitDeliveryFragment.this.g());
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/io/File;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class q<T> implements x<File> {
        q() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(File file) {
            if (file != null) {
                com.bumptech.glide.b.a(SubmitDeliveryFragment.this.requireActivity()).a(file).a(0.25f).j().a(SubmitDeliveryFragment.this.a(80), SubmitDeliveryFragment.this.a(80)).a(SubmitDeliveryFragment.this.c().l);
            }
            ImageView imageView = SubmitDeliveryFragment.this.c().f11836b;
            kotlin.jvm.internal.j.a((Object) imageView, "binding.btnClearPic");
            imageView.setVisibility(0);
            FontButton fontButton = SubmitDeliveryFragment.this.c().f11838d;
            kotlin.jvm.internal.j.a((Object) fontButton, "binding.btnConfirm");
            fontButton.setEnabled(SubmitDeliveryFragment.this.g());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int a(int i2) {
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        Resources resources = fVarRequireActivity.getResources();
        kotlin.jvm.internal.j.a((Object) resources, "requireActivity().resources");
        return (int) TypedValue.applyDimension(1, i2, resources.getDisplayMetrics());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J*\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J*\u0010\f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000e"}, d2 = {"id/anteraja/maa/agent/view/ui/delivery/SubmitDeliveryFragment$recNameWatcher$1", "Landroid/text/TextWatcher;", "afterTextChanged", BuildConfig.FLAVOR, "s", "Landroid/text/Editable;", "beforeTextChanged", BuildConfig.FLAVOR, "start", BuildConfig.FLAVOR, "count", "after", "onTextChanged", "before", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class t implements TextWatcher {
        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        t() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            if (count == 0) {
                FontButton fontButton = SubmitDeliveryFragment.this.c().f11838d;
                kotlin.jvm.internal.j.a((Object) fontButton, "binding.btnConfirm");
                fontButton.setEnabled(SubmitDeliveryFragment.this.g());
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J*\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J*\u0010\f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000e"}, d2 = {"id/anteraja/maa/agent/view/ui/delivery/SubmitDeliveryFragment$recTypeWatcher$1", "Landroid/text/TextWatcher;", "afterTextChanged", BuildConfig.FLAVOR, "s", "Landroid/text/Editable;", "beforeTextChanged", BuildConfig.FLAVOR, "start", BuildConfig.FLAVOR, "count", "after", "onTextChanged", "before", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class u implements TextWatcher {
        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        u() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            if (count == 0) {
                FontButton fontButton = SubmitDeliveryFragment.this.c().f11838d;
                kotlin.jvm.internal.j.a((Object) fontButton, "binding.btnConfirm");
                fontButton.setEnabled(SubmitDeliveryFragment.this.g());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean g() {
        FontEditText fontEditText = c().g;
        kotlin.jvm.internal.j.a((Object) fontEditText, "binding.etName");
        Editable text = fontEditText.getText();
        if (text == null || text.length() == 0) {
            return false;
        }
        FontEditText fontEditText2 = c().h;
        kotlin.jvm.internal.j.a((Object) fontEditText2, "binding.etRecType");
        Editable text2 = fontEditText2.getText();
        return ((text2 == null || text2.length() == 0) || a().j().a() == null || a().i().a() == null) ? false : true;
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/delivery/SubmitDeliveryFragment$dialogListener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class s implements CustomDialogListener {
        s() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (button == Button.NO) {
                SubmitDeliveryFragment.this.requireActivity().finish();
            }
            SubmitDeliveryFragment.this.a().f().b((String) null);
        }
    }
}
