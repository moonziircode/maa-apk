package id.anteraja.maa.agent.view.ui.createordernew;

import android.app.Activity;
import android.content.DialogInterface;
import android.location.Location;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.c;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.ae;
import androidx.lifecycle.ah;
import androidx.lifecycle.ai;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import com.karumi.dexter.R;
import id.anteraja.maa.agent.app.MaaAgentLib;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.jw;
import id.anteraja.maa.agent.model.LocationCache;
import id.anteraja.maa.agent.model.MaaDropoffItem;
import id.anteraja.maa.agent.model.MaaTariff;
import id.anteraja.maa.agent.model.MaaTask;
import id.anteraja.maa.agent.model.RecipientOrderDetail;
import id.anteraja.maa.agent.model.SenderRecipient;
import id.anteraja.maa.agent.model.response.PlatformInfo;
import id.anteraja.maa.agent.view.adapter.RecipientRecycleViewAdapter;
import id.anteraja.maa.agent.view.ui.createordernew.k;
import id.anteraja.maa.agent.viewmodel.CreateOrderViewModel;
import id.anteraja.maa.common.utils.Button;
import id.anteraja.maa.common.utils.CustomDialogListener;
import id.anteraja.maa.common.utils.StringUtils;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0007*\u0002\u0014\u0019\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\"\u001a\u00020#H\u0003J\b\u0010$\u001a\u00020#H\u0002J\b\u0010%\u001a\u00020#H\u0002J\b\u0010&\u001a\u00020'H\u0002J\u0010\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020\u0004H\u0002J\u0010\u0010*\u001a\u00020'2\u0006\u0010)\u001a\u00020\u0004H\u0002J\u0010\u0010+\u001a\u00020'2\u0006\u0010)\u001a\u00020\u0004H\u0002J\b\u0010,\u001a\u00020'H\u0002J\u0010\u0010-\u001a\u00020'2\u0006\u0010)\u001a\u00020\u0004H\u0002J&\u0010.\u001a\u0004\u0018\u00010/2\u0006\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u0001032\b\u00104\u001a\u0004\u0018\u000105H\u0016J-\u00106\u001a\u00020#2\u0006\u00107\u001a\u00020\u00042\u000e\u00108\u001a\n\u0012\u0006\b\u0001\u0012\u00020:092\u0006\u0010;\u001a\u00020<H\u0016¢\u0006\u0002\u0010=J\u001a\u0010>\u001a\u00020#2\u0006\u0010?\u001a\u00020/2\b\u00104\u001a\u0004\u0018\u000105H\u0016J\b\u0010@\u001a\u00020#H\u0002J\u0010\u0010A\u001a\u00020#2\u0006\u0010B\u001a\u00020/H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001aR\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001d\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u0010\u001a\u0004\b\u001f\u0010 ¨\u0006C"}, d2 = {"Lid/anteraja/maa/agent/view/ui/createordernew/OrderDetailsFragment;", "Landroidx/fragment/app/Fragment;", "()V", "LOCATION_PERMISSION_REQUEST_CODE", BuildConfig.FLAVOR, "adapterList", "Lid/anteraja/maa/agent/view/adapter/RecipientRecycleViewAdapter;", "getAdapterList", "()Lid/anteraja/maa/agent/view/adapter/RecipientRecycleViewAdapter;", "setAdapterList", "(Lid/anteraja/maa/agent/view/adapter/RecipientRecycleViewAdapter;)V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentOrderDetailsBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentOrderDetailsBinding;", "binding$delegate", "Lkotlin/Lazy;", "emptyRecipient", "Lid/anteraja/maa/agent/model/RecipientOrderDetail;", "exitListener", "id/anteraja/maa/agent/view/ui/createordernew/OrderDetailsFragment$exitListener$1", "Lid/anteraja/maa/agent/view/ui/createordernew/OrderDetailsFragment$exitListener$1;", "fusedLocationClient", "Lcom/google/android/gms/location/FusedLocationProviderClient;", "orderListener", "id/anteraja/maa/agent/view/ui/createordernew/OrderDetailsFragment$orderListener$1", "Lid/anteraja/maa/agent/view/ui/createordernew/OrderDetailsFragment$orderListener$1;", "popupTotalWeight", "Landroid/widget/PopupWindow;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/CreateOrderViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/CreateOrderViewModel;", "viewModel$delegate", "ambilLokasiSekali", BuildConfig.FLAVOR, "bindViewEvent", "bindViewModel", "checkPermission", BuildConfig.FLAVOR, "isItemEnable", "position", "isRecipientEnable", "isRecipientValid", "isSenderEnable", "isServiceEnable", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onRequestPermissionsResult", "requestCode", "permissions", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "grantResults", BuildConfig.FLAVOR, "(I[Ljava/lang/String;[I)V", "onViewCreated", "view", "showDialogExit", "showTotalWeightInfoDialog", "anchorView", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class OrderDetailsFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f15302a = {kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(OrderDetailsFragment.class), "binding", "getBinding()Lid/anteraja/maa/agent/databinding/FragmentOrderDetailsBinding;")), kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(OrderDetailsFragment.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/CreateOrderViewModel;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public RecipientRecycleViewAdapter f15303b;
    private PopupWindow e;
    private com.google.android.gms.location.b g;
    private HashMap k;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f15304c = kotlin.i.a(new m());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Lazy f15305d = ae.a(this, kotlin.jvm.internal.t.b(CreateOrderViewModel.class), new a(this), new b(this));
    private final RecipientOrderDetail f = new RecipientOrderDetail(new SenderRecipient(BuildConfig.FLAVOR, BuildConfig.FLAVOR, BuildConfig.FLAVOR, BuildConfig.FLAVOR, BuildConfig.FLAVOR, null), new MaaDropoffItem(BuildConfig.FLAVOR, null, null, null, 0.0d, null, null, null, false), new MaaTariff(BuildConfig.FLAVOR, BuildConfig.FLAVOR, BuildConfig.FLAVOR, 0.0d, 0.0d, null, null, null, BuildConfig.FLAVOR), null, false, null, null, null, null, null, null);
    private final int h = R.styleable.AppCompatTheme_textAppearanceListItem;
    private final q i = new q();
    private final n j = new n();

    /* JADX INFO: Access modifiers changed from: private */
    public final jw c() {
        Lazy lazy = this.f15304c;
        KProperty kProperty = f15302a[0];
        return (jw) lazy.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CreateOrderViewModel d() {
        Lazy lazy = this.f15305d;
        KProperty kProperty = f15302a[1];
        return (CreateOrderViewModel) lazy.b();
    }

    public void b() {
        HashMap map = this.k;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        b();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/agent/databinding/FragmentOrderDetailsBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class m extends Lambda implements Function0<jw> {
        m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final jw a() {
            return jw.a(OrderDetailsFragment.this.getLayoutInflater());
        }
    }

    public OrderDetailsFragment() {
    }

    public final RecipientRecycleViewAdapter a() {
        RecipientRecycleViewAdapter recipientRecycleViewAdapter = this.f15303b;
        if (recipientRecycleViewAdapter == null) {
            kotlin.jvm.internal.j.b("adapterList");
        }
        return recipientRecycleViewAdapter;
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f15306a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.fragment.app.e eVar) {
            super(0);
            this.f15306a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ai a() {
            androidx.fragment.app.f fVarRequireActivity = this.f15306a.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            ai viewModelStore = fVarRequireActivity.getViewModelStore();
            kotlin.jvm.internal.j.a((Object) viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<ah.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f15307a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(androidx.fragment.app.e eVar) {
            super(0);
            this.f15307a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ah.b a() {
            androidx.fragment.app.f fVarRequireActivity = this.f15307a.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            ah.b defaultViewModelProviderFactory = fVarRequireActivity.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.j.a((Object) defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        jw jwVarC = c();
        kotlin.jvm.internal.j.a((Object) jwVarC, "binding");
        return jwVarC.a();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        com.google.android.gms.location.b bVarA = com.google.android.gms.location.f.a(requireContext());
        kotlin.jvm.internal.j.a((Object) bVarA, "LocationServices.getFuse…rClient(requireContext())");
        this.g = bVarA;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        androidx.recyclerview.widget.d dVar = new androidx.recyclerview.widget.d(getContext(), linearLayoutManager.h());
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        this.f15303b = new RecipientRecycleViewAdapter(fVarRequireActivity, kotlin.collections.j.d(this.f), this.i);
        RecyclerView recyclerView = c().D;
        kotlin.jvm.internal.j.a((Object) recyclerView, "this");
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.a(dVar);
        RecipientRecycleViewAdapter recipientRecycleViewAdapter = this.f15303b;
        if (recipientRecycleViewAdapter == null) {
            kotlin.jvm.internal.j.b("adapterList");
        }
        recyclerView.setAdapter(recipientRecycleViewAdapter);
        e();
        f();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            String strA = OrderDetailsFragment.this.d().e().a();
            if (!(strA == null || kotlin.text.n.a((CharSequence) strA))) {
                OrderDetailsFragment.this.h();
            } else {
                OrderDetailsFragment.this.requireActivity().finish();
            }
        }
    }

    private final void e() {
        c().f11693b.setOnClickListener(new d());
        c().f11695d.setOnClickListener(new e());
        c().h.setOnClickListener(new f());
        c().f11692a.setOnClickListener(new g());
        c().f11694c.setOnClickListener(new h());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            androidx.navigation.o oVarA = id.anteraja.maa.agent.view.ui.createordernew.k.a();
            kotlin.jvm.internal.j.a((Object) oVarA, "OrderDetailsFragmentDire…reateOrderToBsdPlatform()");
            androidx.navigation.fragment.b.a(OrderDetailsFragment.this).a(oVarA);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (!OrderDetailsFragment.this.g()) {
                ConstraintLayout constraintLayout = OrderDetailsFragment.this.c().f11695d;
                kotlin.jvm.internal.j.a((Object) constraintLayout, "binding.clAccount");
                constraintLayout.setBackground(androidx.core.content.a.a(OrderDetailsFragment.this.requireContext(), b.e.V));
                TextView textView = OrderDetailsFragment.this.c().o;
                kotlin.jvm.internal.j.a((Object) textView, "binding.errAccount");
                textView.setVisibility(0);
                return;
            }
            k.b bVarA = id.anteraja.maa.agent.view.ui.createordernew.k.a("SHIPPER", 0);
            kotlin.jvm.internal.j.a((Object) bVarA, "OrderDetailsFragmentDire…erDetails(addressType, 0)");
            androidx.navigation.fragment.b.a(OrderDetailsFragment.this).a(bVarA);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            try {
                List<RecipientOrderDetail> listA = OrderDetailsFragment.this.d().h().a();
                if ((listA != null ? listA.size() : 0) < 5) {
                    OrderDetailsFragment orderDetailsFragment = OrderDetailsFragment.this;
                    List<RecipientOrderDetail> listA2 = orderDetailsFragment.d().h().a();
                    if (orderDetailsFragment.d(listA2 != null ? kotlin.collections.j.a((List) listA2) : 0)) {
                        OrderDetailsFragment.this.d().a(OrderDetailsFragment.this.f);
                    }
                }
            } catch (Exception e) {
                d.a.a.a("add-recipient").a(" e:  " + e.getMessage() + "//" + e.getCause(), new Object[0]);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class h implements View.OnClickListener {
        h() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (OrderDetailsFragment.this.i()) {
                OrderDetailsFragment.this.j();
            } else {
                OrderDetailsFragment orderDetailsFragment = OrderDetailsFragment.this;
                orderDetailsFragment.requestPermissions(new String[]{"android.permission.ACCESS_FINE_LOCATION"}, orderDetailsFragment.h);
            }
            if (OrderDetailsFragment.this.d().q()) {
                OrderDetailsFragment.this.d().r();
            }
        }
    }

    private final void f() {
        d().f().a(getViewLifecycleOwner(), new i());
        d().g().a(getViewLifecycleOwner(), new j());
        d().h().a(getViewLifecycleOwner(), new k());
        d().l().a(getViewLifecycleOwner(), new l());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/PlatformInfo;", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class i<T> implements androidx.lifecycle.x<PlatformInfo> {
        i() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(PlatformInfo platformInfo) {
            String strA;
            String clientName;
            if (platformInfo == null || (strA = OrderDetailsFragment.this.d().e().a()) == null) {
                return;
            }
            int iHashCode = strA.hashCode();
            if (iHashCode != 561275264) {
                if (iHashCode == 1542136603 && strA.equals("MAA_MAA")) {
                    TextView textView = OrderDetailsFragment.this.c().o;
                    kotlin.jvm.internal.j.a((Object) textView, "binding.errAccount");
                    textView.setVisibility(8);
                    ConstraintLayout constraintLayout = OrderDetailsFragment.this.c().f11695d;
                    kotlin.jvm.internal.j.a((Object) constraintLayout, "binding.clAccount");
                    constraintLayout.setBackground(androidx.core.content.a.a(OrderDetailsFragment.this.requireContext(), b.e.U));
                    TextView textView2 = OrderDetailsFragment.this.c().o;
                    kotlin.jvm.internal.j.a((Object) textView2, "binding.errAccount");
                    textView2.setVisibility(8);
                    FontTextView fontTextView = OrderDetailsFragment.this.c().H;
                    kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvAccType");
                    fontTextView.setVisibility(8);
                    FontTextView fontTextView2 = OrderDetailsFragment.this.c().I;
                    kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.tvClientName");
                    fontTextView2.setText("MAA");
                    return;
                }
                return;
            }
            if (strA.equals("MAA_BIZA")) {
                TextView textView3 = OrderDetailsFragment.this.c().o;
                kotlin.jvm.internal.j.a((Object) textView3, "binding.errAccount");
                textView3.setVisibility(8);
                ConstraintLayout constraintLayout2 = OrderDetailsFragment.this.c().f11695d;
                kotlin.jvm.internal.j.a((Object) constraintLayout2, "binding.clAccount");
                constraintLayout2.setBackground(androidx.core.content.a.a(OrderDetailsFragment.this.requireContext(), b.e.U));
                FontTextView fontTextView3 = OrderDetailsFragment.this.c().H;
                kotlin.jvm.internal.j.a((Object) fontTextView3, "binding.tvAccType");
                fontTextView3.setVisibility(0);
                FontTextView fontTextView4 = OrderDetailsFragment.this.c().H;
                kotlin.jvm.internal.j.a((Object) fontTextView4, "binding.tvAccType");
                fontTextView4.setText("Akun Biza");
                FontTextView fontTextView5 = OrderDetailsFragment.this.c().I;
                kotlin.jvm.internal.j.a((Object) fontTextView5, "binding.tvClientName");
                PlatformInfo platformInfoA = OrderDetailsFragment.this.d().f().a();
                if (platformInfoA == null || (clientName = platformInfoA.getClientName()) == null) {
                    clientName = BuildConfig.FLAVOR;
                }
                fontTextView5.setText(clientName);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/SenderRecipient;", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class j<T> implements androidx.lifecycle.x<SenderRecipient> {
        j() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(SenderRecipient senderRecipient) {
            if (senderRecipient != null) {
                TextView textView = OrderDetailsFragment.this.c().p;
                kotlin.jvm.internal.j.a((Object) textView, "binding.errSender");
                textView.setVisibility(8);
                ConstraintLayout constraintLayout = OrderDetailsFragment.this.c().h;
                kotlin.jvm.internal.j.a((Object) constraintLayout, "binding.clSenderDetails");
                constraintLayout.setBackground(androidx.core.content.a.a(OrderDetailsFragment.this.requireContext(), b.e.U));
                FontTextView fontTextView = OrderDetailsFragment.this.c().x;
                kotlin.jvm.internal.j.a((Object) fontTextView, "binding.ftSenderName");
                fontTextView.setText(senderRecipient.getName());
                FontTextView fontTextView2 = OrderDetailsFragment.this.c().w;
                kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.ftSenderAddress");
                fontTextView2.setVisibility(0);
                String address = senderRecipient.getAddress();
                int iMin = Math.min(senderRecipient.getAddress().length(), 50);
                Objects.requireNonNull(address, "null cannot be cast to non-null type java.lang.String");
                String strSubstring = address.substring(0, iMin);
                kotlin.jvm.internal.j.b(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                if (strSubstring.length() < senderRecipient.getAddress().length()) {
                    strSubstring = strSubstring + "...";
                }
                FontTextView fontTextView3 = OrderDetailsFragment.this.c().w;
                kotlin.jvm.internal.j.a((Object) fontTextView3, "binding.ftSenderAddress");
                fontTextView3.setText(strSubstring);
                androidx.core.widget.i.a(OrderDetailsFragment.this.c().x, b.m.h);
                androidx.core.widget.i.a(OrderDetailsFragment.this.c().w, b.m.j);
                return;
            }
            FontTextView fontTextView4 = OrderDetailsFragment.this.c().w;
            kotlin.jvm.internal.j.a((Object) fontTextView4, "binding.ftSenderAddress");
            fontTextView4.setVisibility(8);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001e\u0010\u0002\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0004 \u0005*\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "data", BuildConfig.FLAVOR, "Lid/anteraja/maa/agent/model/RecipientOrderDetail;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class k<T> implements androidx.lifecycle.x<List<? extends RecipientOrderDetail>> {
        k() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(List<RecipientOrderDetail> list) {
            RecipientRecycleViewAdapter recipientRecycleViewAdapterA = OrderDetailsFragment.this.a();
            if (list != null) {
                recipientRecycleViewAdapterA.a(kotlin.jvm.internal.w.c(list));
                FontTextView fontTextView = OrderDetailsFragment.this.c().z;
                kotlin.jvm.internal.j.a((Object) fontTextView, "binding.ftSubTotal");
                fontTextView.setText(MaaAgentLib.f11181c.a().getString(b.l.bd, StringUtils.f16651a.d(String.valueOf(OrderDetailsFragment.this.d().getR()))));
                FontTextView fontTextView2 = OrderDetailsFragment.this.c().s;
                kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.ftGrandTotal");
                fontTextView2.setText(MaaAgentLib.f11181c.a().getString(b.l.bd, StringUtils.f16651a.d(String.valueOf(OrderDetailsFragment.this.d().getR()))));
                if (list.size() == 5) {
                    View view = OrderDetailsFragment.this.c().l;
                    kotlin.jvm.internal.j.a((Object) view, "binding.div2");
                    view.setVisibility(8);
                    ConstraintLayout constraintLayout = OrderDetailsFragment.this.c().e;
                    kotlin.jvm.internal.j.a((Object) constraintLayout, "binding.clAddRecipient");
                    constraintLayout.setVisibility(8);
                } else {
                    View view2 = OrderDetailsFragment.this.c().l;
                    kotlin.jvm.internal.j.a((Object) view2, "binding.div2");
                    view2.setVisibility(0);
                    ConstraintLayout constraintLayout2 = OrderDetailsFragment.this.c().e;
                    kotlin.jvm.internal.j.a((Object) constraintLayout2, "binding.clAddRecipient");
                    constraintLayout2.setVisibility(0);
                }
                ConstraintLayout constraintLayout3 = OrderDetailsFragment.this.c().f11694c;
                kotlin.jvm.internal.j.a((Object) constraintLayout3, "binding.btnSubmit");
                constraintLayout3.setEnabled(OrderDetailsFragment.this.d().q());
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.MutableList<id.anteraja.maa.agent.model.RecipientOrderDetail>");
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "Lid/anteraja/maa/agent/model/MaaTask;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class l<T> implements androidx.lifecycle.x<List<? extends MaaTask>> {
        l() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(List<MaaTask> list) {
            androidx.navigation.o oVarB = id.anteraja.maa.agent.view.ui.createordernew.k.b();
            kotlin.jvm.internal.j.a((Object) oVarB, "OrderDetailsFragmentDire…erDetailsToSetupPayment()");
            androidx.navigation.fragment.b.a(OrderDetailsFragment.this).a(oVarB);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(View view) {
        UiHelper uiHelper = UiHelper.f16652a;
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        uiHelper.a((Activity) fVarRequireActivity);
        View viewInflate = getLayoutInflater().inflate(b.g.bb, (ViewGroup) null);
        this.e = new PopupWindow(viewInflate, -2, -2, true);
        viewInflate.setOnTouchListener(new r());
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        PopupWindow popupWindow = this.e;
        if (popupWindow != null) {
            androidx.fragment.app.f fVarRequireActivity2 = requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity2, "requireActivity()");
            Window window = fVarRequireActivity2.getWindow();
            kotlin.jvm.internal.j.a((Object) window, "requireActivity().window");
            popupWindow.showAtLocation(window.getDecorView(), 8388659, view.getWidth(), iArr[1] + view.getHeight());
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00060\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "<anonymous parameter 0>", "Landroid/view/View;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", "Landroid/view/MotionEvent;", "onTouch"}, k = 3, mv = {1, 1, 15})
    static final class r implements View.OnTouchListener {
        r() {
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            PopupWindow popupWindow = OrderDetailsFragment.this.e;
            if (popupWindow == null) {
                return true;
            }
            popupWindow.dismiss();
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean g() {
        return d().f().a() != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean a(int i2) {
        if (i2 != 0) {
            return true;
        }
        if (d().f().a() == null) {
            ConstraintLayout constraintLayout = c().f11695d;
            kotlin.jvm.internal.j.a((Object) constraintLayout, "binding.clAccount");
            constraintLayout.setBackground(androidx.core.content.a.a(requireContext(), b.e.V));
            TextView textView = c().o;
            kotlin.jvm.internal.j.a((Object) textView, "binding.errAccount");
            textView.setVisibility(0);
            return false;
        }
        if (d().g().a() != null) {
            return true;
        }
        ConstraintLayout constraintLayout2 = c().h;
        kotlin.jvm.internal.j.a((Object) constraintLayout2, "binding.clSenderDetails");
        constraintLayout2.setBackground(androidx.core.content.a.a(requireContext(), b.e.V));
        TextView textView2 = c().p;
        kotlin.jvm.internal.j.a((Object) textView2, "binding.errSender");
        textView2.setVisibility(0);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean b(int i2) {
        RecipientOrderDetail recipientOrderDetail;
        SenderRecipient recipient;
        RecipientOrderDetail recipientOrderDetail2;
        SenderRecipient recipient2;
        String name = null;
        if (i2 <= 0) {
            if (d().f().a() == null) {
                ConstraintLayout constraintLayout = c().f11695d;
                kotlin.jvm.internal.j.a((Object) constraintLayout, "binding.clAccount");
                constraintLayout.setBackground(androidx.core.content.a.a(requireContext(), b.e.V));
                TextView textView = c().o;
                kotlin.jvm.internal.j.a((Object) textView, "binding.errAccount");
                textView.setVisibility(0);
                return false;
            }
            if (d().g().a() == null) {
                ConstraintLayout constraintLayout2 = c().h;
                kotlin.jvm.internal.j.a((Object) constraintLayout2, "binding.clSenderDetails");
                constraintLayout2.setBackground(androidx.core.content.a.a(requireContext(), b.e.V));
                TextView textView2 = c().p;
                kotlin.jvm.internal.j.a((Object) textView2, "binding.errSender");
                textView2.setVisibility(0);
                return false;
            }
            List<RecipientOrderDetail> listA = d().h().a();
            if (listA != null && (recipientOrderDetail2 = listA.get(i2)) != null && (recipient2 = recipientOrderDetail2.getRecipient()) != null) {
                name = recipient2.getName();
            }
            String str = name;
            if (str == null || kotlin.text.n.a((CharSequence) str)) {
                d().a("Penerima masih kosong", i2);
                return false;
            }
        } else {
            List<RecipientOrderDetail> listA2 = d().h().a();
            if (listA2 != null && (recipientOrderDetail = listA2.get(i2)) != null && (recipient = recipientOrderDetail.getRecipient()) != null) {
                name = recipient.getName();
            }
            String str2 = name;
            if (str2 == null || kotlin.text.n.a((CharSequence) str2)) {
                d().a("Penerima masih kosong", i2);
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean c(int i2) {
        RecipientOrderDetail recipientOrderDetail;
        MaaDropoffItem item;
        RecipientOrderDetail recipientOrderDetail2;
        SenderRecipient recipient;
        RecipientOrderDetail recipientOrderDetail3;
        MaaDropoffItem item2;
        RecipientOrderDetail recipientOrderDetail4;
        SenderRecipient recipient2;
        String itemCategory = null;
        if (i2 <= 0) {
            if (d().f().a() == null) {
                ConstraintLayout constraintLayout = c().f11695d;
                kotlin.jvm.internal.j.a((Object) constraintLayout, "binding.clAccount");
                constraintLayout.setBackground(androidx.core.content.a.a(requireContext(), b.e.V));
                TextView textView = c().o;
                kotlin.jvm.internal.j.a((Object) textView, "binding.errAccount");
                textView.setVisibility(0);
                return false;
            }
            if (d().g().a() == null) {
                ConstraintLayout constraintLayout2 = c().h;
                kotlin.jvm.internal.j.a((Object) constraintLayout2, "binding.clSenderDetails");
                constraintLayout2.setBackground(androidx.core.content.a.a(requireContext(), b.e.V));
                TextView textView2 = c().p;
                kotlin.jvm.internal.j.a((Object) textView2, "binding.errSender");
                textView2.setVisibility(0);
                return false;
            }
            List<RecipientOrderDetail> listA = d().h().a();
            String name = (listA == null || (recipientOrderDetail4 = listA.get(i2)) == null || (recipient2 = recipientOrderDetail4.getRecipient()) == null) ? null : recipient2.getName();
            if (name == null || kotlin.text.n.a((CharSequence) name)) {
                d().a("Penerima masih kosong", i2);
                return false;
            }
            List<RecipientOrderDetail> listA2 = d().h().a();
            if (listA2 != null && (recipientOrderDetail3 = listA2.get(i2)) != null && (item2 = recipientOrderDetail3.getItem()) != null) {
                itemCategory = item2.getItemCategory();
            }
            String str = itemCategory;
            if (str == null || kotlin.text.n.a((CharSequence) str)) {
                d().b("Item masih kosong", i2);
                return false;
            }
        } else {
            List<RecipientOrderDetail> listA3 = d().h().a();
            String name2 = (listA3 == null || (recipientOrderDetail2 = listA3.get(i2)) == null || (recipient = recipientOrderDetail2.getRecipient()) == null) ? null : recipient.getName();
            if (name2 == null || kotlin.text.n.a((CharSequence) name2)) {
                d().a("Penerima masih kosong", i2);
                return false;
            }
            List<RecipientOrderDetail> listA4 = d().h().a();
            if (listA4 != null && (recipientOrderDetail = listA4.get(i2)) != null && (item = recipientOrderDetail.getItem()) != null) {
                itemCategory = item.getItemCategory();
            }
            String str2 = itemCategory;
            if (str2 == null || kotlin.text.n.a((CharSequence) str2)) {
                d().b("Item masih kosong", i2);
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean d(int i2) {
        RecipientOrderDetail recipientOrderDetail;
        MaaTariff service;
        RecipientOrderDetail recipientOrderDetail2;
        MaaDropoffItem item;
        RecipientOrderDetail recipientOrderDetail3;
        SenderRecipient recipient;
        if (d().f().a() == null) {
            ConstraintLayout constraintLayout = c().f11695d;
            kotlin.jvm.internal.j.a((Object) constraintLayout, "binding.clAccount");
            constraintLayout.setBackground(androidx.core.content.a.a(requireContext(), b.e.V));
            TextView textView = c().o;
            kotlin.jvm.internal.j.a((Object) textView, "binding.errAccount");
            textView.setVisibility(0);
            return false;
        }
        if (d().g().a() == null) {
            ConstraintLayout constraintLayout2 = c().h;
            kotlin.jvm.internal.j.a((Object) constraintLayout2, "binding.clSenderDetails");
            constraintLayout2.setBackground(androidx.core.content.a.a(requireContext(), b.e.V));
            TextView textView2 = c().p;
            kotlin.jvm.internal.j.a((Object) textView2, "binding.errSender");
            textView2.setVisibility(0);
            return false;
        }
        List<RecipientOrderDetail> listA = d().h().a();
        String productCode = null;
        String name = (listA == null || (recipientOrderDetail3 = listA.get(i2)) == null || (recipient = recipientOrderDetail3.getRecipient()) == null) ? null : recipient.getName();
        if (name == null || kotlin.text.n.a((CharSequence) name)) {
            d().a("Penerima masih kosong", i2);
            return false;
        }
        List<RecipientOrderDetail> listA2 = d().h().a();
        String itemCategory = (listA2 == null || (recipientOrderDetail2 = listA2.get(i2)) == null || (item = recipientOrderDetail2.getItem()) == null) ? null : item.getItemCategory();
        if (itemCategory == null || kotlin.text.n.a((CharSequence) itemCategory)) {
            d().b("Item masih kosong", i2);
            return false;
        }
        List<RecipientOrderDetail> listA3 = d().h().a();
        if (listA3 != null && (recipientOrderDetail = listA3.get(i2)) != null && (service = recipientOrderDetail.getService()) != null) {
            productCode = service.getProductCode();
        }
        String str = productCode;
        if (!(str == null || kotlin.text.n.a((CharSequence) str))) {
            return true;
        }
        d().c("Service masih kosong", i2);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        androidx.fragment.app.f fVar = fVarRequireActivity;
        Integer numValueOf = Integer.valueOf(b.e.v);
        String string = getString(b.l.bE);
        kotlin.jvm.internal.j.a((Object) string, "getString(R.string.maa_msg_exit_order)");
        String string2 = getString(b.l.C);
        kotlin.jvm.internal.j.a((Object) string2, "getString(R.string.maa_btn_yes)");
        String string3 = getString(b.l.z);
        kotlin.jvm.internal.j.a((Object) string3, "getString(R.string.maa_btn_no)");
        id.anteraja.maa.common.utils.m.b(fVar, true, numValueOf, string, string2, string3, false, this.j);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH\u0016¨\u0006\u000e"}, d2 = {"id/anteraja/maa/agent/view/ui/createordernew/OrderDetailsFragment$orderListener$1", "Lid/anteraja/maa/agent/view/adapter/RecipientRecycleViewAdapter$ItemListener;", "onDeleteClickedListener", BuildConfig.FLAVOR, "itemList", "Lid/anteraja/maa/agent/model/RecipientOrderDetail;", "position", BuildConfig.FLAVOR, "onItemClickedListener", "onRecipientClickedListener", "onServiceClickedListener", "onWeightChargeClickedListener", "view", "Landroid/view/View;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class q implements RecipientRecycleViewAdapter.b {
        q() {
        }

        @Override // id.anteraja.maa.agent.view.adapter.RecipientRecycleViewAdapter.b
        public void a(RecipientOrderDetail recipientOrderDetail, int i) {
            kotlin.jvm.internal.j.c(recipientOrderDetail, "itemList");
            if (OrderDetailsFragment.this.a(i)) {
                k.b bVarA = id.anteraja.maa.agent.view.ui.createordernew.k.a("RECEIVER", i);
                kotlin.jvm.internal.j.a((Object) bVarA, "OrderDetailsFragmentDire…ion\n                    )");
                androidx.navigation.fragment.b.a(OrderDetailsFragment.this).a(bVarA);
            }
        }

        @Override // id.anteraja.maa.agent.view.adapter.RecipientRecycleViewAdapter.b
        public void b(RecipientOrderDetail recipientOrderDetail, int i) {
            kotlin.jvm.internal.j.c(recipientOrderDetail, "itemList");
            if (OrderDetailsFragment.this.b(i)) {
                k.a aVarA = id.anteraja.maa.agent.view.ui.createordernew.k.a(i);
                kotlin.jvm.internal.j.a((Object) aVarA, "OrderDetailsFragmentDire…lsToItemDetails(position)");
                androidx.navigation.fragment.b.a(OrderDetailsFragment.this).a(aVarA);
            }
        }

        @Override // id.anteraja.maa.agent.view.adapter.RecipientRecycleViewAdapter.b
        public void c(RecipientOrderDetail recipientOrderDetail, int i) {
            kotlin.jvm.internal.j.c(recipientOrderDetail, "itemList");
            if (OrderDetailsFragment.this.c(i)) {
                k.c cVarB = id.anteraja.maa.agent.view.ui.createordernew.k.b(i);
                kotlin.jvm.internal.j.a((Object) cVarB, "OrderDetailsFragmentDire…lsToServiceType(position)");
                androidx.navigation.fragment.b.a(OrderDetailsFragment.this).a(cVarB);
            }
        }

        @Override // id.anteraja.maa.agent.view.adapter.RecipientRecycleViewAdapter.b
        public void d(RecipientOrderDetail recipientOrderDetail, int i) {
            kotlin.jvm.internal.j.c(recipientOrderDetail, "itemList");
            OrderDetailsFragment.this.d().a(i);
        }

        @Override // id.anteraja.maa.agent.view.adapter.RecipientRecycleViewAdapter.b
        public void a(View view) {
            kotlin.jvm.internal.j.c(view, "view");
            OrderDetailsFragment.this.a(view);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/createordernew/OrderDetailsFragment$exitListener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class n implements CustomDialogListener {
        n() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (id.anteraja.maa.agent.view.ui.createordernew.j.$EnumSwitchMapping$0[button.ordinal()] != 1) {
                return;
            }
            OrderDetailsFragment.this.requireActivity().finish();
        }
    }

    @Override // androidx.fragment.app.e
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        kotlin.jvm.internal.j.c(permissions, "permissions");
        kotlin.jvm.internal.j.c(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == this.h) {
            if ((!(grantResults.length == 0)) && grantResults[0] == 0) {
                if (androidx.core.app.a.b(requireContext(), "android.permission.ACCESS_FINE_LOCATION") != 0 || androidx.core.app.a.b(requireContext(), "android.permission.ACCESS_COARSE_LOCATION") != 0) {
                    if (androidx.core.app.a.a((Activity) requireActivity(), "android.permission.ACCESS_FINE_LOCATION")) {
                        new c.a(requireContext()).a("Izin Lokasi Diperlukan").b("Aplikasi membutuhkan izin lokasi untuk membuat order.").a("Lanjutkan", new o()).b("Tolak", new p()).c();
                        return;
                    } else {
                        androidx.core.app.a.a(requireActivity(), new String[]{"android.permission.ACCESS_FINE_LOCATION"}, 100);
                        return;
                    }
                }
                j();
                return;
            }
            Toast.makeText(requireContext(), "Izin lokasi ditolak", 0).show();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "<anonymous parameter 0>", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", BuildConfig.FLAVOR, "onClick"}, k = 3, mv = {1, 1, 15})
    static final class o implements DialogInterface.OnClickListener {
        o() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            androidx.core.app.a.a(OrderDetailsFragment.this.requireActivity(), new String[]{"android.permission.ACCESS_FINE_LOCATION"}, 100);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "<anonymous parameter 0>", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", BuildConfig.FLAVOR, "onClick"}, k = 3, mv = {1, 1, 15})
    static final class p implements DialogInterface.OnClickListener {
        p() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            Toast.makeText(OrderDetailsFragment.this.requireContext(), "Izin lokasi ditolak.", 0).show();
            Toast.makeText(OrderDetailsFragment.this.requireContext(), "Aplikasi membutuhkan izin lokasi untuk membuat order.", 0).show();
            OrderDetailsFragment.this.requireActivity().finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean i() {
        return androidx.core.content.a.b(requireContext(), "android.permission.ACCESS_FINE_LOCATION") == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        com.google.android.gms.location.b bVar = this.g;
        if (bVar == null) {
            kotlin.jvm.internal.j.b("fusedLocationClient");
        }
        bVar.a().a(c.f15308a);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "location", "Landroid/location/Location;", "onSuccess"}, k = 3, mv = {1, 1, 15})
    static final class c<TResult> implements com.google.android.gms.j.h<Location> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f15308a = new c();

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
}
