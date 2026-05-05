package id.anteraja.maa.agent.view.ui.createordernew;

import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.ae;
import androidx.lifecycle.ah;
import androidx.lifecycle.ai;
import androidx.lifecycle.aj;
import androidx.navigation.NavArgsLazy;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.b.a.b;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.kb;
import id.anteraja.maa.agent.model.PaymentMethod;
import id.anteraja.maa.agent.view.adapter.PaymentMethodAdapter;
import id.anteraja.maa.agent.viewmodel.CreateOrderViewModel;
import id.anteraja.maa.agent.viewmodel.PaymentMethodViewModel;
import id.anteraja.maa.common.utils.UiHelper;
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
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000s\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000*\u0001\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010.\u001a\u00020/H\u0002J\b\u00100\u001a\u00020/H\u0002J\b\u00101\u001a\u00020/H\u0002J\b\u00102\u001a\u00020/H\u0002J&\u00103\u001a\u0004\u0018\u0001042\u0006\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u0001082\b\u00109\u001a\u0004\u0018\u00010:H\u0016J\u001a\u0010;\u001a\u00020/2\u0006\u0010<\u001a\u0002042\b\u00109\u001a\u0004\u0018\u00010:H\u0016J\u0006\u0010=\u001a\u00020/J\u0010\u0010>\u001a\u00020/2\u0006\u0010?\u001a\u00020@H\u0002R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0010\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0017R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001b\u0010\u001e\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u000e\u001a\u0004\b \u0010!R\u001a\u0010#\u001a\u00020$X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001b\u0010)\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010\u000e\u001a\u0004\b+\u0010,¨\u0006A"}, d2 = {"Lid/anteraja/maa/agent/view/ui/createordernew/PaymentMethodFragment;", "Landroidx/fragment/app/Fragment;", "()V", "args", "Lid/anteraja/maa/agent/view/ui/createordernew/PaymentMethodFragmentArgs;", "getArgs", "()Lid/anteraja/maa/agent/view/ui/createordernew/PaymentMethodFragmentArgs;", "args$delegate", "Landroidx/navigation/NavArgsLazy;", "binding", "Lid/anteraja/maa/agent/databinding/FragmentPaymentMethodBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentPaymentMethodBinding;", "binding$delegate", "Lkotlin/Lazy;", "listAdapter", "Lid/anteraja/maa/agent/view/adapter/PaymentMethodAdapter;", "getListAdapter", "()Lid/anteraja/maa/agent/view/adapter/PaymentMethodAdapter;", "setListAdapter", "(Lid/anteraja/maa/agent/view/adapter/PaymentMethodAdapter;)V", "listener", "id/anteraja/maa/agent/view/ui/createordernew/PaymentMethodFragment$listener$1", "Lid/anteraja/maa/agent/view/ui/createordernew/PaymentMethodFragment$listener$1;", "paymentSelected", "Lid/anteraja/maa/agent/model/PaymentMethod;", "getPaymentSelected", "()Lid/anteraja/maa/agent/model/PaymentMethod;", "setPaymentSelected", "(Lid/anteraja/maa/agent/model/PaymentMethod;)V", "sharedViewModel", "Lid/anteraja/maa/agent/viewmodel/CreateOrderViewModel;", "getSharedViewModel", "()Lid/anteraja/maa/agent/viewmodel/CreateOrderViewModel;", "sharedViewModel$delegate", "skeletonRecyclerView", "Lcom/ethanhua/skeleton/SkeletonScreen;", "getSkeletonRecyclerView", "()Lcom/ethanhua/skeleton/SkeletonScreen;", "setSkeletonRecyclerView", "(Lcom/ethanhua/skeleton/SkeletonScreen;)V", "viewModel", "Lid/anteraja/maa/agent/viewmodel/PaymentMethodViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/PaymentMethodViewModel;", "viewModel$delegate", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "initSkeletonRecyclerView", "initView", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "setupPaymentMethods", "showLoading", "isLoading", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
public final class PaymentMethodFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f15342a = {kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(PaymentMethodFragment.class), "binding", "getBinding()Lid/anteraja/maa/agent/databinding/FragmentPaymentMethodBinding;")), kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(PaymentMethodFragment.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/PaymentMethodViewModel;")), kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(PaymentMethodFragment.class), "sharedViewModel", "getSharedViewModel()Lid/anteraja/maa/agent/viewmodel/CreateOrderViewModel;")), kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(PaymentMethodFragment.class), "args", "getArgs()Lid/anteraja/maa/agent/view/ui/createordernew/PaymentMethodFragmentArgs;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public PaymentMethodAdapter f15343b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.b.a.f f15344c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Lazy f15345d = kotlin.i.a(new k());
    private final Lazy e;
    private final Lazy f;
    private final NavArgsLazy g;
    private PaymentMethod h;
    private final l i;
    private HashMap j;

    /* JADX INFO: Access modifiers changed from: private */
    public final kb f() {
        Lazy lazy = this.f15345d;
        KProperty kProperty = f15342a[0];
        return (kb) lazy.b();
    }

    private final PaymentMethodViewModel g() {
        Lazy lazy = this.e;
        KProperty kProperty = f15342a[1];
        return (PaymentMethodViewModel) lazy.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CreateOrderViewModel h() {
        Lazy lazy = this.f;
        KProperty kProperty = f15342a[2];
        return (CreateOrderViewModel) lazy.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final o i() {
        NavArgsLazy navArgsLazy = this.g;
        KProperty kProperty = f15342a[3];
        return (o) navArgsLazy.b();
    }

    public void e() {
        HashMap map = this.j;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        e();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/agent/databinding/FragmentPaymentMethodBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class k extends Lambda implements Function0<kb> {
        k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final kb a() {
            return kb.a(PaymentMethodFragment.this.getLayoutInflater());
        }
    }

    public PaymentMethodFragment() {
        d dVar = new d(this);
        this.e = ae.a(this, kotlin.jvm.internal.t.b(PaymentMethodViewModel.class), new e(dVar), (Function0) null);
        this.f = ae.a(this, kotlin.jvm.internal.t.b(CreateOrderViewModel.class), new a(this), new b(this));
        this.g = new NavArgsLazy(kotlin.jvm.internal.t.b(o.class), new c(this));
        this.i = new l();
    }

    public final PaymentMethodAdapter a() {
        PaymentMethodAdapter paymentMethodAdapter = this.f15343b;
        if (paymentMethodAdapter == null) {
            kotlin.jvm.internal.j.b("listAdapter");
        }
        return paymentMethodAdapter;
    }

    public final com.b.a.f b() {
        com.b.a.f fVar = this.f15344c;
        if (fVar == null) {
            kotlin.jvm.internal.j.b("skeletonRecyclerView");
        }
        return fVar;
    }

    public final void a(PaymentMethod paymentMethod) {
        this.h = paymentMethod;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final PaymentMethod getH() {
        return this.h;
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroid/os/Bundle;", "Args", "Landroidx/navigation/NavArgs;", "invoke", "androidx/navigation/fragment/FragmentNavArgsLazyKt$navArgs$1"}, k = 3, mv = {1, 1, 15})
    public static final class c extends Lambda implements Function0<Bundle> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f15348a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(androidx.fragment.app.e eVar) {
            super(0);
            this.f15348a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Bundle a() {
            Bundle arguments = this.f15348a.getArguments();
            if (arguments != null) {
                return arguments;
            }
            throw new IllegalStateException("Fragment " + this.f15348a + " has null arguments");
        }
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        kb kbVarF = f();
        kotlin.jvm.internal.j.a((Object) kbVarF, "binding");
        return kbVarF.a();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        j();
        k();
        l();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/fragment/app/Fragment;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class d extends Lambda implements Function0<androidx.fragment.app.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f15349a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(androidx.fragment.app.e eVar) {
            super(0);
            this.f15349a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final androidx.fragment.app.e a() {
            return this.f15349a;
        }
    }

    private final void j() {
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        this.f15343b = new PaymentMethodAdapter(fVarRequireActivity, new ArrayList(), i().a(), this.i);
        RecyclerView recyclerView = f().f11710c;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
        PaymentMethodAdapter paymentMethodAdapter = this.f15343b;
        if (paymentMethodAdapter == null) {
            kotlin.jvm.internal.j.b("listAdapter");
        }
        recyclerView.setAdapter(paymentMethodAdapter);
        m();
        d();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class e extends Lambda implements Function0<ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0 f15350a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Function0 function0) {
            super(0);
            this.f15350a = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ai a() {
            ai viewModelStore = ((aj) this.f15350a.a()).getViewModelStore();
            kotlin.jvm.internal.j.a((Object) viewModelStore, "ownerProducer().viewModelStore");
            return viewModelStore;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PaymentMethod h = PaymentMethodFragment.this.getH();
            if (h != null) {
                PaymentMethodFragment.this.h().a(h);
                androidx.navigation.fragment.b.a(PaymentMethodFragment.this).c();
            }
        }
    }

    private final void k() {
        f().f11709b.setOnClickListener(new f());
        f().f11708a.setOnClickListener(new g());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f15346a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.fragment.app.e eVar) {
            super(0);
            this.f15346a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ai a() {
            androidx.fragment.app.f fVarRequireActivity = this.f15346a.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            ai viewModelStore = fVarRequireActivity.getViewModelStore();
            kotlin.jvm.internal.j.a((Object) viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<ah.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f15347a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(androidx.fragment.app.e eVar) {
            super(0);
            this.f15347a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ah.b a() {
            androidx.fragment.app.f fVarRequireActivity = this.f15347a.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            ah.b defaultViewModelProviderFactory = fVarRequireActivity.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.j.a((Object) defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            androidx.navigation.fragment.b.a(PaymentMethodFragment.this).a(b.f.lk, false);
        }
    }

    private final void l() {
        g().e().a(getViewLifecycleOwner(), new h());
        g().b().a(getViewLifecycleOwner(), new i());
        g().c().a(getViewLifecycleOwner(), new j());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class h<T> implements androidx.lifecycle.x<String> {
        h() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            if (str != null) {
                UiHelper uiHelper = UiHelper.f16652a;
                kb kbVarF = PaymentMethodFragment.this.f();
                kotlin.jvm.internal.j.a((Object) kbVarF, "binding");
                ConstraintLayout constraintLayoutA = kbVarF.a();
                kotlin.jvm.internal.j.a((Object) constraintLayoutA, "binding.root");
                uiHelper.a(constraintLayoutA, str);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "list", BuildConfig.FLAVOR, "Lid/anteraja/maa/agent/model/PaymentMethod;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class i<T> implements androidx.lifecycle.x<List<? extends PaymentMethod>> {
        i() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(List<PaymentMethod> list) {
            if (list != null) {
                PaymentMethodAdapter paymentMethodAdapterA = PaymentMethodFragment.this.a();
                if (list == null) {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.ArrayList<id.anteraja.maa.agent.model.PaymentMethod> /* = java.util.ArrayList<id.anteraja.maa.agent.model.PaymentMethod> */");
                }
                paymentMethodAdapterA.a((ArrayList<PaymentMethod>) list);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class j<T> implements androidx.lifecycle.x<Boolean> {
        j() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            if (kotlin.jvm.internal.j.a((Object) bool, (Object) true)) {
                PaymentMethodFragment.this.a(true);
            } else {
                PaymentMethodFragment.this.a(false);
            }
        }
    }

    public final void d() {
        if (kotlin.jvm.internal.j.a((Object) h().e().a(), (Object) "MAA_BIZA")) {
            g().f();
        } else {
            g().g();
        }
    }

    private final void m() {
        b.a aVarA = com.b.a.d.a(f().f11710c);
        PaymentMethodAdapter paymentMethodAdapter = this.f15343b;
        if (paymentMethodAdapter == null) {
            kotlin.jvm.internal.j.b("listAdapter");
        }
        com.b.a.b bVarA = aVarA.a(paymentMethodAdapter).a(true).c(15).b(false).b(1200).a(5).d(b.g.eg).a();
        kotlin.jvm.internal.j.a((Object) bVarA, "Skeleton.bind(binding.rv…item)\n            .show()");
        this.f15344c = bVarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean z) {
        if (z) {
            return;
        }
        try {
            new Handler().postDelayed(new m(), 1000L);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "run"}, k = 3, mv = {1, 1, 15})
    static final class m implements Runnable {
        m() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            PaymentMethodFragment.this.b().b();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/createordernew/PaymentMethodFragment$listener$1", "Lid/anteraja/maa/agent/view/adapter/PaymentMethodAdapter$ItemListener;", "onSelectPayment", BuildConfig.FLAVOR, "payment", "Lid/anteraja/maa/agent/model/PaymentMethod;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class l implements PaymentMethodAdapter.b {
        l() {
        }

        @Override // id.anteraja.maa.agent.view.adapter.PaymentMethodAdapter.b
        public void a(PaymentMethod paymentMethod) {
            kotlin.jvm.internal.j.c(paymentMethod, "payment");
            PaymentMethodFragment.this.a(paymentMethod);
            FontTextView fontTextView = PaymentMethodFragment.this.f().f11709b;
            kotlin.jvm.internal.j.a((Object) fontTextView, "binding.btnNext");
            fontTextView.setEnabled(true);
        }
    }
}
