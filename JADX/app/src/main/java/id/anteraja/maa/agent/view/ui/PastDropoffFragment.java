package id.anteraja.maa.agent.view.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.b.a.b;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.lq;
import id.anteraja.maa.agent.model.DropoffTask;
import id.anteraja.maa.agent.model.DropoffTasklist;
import id.anteraja.maa.agent.view.adapter.ExpandableListAdapter;
import id.anteraja.maa.agent.viewmodel.TasklistViewModel;
import id.anteraja.maa.common.utils.UiHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.ay, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000*\u0001\n\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010#\u001a\u00020$H\u0002J\b\u0010%\u001a\u00020$H\u0002J\b\u0010&\u001a\u00020$H\u0002J\b\u0010'\u001a\u00020$H\u0002J&\u0010(\u001a\u0004\u0018\u00010)2\u0006\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010-2\b\u0010.\u001a\u0004\u0018\u00010/H\u0016J\b\u00100\u001a\u00020$H\u0016J\u001a\u00101\u001a\u00020$2\u0006\u00102\u001a\u00020)2\b\u0010.\u001a\u0004\u0018\u00010/H\u0016J\u0010\u00103\u001a\u00020$2\u0006\u00104\u001a\u000205H\u0002R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001b\u0010\u001e\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\b\u001a\u0004\b \u0010!¨\u00066"}, d2 = {"Lid/anteraja/maa/agent/view/ui/PastDropoffFragment;", "Landroidx/fragment/app/Fragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentTasklistPastBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentTasklistPastBinding;", "binding$delegate", "Lkotlin/Lazy;", "itemListener", "id/anteraja/maa/agent/view/ui/PastDropoffFragment$itemListener$1", "Lid/anteraja/maa/agent/view/ui/PastDropoffFragment$itemListener$1;", "lManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "getLManager", "()Landroidx/recyclerview/widget/LinearLayoutManager;", "setLManager", "(Landroidx/recyclerview/widget/LinearLayoutManager;)V", "listAdapter", "Lid/anteraja/maa/agent/view/adapter/ExpandableListAdapter;", "getListAdapter", "()Lid/anteraja/maa/agent/view/adapter/ExpandableListAdapter;", "setListAdapter", "(Lid/anteraja/maa/agent/view/adapter/ExpandableListAdapter;)V", "skeletonRecyclerView", "Lcom/ethanhua/skeleton/SkeletonScreen;", "getSkeletonRecyclerView", "()Lcom/ethanhua/skeleton/SkeletonScreen;", "setSkeletonRecyclerView", "(Lcom/ethanhua/skeleton/SkeletonScreen;)V", "viewModel", "Lid/anteraja/maa/agent/viewmodel/TasklistViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/TasklistViewModel;", "viewModel$delegate", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "initSkeletonRecyclerView", "initView", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "onViewCreated", "view", "showLoading", "isLoading", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
public final class PastDropoffFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f14449a = {kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(PastDropoffFragment.class), "binding", "getBinding()Lid/anteraja/maa/agent/databinding/FragmentTasklistPastBinding;")), kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(PastDropoffFragment.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/TasklistViewModel;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ExpandableListAdapter f14450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.b.a.f f14451c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Lazy f14452d = kotlin.i.a(new f());
    private final Lazy e;
    private final g f;
    private HashMap g;

    /* JADX INFO: Access modifiers changed from: private */
    public final lq d() {
        Lazy lazy = this.f14452d;
        KProperty kProperty = f14449a[0];
        return (lq) lazy.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TasklistViewModel e() {
        Lazy lazy = this.e;
        KProperty kProperty = f14449a[1];
        return (TasklistViewModel) lazy.b();
    }

    private final void h() {
    }

    public void c() {
        HashMap map = this.g;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        c();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.ay$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/agent/databinding/FragmentTasklistPastBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class f extends Lambda implements Function0<lq> {
        f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final lq a() {
            return lq.a(PastDropoffFragment.this.getLayoutInflater());
        }
    }

    public PastDropoffFragment() {
        h hVar = new h();
        this.e = androidx.fragment.app.ae.a(this, kotlin.jvm.internal.t.b(TasklistViewModel.class), new a(hVar), (Function0) null);
        this.f = new g();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.ay$h */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroidx/fragment/app/Fragment;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class h extends Lambda implements Function0<androidx.fragment.app.e> {
        h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final androidx.fragment.app.e a() {
            androidx.fragment.app.e eVarRequireParentFragment = PastDropoffFragment.this.requireParentFragment();
            kotlin.jvm.internal.j.a((Object) eVarRequireParentFragment, "requireParentFragment()");
            return eVarRequireParentFragment;
        }
    }

    public final ExpandableListAdapter a() {
        ExpandableListAdapter expandableListAdapter = this.f14450b;
        if (expandableListAdapter == null) {
            kotlin.jvm.internal.j.b("listAdapter");
        }
        return expandableListAdapter;
    }

    public final com.b.a.f b() {
        com.b.a.f fVar = this.f14451c;
        if (fVar == null) {
            kotlin.jvm.internal.j.b("skeletonRecyclerView");
        }
        return fVar;
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        f();
        i();
        h();
        lq lqVarD = d();
        kotlin.jvm.internal.j.a((Object) lqVarD, "binding");
        return lqVarD.a();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
    }

    private final void f() {
        e().l().b(true);
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.j.a((Object) contextRequireContext, "requireContext()");
        this.f14450b = new ExpandableListAdapter(contextRequireContext, new ArrayList(), true, this.f);
        RecyclerView recyclerView = d().f;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
        ExpandableListAdapter expandableListAdapter = this.f14450b;
        if (expandableListAdapter == null) {
            kotlin.jvm.internal.j.b("listAdapter");
        }
        recyclerView.setAdapter(expandableListAdapter);
        g();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.ay$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<androidx.lifecycle.ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0 f14453a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function0 function0) {
            super(0);
            this.f14453a = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final androidx.lifecycle.ai a() {
            androidx.lifecycle.ai viewModelStore = ((androidx.lifecycle.aj) this.f14453a.a()).getViewModelStore();
            kotlin.jvm.internal.j.a((Object) viewModelStore, "ownerProducer().viewModelStore");
            return viewModelStore;
        }
    }

    private final void g() {
        b.a aVarA = com.b.a.d.a(d().f);
        ExpandableListAdapter expandableListAdapter = this.f14450b;
        if (expandableListAdapter == null) {
            kotlin.jvm.internal.j.b("listAdapter");
        }
        com.b.a.b bVarA = aVarA.a(expandableListAdapter).a(true).c(15).b(false).b(1200).a(1).d(b.g.eg).a();
        kotlin.jvm.internal.j.a((Object) bVarA, "Skeleton.bind(binding.rv…item)\n            .show()");
        this.f14451c = bVarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean z) {
        try {
            if (!z) {
                com.b.a.f fVar = this.f14451c;
                if (fVar == null) {
                    kotlin.jvm.internal.j.b("skeletonRecyclerView");
                }
                fVar.b();
                return;
            }
            ConstraintLayout constraintLayout = d().f11865a;
            kotlin.jvm.internal.j.a((Object) constraintLayout, "binding.clNotFound");
            constraintLayout.setVisibility(8);
            com.b.a.f fVar2 = this.f14451c;
            if (fVar2 == null) {
                kotlin.jvm.internal.j.b("skeletonRecyclerView");
            }
            fVar2.a();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.ay$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class b<T> implements androidx.lifecycle.x<Boolean> {
        b() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            if (bool != null) {
                bool.booleanValue();
                PastDropoffFragment.this.e().q();
            }
        }
    }

    private final void i() {
        e().l().a(getViewLifecycleOwner(), new b());
        e().e().a(getViewLifecycleOwner(), new c());
        e().f().a(requireActivity(), new d());
        e().b().a(getViewLifecycleOwner(), new e());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.ay$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class c<T> implements androidx.lifecycle.x<Boolean> {
        c() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            if (bool != null) {
                boolean z = true;
                if (!bool.booleanValue() || PastDropoffFragment.this.b() == null) {
                    PastDropoffFragment.this.a(false);
                    List<DropoffTasklist> listA = PastDropoffFragment.this.e().f().a();
                    if (listA != null && !listA.isEmpty()) {
                        z = false;
                    }
                    if (z) {
                        ConstraintLayout constraintLayout = PastDropoffFragment.this.d().f11865a;
                        kotlin.jvm.internal.j.a((Object) constraintLayout, "binding.clNotFound");
                        constraintLayout.setVisibility(0);
                        return;
                    }
                    return;
                }
                ConstraintLayout constraintLayout2 = PastDropoffFragment.this.d().f11865a;
                kotlin.jvm.internal.j.a((Object) constraintLayout2, "binding.clNotFound");
                constraintLayout2.setVisibility(8);
                PastDropoffFragment.this.a(true);
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.ay$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "Lid/anteraja/maa/agent/model/DropoffTasklist;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements androidx.lifecycle.x<List<DropoffTasklist>> {
        d() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(List<DropoffTasklist> list) {
            ExpandableListAdapter expandableListAdapterA = PastDropoffFragment.this.a();
            kotlin.jvm.internal.j.a((Object) list, "it");
            expandableListAdapterA.a(list);
            if (!list.isEmpty()) {
                ConstraintLayout constraintLayout = PastDropoffFragment.this.d().f11865a;
                kotlin.jvm.internal.j.a((Object) constraintLayout, "binding.clNotFound");
                constraintLayout.setVisibility(8);
            } else {
                ConstraintLayout constraintLayout2 = PastDropoffFragment.this.d().f11865a;
                kotlin.jvm.internal.j.a((Object) constraintLayout2, "binding.clNotFound");
                constraintLayout2.setVisibility(0);
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.ay$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements androidx.lifecycle.x<String> {
        e() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            if (str != null) {
                UiHelper uiHelper = UiHelper.f16652a;
                Context contextRequireContext = PastDropoffFragment.this.requireContext();
                kotlin.jvm.internal.j.a((Object) contextRequireContext, "requireContext()");
                CoordinatorLayout coordinatorLayout = PastDropoffFragment.this.d().f11866b;
                kotlin.jvm.internal.j.a((Object) coordinatorLayout, "binding.clToast");
                CoordinatorLayout coordinatorLayout2 = coordinatorLayout;
                if (str == null) {
                    str = BuildConfig.FLAVOR;
                }
                uiHelper.b(contextRequireContext, coordinatorLayout2, str);
            }
        }
    }

    @Override // androidx.fragment.app.e
    public void onResume() {
        super.onResume();
        e().l().b(true);
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.ay$g */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"id/anteraja/maa/agent/view/ui/PastDropoffFragment$itemListener$1", "Lid/anteraja/maa/agent/view/adapter/ExpandableListAdapter$ItemListListener;", "onOptionClickListener", BuildConfig.FLAVOR, "task", "Lid/anteraja/maa/agent/model/DropoffTask;", "position", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class g implements ExpandableListAdapter.c {
        g() {
        }

        @Override // id.anteraja.maa.agent.view.adapter.ExpandableListAdapter.c
        public void a(DropoffTask dropoffTask, int i) {
            kotlin.jvm.internal.j.c(dropoffTask, "task");
            Bundle bundle = new Bundle();
            bundle.putSerializable("task", dropoffTask);
            BsdOptionsTasklistFragment bsdOptionsTasklistFragment = new BsdOptionsTasklistFragment();
            bsdOptionsTasklistFragment.setArguments(bundle);
            bsdOptionsTasklistFragment.a(true);
            bsdOptionsTasklistFragment.a(PastDropoffFragment.this.getChildFragmentManager(), PastDropoffFragment.this.getString(b.l.bT));
        }
    }
}
