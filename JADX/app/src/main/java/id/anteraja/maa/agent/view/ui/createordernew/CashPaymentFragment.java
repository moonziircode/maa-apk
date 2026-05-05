package id.anteraja.maa.agent.view.ui.createordernew;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.fragment.app.ae;
import androidx.lifecycle.ah;
import androidx.lifecycle.ai;
import androidx.lifecycle.aj;
import androidx.navigation.NavArgsLazy;
import com.google.android.material.textfield.TextInputLayout;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.jy;
import id.anteraja.maa.agent.model.MaaTask;
import id.anteraja.maa.agent.view.ui.createordernew.f;
import id.anteraja.maa.agent.viewmodel.CreateOrderViewModel;
import id.anteraja.maa.agent.viewmodel.PaymentViewModel;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.utils.Button;
import id.anteraja.maa.common.utils.CustomDialogListener;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.common.utils.ui.FontEditText;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0002\u0010\u0013\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001f\u001a\u00020 H\u0002J\b\u0010!\u001a\u00020 H\u0002J\b\u0010\"\u001a\u00020 H\u0002J\b\u0010#\u001a\u00020 H\u0002J&\u0010$\u001a\u0004\u0018\u00010%2\u0006\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)2\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J\u001a\u0010,\u001a\u00020 2\u0006\u0010-\u001a\u00020%2\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J\b\u0010.\u001a\u00020 H\u0002R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u0010\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0011R\u0010\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0014R\u001b\u0010\u0015\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u000e\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001a\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u000e\u001a\u0004\b\u001c\u0010\u001d¨\u0006/"}, d2 = {"Lid/anteraja/maa/agent/view/ui/createordernew/CashPaymentFragment;", "Landroidx/fragment/app/Fragment;", "()V", "args", "Lid/anteraja/maa/agent/view/ui/createordernew/CashPaymentFragmentArgs;", "getArgs", "()Lid/anteraja/maa/agent/view/ui/createordernew/CashPaymentFragmentArgs;", "args$delegate", "Landroidx/navigation/NavArgsLazy;", "binding", "Lid/anteraja/maa/agent/databinding/FragmentPaymentCashBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentPaymentCashBinding;", "binding$delegate", "Lkotlin/Lazy;", "exitListener", "id/anteraja/maa/agent/view/ui/createordernew/CashPaymentFragment$exitListener$1", "Lid/anteraja/maa/agent/view/ui/createordernew/CashPaymentFragment$exitListener$1;", "opTextWatcher", "id/anteraja/maa/agent/view/ui/createordernew/CashPaymentFragment$opTextWatcher$1", "Lid/anteraja/maa/agent/view/ui/createordernew/CashPaymentFragment$opTextWatcher$1;", "sharedViewModel", "Lid/anteraja/maa/agent/viewmodel/CreateOrderViewModel;", "getSharedViewModel", "()Lid/anteraja/maa/agent/viewmodel/CreateOrderViewModel;", "sharedViewModel$delegate", "viewModel", "Lid/anteraja/maa/agent/viewmodel/PaymentViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/PaymentViewModel;", "viewModel$delegate", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "checkPaymentValid", "initView", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "showDialogExit", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class CashPaymentFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f15240a = {kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(CashPaymentFragment.class), "binding", "getBinding()Lid/anteraja/maa/agent/databinding/FragmentPaymentCashBinding;")), kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(CashPaymentFragment.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/PaymentViewModel;")), kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(CashPaymentFragment.class), "sharedViewModel", "getSharedViewModel()Lid/anteraja/maa/agent/viewmodel/CreateOrderViewModel;")), kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(CashPaymentFragment.class), "args", "getArgs()Lid/anteraja/maa/agent/view/ui/createordernew/CashPaymentFragmentArgs;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lazy f15241b = kotlin.i.a(new k());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f15242c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Lazy f15243d;
    private final NavArgsLazy e;
    private final m f;
    private final l g;
    private HashMap h;

    /* JADX INFO: Access modifiers changed from: private */
    public final jy b() {
        Lazy lazy = this.f15241b;
        KProperty kProperty = f15240a[0];
        return (jy) lazy.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PaymentViewModel c() {
        Lazy lazy = this.f15242c;
        KProperty kProperty = f15240a[1];
        return (PaymentViewModel) lazy.b();
    }

    private final CreateOrderViewModel d() {
        Lazy lazy = this.f15243d;
        KProperty kProperty = f15240a[2];
        return (CreateOrderViewModel) lazy.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final id.anteraja.maa.agent.view.ui.createordernew.e e() {
        NavArgsLazy navArgsLazy = this.e;
        KProperty kProperty = f15240a[3];
        return (id.anteraja.maa.agent.view.ui.createordernew.e) navArgsLazy.b();
    }

    public void a() {
        HashMap map = this.h;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        a();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/agent/databinding/FragmentPaymentCashBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class k extends Lambda implements Function0<jy> {
        k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final jy a() {
            return jy.a(CashPaymentFragment.this.getLayoutInflater());
        }
    }

    public CashPaymentFragment() {
        d dVar = new d(this);
        this.f15242c = ae.a(this, kotlin.jvm.internal.t.b(PaymentViewModel.class), new e(dVar), (Function0) null);
        this.f15243d = ae.a(this, kotlin.jvm.internal.t.b(CreateOrderViewModel.class), new a(this), new b(this));
        this.e = new NavArgsLazy(kotlin.jvm.internal.t.b(id.anteraja.maa.agent.view.ui.createordernew.e.class), new c(this));
        this.f = new m();
        this.g = new l();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroid/os/Bundle;", "Args", "Landroidx/navigation/NavArgs;", "invoke", "androidx/navigation/fragment/FragmentNavArgsLazyKt$navArgs$1"}, k = 3, mv = {1, 1, 15})
    public static final class c extends Lambda implements Function0<Bundle> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f15246a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(androidx.fragment.app.e eVar) {
            super(0);
            this.f15246a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Bundle a() {
            Bundle arguments = this.f15246a.getArguments();
            if (arguments != null) {
                return arguments;
            }
            throw new IllegalStateException("Fragment " + this.f15246a + " has null arguments");
        }
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        jy jyVarB = b();
        kotlin.jvm.internal.j.a((Object) jyVarB, "binding");
        jyVarB.a((androidx.lifecycle.p) this);
        jy jyVarB2 = b();
        kotlin.jvm.internal.j.a((Object) jyVarB2, "binding");
        jyVarB2.a(c());
        jy jyVarB3 = b();
        kotlin.jvm.internal.j.a((Object) jyVarB3, "binding");
        return jyVarB3.d();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        h();
        g();
        f();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/fragment/app/Fragment;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class d extends Lambda implements Function0<androidx.fragment.app.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f15247a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(androidx.fragment.app.e eVar) {
            super(0);
            this.f15247a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final androidx.fragment.app.e a() {
            return this.f15247a;
        }
    }

    private final void f() {
        List<MaaTask> listA = d().l().a();
        if (listA != null) {
            PaymentViewModel paymentViewModelC = c();
            kotlin.jvm.internal.j.a((Object) listA, "it");
            paymentViewModelC.a(listA, e().a(), d().j().a());
        } else {
            UiHelper uiHelper = UiHelper.f16652a;
            jy jyVarB = b();
            kotlin.jvm.internal.j.a((Object) jyVarB, "binding");
            View viewD = jyVarB.d();
            kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
            uiHelper.a(viewD, "Opps! TaskCode is empty");
        }
        if (kotlin.jvm.internal.j.a((Object) e().c(), (Object) "MAA_BIZA")) {
            TextInputLayout textInputLayout = b().k;
            kotlin.jvm.internal.j.a((Object) textInputLayout, "binding.tilCash");
            textInputLayout.setVisibility(8);
            b().i.setText("Invoice");
        } else {
            TextInputLayout textInputLayout2 = b().k;
            kotlin.jvm.internal.j.a((Object) textInputLayout2, "binding.tilCash");
            textInputLayout2.setVisibility(0);
            b().i.setText("Cash");
        }
        com.bumptech.glide.b.b(new CommonLib().a()).a(e().b()).a((com.bumptech.glide.f.a<?>) new com.bumptech.glide.f.f().a(100, 100)).a((ImageView) b().g);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class e extends Lambda implements Function0<ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0 f15248a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Function0 function0) {
            super(0);
            this.f15248a = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ai a() {
            ai viewModelStore = ((aj) this.f15248a.a()).getViewModelStore();
            kotlin.jvm.internal.j.a((Object) viewModelStore, "ownerProducer().viewModelStore");
            return viewModelStore;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f15244a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.fragment.app.e eVar) {
            super(0);
            this.f15244a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ai a() {
            androidx.fragment.app.f fVarRequireActivity = this.f15244a.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            ai viewModelStore = fVarRequireActivity.getViewModelStore();
            kotlin.jvm.internal.j.a((Object) viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<ah.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f15245a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(androidx.fragment.app.e eVar) {
            super(0);
            this.f15245a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ah.b a() {
            androidx.fragment.app.f fVarRequireActivity = this.f15245a.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            ah.b defaultViewModelProviderFactory = fVarRequireActivity.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.j.a((Object) defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    private final void g() {
        c().h().a(getViewLifecycleOwner(), new h());
        c().c().a(getViewLifecycleOwner(), new i());
        c().b().a(getViewLifecycleOwner(), new j());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class h<T> implements androidx.lifecycle.x<String> {
        h() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            if (str != null) {
                f.a aVarA = id.anteraja.maa.agent.view.ui.createordernew.f.a(str);
                kotlin.jvm.internal.j.a((Object) aVarA, "CashPaymentFragmentDirec…FragmentToAlertDialog(it)");
                androidx.navigation.fragment.b.a(CashPaymentFragment.this).a(aVarA);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class i<T> implements androidx.lifecycle.x<Boolean> {
        i() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                f.b bVarA = id.anteraja.maa.agent.view.ui.createordernew.f.a(CashPaymentFragment.this.getString(b.l.bn), CashPaymentFragment.this.getString(b.l.cb));
                kotlin.jvm.internal.j.a((Object) bVarA, "CashPaymentFragmentDirec…ayment_instruction_note))");
                androidx.navigation.fragment.b.a(CashPaymentFragment.this).a(bVarA);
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
            if (bool != null) {
                if (bool.booleanValue()) {
                    ProgressBar progressBar = CashPaymentFragment.this.b().j;
                    kotlin.jvm.internal.j.a((Object) progressBar, "binding.loading");
                    progressBar.setVisibility(0);
                    FontTextView fontTextView = CashPaymentFragment.this.b().f11701d;
                    kotlin.jvm.internal.j.a((Object) fontTextView, "binding.btnSubmit");
                    fontTextView.setEnabled(false);
                    FontTextView fontTextView2 = CashPaymentFragment.this.b().f11701d;
                    kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.btnSubmit");
                    fontTextView2.setText(BuildConfig.FLAVOR);
                    return;
                }
                ProgressBar progressBar2 = CashPaymentFragment.this.b().j;
                kotlin.jvm.internal.j.a((Object) progressBar2, "binding.loading");
                progressBar2.setVisibility(8);
                FontTextView fontTextView3 = CashPaymentFragment.this.b().f11701d;
                kotlin.jvm.internal.j.a((Object) fontTextView3, "binding.btnSubmit");
                fontTextView3.setEnabled(true);
                FontTextView fontTextView4 = CashPaymentFragment.this.b().f11701d;
                kotlin.jvm.internal.j.a((Object) fontTextView4, "binding.btnSubmit");
                fontTextView4.setText("Bayar");
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CashPaymentFragment.this.j();
        }
    }

    private final void h() {
        b().f11700c.setOnClickListener(new f());
        b().f11701d.setOnClickListener(new g());
        b().f.addTextChangedListener(this.f);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PaymentViewModel paymentViewModelC = CashPaymentFragment.this.c();
            FontEditText fontEditText = CashPaymentFragment.this.b().f;
            kotlin.jvm.internal.j.a((Object) fontEditText, "binding.etOptName");
            String strValueOf = String.valueOf(fontEditText.getText());
            String strC = CashPaymentFragment.this.e().c();
            kotlin.jvm.internal.j.a((Object) strC, "args.platform");
            paymentViewModelC.b(strValueOf, strC);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J*\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J*\u0010\f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000e"}, d2 = {"id/anteraja/maa/agent/view/ui/createordernew/CashPaymentFragment$opTextWatcher$1", "Landroid/text/TextWatcher;", "afterTextChanged", BuildConfig.FLAVOR, "s", "Landroid/text/Editable;", "beforeTextChanged", BuildConfig.FLAVOR, "start", BuildConfig.FLAVOR, "count", "after", "onTextChanged", "before", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class m implements TextWatcher {
        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
        }

        m() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s) {
            CashPaymentFragment.this.i();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void i() {
        /*
            r8 = this;
            id.anteraja.maa.agent.view.ui.createordernew.e r0 = r8.e()
            java.lang.String r0 = r0.c()
            int r1 = r0.hashCode()
            r2 = 561275264(0x21746180, float:8.2799456E-19)
            r3 = 3
            java.lang.String r4 = "binding.etOptName"
            java.lang.String r5 = "binding.btnSubmit"
            r6 = 1
            r7 = 0
            if (r1 == r2) goto L6c
            r2 = 1542136603(0x5beb231b, float:1.3237044E17)
            if (r1 == r2) goto L1f
            goto L99
        L1f:
            java.lang.String r1 = "MAA_MAA"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L99
            id.anteraja.maa.agent.b.jy r0 = r8.b()
            id.anteraja.maa.common.utils.ui.FontTextView r0 = r0.f11701d
            kotlin.jvm.internal.j.a(r0, r5)
            id.anteraja.maa.agent.b.jy r1 = r8.b()
            id.anteraja.maa.common.utils.ui.FontEditText r1 = r1.f
            kotlin.jvm.internal.j.a(r1, r4)
            android.text.Editable r1 = r1.getText()
            if (r1 == 0) goto L44
            int r1 = r1.length()
            goto L45
        L44:
            r1 = 0
        L45:
            if (r1 < r3) goto L67
            id.anteraja.maa.agent.b.jy r1 = r8.b()
            id.anteraja.maa.common.utils.ui.FontEditText r1 = r1.e
            java.lang.String r2 = "binding.etCash"
            kotlin.jvm.internal.j.a(r1, r2)
            android.text.Editable r1 = r1.getText()
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            if (r1 == 0) goto L63
            boolean r1 = kotlin.text.n.a(r1)
            if (r1 == 0) goto L61
            goto L63
        L61:
            r1 = 0
            goto L64
        L63:
            r1 = 1
        L64:
            if (r1 != 0) goto L67
            goto L68
        L67:
            r6 = 0
        L68:
            r0.setEnabled(r6)
            goto L99
        L6c:
            java.lang.String r1 = "MAA_BIZA"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L99
            id.anteraja.maa.agent.b.jy r0 = r8.b()
            id.anteraja.maa.common.utils.ui.FontTextView r0 = r0.f11701d
            kotlin.jvm.internal.j.a(r0, r5)
            id.anteraja.maa.agent.b.jy r1 = r8.b()
            id.anteraja.maa.common.utils.ui.FontEditText r1 = r1.f
            kotlin.jvm.internal.j.a(r1, r4)
            android.text.Editable r1 = r1.getText()
            if (r1 == 0) goto L91
            int r1 = r1.length()
            goto L92
        L91:
            r1 = 0
        L92:
            if (r1 < r3) goto L95
            goto L96
        L95:
            r6 = 0
        L96:
            r0.setEnabled(r6)
        L99:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.view.ui.createordernew.CashPaymentFragment.i():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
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
        id.anteraja.maa.common.utils.m.b(fVar, true, numValueOf, string, string2, string3, false, this.g);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/createordernew/CashPaymentFragment$exitListener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class l implements CustomDialogListener {
        l() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (id.anteraja.maa.agent.view.ui.createordernew.d.$EnumSwitchMapping$0[button.ordinal()] != 1) {
                return;
            }
            CashPaymentFragment.this.requireActivity().finish();
        }
    }
}
