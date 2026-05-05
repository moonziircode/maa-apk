package id.anteraja.maa.agent.view.ui.createordernew;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.ae;
import androidx.lifecycle.ah;
import androidx.lifecycle.ai;
import androidx.lifecycle.aj;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.textfield.TextInputEditText;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.kr;
import id.anteraja.maa.agent.model.MaaPromoCodeUi;
import id.anteraja.maa.agent.model.MaaTask;
import id.anteraja.maa.agent.model.response.MaaRedeemPromoDetail;
import id.anteraja.maa.agent.view.adapter.PromoCodeItemAdapter;
import id.anteraja.maa.agent.viewmodel.CreateOrderViewModel;
import id.anteraja.maa.agent.viewmodel.MaaPromoCodeListViewModel;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.utils.Button;
import id.anteraja.maa.common.utils.CustomDialogListener;
import id.anteraja.maa.common.utils.StringUtils;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0004\n\u000f\u0012 \u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010'\u001a\u00020(H\u0002J\b\u0010)\u001a\u00020(H\u0002J\u0010\u0010*\u001a\u00020(2\u0006\u0010+\u001a\u00020\u0015H\u0002J\b\u0010,\u001a\u00020(H\u0002J\b\u0010-\u001a\u00020(H\u0002J\u0012\u0010.\u001a\u00020(2\b\u0010/\u001a\u0004\u0018\u000100H\u0016J&\u00101\u001a\u0004\u0018\u0001022\u0006\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u0001062\b\u0010/\u001a\u0004\u0018\u000100H\u0016J\u001a\u00107\u001a\u00020(2\u0006\u00108\u001a\u0002022\b\u0010/\u001a\u0004\u0018\u000100H\u0016J\b\u00109\u001a\u00020(H\u0002R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0010R\u0010\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0013R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001a\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\b\u001a\u0004\b\u001c\u0010\u001dR\u0010\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0004\n\u0002\u0010!R\u001b\u0010\"\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\b\u001a\u0004\b$\u0010%¨\u0006:"}, d2 = {"Lid/anteraja/maa/agent/view/ui/createordernew/PromoFragment;", "Landroidx/fragment/app/Fragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentPromoBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentPromoBinding;", "binding$delegate", "Lkotlin/Lazy;", "delPromoListener", "id/anteraja/maa/agent/view/ui/createordernew/PromoFragment$delPromoListener$1", "Lid/anteraja/maa/agent/view/ui/createordernew/PromoFragment$delPromoListener$1;", "listAdapter", "Lid/anteraja/maa/agent/view/adapter/PromoCodeItemAdapter;", "listener", "id/anteraja/maa/agent/view/ui/createordernew/PromoFragment$listener$1", "Lid/anteraja/maa/agent/view/ui/createordernew/PromoFragment$listener$1;", "scrollListener", "id/anteraja/maa/agent/view/ui/createordernew/PromoFragment$scrollListener$1", "Lid/anteraja/maa/agent/view/ui/createordernew/PromoFragment$scrollListener$1;", "selectedPromo", BuildConfig.FLAVOR, "getSelectedPromo", "()Ljava/lang/String;", "setSelectedPromo", "(Ljava/lang/String;)V", "sharedViewModel", "Lid/anteraja/maa/agent/viewmodel/CreateOrderViewModel;", "getSharedViewModel", "()Lid/anteraja/maa/agent/viewmodel/CreateOrderViewModel;", "sharedViewModel$delegate", "textWatcher", "id/anteraja/maa/agent/view/ui/createordernew/PromoFragment$textWatcher$1", "Lid/anteraja/maa/agent/view/ui/createordernew/PromoFragment$textWatcher$1;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaPromoCodeListViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/MaaPromoCodeListViewModel;", "viewModel$delegate", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "confirmRemovePromo", "code", "initView", "onBackDevice", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "setPreInputPromo", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class PromoFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f15384a = {kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(PromoFragment.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/MaaPromoCodeListViewModel;")), kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(PromoFragment.class), "sharedViewModel", "getSharedViewModel()Lid/anteraja/maa/agent/viewmodel/CreateOrderViewModel;")), kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(PromoFragment.class), "binding", "getBinding()Lid/anteraja/maa/agent/databinding/FragmentPromoBinding;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lazy f15385b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f15386c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private PromoCodeItemAdapter f15387d;
    private String e;
    private final Lazy f;
    private final n g;
    private final m h;
    private final p i;
    private final q j;
    private HashMap k;

    /* JADX INFO: Access modifiers changed from: private */
    public final MaaPromoCodeListViewModel c() {
        Lazy lazy = this.f15385b;
        KProperty kProperty = f15384a[0];
        return (MaaPromoCodeListViewModel) lazy.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CreateOrderViewModel d() {
        Lazy lazy = this.f15386c;
        KProperty kProperty = f15384a[1];
        return (CreateOrderViewModel) lazy.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final kr e() {
        Lazy lazy = this.f;
        KProperty kProperty = f15384a[2];
        return (kr) lazy.b();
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

    public PromoFragment() {
        c cVar = new c(this);
        this.f15385b = ae.a(this, kotlin.jvm.internal.t.b(MaaPromoCodeListViewModel.class), new d(cVar), (Function0) null);
        this.f15386c = ae.a(this, kotlin.jvm.internal.t.b(CreateOrderViewModel.class), new a(this), new b(this));
        this.f = kotlin.i.a(new l());
        this.g = new n();
        this.h = new m();
        this.i = new p();
        this.j = new q();
    }

    public static final /* synthetic */ PromoCodeItemAdapter d(PromoFragment promoFragment) {
        PromoCodeItemAdapter promoCodeItemAdapter = promoFragment.f15387d;
        if (promoCodeItemAdapter == null) {
            kotlin.jvm.internal.j.b("listAdapter");
        }
        return promoCodeItemAdapter;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getE() {
        return this.e;
    }

    public final void a(String str) {
        this.e = str;
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/agent/databinding/FragmentPromoBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class l extends Lambda implements Function0<kr> {
        l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final kr a() {
            return kr.a(PromoFragment.this.getLayoutInflater());
        }
    }

    @Override // androidx.fragment.app.e
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        kr krVarE = e();
        kotlin.jvm.internal.j.a((Object) krVarE, "binding");
        return krVarE.a();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        g();
        i();
        h();
        j();
        f();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/fragment/app/Fragment;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class c extends Lambda implements Function0<androidx.fragment.app.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f15390a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(androidx.fragment.app.e eVar) {
            super(0);
            this.f15390a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final androidx.fragment.app.e a() {
            return this.f15390a;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class d extends Lambda implements Function0<ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0 f15391a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Function0 function0) {
            super(0);
            this.f15391a = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ai a() {
            ai viewModelStore = ((aj) this.f15391a.a()).getViewModelStore();
            kotlin.jvm.internal.j.a((Object) viewModelStore, "ownerProducer().viewModelStore");
            return viewModelStore;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"id/anteraja/maa/agent/view/ui/createordernew/PromoFragment$onBackDevice$callback$1", "Landroidx/activity/OnBackPressedCallback;", "handleOnBackPressed", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class o extends androidx.activity.c {
        o(boolean z) {
            super(z);
        }

        @Override // androidx.activity.c
        public void c() {
            androidx.fragment.app.n parentFragmentManager = PromoFragment.this.getParentFragmentManager();
            kotlin.jvm.internal.j.a((Object) parentFragmentManager, "parentFragmentManager");
            if (parentFragmentManager.e() > 0) {
                PromoFragment.this.c().j();
                androidx.navigation.fragment.b.a(PromoFragment.this).c();
            } else {
                PromoFragment.this.requireActivity().finish();
            }
        }
    }

    private final void f() {
        o oVar = new o(true);
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        fVarRequireActivity.getOnBackPressedDispatcher().a(getViewLifecycleOwner(), oVar);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f15388a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.fragment.app.e eVar) {
            super(0);
            this.f15388a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ai a() {
            androidx.fragment.app.f fVarRequireActivity = this.f15388a.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            ai viewModelStore = fVarRequireActivity.getViewModelStore();
            kotlin.jvm.internal.j.a((Object) viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<ah.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f15389a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(androidx.fragment.app.e eVar) {
            super(0);
            this.f15389a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ah.b a() {
            androidx.fragment.app.f fVarRequireActivity = this.f15389a.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            ah.b defaultViewModelProviderFactory = fVarRequireActivity.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.j.a((Object) defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    private final void g() {
        c().k();
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        this.f15387d = new PromoCodeItemAdapter(fVarRequireActivity, this.g);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(requireContext());
        RecyclerView recyclerView = e().f;
        recyclerView.setLayoutManager(linearLayoutManager);
        PromoCodeItemAdapter promoCodeItemAdapter = this.f15387d;
        if (promoCodeItemAdapter == null) {
            kotlin.jvm.internal.j.b("listAdapter");
        }
        recyclerView.setAdapter(promoCodeItemAdapter);
        recyclerView.a(this.i);
        e().e.addTextChangedListener(this.j);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PromoFragment.this.c().j();
            androidx.navigation.fragment.b.a(PromoFragment.this).a(b.f.lk, false);
        }
    }

    private final void h() {
        e().f11791a.setOnClickListener(new e());
        e().f11793c.setOnClickListener(new f());
        e().f11792b.setOnClickListener(new g());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaRedeemPromoDetail maaRedeemPromoDetailA = PromoFragment.this.c().h().a();
            if (maaRedeemPromoDetailA != null) {
                CreateOrderViewModel createOrderViewModelD = PromoFragment.this.d();
                kotlin.jvm.internal.j.a((Object) maaRedeemPromoDetailA, "it");
                createOrderViewModelD.a(maaRedeemPromoDetailA);
                androidx.navigation.fragment.b.a(PromoFragment.this).c();
                return;
            }
            UiHelper uiHelper = UiHelper.f16652a;
            kr krVarE = PromoFragment.this.e();
            kotlin.jvm.internal.j.a((Object) krVarE, "binding");
            ConstraintLayout constraintLayoutA = krVarE.a();
            kotlin.jvm.internal.j.a((Object) constraintLayoutA, "binding.root");
            uiHelper.a(constraintLayoutA, "Anda belum menggunakan promo");
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            List<MaaTask> listA = PromoFragment.this.d().l().a();
            if (listA != null) {
                MaaPromoCodeListViewModel maaPromoCodeListViewModelC = PromoFragment.this.c();
                TextInputEditText textInputEditText = PromoFragment.this.e().e;
                kotlin.jvm.internal.j.a((Object) textInputEditText, "binding.etPromo");
                String strValueOf = String.valueOf(textInputEditText.getText());
                kotlin.jvm.internal.j.a((Object) listA, "it");
                maaPromoCodeListViewModelC.b(strValueOf, listA);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u000120\u0010\u0002\u001a,\u0012\u0004\u0012\u00020\u0004 \u0006*\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00050\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaPromoCodeUi;", "Lkotlin/collections/ArrayList;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class h<T> implements androidx.lifecycle.x<ArrayList<MaaPromoCodeUi>> {
        h() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(ArrayList<MaaPromoCodeUi> arrayList) {
            PromoFragment.d(PromoFragment.this).a(arrayList);
        }
    }

    private final void i() {
        c().c().a(getViewLifecycleOwner(), new h());
        c().h().a(getViewLifecycleOwner(), new i());
        c().g().a(getViewLifecycleOwner(), new j());
        c().f().a(getViewLifecycleOwner(), new k());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaRedeemPromoDetail;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class i<T> implements androidx.lifecycle.x<MaaRedeemPromoDetail> {
        i() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(MaaRedeemPromoDetail maaRedeemPromoDetail) {
            if (maaRedeemPromoDetail == null) {
                TextView textView = PromoFragment.this.e().i;
                kotlin.jvm.internal.j.a((Object) textView, "binding.tvLabel1");
                textView.setVisibility(8);
                TextView textView2 = PromoFragment.this.e().j;
                kotlin.jvm.internal.j.a((Object) textView2, "binding.tvLabel2");
                textView2.setVisibility(8);
                FontTextView fontTextView = PromoFragment.this.e().f11793c;
                kotlin.jvm.internal.j.a((Object) fontTextView, "binding.btnSubmit");
                fontTextView.setEnabled(false);
                return;
            }
            try {
                PromoFragment.this.e().j.setText(CommonLib.f16471b.a().getString(b.l.bd, StringUtils.f16651a.d(String.valueOf((int) maaRedeemPromoDetail.getTotalPromo()))));
                TextView textView3 = PromoFragment.this.e().i;
                kotlin.jvm.internal.j.a((Object) textView3, "binding.tvLabel1");
                textView3.setVisibility(0);
                TextView textView4 = PromoFragment.this.e().j;
                kotlin.jvm.internal.j.a((Object) textView4, "binding.tvLabel2");
                textView4.setVisibility(0);
                FontTextView fontTextView2 = PromoFragment.this.e().f11793c;
                kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.btnSubmit");
                fontTextView2.setEnabled(true);
            } catch (Exception e) {
                d.a.a.a("Exception").a(e);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class j<T> implements androidx.lifecycle.x<String> {
        j() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            if (str != null) {
                UiHelper uiHelper = UiHelper.f16652a;
                kr krVarE = PromoFragment.this.e();
                kotlin.jvm.internal.j.a((Object) krVarE, "binding");
                ConstraintLayout constraintLayoutA = krVarE.a();
                kotlin.jvm.internal.j.a((Object) constraintLayoutA, "binding.root");
                uiHelper.a(constraintLayoutA, str);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Integer;)V"}, k = 3, mv = {1, 1, 15})
    static final class k<T> implements androidx.lifecycle.x<Integer> {
        k() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Integer num) {
            if (num != null) {
                int iIntValue = num.intValue();
                FontTextView fontTextView = PromoFragment.this.e().k;
                kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvSearchNotFound");
                fontTextView.setVisibility(iIntValue);
            }
        }
    }

    private final void j() {
        MaaRedeemPromoDetail maaRedeemPromoDetailA = d().j().a();
        if (maaRedeemPromoDetailA != null) {
            MaaPromoCodeListViewModel maaPromoCodeListViewModelC = c();
            String promoCode = maaRedeemPromoDetailA.getPromoCode();
            List<MaaTask> listA = d().l().a();
            if (listA == null) {
                kotlin.jvm.internal.j.a();
            }
            kotlin.jvm.internal.j.a((Object) listA, "sharedViewModel.taskList.value!!");
            maaPromoCodeListViewModelC.a(promoCode, listA);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/createordernew/PromoFragment$listener$1", "Lid/anteraja/maa/agent/view/adapter/PromoCodeItemAdapter$ListListener;", "onClickedListener", BuildConfig.FLAVOR, "promoCode", "Lid/anteraja/maa/agent/model/MaaPromoCodeUi;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class n implements PromoCodeItemAdapter.a {
        n() {
        }

        @Override // id.anteraja.maa.agent.view.adapter.PromoCodeItemAdapter.a
        public void a(MaaPromoCodeUi maaPromoCodeUi) {
            kotlin.jvm.internal.j.c(maaPromoCodeUi, "promoCode");
            List<MaaTask> listA = PromoFragment.this.d().l().a();
            if (listA != null) {
                Boolean isActive = maaPromoCodeUi.getIsActive();
                if (!(isActive != null ? isActive.booleanValue() : false)) {
                    MaaPromoCodeListViewModel maaPromoCodeListViewModelC = PromoFragment.this.c();
                    String code = maaPromoCodeUi.getCode();
                    kotlin.jvm.internal.j.a((Object) listA, "it");
                    maaPromoCodeListViewModelC.b(code, listA);
                    RecyclerView recyclerView = PromoFragment.this.e().f;
                    kotlin.jvm.internal.j.a((Object) recyclerView, "binding.rvPromo");
                    RecyclerView.i layoutManager = recyclerView.getLayoutManager();
                    if (layoutManager == null) {
                        throw new TypeCastException("null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                    }
                    ((LinearLayoutManager) layoutManager).b(0, 0);
                    return;
                }
                PromoFragment.this.a(maaPromoCodeUi.getCode());
                PromoFragment.this.b(maaPromoCodeUi.getCode());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(String str) {
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        id.anteraja.maa.common.utils.m.c(fVarRequireActivity, true, null, "Apakah anda yakin untuk menghapus promo \"" + str + "\" ?", "Yes", "No", false, this.h);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/createordernew/PromoFragment$delPromoListener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class m implements CustomDialogListener {
        m() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (t.$EnumSwitchMapping$0[button.ordinal()] != 1) {
                return;
            }
            MaaPromoCodeListViewModel maaPromoCodeListViewModelC = PromoFragment.this.c();
            String e = PromoFragment.this.getE();
            if (e == null) {
                e = BuildConfig.FLAVOR;
            }
            maaPromoCodeListViewModelC.a(e);
            PromoFragment.this.d().n();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"id/anteraja/maa/agent/view/ui/createordernew/PromoFragment$scrollListener$1", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "onScrollStateChanged", BuildConfig.FLAVOR, "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "newState", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class p extends RecyclerView.n {
        p() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.n
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            kotlin.jvm.internal.j.c(recyclerView, "recyclerView");
            super.onScrollStateChanged(recyclerView, newState);
            if (recyclerView.canScrollVertically(1)) {
                return;
            }
            PromoFragment.this.c().i();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J*\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J*\u0010\f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000e"}, d2 = {"id/anteraja/maa/agent/view/ui/createordernew/PromoFragment$textWatcher$1", "Landroid/text/TextWatcher;", "afterTextChanged", BuildConfig.FLAVOR, "s", "Landroid/text/Editable;", "beforeTextChanged", BuildConfig.FLAVOR, "start", BuildConfig.FLAVOR, "count", "after", "onTextChanged", "before", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class q implements TextWatcher {
        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
        }

        q() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s) {
            FontButton fontButton = PromoFragment.this.e().f11792b;
            kotlin.jvm.internal.j.a((Object) fontButton, "binding.btnSearch");
            Editable editable = s;
            boolean z = false;
            if (!(editable == null || kotlin.text.n.a(editable)) && s.length() > 3) {
                z = true;
            }
            fontButton.setEnabled(z);
        }
    }
}
