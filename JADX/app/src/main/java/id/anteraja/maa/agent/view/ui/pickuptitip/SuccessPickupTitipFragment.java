package id.anteraja.maa.agent.view.ui.pickuptitip;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.ae;
import androidx.lifecycle.ah;
import androidx.lifecycle.ai;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.lm;
import id.anteraja.maa.agent.view.adapter.TitipTaskAdapter;
import id.anteraja.maa.agent.viewmodel.TitipPickupViewModel;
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

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000U\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\n\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001d\u001a\u00020\u001eH\u0002J\b\u0010\u001f\u001a\u00020\u001eH\u0002J\b\u0010 \u001a\u00020\u001eH\u0002J&\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&2\b\u0010'\u001a\u0004\u0018\u00010(H\u0016J\u001a\u0010)\u001a\u00020\u001e2\u0006\u0010*\u001a\u00020\"2\b\u0010'\u001a\u0004\u0018\u00010(H\u0016J\b\u0010+\u001a\u00020\u001eH\u0002R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001b\u0010\u0018\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\b\u001a\u0004\b\u001a\u0010\u001b¨\u0006,"}, d2 = {"Lid/anteraja/maa/agent/view/ui/pickuptitip/SuccessPickupTitipFragment;", "Landroidx/fragment/app/Fragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentSummaryHandoverTitipBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentSummaryHandoverTitipBinding;", "binding$delegate", "Lkotlin/Lazy;", "itemListener", "id/anteraja/maa/agent/view/ui/pickuptitip/SuccessPickupTitipFragment$itemListener$1", "Lid/anteraja/maa/agent/view/ui/pickuptitip/SuccessPickupTitipFragment$itemListener$1;", "lManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "getLManager", "()Landroidx/recyclerview/widget/LinearLayoutManager;", "setLManager", "(Landroidx/recyclerview/widget/LinearLayoutManager;)V", "listAdapter", "Lid/anteraja/maa/agent/view/adapter/TitipTaskAdapter;", "getListAdapter", "()Lid/anteraja/maa/agent/view/adapter/TitipTaskAdapter;", "setListAdapter", "(Lid/anteraja/maa/agent/view/adapter/TitipTaskAdapter;)V", "viewModel", "Lid/anteraja/maa/agent/viewmodel/TitipPickupViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/TitipPickupViewModel;", "viewModel$delegate", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "initView", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "setupScreenMode", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class SuccessPickupTitipFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f16116a = {t.a(new r(t.b(SuccessPickupTitipFragment.class), "binding", "getBinding()Lid/anteraja/maa/agent/databinding/FragmentSummaryHandoverTitipBinding;")), t.a(new r(t.b(SuccessPickupTitipFragment.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/TitipPickupViewModel;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TitipTaskAdapter f16117b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LinearLayoutManager f16118c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Lazy f16119d = i.a(new e());
    private final Lazy e = ae.a(this, t.b(TitipPickupViewModel.class), new a(this), new b(this));
    private final f f = new f();
    private HashMap g;

    private final lm b() {
        Lazy lazy = this.f16119d;
        KProperty kProperty = f16116a[0];
        return (lm) lazy.b();
    }

    private final TitipPickupViewModel c() {
        Lazy lazy = this.e;
        KProperty kProperty = f16116a[1];
        return (TitipPickupViewModel) lazy.b();
    }

    private final void g() {
    }

    public void a() {
        HashMap map = this.g;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        a();
    }

    public SuccessPickupTitipFragment() {
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/agent/databinding/FragmentSummaryHandoverTitipBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class e extends Lambda implements Function0<lm> {
        e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final lm a() {
            return lm.a(SuccessPickupTitipFragment.this.getLayoutInflater());
        }
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.c(inflater, "inflater");
        lm lmVarB = b();
        j.a((Object) lmVarB, "binding");
        return lmVarB.a();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        d();
        f();
        g();
    }

    private final void d() {
        this.f16117b = new TitipTaskAdapter(this.f, true);
        this.f16118c = new LinearLayoutManager(requireActivity(), 1, false);
        RecyclerView recyclerView = b().k;
        LinearLayoutManager linearLayoutManager = this.f16118c;
        if (linearLayoutManager == null) {
            j.b("lManager");
        }
        recyclerView.setLayoutManager(linearLayoutManager);
        TitipTaskAdapter titipTaskAdapter = this.f16117b;
        if (titipTaskAdapter == null) {
            j.b("listAdapter");
        }
        recyclerView.setAdapter(titipTaskAdapter);
        recyclerView.setHasFixedSize(true);
        e();
        TitipTaskAdapter titipTaskAdapter2 = this.f16117b;
        if (titipTaskAdapter2 == null) {
            j.b("listAdapter");
        }
        titipTaskAdapter2.a(c().i().a());
    }

    private final void e() {
        Integer numA = c().j().a();
        if (numA == null) {
            numA = 0;
        }
        if (j.a(numA.intValue(), 0) > 0) {
            ConstraintLayout constraintLayout = b().f11857c;
            j.a((Object) constraintLayout, "binding.clFailed");
            constraintLayout.setVisibility(0);
            ConstraintLayout constraintLayout2 = b().f11858d;
            j.a((Object) constraintLayout2, "binding.clSuccess");
            constraintLayout2.setVisibility(8);
            b().e.setText(getString(b.l.o, c().j().a()));
        } else {
            ConstraintLayout constraintLayout3 = b().f11858d;
            j.a((Object) constraintLayout3, "binding.clSuccess");
            constraintLayout3.setVisibility(0);
            ConstraintLayout constraintLayout4 = b().f11857c;
            j.a((Object) constraintLayout4, "binding.clFailed");
            constraintLayout4.setVisibility(4);
        }
        b().f.setText(getString(b.l.cj, c().g().a()));
        b().g.setText(getString(b.l.cj, c().g().a()));
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f16120a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.fragment.app.e eVar) {
            super(0);
            this.f16120a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ai a() {
            androidx.fragment.app.f fVarRequireActivity = this.f16120a.requireActivity();
            j.a((Object) fVarRequireActivity, "requireActivity()");
            ai viewModelStore = fVarRequireActivity.getViewModelStore();
            j.a((Object) viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<ah.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f16121a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(androidx.fragment.app.e eVar) {
            super(0);
            this.f16121a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ah.b a() {
            androidx.fragment.app.f fVarRequireActivity = this.f16121a.requireActivity();
            j.a((Object) fVarRequireActivity, "requireActivity()");
            ah.b defaultViewModelProviderFactory = fVarRequireActivity.getDefaultViewModelProviderFactory();
            j.a((Object) defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            SuccessPickupTitipFragment.this.requireActivity().finish();
        }
    }

    private final void f() {
        b().f11855a.setOnClickListener(new c());
        b().f11856b.setOnClickListener(new d());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            SuccessPickupTitipFragment.this.requireActivity().finish();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"id/anteraja/maa/agent/view/ui/pickuptitip/SuccessPickupTitipFragment$itemListener$1", "Lid/anteraja/maa/agent/view/adapter/TitipTaskAdapter$ItemListener;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class f implements TitipTaskAdapter.b {
        f() {
        }
    }
}
