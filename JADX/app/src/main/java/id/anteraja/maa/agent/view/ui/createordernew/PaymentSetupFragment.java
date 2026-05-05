package id.anteraja.maa.agent.view.ui.createordernew;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.ae;
import androidx.lifecycle.ah;
import androidx.lifecycle.ai;
import androidx.lifecycle.aj;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.app.MaaAgentLib;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.kd;
import id.anteraja.maa.agent.model.MaaTask;
import id.anteraja.maa.agent.model.PaymentMethod;
import id.anteraja.maa.agent.model.response.MaaRedeemPromoDetail;
import id.anteraja.maa.agent.view.ui.createordernew.q;
import id.anteraja.maa.agent.viewmodel.CreateOrderViewModel;
import id.anteraja.maa.agent.viewmodel.PaymentSetupViewModel;
import id.anteraja.maa.common.app.CommonLib;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000M\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\n\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0016\u001a\u00020\u0017H\u0002J\b\u0010\u0018\u001a\u00020\u0017H\u0002J&\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\u001a\u0010!\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020\u001a2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\b\u0010#\u001a\u00020\u0017H\u0002R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\b\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\b\u001a\u0004\b\u0013\u0010\u0014¨\u0006$"}, d2 = {"Lid/anteraja/maa/agent/view/ui/createordernew/PaymentSetupFragment;", "Landroidx/fragment/app/Fragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentPaymentSetupBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentPaymentSetupBinding;", "binding$delegate", "Lkotlin/Lazy;", "exitListener", "id/anteraja/maa/agent/view/ui/createordernew/PaymentSetupFragment$exitListener$1", "Lid/anteraja/maa/agent/view/ui/createordernew/PaymentSetupFragment$exitListener$1;", "sharedViewModel", "Lid/anteraja/maa/agent/viewmodel/CreateOrderViewModel;", "getSharedViewModel", "()Lid/anteraja/maa/agent/viewmodel/CreateOrderViewModel;", "sharedViewModel$delegate", "viewModel", "Lid/anteraja/maa/agent/viewmodel/PaymentSetupViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/PaymentSetupViewModel;", "viewModel$delegate", "bindViewModel", BuildConfig.FLAVOR, "initView", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "showDialogExit", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class PaymentSetupFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f15359a = {kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(PaymentSetupFragment.class), "binding", "getBinding()Lid/anteraja/maa/agent/databinding/FragmentPaymentSetupBinding;")), kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(PaymentSetupFragment.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/PaymentSetupViewModel;")), kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(PaymentSetupFragment.class), "sharedViewModel", "getSharedViewModel()Lid/anteraja/maa/agent/viewmodel/CreateOrderViewModel;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lazy f15360b = kotlin.i.a(new i());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f15361c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Lazy f15362d;
    private final j e;
    private HashMap f;

    /* JADX INFO: Access modifiers changed from: private */
    public final kd b() {
        Lazy lazy = this.f15360b;
        KProperty kProperty = f15359a[0];
        return (kd) lazy.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PaymentSetupViewModel c() {
        Lazy lazy = this.f15361c;
        KProperty kProperty = f15359a[1];
        return (PaymentSetupViewModel) lazy.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CreateOrderViewModel d() {
        Lazy lazy = this.f15362d;
        KProperty kProperty = f15359a[2];
        return (CreateOrderViewModel) lazy.b();
    }

    public void a() {
        HashMap map = this.f;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        a();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/agent/databinding/FragmentPaymentSetupBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class i extends Lambda implements Function0<kd> {
        i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final kd a() {
            return kd.a(PaymentSetupFragment.this.getLayoutInflater());
        }
    }

    public PaymentSetupFragment() {
        c cVar = new c(this);
        this.f15361c = ae.a(this, kotlin.jvm.internal.t.b(PaymentSetupViewModel.class), new d(cVar), (Function0) null);
        this.f15362d = ae.a(this, kotlin.jvm.internal.t.b(CreateOrderViewModel.class), new a(this), new b(this));
        this.e = new j();
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        kd kdVarB = b();
        kotlin.jvm.internal.j.a((Object) kdVarB, "binding");
        return kdVarB.a();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        e();
        f();
    }

    private final void e() {
        c().a(d().getR());
        ConstraintLayout constraintLayout = b().f11717b;
        kotlin.jvm.internal.j.a((Object) constraintLayout, "binding.btnSubmit");
        PaymentMethod paymentMethodA = d().i().a();
        String paymentCode = paymentMethodA != null ? paymentMethodA.getPaymentCode() : null;
        constraintLayout.setEnabled(!(paymentCode == null || kotlin.text.n.a((CharSequence) paymentCode)));
        List<MaaTask> listA = d().l().a();
        if (listA != null) {
            PaymentSetupViewModel paymentSetupViewModelC = c();
            kotlin.jvm.internal.j.a((Object) listA, "it");
            paymentSetupViewModelC.a(listA);
        }
        b().f11716a.setOnClickListener(new k());
        b().f11719d.setOnClickListener(new l());
        b().f.setOnClickListener(new m());
        b().f11717b.setOnClickListener(new n());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/fragment/app/Fragment;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class c extends Lambda implements Function0<androidx.fragment.app.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f15365a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(androidx.fragment.app.e eVar) {
            super(0);
            this.f15365a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final androidx.fragment.app.e a() {
            return this.f15365a;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class d extends Lambda implements Function0<ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0 f15366a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Function0 function0) {
            super(0);
            this.f15366a = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ai a() {
            ai viewModelStore = ((aj) this.f15366a.a()).getViewModelStore();
            kotlin.jvm.internal.j.a((Object) viewModelStore, "ownerProducer().viewModelStore");
            return viewModelStore;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class k implements View.OnClickListener {
        k() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PaymentSetupFragment.this.g();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class l implements View.OnClickListener {
        l() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (PaymentSetupFragment.this.d().e().a() != null) {
                Integer numA = PaymentSetupFragment.this.c().c().a();
                if (numA == null) {
                    numA = 0;
                }
                q.d dVarA = q.a(numA.intValue());
                kotlin.jvm.internal.j.a((Object) dVarA, "PaymentSetupFragmentDire…el.grandTotal.value ?: 0)");
                androidx.navigation.fragment.b.a(PaymentSetupFragment.this).a(dVarA);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class m implements View.OnClickListener {
        m() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            androidx.navigation.o oVarA = q.a();
            kotlin.jvm.internal.j.a((Object) oVarA, "PaymentSetupFragmentDire…FragmentToPromoFragment()");
            androidx.navigation.fragment.b.a(PaymentSetupFragment.this).a(oVarA);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class n implements View.OnClickListener {
        n() {
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            String pmPathImage;
            String pmPathImage2;
            String pmPathImage3;
            String pmPathImage4;
            if (view != null) {
                PaymentMethod paymentMethodA = PaymentSetupFragment.this.d().i().a();
                String paymentCode = paymentMethodA != null ? paymentMethodA.getPaymentCode() : null;
                if (paymentCode != null) {
                    String str = "http://35.198.223.219:8080/aca/assets/bayar/ovo.png";
                    String str2 = "http://35.198.223.219:8080/aca/assets/bayar/SakuAja.png";
                    switch (paymentCode.hashCode()) {
                        case 47664:
                            if (paymentCode.equals("000")) {
                                Integer numA = PaymentSetupFragment.this.c().c().a();
                                if (numA == null) {
                                    numA = 0;
                                }
                                int iIntValue = numA.intValue();
                                PaymentMethod paymentMethodA2 = PaymentSetupFragment.this.d().i().a();
                                if (paymentMethodA2 != null && (pmPathImage = paymentMethodA2.getPmPathImage()) != null) {
                                    str2 = pmPathImage;
                                }
                                q.a aVarA = q.a(iIntValue, str2, "MAA_BIZA");
                                kotlin.jvm.internal.j.a((Object) aVarA, "PaymentSetupFragmentDire…uAja.png\", PLATFORM_BIZA)");
                                androidx.navigation.fragment.b.a(PaymentSetupFragment.this).a(aVarA);
                                return;
                            }
                            break;
                        case 47665:
                            if (paymentCode.equals("001")) {
                                Integer numA2 = PaymentSetupFragment.this.c().c().a();
                                if (numA2 == null) {
                                    numA2 = 0;
                                }
                                int iIntValue2 = numA2.intValue();
                                PaymentMethod paymentMethodA3 = PaymentSetupFragment.this.d().i().a();
                                if (paymentMethodA3 != null && (pmPathImage2 = paymentMethodA3.getPmPathImage()) != null) {
                                    str = pmPathImage2;
                                }
                                q.c cVarA = q.a(iIntValue2, str);
                                kotlin.jvm.internal.j.a((Object) cVarA, "PaymentSetupFragmentDire…ca/assets/bayar/ovo.png\")");
                                androidx.navigation.fragment.b.a(PaymentSetupFragment.this).a(cVarA);
                                return;
                            }
                            break;
                        case 47668:
                            if (paymentCode.equals("004")) {
                                Integer numA3 = PaymentSetupFragment.this.c().c().a();
                                if (numA3 == null) {
                                    numA3 = 0;
                                }
                                int iIntValue3 = numA3.intValue();
                                PaymentMethod paymentMethodA4 = PaymentSetupFragment.this.d().i().a();
                                if (paymentMethodA4 != null && (pmPathImage3 = paymentMethodA4.getPmPathImage()) != null) {
                                    str2 = pmPathImage3;
                                }
                                q.a aVarA2 = q.a(iIntValue3, str2, "MAA_MAA");
                                kotlin.jvm.internal.j.a((Object) aVarA2, "PaymentSetupFragmentDire…kuAja.png\", PLATFORM_MAA)");
                                androidx.navigation.fragment.b.a(PaymentSetupFragment.this).a(aVarA2);
                                return;
                            }
                            break;
                        case 47670:
                            if (paymentCode.equals("006")) {
                                Integer numA4 = PaymentSetupFragment.this.c().c().a();
                                if (numA4 == null) {
                                    numA4 = 0;
                                }
                                q.b bVarB = q.b(numA4.intValue());
                                kotlin.jvm.internal.j.a((Object) bVarB, "PaymentSetupFragmentDire…el.grandTotal.value ?: 0)");
                                androidx.navigation.fragment.b.a(PaymentSetupFragment.this).a(bVarB);
                                return;
                            }
                            break;
                        case 47695:
                            if (paymentCode.equals("010")) {
                                return;
                            }
                            break;
                        case 47730:
                            if (paymentCode.equals("024")) {
                                Integer numA5 = PaymentSetupFragment.this.c().c().a();
                                if (numA5 == null) {
                                    numA5 = 0;
                                }
                                int iIntValue4 = numA5.intValue();
                                PaymentMethod paymentMethodA5 = PaymentSetupFragment.this.d().i().a();
                                if (paymentMethodA5 != null && (pmPathImage4 = paymentMethodA5.getPmPathImage()) != null) {
                                    str = pmPathImage4;
                                }
                                q.c cVarA2 = q.a(iIntValue4, str);
                                kotlin.jvm.internal.j.a((Object) cVarA2, "PaymentSetupFragmentDire…ca/assets/bayar/ovo.png\")");
                                androidx.navigation.fragment.b.a(PaymentSetupFragment.this).a(cVarA2);
                                return;
                            }
                            break;
                    }
                }
                UiHelper uiHelper = UiHelper.f16652a;
                kd kdVarB = PaymentSetupFragment.this.b();
                kotlin.jvm.internal.j.a((Object) kdVarB, "binding");
                ConstraintLayout constraintLayoutA = kdVarB.a();
                kotlin.jvm.internal.j.a((Object) constraintLayoutA, "binding.root");
                uiHelper.a(constraintLayoutA, "Invalid Payment Method");
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f15363a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.fragment.app.e eVar) {
            super(0);
            this.f15363a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ai a() {
            androidx.fragment.app.f fVarRequireActivity = this.f15363a.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            ai viewModelStore = fVarRequireActivity.getViewModelStore();
            kotlin.jvm.internal.j.a((Object) viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<ah.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f15364a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(androidx.fragment.app.e eVar) {
            super(0);
            this.f15364a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ah.b a() {
            androidx.fragment.app.f fVarRequireActivity = this.f15364a.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            ah.b defaultViewModelProviderFactory = fVarRequireActivity.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.j.a((Object) defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    private final void f() {
        d().i().a(getViewLifecycleOwner(), new e());
        d().j().a(getViewLifecycleOwner(), new f());
        c().b().a(getViewLifecycleOwner(), new g());
        c().c().a(getViewLifecycleOwner(), new h());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/PaymentMethod;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements androidx.lifecycle.x<PaymentMethod> {
        e() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(PaymentMethod paymentMethod) {
            if (paymentMethod != null) {
                com.bumptech.glide.b.b(new CommonLib().a()).a(paymentMethod.getPmPathImage()).a((com.bumptech.glide.f.a<?>) new com.bumptech.glide.f.f().a(100, 100)).a((ImageView) PaymentSetupFragment.this.b().y);
                FontTextView fontTextView = PaymentSetupFragment.this.b().G;
                kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvWalletName");
                fontTextView.setText(paymentMethod.getPaymentMethod());
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaRedeemPromoDetail;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements androidx.lifecycle.x<MaaRedeemPromoDetail> {
        f() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(MaaRedeemPromoDetail maaRedeemPromoDetail) {
            if (maaRedeemPromoDetail != null) {
                PaymentSetupFragment.this.c().a(maaRedeemPromoDetail);
                FontTextView fontTextView = PaymentSetupFragment.this.b().E;
                kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvPromo");
                String promoCode = maaRedeemPromoDetail.getPromoCode();
                Objects.requireNonNull(promoCode, "null cannot be cast to non-null type java.lang.String");
                String upperCase = promoCode.toUpperCase();
                kotlin.jvm.internal.j.b(upperCase, "(this as java.lang.String).toUpperCase()");
                fontTextView.setText(upperCase);
                FontTextView fontTextView2 = PaymentSetupFragment.this.b().m;
                kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.ftDiscount");
                fontTextView2.setText(PaymentSetupFragment.this.getString(b.l.bd, StringUtils.f16651a.d(String.valueOf((int) maaRedeemPromoDetail.getTotalPromo()))));
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Integer;)V"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements androidx.lifecycle.x<Integer> {
        g() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Integer num) {
            FontTextView fontTextView = PaymentSetupFragment.this.b().u;
            kotlin.jvm.internal.j.a((Object) fontTextView, "binding.ftSubTotal");
            fontTextView.setText(MaaAgentLib.f11181c.a().getString(b.l.bd, StringUtils.f16651a.d(String.valueOf(num.intValue()))));
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Integer;)V"}, k = 3, mv = {1, 1, 15})
    static final class h<T> implements androidx.lifecycle.x<Integer> {
        h() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Integer num) {
            FontTextView fontTextView = PaymentSetupFragment.this.b().o;
            kotlin.jvm.internal.j.a((Object) fontTextView, "binding.ftGrandTotal");
            fontTextView.setText(MaaAgentLib.f11181c.a().getString(b.l.bd, StringUtils.f16651a.d(String.valueOf(num.intValue()))));
            FontTextView fontTextView2 = PaymentSetupFragment.this.b().w;
            kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.grandTotal");
            fontTextView2.setText(MaaAgentLib.f11181c.a().getString(b.l.bd, StringUtils.f16651a.d(String.valueOf(num.intValue()))));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g() {
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        androidx.fragment.app.f fVar = fVarRequireActivity;
        Integer numValueOf = Integer.valueOf(b.e.v);
        String string = getString(b.l.bX);
        kotlin.jvm.internal.j.a((Object) string, "getString(R.string.msg_exit_create_order)");
        String string2 = getString(b.l.C);
        kotlin.jvm.internal.j.a((Object) string2, "getString(R.string.maa_btn_yes)");
        String string3 = getString(b.l.z);
        kotlin.jvm.internal.j.a((Object) string3, "getString(R.string.maa_btn_no)");
        id.anteraja.maa.common.utils.m.b(fVar, true, numValueOf, string, string2, string3, false, this.e);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/createordernew/PaymentSetupFragment$exitListener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class j implements CustomDialogListener {
        j() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (p.$EnumSwitchMapping$0[button.ordinal()] != 1) {
                return;
            }
            PaymentSetupFragment.this.requireActivity().finish();
        }
    }
}
