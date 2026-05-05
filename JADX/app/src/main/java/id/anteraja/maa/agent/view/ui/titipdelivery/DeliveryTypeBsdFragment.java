package id.anteraja.maa.agent.view.ui.titipdelivery;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.ae;
import androidx.lifecycle.ai;
import androidx.lifecycle.aj;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.lt;
import id.anteraja.maa.agent.view.ui.claimdelivery.DeliveryClaimActivity;
import id.anteraja.maa.agent.view.ui.monitordelivery.MonitorDeliveryActivity;
import id.anteraja.maa.agent.viewmodel.MaaChangePasswordViewModel;
import id.anteraja.maa.common.utils.w;
import id.anteraja.maa.db.service.model.MaaUser;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.i;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.t;
import kotlin.reflect.KProperty;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.titipdelivery.a, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0002J\b\u0010\u0010\u001a\u00020\u000fH\u0002J&\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\u001a\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u00122\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000b\u0010\f¨\u0006\u001b"}, d2 = {"Lid/anteraja/maa/agent/view/ui/titipdelivery/DeliveryTypeBsdFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentTitipDeliveryTypeBsdBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentTitipDeliveryTypeBsdBinding;", "binding$delegate", "Lkotlin/Lazy;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaChangePasswordViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/MaaChangePasswordViewModel;", "viewModel$delegate", "bindViewEvent", BuildConfig.FLAVOR, "initView", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class DeliveryTypeBsdFragment extends com.google.android.material.bottomsheet.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f16315a = {t.a(new r(t.b(DeliveryTypeBsdFragment.class), "binding", "getBinding()Lid/anteraja/maa/agent/databinding/FragmentTitipDeliveryTypeBsdBinding;")), t.a(new r(t.b(DeliveryTypeBsdFragment.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/MaaChangePasswordViewModel;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lazy f16316b = i.a(new f());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f16317c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private HashMap f16318d;

    /* JADX INFO: Access modifiers changed from: private */
    public final lt h() {
        Lazy lazy = this.f16316b;
        KProperty kProperty = f16315a[0];
        return (lt) lazy.b();
    }

    private final MaaChangePasswordViewModel i() {
        Lazy lazy = this.f16317c;
        KProperty kProperty = f16315a[1];
        return (MaaChangePasswordViewModel) lazy.b();
    }

    public void g() {
        HashMap map = this.f16318d;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.d, androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        g();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.titipdelivery.a$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/agent/databinding/FragmentTitipDeliveryTypeBsdBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class f extends Lambda implements Function0<lt> {
        f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final lt a() {
            return lt.a(DeliveryTypeBsdFragment.this.getLayoutInflater());
        }
    }

    public DeliveryTypeBsdFragment() {
        a aVar = new a(this);
        this.f16317c = ae.a(this, t.b(MaaChangePasswordViewModel.class), new b(aVar), (Function0) null);
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.c(inflater, "inflater");
        lt ltVarH = h();
        j.a((Object) ltVarH, "binding");
        return ltVarH.a();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        j();
        k();
    }

    private final void j() {
        MaaUser maaUserA = i().m().a();
        String isParent = maaUserA != null ? maaUserA.getIsParent() : null;
        if (isParent != null && isParent.hashCode() == 3569038 && isParent.equals("true")) {
            LinearLayout linearLayout = h().f11879c;
            j.a((Object) linearLayout, "binding.clPickupDelivery");
            linearLayout.setVisibility(0);
            LinearLayout linearLayout2 = h().f11878b;
            j.a((Object) linearLayout2, "binding.clMonitorDelivery");
            linearLayout2.setVisibility(0);
            return;
        }
        LinearLayout linearLayout3 = h().f11879c;
        j.a((Object) linearLayout3, "binding.clPickupDelivery");
        linearLayout3.setVisibility(8);
        LinearLayout linearLayout4 = h().f11878b;
        j.a((Object) linearLayout4, "binding.clMonitorDelivery");
        linearLayout4.setVisibility(8);
    }

    private final void k() {
        h().f11879c.setOnClickListener(new c());
        h().f11877a.setOnClickListener(new d());
        h().f11878b.setOnClickListener(new e());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.titipdelivery.a$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            j.a((Object) view, "it");
            view.setBackground(androidx.core.content.a.a(DeliveryTypeBsdFragment.this.requireContext(), b.e.W));
            LinearLayout linearLayout = DeliveryTypeBsdFragment.this.h().f11879c;
            j.a((Object) linearLayout, "binding.clPickupDelivery");
            linearLayout.setBackground(androidx.core.content.a.a(DeliveryTypeBsdFragment.this.requireContext(), b.e.U));
            Context contextRequireContext = DeliveryTypeBsdFragment.this.requireContext();
            j.a((Object) contextRequireContext, "requireContext()");
            DeliveryTypeBsdFragment.this.requireActivity().startActivity(w.b(contextRequireContext, DeliveryQrCodeActivity.class));
            DeliveryTypeBsdFragment.this.a();
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.titipdelivery.a$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/fragment/app/Fragment;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<androidx.fragment.app.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f16319a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.fragment.app.e eVar) {
            super(0);
            this.f16319a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final androidx.fragment.app.e a() {
            return this.f16319a;
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.titipdelivery.a$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0 f16320a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Function0 function0) {
            super(0);
            this.f16320a = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ai a() {
            ai viewModelStore = ((aj) this.f16320a.a()).getViewModelStore();
            j.a((Object) viewModelStore, "ownerProducer().viewModelStore");
            return viewModelStore;
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.titipdelivery.a$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            j.a((Object) view, "it");
            view.setBackground(androidx.core.content.a.a(DeliveryTypeBsdFragment.this.requireContext(), b.e.W));
            LinearLayout linearLayout = DeliveryTypeBsdFragment.this.h().f11877a;
            j.a((Object) linearLayout, "binding.clKlaimDelivery");
            linearLayout.setBackground(androidx.core.content.a.a(DeliveryTypeBsdFragment.this.requireContext(), b.e.U));
            Context contextRequireContext = DeliveryTypeBsdFragment.this.requireContext();
            j.a((Object) contextRequireContext, "requireContext()");
            DeliveryTypeBsdFragment.this.requireActivity().startActivity(w.b(contextRequireContext, DeliveryClaimActivity.class));
            DeliveryTypeBsdFragment.this.a();
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.titipdelivery.a$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            j.a((Object) view, "it");
            view.setBackground(androidx.core.content.a.a(DeliveryTypeBsdFragment.this.requireContext(), b.e.W));
            LinearLayout linearLayout = DeliveryTypeBsdFragment.this.h().f11877a;
            j.a((Object) linearLayout, "binding.clKlaimDelivery");
            linearLayout.setBackground(androidx.core.content.a.a(DeliveryTypeBsdFragment.this.requireContext(), b.e.U));
            Context contextRequireContext = DeliveryTypeBsdFragment.this.requireContext();
            j.a((Object) contextRequireContext, "requireContext()");
            DeliveryTypeBsdFragment.this.requireActivity().startActivity(w.b(contextRequireContext, MonitorDeliveryActivity.class));
            DeliveryTypeBsdFragment.this.a();
        }
    }
}
