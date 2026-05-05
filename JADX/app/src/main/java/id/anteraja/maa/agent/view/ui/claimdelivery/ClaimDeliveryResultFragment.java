package id.anteraja.maa.agent.view.ui.claimdelivery;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.ae;
import androidx.fragment.app.e;
import androidx.fragment.app.f;
import androidx.lifecycle.ah;
import androidx.lifecycle.ai;
import androidx.navigation.t;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.li;
import id.anteraja.maa.agent.model.request.ValidateDeliveryReq;
import id.anteraja.maa.agent.viewmodel.DeliveryClaimViewModel;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.ArrayList;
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

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.claimdelivery.a, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0002J\b\u0010\u0010\u001a\u00020\u000fH\u0002J&\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\u001a\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u00122\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000b\u0010\f¨\u0006\u001b"}, d2 = {"Lid/anteraja/maa/agent/view/ui/claimdelivery/ClaimDeliveryResultFragment;", "Landroidx/fragment/app/Fragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentSuccessClaimBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentSuccessClaimBinding;", "binding$delegate", "Lkotlin/Lazy;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/DeliveryClaimViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/DeliveryClaimViewModel;", "viewModel$delegate", "bindViewEvent", BuildConfig.FLAVOR, "initView", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class ClaimDeliveryResultFragment extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f14892a = {t.a(new r(t.b(ClaimDeliveryResultFragment.class), "binding", "getBinding()Lid/anteraja/maa/agent/databinding/FragmentSuccessClaimBinding;")), t.a(new r(t.b(ClaimDeliveryResultFragment.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/DeliveryClaimViewModel;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lazy f14893b = i.a(new d());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f14894c = ae.a(this, t.b(DeliveryClaimViewModel.class), new a(this), new b(this));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private HashMap f14895d;

    private final li b() {
        Lazy lazy = this.f14893b;
        KProperty kProperty = f14892a[0];
        return (li) lazy.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DeliveryClaimViewModel c() {
        Lazy lazy = this.f14894c;
        KProperty kProperty = f14892a[1];
        return (DeliveryClaimViewModel) lazy.b();
    }

    public void a() {
        HashMap map = this.f14895d;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        a();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.claimdelivery.a$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/agent/databinding/FragmentSuccessClaimBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class d extends Lambda implements Function0<li> {
        d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final li a() {
            return li.a(ClaimDeliveryResultFragment.this.getLayoutInflater());
        }
    }

    public ClaimDeliveryResultFragment() {
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.c(inflater, "inflater");
        li liVarB = b();
        j.a((Object) liVarB, "binding");
        return liVarB.a();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        d();
        e();
    }

    private final void d() {
        ArrayList<ValidateDeliveryReq> arrayListA;
        FontTextView fontTextView = b().g;
        j.a((Object) fontTextView, "binding.labelSuccess");
        fontTextView.setText(getString(b.l.cj, Integer.valueOf(c().getL())));
        if (j.a((Object) c().h().a(), (Object) true) && (arrayListA = c().e().a()) != null) {
            ArrayList<ValidateDeliveryReq> arrayList = arrayListA;
            if (arrayList == null || arrayList.isEmpty()) {
                FontTextView fontTextView2 = b().e;
                j.a((Object) fontTextView2, "binding.labelNote");
                fontTextView2.setText(getString(b.l.cf));
                FontTextView fontTextView3 = b().f;
                j.a((Object) fontTextView3, "binding.labelNote2");
                fontTextView3.setVisibility(8);
                b().f11842d.setImageResource(b.e.s);
                b().f11839a.setText("Kembali ke menu utama");
                return;
            }
        }
        FontTextView fontTextView4 = b().e;
        j.a((Object) fontTextView4, "binding.labelNote");
        fontTextView4.setText(getString(b.l.n));
        b().f11842d.setImageResource(b.e.r);
        b().f11839a.setText("Kembali ke menu scan");
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.claimdelivery.a$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ArrayList<ValidateDeliveryReq> arrayListA;
            if (j.a((Object) ClaimDeliveryResultFragment.this.c().h().a(), (Object) true) && (arrayListA = ClaimDeliveryResultFragment.this.c().e().a()) != null) {
                ArrayList<ValidateDeliveryReq> arrayList = arrayListA;
                if (arrayList == null || arrayList.isEmpty()) {
                    ClaimDeliveryResultFragment.this.requireActivity().finish();
                    return;
                }
            }
            ClaimDeliveryResultFragment.this.c().h().b((Boolean) null);
            androidx.navigation.t tVarA = new t.a().a(b.f.ms, true).a();
            j.a((Object) tVarA, "NavOptions.Builder()\n   …                 .build()");
            androidx.navigation.fragment.b.a(ClaimDeliveryResultFragment.this).a(b.f.ms, null, tVarA);
        }
    }

    private final void e() {
        b().f11839a.setOnClickListener(new c());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.claimdelivery.a$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e f14896a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(e eVar) {
            super(0);
            this.f14896a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ai a() {
            f fVarRequireActivity = this.f14896a.requireActivity();
            j.a((Object) fVarRequireActivity, "requireActivity()");
            ai viewModelStore = fVarRequireActivity.getViewModelStore();
            j.a((Object) viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.claimdelivery.a$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<ah.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e f14897a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(e eVar) {
            super(0);
            this.f14897a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ah.b a() {
            f fVarRequireActivity = this.f14897a.requireActivity();
            j.a((Object) fVarRequireActivity, "requireActivity()");
            ah.b defaultViewModelProviderFactory = fVarRequireActivity.getDefaultViewModelProviderFactory();
            j.a((Object) defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }
}
