package id.anteraja.maa.agent.view.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.lr;
import id.anteraja.maa.agent.view.adapter.ViewPagerChipTasklistAdapter;
import id.anteraja.maa.agent.viewmodel.MaaTaskListViewModel;
import id.anteraja.maa.agent.viewmodel.TasklistViewModel;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.k, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001f\u001a\u00020 H\u0002J&\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&2\b\u0010'\u001a\u0004\u0018\u00010(H\u0016J\b\u0010)\u001a\u00020 H\u0016J\u001a\u0010*\u001a\u00020 2\u0006\u0010+\u001a\u00020\"2\b\u0010'\u001a\u0004\u0018\u00010(H\u0016R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001b\u0010\u000f\u001a\u00020\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\b\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001a\u001a\u00020\u001b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\b\u001a\u0004\b\u001c\u0010\u001d¨\u0006,"}, d2 = {"Lid/anteraja/maa/agent/view/ui/DeliveryFragment;", "Landroidx/fragment/app/Fragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentTasklistTertundaBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentTasklistTertundaBinding;", "binding$delegate", "Lkotlin/Lazy;", "lManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "getLManager", "()Landroidx/recyclerview/widget/LinearLayoutManager;", "setLManager", "(Landroidx/recyclerview/widget/LinearLayoutManager;)V", "sharedViewModel", "Lid/anteraja/maa/agent/viewmodel/MaaTaskListViewModel;", "getSharedViewModel", "()Lid/anteraja/maa/agent/viewmodel/MaaTaskListViewModel;", "sharedViewModel$delegate", "skeletonRecyclerView", "Lcom/ethanhua/skeleton/SkeletonScreen;", "getSkeletonRecyclerView", "()Lcom/ethanhua/skeleton/SkeletonScreen;", "setSkeletonRecyclerView", "(Lcom/ethanhua/skeleton/SkeletonScreen;)V", "viewModel", "Lid/anteraja/maa/agent/viewmodel/TasklistViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/TasklistViewModel;", "viewModel$delegate", "initView", BuildConfig.FLAVOR, "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onPause", "onViewCreated", "view", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class DeliveryFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f15800a = {kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(DeliveryFragment.class), "binding", "getBinding()Lid/anteraja/maa/agent/databinding/FragmentTasklistTertundaBinding;")), kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(DeliveryFragment.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/TasklistViewModel;")), kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(DeliveryFragment.class), "sharedViewModel", "getSharedViewModel()Lid/anteraja/maa/agent/viewmodel/MaaTaskListViewModel;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lazy f15801b = kotlin.i.a(new d());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f15802c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Lazy f15803d;
    private HashMap e;

    /* JADX INFO: Access modifiers changed from: private */
    public final lr d() {
        Lazy lazy = this.f15801b;
        KProperty kProperty = f15800a[0];
        return (lr) lazy.b();
    }

    public final TasklistViewModel a() {
        Lazy lazy = this.f15802c;
        KProperty kProperty = f15800a[1];
        return (TasklistViewModel) lazy.b();
    }

    public final MaaTaskListViewModel b() {
        Lazy lazy = this.f15803d;
        KProperty kProperty = f15800a[2];
        return (MaaTaskListViewModel) lazy.b();
    }

    public void c() {
        HashMap map = this.e;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        c();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.k$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/agent/databinding/FragmentTasklistTertundaBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class d extends Lambda implements Function0<lr> {
        d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final lr a() {
            return lr.a(DeliveryFragment.this.getLayoutInflater());
        }
    }

    public DeliveryFragment() {
        Function0 function0 = (Function0) null;
        this.f15802c = androidx.fragment.app.ae.a(this, kotlin.jvm.internal.t.b(TasklistViewModel.class), new b(new a(this)), function0);
        this.f15803d = androidx.fragment.app.ae.a(this, kotlin.jvm.internal.t.b(MaaTaskListViewModel.class), new c(new f()), function0);
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.k$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroidx/fragment/app/Fragment;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class f extends Lambda implements Function0<androidx.fragment.app.e> {
        f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final androidx.fragment.app.e a() {
            androidx.fragment.app.e eVarRequireParentFragment = DeliveryFragment.this.requireParentFragment();
            kotlin.jvm.internal.j.a((Object) eVarRequireParentFragment, "requireParentFragment()");
            return eVarRequireParentFragment;
        }
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        e();
        lr lrVarD = d();
        kotlin.jvm.internal.j.a((Object) lrVarD, "binding");
        return lrVarD.a();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ArrayList arrayListD = kotlin.collections.j.d(new TodayDeliveryFragment(), new PastDeliveryFragment());
        ViewPager2 viewPager2 = d().f;
        androidx.fragment.app.n childFragmentManager = getChildFragmentManager();
        kotlin.jvm.internal.j.a((Object) childFragmentManager, "childFragmentManager");
        androidx.lifecycle.i lifecycle = getLifecycle();
        kotlin.jvm.internal.j.a((Object) lifecycle, "lifecycle");
        viewPager2.setAdapter(new ViewPagerChipTasklistAdapter(childFragmentManager, lifecycle, arrayListD));
        viewPager2.setUserInputEnabled(false);
        d().f11872d.setOnCheckedChangeListener(new e());
        Integer numA = b().m().a();
        if (numA == null) {
            numA = 0;
        }
        kotlin.jvm.internal.j.a((Object) numA, "sharedViewModel.subType.value ?: 0");
        int iIntValue = numA.intValue();
        d().f.a(iIntValue, false);
        View childAt = d().f11872d.getChildAt(iIntValue);
        if (childAt == null) {
            throw new TypeCastException("null cannot be cast to non-null type com.google.android.material.chip.Chip");
        }
        d().f11872d.a(((Chip) childAt).getId());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.k$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "group", "Lcom/google/android/material/chip/ChipGroup;", "kotlin.jvm.PlatformType", "checkedId", BuildConfig.FLAVOR, "onCheckedChanged"}, k = 3, mv = {1, 1, 15})
    static final class e implements ChipGroup.c {
        e() {
        }

        @Override // com.google.android.material.chip.ChipGroup.c
        public final void a(ChipGroup chipGroup, int i) {
            DeliveryFragment.this.a().a(0);
            Chip chip = DeliveryFragment.this.d().f11870b;
            kotlin.jvm.internal.j.a((Object) chip, "binding.cToday");
            if (i == chip.getId()) {
                DeliveryFragment.this.d().f.a(0, false);
                return;
            }
            Chip chip2 = DeliveryFragment.this.d().f11871c;
            kotlin.jvm.internal.j.a((Object) chip2, "binding.cYesterday");
            if (i == chip2.getId()) {
                DeliveryFragment.this.d().f.a(1, false);
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.k$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/fragment/app/Fragment;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<androidx.fragment.app.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f15804a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.fragment.app.e eVar) {
            super(0);
            this.f15804a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final androidx.fragment.app.e a() {
            return this.f15804a;
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.k$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<androidx.lifecycle.ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0 f15805a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Function0 function0) {
            super(0);
            this.f15805a = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final androidx.lifecycle.ai a() {
            androidx.lifecycle.ai viewModelStore = ((androidx.lifecycle.aj) this.f15805a.a()).getViewModelStore();
            kotlin.jvm.internal.j.a((Object) viewModelStore, "ownerProducer().viewModelStore");
            return viewModelStore;
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.k$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class c extends Lambda implements Function0<androidx.lifecycle.ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0 f15806a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Function0 function0) {
            super(0);
            this.f15806a = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final androidx.lifecycle.ai a() {
            androidx.lifecycle.ai viewModelStore = ((androidx.lifecycle.aj) this.f15806a.a()).getViewModelStore();
            kotlin.jvm.internal.j.a((Object) viewModelStore, "ownerProducer().viewModelStore");
            return viewModelStore;
        }
    }

    private final void e() {
        Chip chip = d().f11870b;
        kotlin.jvm.internal.j.a((Object) chip, "binding.cToday");
        chip.setText(getString(b.l.ci));
        Chip chip2 = d().f11871c;
        kotlin.jvm.internal.j.a((Object) chip2, "binding.cYesterday");
        chip2.setText(getString(b.l.cc));
    }

    @Override // androidx.fragment.app.e
    public void onPause() {
        super.onPause();
        b().m().b(num);
        Integer numA = b().m().a();
        num = numA != null ? numA : 0;
        kotlin.jvm.internal.j.a((Object) num, "sharedViewModel.subType.value ?: 0");
        int iIntValue = num.intValue();
        d().f.a(iIntValue, false);
        View childAt = d().f11872d.getChildAt(iIntValue);
        if (childAt == null) {
            throw new TypeCastException("null cannot be cast to non-null type com.google.android.material.chip.Chip");
        }
        d().f11872d.a(((Chip) childAt).getId());
    }
}
