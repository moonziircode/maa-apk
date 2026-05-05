package id.anteraja.maa.agent.view.ui.paymentclaim;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.ae;
import androidx.lifecycle.ah;
import androidx.lifecycle.ai;
import androidx.lifecycle.x;
import androidx.navigation.o;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.jx;
import id.anteraja.maa.agent.model.MaaDropoffItem;
import id.anteraja.maa.agent.model.MaaTask;
import id.anteraja.maa.agent.model.PaymentMethod;
import id.anteraja.maa.agent.model.response.MaaRedeemPromoDetail;
import id.anteraja.maa.agent.view.ui.paymentclaim.d;
import id.anteraja.maa.agent.viewmodel.PaymentClaimViewModel;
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
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.t;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000M\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\n\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0002J\b\u0010\u0013\u001a\u00020\u0012H\u0002J\b\u0010\u0014\u001a\u00020\u0012H\u0002J\u0010\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\b\u0010\u001b\u001a\u00020\u0012H\u0002J&\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\b\u0010$\u001a\u00020\u0012H\u0016J\u001a\u0010%\u001a\u00020\u00122\u0006\u0010&\u001a\u00020\u001d2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\b\u001a\u0004\b\u000e\u0010\u000f¨\u0006'"}, d2 = {"Lid/anteraja/maa/agent/view/ui/paymentclaim/OrderDetailsClaimFragment;", "Landroidx/fragment/app/Fragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentOrderDetailsClaimBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentOrderDetailsClaimBinding;", "binding$delegate", "Lkotlin/Lazy;", "exitListener", "id/anteraja/maa/agent/view/ui/paymentclaim/OrderDetailsClaimFragment$exitListener$1", "Lid/anteraja/maa/agent/view/ui/paymentclaim/OrderDetailsClaimFragment$exitListener$1;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/PaymentClaimViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/PaymentClaimViewModel;", "viewModel$delegate", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "createExitDialog", "initItem", "task", "Lid/anteraja/maa/agent/model/MaaTask;", "initRec", "initSender", "initService", "initView", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "onViewCreated", "view", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class OrderDetailsClaimFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f15916a = {t.a(new r(t.b(OrderDetailsClaimFragment.class), "binding", "getBinding()Lid/anteraja/maa/agent/databinding/FragmentOrderDetailsClaimBinding;")), t.a(new r(t.b(OrderDetailsClaimFragment.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/PaymentClaimViewModel;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lazy f15917b = kotlin.i.a(new m());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f15918c = ae.a(this, t.b(PaymentClaimViewModel.class), new a(this), new b(this));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final n f15919d = new n();
    private HashMap e;

    /* JADX INFO: Access modifiers changed from: private */
    public final jx b() {
        Lazy lazy = this.f15917b;
        KProperty kProperty = f15916a[0];
        return (jx) lazy.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PaymentClaimViewModel c() {
        Lazy lazy = this.f15918c;
        KProperty kProperty = f15916a[1];
        return (PaymentClaimViewModel) lazy.b();
    }

    public void a() {
        HashMap map = this.e;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        a();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/agent/databinding/FragmentOrderDetailsClaimBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class m extends Lambda implements Function0<jx> {
        m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final jx a() {
            return jx.a(OrderDetailsClaimFragment.this.getLayoutInflater());
        }
    }

    public OrderDetailsClaimFragment() {
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        jx jxVarB = b();
        kotlin.jvm.internal.j.a((Object) jxVarB, "binding");
        return jxVarB.a();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        d();
        f();
        e();
    }

    private final void d() {
        FontTextView fontTextView = b().aq;
        kotlin.jvm.internal.j.a((Object) fontTextView, "binding.toolbarTitle");
        fontTextView.setText("Detail Order");
        c().v();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            OrderDetailsClaimFragment.this.g();
        }
    }

    private final void e() {
        b().f11696a.setOnClickListener(new c());
        b().A.setOnClickListener(new d());
        b().g.setOnClickListener(new e());
        b().i.setOnClickListener(new f());
        b().f11697b.setOnClickListener(new g());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            o oVarA = id.anteraja.maa.agent.view.ui.paymentclaim.d.a();
            kotlin.jvm.internal.j.a((Object) oVarA, "OrderDetailsClaimFragmen…derDetailsToItemDetails()");
            androidx.navigation.fragment.b.a(OrderDetailsClaimFragment.this).a(oVarA);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaTask maaTaskA = OrderDetailsClaimFragment.this.c().b().a();
            d.C0245d c0245dA = id.anteraja.maa.agent.view.ui.paymentclaim.d.a(maaTaskA != null ? (int) maaTaskA.getDeliveryPrice() : 0);
            kotlin.jvm.internal.j.a((Object) c0245dA, "OrderDetailsClaimFragmen…iveryPrice?.toInt() ?: 0)");
            androidx.navigation.fragment.b.a(OrderDetailsClaimFragment.this).a(c0245dA);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            o oVarB = id.anteraja.maa.agent.view.ui.paymentclaim.d.b();
            kotlin.jvm.internal.j.a((Object) oVarB, "OrderDetailsClaimFragmen…FragmentToPromoFragment()");
            androidx.navigation.fragment.b.a(OrderDetailsClaimFragment.this).a(oVarB);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f15920a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.fragment.app.e eVar) {
            super(0);
            this.f15920a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ai a() {
            androidx.fragment.app.f fVarRequireActivity = this.f15920a.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            ai viewModelStore = fVarRequireActivity.getViewModelStore();
            kotlin.jvm.internal.j.a((Object) viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<ah.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f15921a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(androidx.fragment.app.e eVar) {
            super(0);
            this.f15921a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ah.b a() {
            androidx.fragment.app.f fVarRequireActivity = this.f15921a.requireActivity();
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

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            String pmPathImage;
            String pmPathImage2;
            String pmPathImage3;
            String pmPathImage4;
            PaymentMethod paymentMethodA = OrderDetailsClaimFragment.this.c().s().a();
            if (paymentMethodA == null || paymentMethodA.getPaymentCode() == null) {
                UiHelper uiHelper = UiHelper.f16652a;
                jx jxVarB = OrderDetailsClaimFragment.this.b();
                kotlin.jvm.internal.j.a((Object) jxVarB, "binding");
                ConstraintLayout constraintLayoutA = jxVarB.a();
                kotlin.jvm.internal.j.a((Object) constraintLayoutA, "binding.root");
                uiHelper.a(constraintLayoutA, "Pilih metode pembayaran");
            }
            PaymentMethod paymentMethodA2 = OrderDetailsClaimFragment.this.c().s().a();
            String paymentCode = paymentMethodA2 != null ? paymentMethodA2.getPaymentCode() : null;
            if (paymentCode == null) {
                return;
            }
            String str = "http://35.198.223.219:8080/aca/assets/bayar/ovo.png";
            String str2 = "http://35.198.223.219:8080/aca/assets/bayar/SakuAja.png";
            switch (paymentCode.hashCode()) {
                case 47664:
                    if (paymentCode.equals("000")) {
                        int q = (int) OrderDetailsClaimFragment.this.c().getQ();
                        PaymentMethod paymentMethodA3 = OrderDetailsClaimFragment.this.c().s().a();
                        if (paymentMethodA3 != null && (pmPathImage = paymentMethodA3.getPmPathImage()) != null) {
                            str2 = pmPathImage;
                        }
                        d.a aVarA = id.anteraja.maa.agent.view.ui.paymentclaim.d.a(q, str2, "MAA_BIZA");
                        kotlin.jvm.internal.j.a((Object) aVarA, "OrderDetailsClaimFragmen…                        )");
                        androidx.navigation.fragment.b.a(OrderDetailsClaimFragment.this).a(aVarA);
                    }
                    break;
                case 47665:
                    if (paymentCode.equals("001")) {
                        int q2 = (int) OrderDetailsClaimFragment.this.c().getQ();
                        PaymentMethod paymentMethodA4 = OrderDetailsClaimFragment.this.c().s().a();
                        if (paymentMethodA4 != null && (pmPathImage2 = paymentMethodA4.getPmPathImage()) != null) {
                            str = pmPathImage2;
                        }
                        d.c cVarA = id.anteraja.maa.agent.view.ui.paymentclaim.d.a(q2, str);
                        kotlin.jvm.internal.j.a((Object) cVarA, "OrderDetailsClaimFragmen…ca/assets/bayar/ovo.png\")");
                        androidx.navigation.fragment.b.a(OrderDetailsClaimFragment.this).a(cVarA);
                    }
                    break;
                case 47668:
                    if (paymentCode.equals("004")) {
                        int q3 = (int) OrderDetailsClaimFragment.this.c().getQ();
                        PaymentMethod paymentMethodA5 = OrderDetailsClaimFragment.this.c().s().a();
                        if (paymentMethodA5 != null && (pmPathImage3 = paymentMethodA5.getPmPathImage()) != null) {
                            str2 = pmPathImage3;
                        }
                        d.a aVarA2 = id.anteraja.maa.agent.view.ui.paymentclaim.d.a(q3, str2, "MAA_MAA");
                        kotlin.jvm.internal.j.a((Object) aVarA2, "OrderDetailsClaimFragmen…                        )");
                        androidx.navigation.fragment.b.a(OrderDetailsClaimFragment.this).a(aVarA2);
                    }
                    break;
                case 47670:
                    if (paymentCode.equals("006")) {
                        OrderDetailsClaimFragment.this.c().getQ();
                        OrderDetailsClaimFragment.this.c().a(null, null, null);
                    }
                    break;
                case 47695:
                    paymentCode.equals("010");
                    break;
                case 47730:
                    if (paymentCode.equals("024")) {
                        int q4 = (int) OrderDetailsClaimFragment.this.c().getQ();
                        PaymentMethod paymentMethodA6 = OrderDetailsClaimFragment.this.c().s().a();
                        if (paymentMethodA6 != null && (pmPathImage4 = paymentMethodA6.getPmPathImage()) != null) {
                            str = pmPathImage4;
                        }
                        d.c cVarA2 = id.anteraja.maa.agent.view.ui.paymentclaim.d.a(q4, str);
                        kotlin.jvm.internal.j.a((Object) cVarA2, "OrderDetailsClaimFragmen…ca/assets/bayar/ovo.png\")");
                        androidx.navigation.fragment.b.a(OrderDetailsClaimFragment.this).a(cVarA2);
                    }
                    break;
            }
        }
    }

    private final void f() {
        c().j().a(getViewLifecycleOwner(), new h());
        c().b().a(getViewLifecycleOwner(), new i());
        c().f().a(getViewLifecycleOwner(), new j());
        c().s().a(getViewLifecycleOwner(), new k());
        c().i().a(getViewLifecycleOwner(), new l());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class h<T> implements x<String> {
        h() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            if (str != null) {
                UiHelper uiHelper = UiHelper.f16652a;
                jx jxVarB = OrderDetailsClaimFragment.this.b();
                kotlin.jvm.internal.j.a((Object) jxVarB, "binding");
                ConstraintLayout constraintLayoutA = jxVarB.a();
                kotlin.jvm.internal.j.a((Object) constraintLayoutA, "binding.root");
                uiHelper.a(constraintLayoutA, str);
                d.a.a.a("PAYMENT-CLAIM").a(str, new Object[0]);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/MaaTask;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class i<T> implements x<MaaTask> {
        i() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(MaaTask maaTask) {
            if (maaTask != null) {
                TextView textView = OrderDetailsClaimFragment.this.b().w;
                kotlin.jvm.internal.j.a((Object) textView, "binding.errSender");
                textView.setVisibility(8);
                TextView textView2 = OrderDetailsClaimFragment.this.b().v;
                kotlin.jvm.internal.j.a((Object) textView2, "binding.errRec");
                textView2.setVisibility(8);
                FontTextView fontTextView = OrderDetailsClaimFragment.this.b().aa;
                kotlin.jvm.internal.j.a((Object) fontTextView, "binding.ftSubTotal");
                fontTextView.setText(CommonLib.f16471b.a().getString(b.l.bd, StringUtils.f16651a.d(String.valueOf(maaTask.getDeliveryPrice()))));
                FontTextView fontTextView2 = OrderDetailsClaimFragment.this.b().C;
                kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.ftGrandTotal");
                fontTextView2.setText(CommonLib.f16471b.a().getString(b.l.bd, StringUtils.f16651a.d(String.valueOf(OrderDetailsClaimFragment.this.c().getQ()))));
                OrderDetailsClaimFragment.this.a(maaTask);
                OrderDetailsClaimFragment.this.b(maaTask);
                OrderDetailsClaimFragment.this.c(maaTask);
                OrderDetailsClaimFragment.this.d(maaTask);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaRedeemPromoDetail;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class j<T> implements x<MaaRedeemPromoDetail> {
        j() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(MaaRedeemPromoDetail maaRedeemPromoDetail) {
            if (maaRedeemPromoDetail != null) {
                FontTextView fontTextView = OrderDetailsClaimFragment.this.b().aa;
                kotlin.jvm.internal.j.a((Object) fontTextView, "binding.ftSubTotal");
                Context contextA = CommonLib.f16471b.a();
                int i = b.l.bd;
                Object[] objArr = new Object[1];
                StringUtils stringUtils = StringUtils.f16651a;
                MaaTask maaTaskA = OrderDetailsClaimFragment.this.c().b().a();
                objArr[0] = stringUtils.d(String.valueOf(maaTaskA != null ? Double.valueOf(maaTaskA.getDeliveryPrice()) : null));
                fontTextView.setText(contextA.getString(i, objArr));
                FontTextView fontTextView2 = OrderDetailsClaimFragment.this.b().z;
                kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.ftDiscount");
                Context contextA2 = CommonLib.f16471b.a();
                int i2 = b.l.bd;
                Object[] objArr2 = new Object[1];
                StringUtils stringUtils2 = StringUtils.f16651a;
                MaaRedeemPromoDetail maaRedeemPromoDetailA = OrderDetailsClaimFragment.this.c().f().a();
                objArr2[0] = stringUtils2.d(String.valueOf(maaRedeemPromoDetailA != null ? Double.valueOf(maaRedeemPromoDetailA.getTotalPromo()) : null));
                fontTextView2.setText(contextA2.getString(i2, objArr2));
                FontTextView fontTextView3 = OrderDetailsClaimFragment.this.b().as;
                kotlin.jvm.internal.j.a((Object) fontTextView3, "binding.tvPromo");
                MaaRedeemPromoDetail maaRedeemPromoDetailA2 = OrderDetailsClaimFragment.this.c().f().a();
                SpannableString spannableString = new SpannableString(String.valueOf(maaRedeemPromoDetailA2 != null ? maaRedeemPromoDetailA2.getPromoCode() : null));
                StyleSpan styleSpan = new StyleSpan(0);
                MaaRedeemPromoDetail maaRedeemPromoDetailA3 = OrderDetailsClaimFragment.this.c().f().a();
                spannableString.setSpan(styleSpan, 0, String.valueOf(maaRedeemPromoDetailA3 != null ? maaRedeemPromoDetailA3.getPromoCode() : null).length(), 33);
                fontTextView3.setText(spannableString);
                FontTextView fontTextView4 = OrderDetailsClaimFragment.this.b().C;
                kotlin.jvm.internal.j.a((Object) fontTextView4, "binding.ftGrandTotal");
                fontTextView4.setText(CommonLib.f16471b.a().getString(b.l.bd, StringUtils.f16651a.d(String.valueOf(OrderDetailsClaimFragment.this.c().getQ()))));
                return;
            }
            FontTextView fontTextView5 = OrderDetailsClaimFragment.this.b().aa;
            kotlin.jvm.internal.j.a((Object) fontTextView5, "binding.ftSubTotal");
            Context contextA3 = CommonLib.f16471b.a();
            int i3 = b.l.bd;
            Object[] objArr3 = new Object[1];
            StringUtils stringUtils3 = StringUtils.f16651a;
            MaaTask maaTaskA2 = OrderDetailsClaimFragment.this.c().b().a();
            objArr3[0] = stringUtils3.d(String.valueOf(maaTaskA2 != null ? Double.valueOf(maaTaskA2.getDeliveryPrice()) : null));
            fontTextView5.setText(contextA3.getString(i3, objArr3));
            FontTextView fontTextView6 = OrderDetailsClaimFragment.this.b().z;
            kotlin.jvm.internal.j.a((Object) fontTextView6, "binding.ftDiscount");
            fontTextView6.setText(CommonLib.f16471b.a().getString(b.l.bd, StringUtils.f16651a.d("0")));
            OrderDetailsClaimFragment.this.b().as.setText(b.l.v);
            FontTextView fontTextView7 = OrderDetailsClaimFragment.this.b().C;
            kotlin.jvm.internal.j.a((Object) fontTextView7, "binding.ftGrandTotal");
            fontTextView7.setText(CommonLib.f16471b.a().getString(b.l.bd, StringUtils.f16651a.d(String.valueOf(OrderDetailsClaimFragment.this.c().getQ()))));
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/PaymentMethod;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class k<T> implements x<PaymentMethod> {
        k() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(PaymentMethod paymentMethod) {
            if (paymentMethod != null) {
                com.bumptech.glide.b.a(OrderDetailsClaimFragment.this).a(paymentMethod.getPmPathImage()).a((com.bumptech.glide.f.a<?>) new com.bumptech.glide.f.f().a(100, 100)).a((ImageView) OrderDetailsClaimFragment.this.b().an);
                FontTextView fontTextView = OrderDetailsClaimFragment.this.b().au;
                kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvWalletName");
                fontTextView.setText(paymentMethod.getPaymentMethod());
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class l<T> implements x<String> {
        l() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            if (str != null) {
                d.b bVarA = id.anteraja.maa.agent.view.ui.paymentclaim.d.a(str);
                kotlin.jvm.internal.j.a((Object) bVarA, "OrderDetailsClaimFragmen…ragmentToGopayPayment(it)");
                androidx.navigation.fragment.b.a(OrderDetailsClaimFragment.this).a(bVarA);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g() {
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        androidx.fragment.app.f fVar = fVarRequireActivity;
        SpannableString spannableString = new SpannableString(getString(b.l.bE));
        spannableString.setSpan(new StyleSpan(2), 31, spannableString.length(), 33);
        String string = getString(b.l.C);
        kotlin.jvm.internal.j.a((Object) string, "getString(R.string.maa_btn_yes)");
        String string2 = getString(b.l.z);
        kotlin.jvm.internal.j.a((Object) string2, "getString(R.string.maa_btn_no)");
        id.anteraja.maa.common.utils.m.b(fVar, true, (32 & 4) != 0 ? (Integer) null : null, spannableString, (32 & 16) != 0 ? "Yes" : string, (32 & 32) != 0 ? "No" : string2, (32 & 64) != 0, this.f15919d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(MaaTask maaTask) {
        ConstraintLayout constraintLayout = b().l;
        kotlin.jvm.internal.j.a((Object) constraintLayout, "binding.clSenderDetails");
        constraintLayout.setBackground(androidx.core.content.a.a(requireContext(), b.e.U));
        FontTextView fontTextView = b().U;
        kotlin.jvm.internal.j.a((Object) fontTextView, "binding.ftSenderName");
        fontTextView.setText(maaTask.getShipperInfo().getName());
        String address = maaTask.getShipperInfo().getAddress();
        int iMin = Math.min(maaTask.getShipperInfo().getAddress().length(), 50);
        Objects.requireNonNull(address, "null cannot be cast to non-null type java.lang.String");
        String strSubstring = address.substring(0, iMin);
        kotlin.jvm.internal.j.b(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        if (strSubstring.length() < maaTask.getShipperInfo().getAddress().length()) {
            strSubstring = strSubstring + "...";
        }
        FontTextView fontTextView2 = b().T;
        kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.ftSenderAddress");
        fontTextView2.setText(strSubstring);
        androidx.core.widget.i.a(b().U, b.m.h);
        androidx.core.widget.i.a(b().T, b.m.j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(MaaTask maaTask) {
        FontTextView fontTextView = b().Q;
        kotlin.jvm.internal.j.a((Object) fontTextView, "binding.ftRecipient1");
        fontTextView.setText(maaTask.getRecipientInfo().getName());
        String address = maaTask.getRecipientInfo().getAddress();
        int iMin = Math.min(maaTask.getRecipientInfo().getAddress().length(), 50);
        Objects.requireNonNull(address, "null cannot be cast to non-null type java.lang.String");
        String strSubstring = address.substring(0, iMin);
        kotlin.jvm.internal.j.b(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        if (strSubstring.length() < maaTask.getRecipientInfo().getAddress().length()) {
            strSubstring = strSubstring + "...";
        }
        FontTextView fontTextView2 = b().R;
        kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.ftRecipient2");
        fontTextView2.setText(strSubstring);
        ImageView imageView = b().f11698c;
        kotlin.jvm.internal.j.a((Object) imageView, "binding.chevRec");
        imageView.setVisibility(0);
        androidx.core.widget.i.a(b().Q, b.m.h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(MaaTask maaTask) {
        String strValueOf;
        String strValueOf2;
        String strValueOf3;
        FontTextView fontTextView = b().H;
        kotlin.jvm.internal.j.a((Object) fontTextView, "binding.ftItemCat");
        fontTextView.setText(((MaaDropoffItem) kotlin.collections.j.d((List) maaTask.getItems())).getItemCategory());
        FontTextView fontTextView2 = b().I;
        kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.ftItemName");
        fontTextView2.setText(((MaaDropoffItem) kotlin.collections.j.d((List) maaTask.getItems())).getItemName());
        Double length = ((MaaDropoffItem) kotlin.collections.j.d((List) maaTask.getItems())).getLength();
        String str = "0";
        if (length == null || (strValueOf = String.valueOf(length.doubleValue())) == null) {
            strValueOf = "0";
        }
        Double width = ((MaaDropoffItem) kotlin.collections.j.d((List) maaTask.getItems())).getWidth();
        if (width == null || (strValueOf2 = String.valueOf(width.doubleValue())) == null) {
            strValueOf2 = "0";
        }
        Double height = ((MaaDropoffItem) kotlin.collections.j.d((List) maaTask.getItems())).getHeight();
        if (height != null && (strValueOf3 = String.valueOf(height.doubleValue())) != null) {
            str = strValueOf3;
        }
        FontTextView fontTextView3 = b().Y;
        kotlin.jvm.internal.j.a((Object) fontTextView3, "binding.ftSize");
        fontTextView3.setText(strValueOf + " x " + strValueOf2 + " x " + str);
        b().ac.setText(getString(b.l.bu, String.valueOf(Math.max(StringUtils.f16651a.a(Double.parseDouble(strValueOf), Double.parseDouble(strValueOf2), Double.parseDouble(str)), maaTask.getParcelTotalWeight()))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(id.anteraja.maa.agent.model.MaaTask r14) {
        /*
            Method dump skipped, instruction units count: 328
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.view.ui.paymentclaim.OrderDetailsClaimFragment.d(id.anteraja.maa.agent.model.MaaTask):void");
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/paymentclaim/OrderDetailsClaimFragment$exitListener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class n implements CustomDialogListener {
        n() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (button == Button.YES) {
                OrderDetailsClaimFragment.this.requireActivity().finish();
            }
        }
    }

    @Override // androidx.fragment.app.e
    public void onResume() {
        super.onResume();
        c().n().b((Boolean) null);
    }
}
