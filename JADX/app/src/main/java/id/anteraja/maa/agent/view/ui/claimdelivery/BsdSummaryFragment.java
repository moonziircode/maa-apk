package id.anteraja.maa.agent.view.ui.claimdelivery;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.ae;
import androidx.lifecycle.ah;
import androidx.lifecycle.ai;
import androidx.lifecycle.x;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.ll;
import id.anteraja.maa.agent.viewmodel.DeliveryClaimViewModel;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.w;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.i;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.t;
import kotlin.reflect.KProperty;
import kotlin.text.n;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0002J\b\u0010\u0010\u001a\u00020\u000fH\u0002J\b\u0010\u0011\u001a\u00020\u000fH\u0002J&\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u001a\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u00132\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000b\u0010\f¨\u0006\u001c"}, d2 = {"Lid/anteraja/maa/agent/view/ui/claimdelivery/BsdSummaryFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentSummaryClaimDeliveryBsdBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentSummaryClaimDeliveryBsdBinding;", "binding$delegate", "Lkotlin/Lazy;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/DeliveryClaimViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/DeliveryClaimViewModel;", "viewModel$delegate", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "initView", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class BsdSummaryFragment extends com.google.android.material.bottomsheet.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f14840a = {t.a(new r(t.b(BsdSummaryFragment.class), "binding", "getBinding()Lid/anteraja/maa/agent/databinding/FragmentSummaryClaimDeliveryBsdBinding;")), t.a(new r(t.b(BsdSummaryFragment.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/DeliveryClaimViewModel;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lazy f14841b = i.a(new g());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f14842c = ae.a(this, t.b(DeliveryClaimViewModel.class), new a(this), new b(this));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private HashMap f14843d;

    /* JADX INFO: Access modifiers changed from: private */
    public final ll h() {
        Lazy lazy = this.f14841b;
        KProperty kProperty = f14840a[0];
        return (ll) lazy.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DeliveryClaimViewModel i() {
        Lazy lazy = this.f14842c;
        KProperty kProperty = f14840a[1];
        return (DeliveryClaimViewModel) lazy.b();
    }

    public void g() {
        HashMap map = this.f14843d;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.d, androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        g();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/agent/databinding/FragmentSummaryClaimDeliveryBsdBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class g extends Lambda implements Function0<ll> {
        g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ll a() {
            return ll.a(BsdSummaryFragment.this.getLayoutInflater());
        }
    }

    public BsdSummaryFragment() {
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        j();
        k();
        l();
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.c(inflater, "inflater");
        ll llVarH = h();
        j.a((Object) llVarH, "binding");
        return llVarH.a();
    }

    private final void j() {
        h().f.setText(String.valueOf(i().f().a()) + " AWB");
        try {
            FontButton fontButton = h().f11851a;
            j.a((Object) fontButton, "binding.btnSubmit");
            Integer numA = i().f().a();
            if (numA == null) {
                j.a();
            }
            fontButton.setEnabled(j.a(numA.intValue(), 0) > 0);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BsdSummaryFragment.this.i().j();
        }
    }

    private final void k() {
        h().f11851a.setOnClickListener(new c());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012.\u0010\u0002\u001a*\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005 \u0006*\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lkotlin/Pair;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements x<Pair<? extends String, ? extends Boolean>> {
        d() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Pair<String, Boolean> pair) {
            Boolean boolB = pair.b();
            if (boolB != null) {
                boolean zBooleanValue = boolB.booleanValue();
                String str = BuildConfig.FLAVOR;
                if (zBooleanValue) {
                    String strA = pair.a();
                    if (!(strA == null || n.a((CharSequence) strA))) {
                        UiHelper uiHelper = UiHelper.f16652a;
                        Context contextRequireContext = BsdSummaryFragment.this.requireContext();
                        j.a((Object) contextRequireContext, "requireContext()");
                        CoordinatorLayout coordinatorLayout = BsdSummaryFragment.this.h().f11852b;
                        j.a((Object) coordinatorLayout, "binding.clToast");
                        CoordinatorLayout coordinatorLayout2 = coordinatorLayout;
                        String strA2 = pair.a();
                        if (strA2 != null) {
                            str = strA2;
                        }
                        uiHelper.a(contextRequireContext, coordinatorLayout2, str);
                        return;
                    }
                }
                if (zBooleanValue) {
                    return;
                }
                UiHelper uiHelper2 = UiHelper.f16652a;
                Context contextRequireContext2 = BsdSummaryFragment.this.requireContext();
                j.a((Object) contextRequireContext2, "requireContext()");
                CoordinatorLayout coordinatorLayout3 = BsdSummaryFragment.this.h().f11852b;
                j.a((Object) coordinatorLayout3, "binding.clToast");
                CoordinatorLayout coordinatorLayout4 = coordinatorLayout3;
                String strA3 = pair.a();
                if (strA3 != null) {
                    str = strA3;
                }
                uiHelper2.b(contextRequireContext2, coordinatorLayout4, str);
            }
        }
    }

    private final void l() {
        i().c().a(getViewLifecycleOwner(), new d());
        i().h().a(getViewLifecycleOwner(), new e());
        i().b().a(getViewLifecycleOwner(), new f());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements x<Boolean> {
        e() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) throws ClassNotFoundException {
            if (bool == null || !bool.booleanValue()) {
                return;
            }
            Context contextRequireContext = BsdSummaryFragment.this.requireContext();
            j.a((Object) contextRequireContext, "requireContext()");
            Class<?> cls = Class.forName("id.anteraja.maa.view.ui.MaaMainActivity");
            j.a((Object) cls, "Class.forName(\"id.antera…view.ui.MaaMainActivity\")");
            Intent intentA = w.a(contextRequireContext, cls);
            String strValueOf = String.valueOf(BsdSummaryFragment.this.i().getL());
            intentA.putExtra("openTasklist", true);
            intentA.putExtra("orderType", "Delivery");
            intentA.putExtra("subType", 0);
            intentA.putExtra("msg", strValueOf + " AWB berhasil diterima dan siap untuk dikirim");
            BsdSummaryFragment.this.requireActivity().startActivity(intentA);
            BsdSummaryFragment.this.requireActivity().finish();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f14844a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.fragment.app.e eVar) {
            super(0);
            this.f14844a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ai a() {
            androidx.fragment.app.f fVarRequireActivity = this.f14844a.requireActivity();
            j.a((Object) fVarRequireActivity, "requireActivity()");
            ai viewModelStore = fVarRequireActivity.getViewModelStore();
            j.a((Object) viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<ah.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f14845a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(androidx.fragment.app.e eVar) {
            super(0);
            this.f14845a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ah.b a() {
            androidx.fragment.app.f fVarRequireActivity = this.f14845a.requireActivity();
            j.a((Object) fVarRequireActivity, "requireActivity()");
            ah.b defaultViewModelProviderFactory = fVarRequireActivity.getDefaultViewModelProviderFactory();
            j.a((Object) defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements x<Boolean> {
        f() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                ProgressBar progressBar = BsdSummaryFragment.this.h().f11854d;
                j.a((Object) progressBar, "binding.loading");
                progressBar.setVisibility(0);
                FontButton fontButton = BsdSummaryFragment.this.h().f11851a;
                j.a((Object) fontButton, "binding.btnSubmit");
                fontButton.setEnabled(false);
                FontButton fontButton2 = BsdSummaryFragment.this.h().f11851a;
                j.a((Object) fontButton2, "binding.btnSubmit");
                fontButton2.setText(BuildConfig.FLAVOR);
                return;
            }
            ProgressBar progressBar2 = BsdSummaryFragment.this.h().f11854d;
            j.a((Object) progressBar2, "binding.loading");
            progressBar2.setVisibility(8);
            FontButton fontButton3 = BsdSummaryFragment.this.h().f11851a;
            j.a((Object) fontButton3, "binding.btnSubmit");
            Integer numA = BsdSummaryFragment.this.i().f().a();
            if (numA == null) {
                j.a();
            }
            fontButton3.setEnabled(j.a(numA.intValue(), 0) > 0);
            FontButton fontButton4 = BsdSummaryFragment.this.h().f11851a;
            j.a((Object) fontButton4, "binding.btnSubmit");
            fontButton4.setText(BsdSummaryFragment.this.getString(b.l.q));
        }
    }
}
