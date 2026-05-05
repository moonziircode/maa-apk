package id.anteraja.maa.agent.view.ui.tasklistpayment;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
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
import id.anteraja.maa.agent.model.PaymentMethod;
import id.anteraja.maa.agent.model.SenderRecipientPayment;
import id.anteraja.maa.agent.model.response.MaaRedeemPromoDetail;
import id.anteraja.maa.agent.model.response.PaymentTaskDetailData;
import id.anteraja.maa.agent.view.ui.paymentclaim.d;
import id.anteraja.maa.agent.view.ui.tasklistpayment.h;
import id.anteraja.maa.agent.viewmodel.TasklistPaymentViewModel;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.utils.StringUtils;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.ArrayList;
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
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0002J\b\u0010\u0010\u001a\u00020\u000fH\u0002J\u0010\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0010\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0010\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0010\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J&\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u001a\u0010\u001f\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u00182\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00020\n8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000b\u0010\f¨\u0006!"}, d2 = {"Lid/anteraja/maa/agent/view/ui/tasklistpayment/TasklistPaymentDetailsFragment;", "Landroidx/fragment/app/Fragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentOrderDetailsClaimBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentOrderDetailsClaimBinding;", "binding$delegate", "Lkotlin/Lazy;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/TasklistPaymentViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/TasklistPaymentViewModel;", "viewModel$delegate", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "initItem", "task", "Lid/anteraja/maa/agent/model/response/PaymentTaskDetailData;", "initRec", "initSender", "initService", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class TasklistPaymentDetailsFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f16284a = {t.a(new r(t.b(TasklistPaymentDetailsFragment.class), "binding", "getBinding()Lid/anteraja/maa/agent/databinding/FragmentOrderDetailsClaimBinding;")), t.a(new r(t.b(TasklistPaymentDetailsFragment.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/TasklistPaymentViewModel;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lazy f16285b = kotlin.i.a(new l());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f16286c = ae.a(this, t.b(TasklistPaymentViewModel.class), new a(this), new b(this));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private HashMap f16287d;

    /* JADX INFO: Access modifiers changed from: private */
    public final jx c() {
        Lazy lazy = this.f16285b;
        KProperty kProperty = f16284a[0];
        return (jx) lazy.b();
    }

    public final TasklistPaymentViewModel a() {
        Lazy lazy = this.f16286c;
        KProperty kProperty = f16284a[1];
        return (TasklistPaymentViewModel) lazy.b();
    }

    public void b() {
        HashMap map = this.f16287d;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        b();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/agent/databinding/FragmentOrderDetailsClaimBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class l extends Lambda implements Function0<jx> {
        l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final jx a() {
            return jx.a(TasklistPaymentDetailsFragment.this.getLayoutInflater());
        }
    }

    public TasklistPaymentDetailsFragment() {
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        jx jxVarC = c();
        kotlin.jvm.internal.j.a((Object) jxVarC, "binding");
        return jxVarC.a();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        FontTextView fontTextView = c().A;
        kotlin.jvm.internal.j.a((Object) fontTextView, "binding.ftEdit");
        fontTextView.setVisibility(8);
        ImageView imageView = c().f11699d;
        kotlin.jvm.internal.j.a((Object) imageView, "binding.chevService");
        imageView.setVisibility(8);
        e();
        d();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            TasklistPaymentDetailsFragment.this.requireActivity().finish();
        }
    }

    private final void d() {
        c().f11696a.setOnClickListener(new c());
        c().f.setOnClickListener(new d());
        c().h.setOnClickListener(new e());
        c().f11697b.setOnClickListener(new f());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Double deliveryPrice;
            PaymentTaskDetailData paymentTaskDetailDataA = TasklistPaymentDetailsFragment.this.a().b().a();
            h.a aVarA = id.anteraja.maa.agent.view.ui.tasklistpayment.h.a((paymentTaskDetailDataA == null || (deliveryPrice = paymentTaskDetailDataA.getDeliveryPrice()) == null) ? 0 : (int) deliveryPrice.doubleValue());
            kotlin.jvm.internal.j.a((Object) aVarA, "TasklistPaymentDetailsFr…iveryPrice?.toInt() ?: 0)");
            androidx.navigation.fragment.b.a(TasklistPaymentDetailsFragment.this).a(aVarA);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            o oVarA = id.anteraja.maa.agent.view.ui.tasklistpayment.h.a();
            kotlin.jvm.internal.j.a((Object) oVarA, "TasklistPaymentDetailsFr…FragmentToPromoFragment()");
            androidx.navigation.fragment.b.a(TasklistPaymentDetailsFragment.this).a(oVarA);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class f implements View.OnClickListener {
        f() {
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            String pmPathImage;
            String pmPathImage2;
            String pmPathImage3;
            String pmPathImage4;
            if (TasklistPaymentDetailsFragment.this.a().c().a() == null) {
                UiHelper uiHelper = UiHelper.f16652a;
                jx jxVarC = TasklistPaymentDetailsFragment.this.c();
                kotlin.jvm.internal.j.a((Object) jxVarC, "binding");
                ConstraintLayout constraintLayoutA = jxVarC.a();
                kotlin.jvm.internal.j.a((Object) constraintLayoutA, "binding.root");
                uiHelper.a(constraintLayoutA, "Please select payment method");
            }
            PaymentMethod paymentMethodA = TasklistPaymentDetailsFragment.this.a().c().a();
            String paymentCode = paymentMethodA != null ? paymentMethodA.getPaymentCode() : null;
            if (paymentCode == null) {
                return;
            }
            String str = "http://35.198.223.219:8080/aca/assets/bayar/ovo.png";
            String str2 = "http://35.198.223.219:8080/aca/assets/bayar/SakuAja.png";
            switch (paymentCode.hashCode()) {
                case 47664:
                    if (paymentCode.equals("000")) {
                        int l = (int) TasklistPaymentDetailsFragment.this.a().getL();
                        PaymentMethod paymentMethodA2 = TasklistPaymentDetailsFragment.this.a().c().a();
                        if (paymentMethodA2 != null && (pmPathImage = paymentMethodA2.getPmPathImage()) != null) {
                            str2 = pmPathImage;
                        }
                        d.a aVarA = id.anteraja.maa.agent.view.ui.paymentclaim.d.a(l, str2, "MAA_BIZA");
                        kotlin.jvm.internal.j.a((Object) aVarA, "OrderDetailsClaimFragmen…                        )");
                        androidx.navigation.fragment.b.a(TasklistPaymentDetailsFragment.this).a(aVarA);
                    }
                    break;
                case 47665:
                    if (paymentCode.equals("001")) {
                        TasklistPaymentDetailsFragment.this.a().m().b((Boolean) null);
                        int l2 = (int) TasklistPaymentDetailsFragment.this.a().getL();
                        PaymentMethod paymentMethodA3 = TasklistPaymentDetailsFragment.this.a().c().a();
                        if (paymentMethodA3 != null && (pmPathImage2 = paymentMethodA3.getPmPathImage()) != null) {
                            str = pmPathImage2;
                        }
                        d.c cVarA = id.anteraja.maa.agent.view.ui.paymentclaim.d.a(l2, str);
                        kotlin.jvm.internal.j.a((Object) cVarA, "OrderDetailsClaimFragmen…ca/assets/bayar/ovo.png\")");
                        androidx.navigation.fragment.b.a(TasklistPaymentDetailsFragment.this).a(cVarA);
                    }
                    break;
                case 47668:
                    if (paymentCode.equals("004")) {
                        int l3 = (int) TasklistPaymentDetailsFragment.this.a().getL();
                        PaymentMethod paymentMethodA4 = TasklistPaymentDetailsFragment.this.a().c().a();
                        if (paymentMethodA4 != null && (pmPathImage3 = paymentMethodA4.getPmPathImage()) != null) {
                            str2 = pmPathImage3;
                        }
                        d.a aVarA2 = id.anteraja.maa.agent.view.ui.paymentclaim.d.a(l3, str2, "MAA_MAA");
                        kotlin.jvm.internal.j.a((Object) aVarA2, "OrderDetailsClaimFragmen…                        )");
                        androidx.navigation.fragment.b.a(TasklistPaymentDetailsFragment.this).a(aVarA2);
                    }
                    break;
                case 47670:
                    if (paymentCode.equals("006")) {
                        TasklistPaymentDetailsFragment.this.a().getL();
                        TasklistPaymentDetailsFragment.this.a().a(null, null, null);
                    }
                    break;
                case 47695:
                    paymentCode.equals("010");
                    break;
                case 47730:
                    if (paymentCode.equals("024")) {
                        TasklistPaymentDetailsFragment.this.a().m().b((Boolean) null);
                        int l4 = (int) TasklistPaymentDetailsFragment.this.a().getL();
                        PaymentMethod paymentMethodA5 = TasklistPaymentDetailsFragment.this.a().c().a();
                        if (paymentMethodA5 != null && (pmPathImage4 = paymentMethodA5.getPmPathImage()) != null) {
                            str = pmPathImage4;
                        }
                        d.c cVarA2 = id.anteraja.maa.agent.view.ui.paymentclaim.d.a(l4, str);
                        kotlin.jvm.internal.j.a((Object) cVarA2, "OrderDetailsClaimFragmen…ca/assets/bayar/ovo.png\")");
                        androidx.navigation.fragment.b.a(TasklistPaymentDetailsFragment.this).a(cVarA2);
                    }
                    break;
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f16288a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.fragment.app.e eVar) {
            super(0);
            this.f16288a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ai a() {
            androidx.fragment.app.f fVarRequireActivity = this.f16288a.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            ai viewModelStore = fVarRequireActivity.getViewModelStore();
            kotlin.jvm.internal.j.a((Object) viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<ah.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f16289a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(androidx.fragment.app.e eVar) {
            super(0);
            this.f16289a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ah.b a() {
            androidx.fragment.app.f fVarRequireActivity = this.f16289a.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            ah.b defaultViewModelProviderFactory = fVarRequireActivity.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.j.a((Object) defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    private final void e() {
        a().n().a(getViewLifecycleOwner(), new g());
        a().b().a(getViewLifecycleOwner(), new h());
        a().c().a(getViewLifecycleOwner(), new i());
        a().f().a(getViewLifecycleOwner(), new j());
        a().k().a(getViewLifecycleOwner(), new k());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements x<String> {
        g() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            if (str != null) {
                UiHelper uiHelper = UiHelper.f16652a;
                jx jxVarC = TasklistPaymentDetailsFragment.this.c();
                kotlin.jvm.internal.j.a((Object) jxVarC, "binding");
                ConstraintLayout constraintLayoutA = jxVarC.a();
                kotlin.jvm.internal.j.a((Object) constraintLayoutA, "binding.root");
                uiHelper.a(constraintLayoutA, str);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/PaymentTaskDetailData;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class h<T> implements x<PaymentTaskDetailData> {
        h() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(PaymentTaskDetailData paymentTaskDetailData) {
            if (paymentTaskDetailData != null) {
                TextView textView = TasklistPaymentDetailsFragment.this.c().w;
                kotlin.jvm.internal.j.a((Object) textView, "binding.errSender");
                textView.setVisibility(8);
                TextView textView2 = TasklistPaymentDetailsFragment.this.c().v;
                kotlin.jvm.internal.j.a((Object) textView2, "binding.errRec");
                textView2.setVisibility(8);
                FontTextView fontTextView = TasklistPaymentDetailsFragment.this.c().aa;
                kotlin.jvm.internal.j.a((Object) fontTextView, "binding.ftSubTotal");
                fontTextView.setText(CommonLib.f16471b.a().getString(b.l.bd, StringUtils.f16651a.d(String.valueOf(paymentTaskDetailData.getDeliveryPrice()))));
                FontTextView fontTextView2 = TasklistPaymentDetailsFragment.this.c().C;
                kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.ftGrandTotal");
                fontTextView2.setText(CommonLib.f16471b.a().getString(b.l.bd, StringUtils.f16651a.d(String.valueOf(TasklistPaymentDetailsFragment.this.a().getL()))));
                TasklistPaymentDetailsFragment.this.a(paymentTaskDetailData);
                TasklistPaymentDetailsFragment.this.b(paymentTaskDetailData);
                TasklistPaymentDetailsFragment.this.c(paymentTaskDetailData);
                TasklistPaymentDetailsFragment.this.d(paymentTaskDetailData);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/PaymentMethod;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class i<T> implements x<PaymentMethod> {
        i() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(PaymentMethod paymentMethod) {
            if (paymentMethod != null) {
                AppCompatImageView appCompatImageView = TasklistPaymentDetailsFragment.this.c().an;
                kotlin.jvm.internal.j.a((Object) appCompatImageView, "binding.icWallet");
                appCompatImageView.setVisibility(0);
                FontTextView fontTextView = TasklistPaymentDetailsFragment.this.c().au;
                kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvWalletName");
                fontTextView.setVisibility(0);
                com.bumptech.glide.b.a(TasklistPaymentDetailsFragment.this).a(paymentMethod.getPmPathImage()).a((com.bumptech.glide.f.a<?>) new com.bumptech.glide.f.f().a(100, 100)).a((ImageView) TasklistPaymentDetailsFragment.this.c().an);
                FontTextView fontTextView2 = TasklistPaymentDetailsFragment.this.c().au;
                kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.tvWalletName");
                fontTextView2.setText(paymentMethod.getPaymentMethod());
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
                FontTextView fontTextView = TasklistPaymentDetailsFragment.this.c().aa;
                kotlin.jvm.internal.j.a((Object) fontTextView, "binding.ftSubTotal");
                Context contextA = CommonLib.f16471b.a();
                int i = b.l.bd;
                Object[] objArr = new Object[1];
                StringUtils stringUtils = StringUtils.f16651a;
                PaymentTaskDetailData paymentTaskDetailDataA = TasklistPaymentDetailsFragment.this.a().b().a();
                objArr[0] = stringUtils.d(String.valueOf(paymentTaskDetailDataA != null ? paymentTaskDetailDataA.getDeliveryPrice() : null));
                fontTextView.setText(contextA.getString(i, objArr));
                FontTextView fontTextView2 = TasklistPaymentDetailsFragment.this.c().z;
                kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.ftDiscount");
                Context contextA2 = CommonLib.f16471b.a();
                int i2 = b.l.bd;
                Object[] objArr2 = new Object[1];
                StringUtils stringUtils2 = StringUtils.f16651a;
                MaaRedeemPromoDetail maaRedeemPromoDetailA = TasklistPaymentDetailsFragment.this.a().f().a();
                objArr2[0] = stringUtils2.d(String.valueOf(maaRedeemPromoDetailA != null ? Double.valueOf(maaRedeemPromoDetailA.getTotalPromo()) : null));
                fontTextView2.setText(contextA2.getString(i2, objArr2));
                FontTextView fontTextView3 = TasklistPaymentDetailsFragment.this.c().as;
                kotlin.jvm.internal.j.a((Object) fontTextView3, "binding.tvPromo");
                MaaRedeemPromoDetail maaRedeemPromoDetailA2 = TasklistPaymentDetailsFragment.this.a().f().a();
                SpannableString spannableString = new SpannableString(String.valueOf(maaRedeemPromoDetailA2 != null ? maaRedeemPromoDetailA2.getPromoCode() : null));
                StyleSpan styleSpan = new StyleSpan(0);
                MaaRedeemPromoDetail maaRedeemPromoDetailA3 = TasklistPaymentDetailsFragment.this.a().f().a();
                spannableString.setSpan(styleSpan, 0, String.valueOf(maaRedeemPromoDetailA3 != null ? maaRedeemPromoDetailA3.getPromoCode() : null).length(), 33);
                fontTextView3.setText(spannableString);
                FontTextView fontTextView4 = TasklistPaymentDetailsFragment.this.c().C;
                kotlin.jvm.internal.j.a((Object) fontTextView4, "binding.ftGrandTotal");
                fontTextView4.setText(CommonLib.f16471b.a().getString(b.l.bd, StringUtils.f16651a.d(String.valueOf(TasklistPaymentDetailsFragment.this.a().getL()))));
                return;
            }
            FontTextView fontTextView5 = TasklistPaymentDetailsFragment.this.c().aa;
            kotlin.jvm.internal.j.a((Object) fontTextView5, "binding.ftSubTotal");
            Context contextA3 = CommonLib.f16471b.a();
            int i3 = b.l.bd;
            Object[] objArr3 = new Object[1];
            StringUtils stringUtils3 = StringUtils.f16651a;
            PaymentTaskDetailData paymentTaskDetailDataA2 = TasklistPaymentDetailsFragment.this.a().b().a();
            objArr3[0] = stringUtils3.d(String.valueOf(paymentTaskDetailDataA2 != null ? paymentTaskDetailDataA2.getDeliveryPrice() : null));
            fontTextView5.setText(contextA3.getString(i3, objArr3));
            FontTextView fontTextView6 = TasklistPaymentDetailsFragment.this.c().z;
            kotlin.jvm.internal.j.a((Object) fontTextView6, "binding.ftDiscount");
            fontTextView6.setText(CommonLib.f16471b.a().getString(b.l.bd, StringUtils.f16651a.d("0")));
            TasklistPaymentDetailsFragment.this.c().as.setText(b.l.v);
            FontTextView fontTextView7 = TasklistPaymentDetailsFragment.this.c().C;
            kotlin.jvm.internal.j.a((Object) fontTextView7, "binding.ftGrandTotal");
            fontTextView7.setText(CommonLib.f16471b.a().getString(b.l.bd, StringUtils.f16651a.d(String.valueOf(TasklistPaymentDetailsFragment.this.a().getL()))));
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class k<T> implements x<String> {
        k() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            if (str != null) {
                d.b bVarA = id.anteraja.maa.agent.view.ui.paymentclaim.d.a(str);
                kotlin.jvm.internal.j.a((Object) bVarA, "OrderDetailsClaimFragmen…ragmentToGopayPayment(it)");
                androidx.navigation.fragment.b.a(TasklistPaymentDetailsFragment.this).a(bVarA);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(PaymentTaskDetailData paymentTaskDetailData) {
        String strSubstring;
        String address;
        String address2;
        String address3;
        ConstraintLayout constraintLayout = c().l;
        kotlin.jvm.internal.j.a((Object) constraintLayout, "binding.clSenderDetails");
        constraintLayout.setBackground(androidx.core.content.a.a(requireActivity(), b.e.U));
        FontTextView fontTextView = c().U;
        kotlin.jvm.internal.j.a((Object) fontTextView, "binding.ftSenderName");
        SenderRecipientPayment shipperInfo = paymentTaskDetailData.getShipperInfo();
        Integer numValueOf = null;
        fontTextView.setText(shipperInfo != null ? shipperInfo.getName() : null);
        SenderRecipientPayment shipperInfo2 = paymentTaskDetailData.getShipperInfo();
        if (shipperInfo2 == null || (address2 = shipperInfo2.getAddress()) == null) {
            strSubstring = null;
        } else {
            SenderRecipientPayment shipperInfo3 = paymentTaskDetailData.getShipperInfo();
            int iMin = Math.min(((shipperInfo3 == null || (address3 = shipperInfo3.getAddress()) == null) ? null : Integer.valueOf(address3.length())).intValue(), 50);
            Objects.requireNonNull(address2, "null cannot be cast to non-null type java.lang.String");
            strSubstring = address2.substring(0, iMin);
            kotlin.jvm.internal.j.b(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        }
        int iIntValue = (strSubstring != null ? Integer.valueOf(strSubstring.length()) : null).intValue();
        SenderRecipientPayment shipperInfo4 = paymentTaskDetailData.getShipperInfo();
        if (shipperInfo4 != null && (address = shipperInfo4.getAddress()) != null) {
            numValueOf = Integer.valueOf(address.length());
        }
        if (iIntValue < numValueOf.intValue()) {
            strSubstring = strSubstring + "...";
        }
        FontTextView fontTextView2 = c().T;
        kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.ftSenderAddress");
        fontTextView2.setText(strSubstring);
        androidx.core.widget.i.a(c().U, b.m.h);
        androidx.core.widget.i.a(c().T, b.m.j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(PaymentTaskDetailData paymentTaskDetailData) {
        String strSubstring;
        String address;
        String address2;
        FontTextView fontTextView = c().Q;
        kotlin.jvm.internal.j.a((Object) fontTextView, "binding.ftRecipient1");
        SenderRecipientPayment recipientInfo = paymentTaskDetailData.getRecipientInfo();
        Integer numValueOf = null;
        fontTextView.setText(recipientInfo != null ? recipientInfo.getName() : null);
        SenderRecipientPayment recipientInfo2 = paymentTaskDetailData.getRecipientInfo();
        if (recipientInfo2 == null || (address2 = recipientInfo2.getAddress()) == null) {
            strSubstring = null;
        } else {
            int iMin = Math.min(paymentTaskDetailData.getRecipientInfo().getAddress().length(), 50);
            Objects.requireNonNull(address2, "null cannot be cast to non-null type java.lang.String");
            strSubstring = address2.substring(0, iMin);
            kotlin.jvm.internal.j.b(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        }
        int iIntValue = (strSubstring != null ? Integer.valueOf(strSubstring.length()) : null).intValue();
        SenderRecipientPayment recipientInfo3 = paymentTaskDetailData.getRecipientInfo();
        if (recipientInfo3 != null && (address = recipientInfo3.getAddress()) != null) {
            numValueOf = Integer.valueOf(address.length());
        }
        if (iIntValue < numValueOf.intValue()) {
            strSubstring = strSubstring + "...";
        }
        FontTextView fontTextView2 = c().R;
        kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.ftRecipient2");
        fontTextView2.setText(strSubstring);
        androidx.core.widget.i.a(c().Q, b.m.h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(PaymentTaskDetailData paymentTaskDetailData) {
        String strValueOf;
        String strValueOf2;
        MaaDropoffItem maaDropoffItem;
        Double height;
        String strValueOf3;
        MaaDropoffItem maaDropoffItem2;
        Double width;
        MaaDropoffItem maaDropoffItem3;
        Double length;
        MaaDropoffItem maaDropoffItem4;
        MaaDropoffItem maaDropoffItem5;
        FontTextView fontTextView = c().H;
        kotlin.jvm.internal.j.a((Object) fontTextView, "binding.ftItemCat");
        ArrayList<MaaDropoffItem> items = paymentTaskDetailData.getItems();
        String itemName = null;
        fontTextView.setText((items == null || (maaDropoffItem5 = (MaaDropoffItem) kotlin.collections.j.d((List) items)) == null) ? null : maaDropoffItem5.getItemCategory());
        FontTextView fontTextView2 = c().I;
        kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.ftItemName");
        ArrayList<MaaDropoffItem> items2 = paymentTaskDetailData.getItems();
        if (items2 != null && (maaDropoffItem4 = (MaaDropoffItem) kotlin.collections.j.d((List) items2)) != null) {
            itemName = maaDropoffItem4.getItemName();
        }
        fontTextView2.setText(itemName);
        ArrayList<MaaDropoffItem> items3 = paymentTaskDetailData.getItems();
        String str = "0";
        if (items3 == null || (maaDropoffItem3 = (MaaDropoffItem) kotlin.collections.j.d((List) items3)) == null || (length = maaDropoffItem3.getLength()) == null || (strValueOf = String.valueOf(length.doubleValue())) == null) {
            strValueOf = "0";
        }
        ArrayList<MaaDropoffItem> items4 = paymentTaskDetailData.getItems();
        if (items4 == null || (maaDropoffItem2 = (MaaDropoffItem) kotlin.collections.j.d((List) items4)) == null || (width = maaDropoffItem2.getWidth()) == null || (strValueOf2 = String.valueOf(width.doubleValue())) == null) {
            strValueOf2 = "0";
        }
        ArrayList<MaaDropoffItem> items5 = paymentTaskDetailData.getItems();
        if (items5 != null && (maaDropoffItem = (MaaDropoffItem) kotlin.collections.j.d((List) items5)) != null && (height = maaDropoffItem.getHeight()) != null && (strValueOf3 = String.valueOf(height.doubleValue())) != null) {
            str = strValueOf3;
        }
        FontTextView fontTextView3 = c().Y;
        kotlin.jvm.internal.j.a((Object) fontTextView3, "binding.ftSize");
        fontTextView3.setText(strValueOf + " x " + strValueOf2 + " x " + str);
        double dA = StringUtils.f16651a.a(Double.parseDouble(strValueOf), Double.parseDouble(strValueOf2), Double.parseDouble(str));
        FontTextView fontTextView4 = c().ac;
        int i2 = b.l.bu;
        Object[] objArr = new Object[1];
        Double parcelTotalWeight = paymentTaskDetailData.getParcelTotalWeight();
        objArr[0] = String.valueOf(Math.max(dA, parcelTotalWeight != null ? parcelTotalWeight.doubleValue() : 0.0d));
        fontTextView4.setText(getString(i2, objArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(id.anteraja.maa.agent.model.response.PaymentTaskDetailData r14) {
        /*
            Method dump skipped, instruction units count: 358
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.view.ui.tasklistpayment.TasklistPaymentDetailsFragment.d(id.anteraja.maa.agent.model.response.PaymentTaskDetailData):void");
    }
}
