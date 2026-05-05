package id.anteraja.maa.agent.view.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.b.a.b;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.ls;
import id.anteraja.maa.agent.model.DropoffTask;
import id.anteraja.maa.agent.model.DropoffTasklist;
import id.anteraja.maa.agent.view.adapter.TodayTasklistAdapter;
import id.anteraja.maa.agent.viewmodel.TasklistViewModel;
import id.anteraja.maa.common.utils.StringUtils;
import id.anteraja.maa.common.utils.UiHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bo, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u000f\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010(\u001a\u00020)H\u0002J\b\u0010*\u001a\u00020)H\u0002J\b\u0010+\u001a\u00020)H\u0002J\b\u0010,\u001a\u00020)H\u0002J&\u0010-\u001a\u0004\u0018\u00010.2\u0006\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u0001022\b\u00103\u001a\u0004\u0018\u000104H\u0016J\b\u00105\u001a\u00020)H\u0016J\u001a\u00106\u001a\u00020)2\u0006\u00107\u001a\u00020.2\b\u00103\u001a\u0004\u0018\u000104H\u0016J\u0010\u00108\u001a\u00020)2\u0006\u00109\u001a\u00020\nH\u0002R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\rR\u0010\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0018X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\u001eX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001b\u0010#\u001a\u00020$8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\b\u001a\u0004\b%\u0010&¨\u0006:"}, d2 = {"Lid/anteraja/maa/agent/view/ui/TodayTertundaFragment;", "Landroidx/fragment/app/Fragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentTasklistTodayBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentTasklistTodayBinding;", "binding$delegate", "Lkotlin/Lazy;", "isDelay", BuildConfig.FLAVOR, "()Z", "setDelay", "(Z)V", "itemListener", "id/anteraja/maa/agent/view/ui/TodayTertundaFragment$itemListener$1", "Lid/anteraja/maa/agent/view/ui/TodayTertundaFragment$itemListener$1;", "lManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "getLManager", "()Landroidx/recyclerview/widget/LinearLayoutManager;", "setLManager", "(Landroidx/recyclerview/widget/LinearLayoutManager;)V", "listAdapter", "Lid/anteraja/maa/agent/view/adapter/TodayTasklistAdapter;", "getListAdapter", "()Lid/anteraja/maa/agent/view/adapter/TodayTasklistAdapter;", "setListAdapter", "(Lid/anteraja/maa/agent/view/adapter/TodayTasklistAdapter;)V", "skeletonRecyclerView", "Lcom/ethanhua/skeleton/SkeletonScreen;", "getSkeletonRecyclerView", "()Lcom/ethanhua/skeleton/SkeletonScreen;", "setSkeletonRecyclerView", "(Lcom/ethanhua/skeleton/SkeletonScreen;)V", "viewModel", "Lid/anteraja/maa/agent/viewmodel/TasklistViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/TasklistViewModel;", "viewModel$delegate", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "initSkeletonRecyclerView", "initView", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "onViewCreated", "view", "showLoading", "isLoading", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class TodayTertundaFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f14656a = {kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(TodayTertundaFragment.class), "binding", "getBinding()Lid/anteraja/maa/agent/databinding/FragmentTasklistTodayBinding;")), kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(TodayTertundaFragment.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/TasklistViewModel;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TodayTasklistAdapter f14657b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.b.a.f f14658c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Lazy f14659d = kotlin.i.a(new f());
    private final Lazy e;
    private boolean f;
    private final g g;
    private HashMap h;

    /* JADX INFO: Access modifiers changed from: private */
    public final ls e() {
        Lazy lazy = this.f14659d;
        KProperty kProperty = f14656a[0];
        return (ls) lazy.b();
    }

    private final void i() {
    }

    public final TasklistViewModel a() {
        Lazy lazy = this.e;
        KProperty kProperty = f14656a[1];
        return (TasklistViewModel) lazy.b();
    }

    public void d() {
        HashMap map = this.h;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        d();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bo$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/agent/databinding/FragmentTasklistTodayBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class f extends Lambda implements Function0<ls> {
        f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ls a() {
            return ls.a(TodayTertundaFragment.this.getLayoutInflater());
        }
    }

    public TodayTertundaFragment() {
        a aVar = new a(this);
        this.e = androidx.fragment.app.ae.a(this, kotlin.jvm.internal.t.b(TasklistViewModel.class), new b(aVar), (Function0) null);
        this.g = new g();
    }

    public final TodayTasklistAdapter b() {
        TodayTasklistAdapter todayTasklistAdapter = this.f14657b;
        if (todayTasklistAdapter == null) {
            kotlin.jvm.internal.j.b("listAdapter");
        }
        return todayTasklistAdapter;
    }

    public final com.b.a.f c() {
        com.b.a.f fVar = this.f14658c;
        if (fVar == null) {
            kotlin.jvm.internal.j.b("skeletonRecyclerView");
        }
        return fVar;
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        ls lsVarE = e();
        kotlin.jvm.internal.j.a((Object) lsVarE, "binding");
        return lsVarE.a();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        f();
        h();
        i();
    }

    private final void f() {
        a().a(this.f);
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.j.a((Object) contextRequireContext, "requireContext()");
        this.f14657b = new TodayTasklistAdapter(contextRequireContext, false, this.g);
        RecyclerView recyclerView = e().f;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
        TodayTasklistAdapter todayTasklistAdapter = this.f14657b;
        if (todayTasklistAdapter == null) {
            kotlin.jvm.internal.j.b("listAdapter");
        }
        recyclerView.setAdapter(todayTasklistAdapter);
        g();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bo$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/fragment/app/Fragment;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<androidx.fragment.app.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f14660a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.fragment.app.e eVar) {
            super(0);
            this.f14660a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final androidx.fragment.app.e a() {
            return this.f14660a;
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bo$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<androidx.lifecycle.ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0 f14661a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Function0 function0) {
            super(0);
            this.f14661a = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final androidx.lifecycle.ai a() {
            androidx.lifecycle.ai viewModelStore = ((androidx.lifecycle.aj) this.f14661a.a()).getViewModelStore();
            kotlin.jvm.internal.j.a((Object) viewModelStore, "ownerProducer().viewModelStore");
            return viewModelStore;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean z) {
        try {
            if (!z) {
                com.b.a.f fVar = this.f14658c;
                if (fVar == null) {
                    kotlin.jvm.internal.j.b("skeletonRecyclerView");
                }
                fVar.b();
                return;
            }
            ConstraintLayout constraintLayout = e().f11873a;
            kotlin.jvm.internal.j.a((Object) constraintLayout, "binding.clNotFound");
            constraintLayout.setVisibility(8);
            com.b.a.f fVar2 = this.f14658c;
            if (fVar2 == null) {
                kotlin.jvm.internal.j.b("skeletonRecyclerView");
            }
            fVar2.a();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bo$g */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\n"}, d2 = {"id/anteraja/maa/agent/view/ui/TodayTertundaFragment$itemListener$1", "Lid/anteraja/maa/agent/view/adapter/TodayTasklistAdapter$ItemListListener;", "onDelete", BuildConfig.FLAVOR, "task", "Lid/anteraja/maa/agent/model/DropoffTask;", "onDownloadPdf", "onPay", "onPrintAwb", "onSendEmail", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class g implements TodayTasklistAdapter.a {
        g() {
        }

        @Override // id.anteraja.maa.agent.view.adapter.TodayTasklistAdapter.a
        public void a(DropoffTask dropoffTask) {
            kotlin.jvm.internal.j.c(dropoffTask, "task");
            throw new NotImplementedError("An operation is not implemented: Not yet implemented");
        }

        @Override // id.anteraja.maa.agent.view.adapter.TodayTasklistAdapter.a
        public void b(DropoffTask dropoffTask) {
            kotlin.jvm.internal.j.c(dropoffTask, "task");
            throw new NotImplementedError("An operation is not implemented: Not yet implemented");
        }

        @Override // id.anteraja.maa.agent.view.adapter.TodayTasklistAdapter.a
        public void c(DropoffTask dropoffTask) {
            kotlin.jvm.internal.j.c(dropoffTask, "task");
            throw new NotImplementedError("An operation is not implemented: Not yet implemented");
        }

        @Override // id.anteraja.maa.agent.view.adapter.TodayTasklistAdapter.a
        public void d(DropoffTask dropoffTask) {
            kotlin.jvm.internal.j.c(dropoffTask, "task");
            Bundle bundle = new Bundle();
            bundle.putSerializable("task", dropoffTask);
            BsdOptionsTasklistFragment bsdOptionsTasklistFragment = new BsdOptionsTasklistFragment();
            bsdOptionsTasklistFragment.setArguments(bundle);
            bsdOptionsTasklistFragment.a(true);
            bsdOptionsTasklistFragment.a(TodayTertundaFragment.this.getChildFragmentManager(), TodayTertundaFragment.this.getString(b.l.bT));
        }
    }

    private final void g() {
        b.a aVarA = com.b.a.d.a(e().f);
        TodayTasklistAdapter todayTasklistAdapter = this.f14657b;
        if (todayTasklistAdapter == null) {
            kotlin.jvm.internal.j.b("listAdapter");
        }
        com.b.a.b bVarA = aVarA.a(todayTasklistAdapter).a(true).c(15).b(false).b(1200).a(1).d(b.g.eg).a();
        kotlin.jvm.internal.j.a((Object) bVarA, "Skeleton.bind(binding.rv…item)\n            .show()");
        this.f14658c = bVarA;
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bo$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class c<T> implements androidx.lifecycle.x<Boolean> {
        c() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            if (bool != null) {
                boolean z = true;
                if (!bool.booleanValue() || TodayTertundaFragment.this.c() == null) {
                    TodayTertundaFragment.this.a(false);
                    List<DropoffTasklist> listA = TodayTertundaFragment.this.a().f().a();
                    if (listA != null && !listA.isEmpty()) {
                        z = false;
                    }
                    if (z) {
                        ConstraintLayout constraintLayout = TodayTertundaFragment.this.e().f11873a;
                        kotlin.jvm.internal.j.a((Object) constraintLayout, "binding.clNotFound");
                        constraintLayout.setVisibility(0);
                        return;
                    }
                    return;
                }
                ConstraintLayout constraintLayout2 = TodayTertundaFragment.this.e().f11873a;
                kotlin.jvm.internal.j.a((Object) constraintLayout2, "binding.clNotFound");
                constraintLayout2.setVisibility(8);
                TodayTertundaFragment.this.a(true);
            }
        }
    }

    private final void h() {
        a().e().a(getViewLifecycleOwner(), new c());
        a().f().a(requireActivity(), new d());
        a().b().a(getViewLifecycleOwner(), new e());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bo$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "Lid/anteraja/maa/agent/model/DropoffTasklist;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements androidx.lifecycle.x<List<DropoffTasklist>> {
        d() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(List<DropoffTasklist> list) {
            kotlin.jvm.internal.j.a((Object) list, "it");
            if (!list.isEmpty()) {
                TodayTertundaFragment.this.b().a(((DropoffTasklist) kotlin.collections.j.d((List) list)).getTasks());
                ConstraintLayout constraintLayout = TodayTertundaFragment.this.e().f11873a;
                kotlin.jvm.internal.j.a((Object) constraintLayout, "binding.clNotFound");
                constraintLayout.setVisibility(8);
                TextView textView = TodayTertundaFragment.this.e().h;
                kotlin.jvm.internal.j.a((Object) textView, "binding.tvDate");
                textView.setVisibility(0);
                TextView textView2 = TodayTertundaFragment.this.e().i;
                kotlin.jvm.internal.j.a((Object) textView2, "binding.tvTotalAwb");
                textView2.setVisibility(0);
                TextView textView3 = TodayTertundaFragment.this.e().h;
                kotlin.jvm.internal.j.a((Object) textView3, "binding.tvDate");
                StringUtils stringUtils = StringUtils.f16651a;
                Long date = ((DropoffTasklist) kotlin.collections.j.d((List) list)).getDate();
                textView3.setText(stringUtils.a(date != null ? date.longValue() : 0L));
                TextView textView4 = TodayTertundaFragment.this.e().i;
                kotlin.jvm.internal.j.a((Object) textView4, "binding.tvTotalAwb");
                textView4.setText(String.valueOf(((DropoffTasklist) kotlin.collections.j.d((List) list)).getTotalAwb()) + " AWB");
                return;
            }
            TodayTertundaFragment.this.b().a(new ArrayList());
            ConstraintLayout constraintLayout2 = TodayTertundaFragment.this.e().f11873a;
            kotlin.jvm.internal.j.a((Object) constraintLayout2, "binding.clNotFound");
            constraintLayout2.setVisibility(0);
            TextView textView5 = TodayTertundaFragment.this.e().h;
            kotlin.jvm.internal.j.a((Object) textView5, "binding.tvDate");
            textView5.setVisibility(8);
            TextView textView6 = TodayTertundaFragment.this.e().i;
            kotlin.jvm.internal.j.a((Object) textView6, "binding.tvTotalAwb");
            textView6.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bo$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements androidx.lifecycle.x<String> {
        e() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            if (str != null) {
                UiHelper uiHelper = UiHelper.f16652a;
                Context contextRequireContext = TodayTertundaFragment.this.requireContext();
                kotlin.jvm.internal.j.a((Object) contextRequireContext, "requireContext()");
                CoordinatorLayout coordinatorLayout = TodayTertundaFragment.this.e().f11874b;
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
        a().a(this.f);
    }
}
