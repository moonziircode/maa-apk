package id.anteraja.maa.agent.view.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.lifecycle.ah;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.b.a.b;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.ls;
import id.anteraja.maa.agent.model.DropoffTask;
import id.anteraja.maa.agent.model.DropoffTasklist;
import id.anteraja.maa.agent.model.response.PaymentTaskDetailResponse;
import id.anteraja.maa.agent.view.adapter.TodayTasklistAdapter;
import id.anteraja.maa.agent.view.ui.tasklistpayment.TasklistPaymentActivity;
import id.anteraja.maa.agent.viewmodel.PrintViewModel;
import id.anteraja.maa.agent.viewmodel.TasklistViewModel;
import id.anteraja.maa.common.utils.StringUtils;
import id.anteraja.maa.common.utils.UiHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bn, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000k\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000*\u0001\n\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010(\u001a\u00020)H\u0002J\b\u0010*\u001a\u00020)H\u0002J\b\u0010+\u001a\u00020)H\u0002J&\u0010,\u001a\u0004\u0018\u00010-2\u0006\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u0001012\b\u00102\u001a\u0004\u0018\u000103H\u0016J\b\u00104\u001a\u00020)H\u0016J\u001a\u00105\u001a\u00020)2\u0006\u00106\u001a\u00020-2\b\u00102\u001a\u0004\u0018\u000103H\u0016J\u0010\u00107\u001a\u00020)2\u0006\u00108\u001a\u000209H\u0002R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001b\u0010\u0018\u001a\u00020\u00198FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\b\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001d\u001a\u00020\u001eX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001b\u0010#\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\b\u001a\u0004\b%\u0010&¨\u0006:"}, d2 = {"Lid/anteraja/maa/agent/view/ui/TodayDropoffFragment;", "Landroidx/fragment/app/Fragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentTasklistTodayBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentTasklistTodayBinding;", "binding$delegate", "Lkotlin/Lazy;", "itemListener", "id/anteraja/maa/agent/view/ui/TodayDropoffFragment$itemListener$1", "Lid/anteraja/maa/agent/view/ui/TodayDropoffFragment$itemListener$1;", "lManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "getLManager", "()Landroidx/recyclerview/widget/LinearLayoutManager;", "setLManager", "(Landroidx/recyclerview/widget/LinearLayoutManager;)V", "listAdapter", "Lid/anteraja/maa/agent/view/adapter/TodayTasklistAdapter;", "getListAdapter", "()Lid/anteraja/maa/agent/view/adapter/TodayTasklistAdapter;", "setListAdapter", "(Lid/anteraja/maa/agent/view/adapter/TodayTasklistAdapter;)V", "sharedViewModel", "Lid/anteraja/maa/agent/viewmodel/PrintViewModel;", "getSharedViewModel", "()Lid/anteraja/maa/agent/viewmodel/PrintViewModel;", "sharedViewModel$delegate", "skeletonRecyclerView", "Lcom/ethanhua/skeleton/SkeletonScreen;", "getSkeletonRecyclerView", "()Lcom/ethanhua/skeleton/SkeletonScreen;", "setSkeletonRecyclerView", "(Lcom/ethanhua/skeleton/SkeletonScreen;)V", "viewModel", "Lid/anteraja/maa/agent/viewmodel/TasklistViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/TasklistViewModel;", "viewModel$delegate", "bindViewModel", BuildConfig.FLAVOR, "initSkeletonRecyclerView", "initView", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "onViewCreated", "view", "showLoading", "isLoading", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
public final class TodayDropoffFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f14640a = {kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(TodayDropoffFragment.class), "binding", "getBinding()Lid/anteraja/maa/agent/databinding/FragmentTasklistTodayBinding;")), kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(TodayDropoffFragment.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/TasklistViewModel;")), kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(TodayDropoffFragment.class), "sharedViewModel", "getSharedViewModel()Lid/anteraja/maa/agent/viewmodel/PrintViewModel;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TodayTasklistAdapter f14641b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.b.a.f f14642c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Lazy f14643d = kotlin.i.a(new j());
    private final Lazy e;
    private final Lazy f;
    private final k g;
    private HashMap h;

    /* JADX INFO: Access modifiers changed from: private */
    public final ls e() {
        Lazy lazy = this.f14643d;
        KProperty kProperty = f14640a[0];
        return (ls) lazy.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TasklistViewModel f() {
        Lazy lazy = this.e;
        KProperty kProperty = f14640a[1];
        return (TasklistViewModel) lazy.b();
    }

    public final PrintViewModel a() {
        Lazy lazy = this.f;
        KProperty kProperty = f14640a[2];
        return (PrintViewModel) lazy.b();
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

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bn$j */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/agent/databinding/FragmentTasklistTodayBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class j extends Lambda implements Function0<ls> {
        j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ls a() {
            return ls.a(TodayDropoffFragment.this.getLayoutInflater());
        }
    }

    public TodayDropoffFragment() {
        l lVar = new l();
        this.e = androidx.fragment.app.ae.a(this, kotlin.jvm.internal.t.b(TasklistViewModel.class), new c(lVar), (Function0) null);
        this.f = androidx.fragment.app.ae.a(this, kotlin.jvm.internal.t.b(PrintViewModel.class), new a(this), new b(this));
        this.g = new k();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bn$l */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroidx/fragment/app/Fragment;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class l extends Lambda implements Function0<androidx.fragment.app.e> {
        l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final androidx.fragment.app.e a() {
            androidx.fragment.app.e eVarRequireParentFragment = TodayDropoffFragment.this.requireParentFragment();
            kotlin.jvm.internal.j.a((Object) eVarRequireParentFragment, "requireParentFragment()");
            return eVarRequireParentFragment;
        }
    }

    public final TodayTasklistAdapter b() {
        TodayTasklistAdapter todayTasklistAdapter = this.f14641b;
        if (todayTasklistAdapter == null) {
            kotlin.jvm.internal.j.b("listAdapter");
        }
        return todayTasklistAdapter;
    }

    public final com.b.a.f c() {
        com.b.a.f fVar = this.f14642c;
        if (fVar == null) {
            kotlin.jvm.internal.j.b("skeletonRecyclerView");
        }
        return fVar;
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        g();
        ls lsVarE = e();
        kotlin.jvm.internal.j.a((Object) lsVarE, "binding");
        return lsVarE.a();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        i();
    }

    private final void g() {
        f().l().b(true);
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.j.a((Object) contextRequireContext, "requireContext()");
        this.f14641b = new TodayTasklistAdapter(contextRequireContext, true, this.g);
        RecyclerView recyclerView = e().f;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
        recyclerView.setNestedScrollingEnabled(false);
        TodayTasklistAdapter todayTasklistAdapter = this.f14641b;
        if (todayTasklistAdapter == null) {
            kotlin.jvm.internal.j.b("listAdapter");
        }
        recyclerView.setAdapter(todayTasklistAdapter);
        h();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bn$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class c extends Lambda implements Function0<androidx.lifecycle.ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0 f14646a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Function0 function0) {
            super(0);
            this.f14646a = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final androidx.lifecycle.ai a() {
            androidx.lifecycle.ai viewModelStore = ((androidx.lifecycle.aj) this.f14646a.a()).getViewModelStore();
            kotlin.jvm.internal.j.a((Object) viewModelStore, "ownerProducer().viewModelStore");
            return viewModelStore;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean z) {
        try {
            if (!z) {
                com.b.a.f fVar = this.f14642c;
                if (fVar == null) {
                    kotlin.jvm.internal.j.b("skeletonRecyclerView");
                }
                fVar.b();
                return;
            }
            ConstraintLayout constraintLayout = e().f11873a;
            kotlin.jvm.internal.j.a((Object) constraintLayout, "binding.clNotFound");
            constraintLayout.setVisibility(8);
            com.b.a.f fVar2 = this.f14642c;
            if (fVar2 == null) {
                kotlin.jvm.internal.j.b("skeletonRecyclerView");
            }
            fVar2.a();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bn$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<androidx.lifecycle.ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f14644a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.fragment.app.e eVar) {
            super(0);
            this.f14644a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final androidx.lifecycle.ai a() {
            androidx.fragment.app.f fVarRequireActivity = this.f14644a.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            androidx.lifecycle.ai viewModelStore = fVarRequireActivity.getViewModelStore();
            kotlin.jvm.internal.j.a((Object) viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bn$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<ah.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f14645a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(androidx.fragment.app.e eVar) {
            super(0);
            this.f14645a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ah.b a() {
            androidx.fragment.app.f fVarRequireActivity = this.f14645a.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            ah.b defaultViewModelProviderFactory = fVarRequireActivity.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.j.a((Object) defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bn$k */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\n"}, d2 = {"id/anteraja/maa/agent/view/ui/TodayDropoffFragment$itemListener$1", "Lid/anteraja/maa/agent/view/adapter/TodayTasklistAdapter$ItemListListener;", "onDelete", BuildConfig.FLAVOR, "task", "Lid/anteraja/maa/agent/model/DropoffTask;", "onDownloadPdf", "onPay", "onPrintAwb", "onSendEmail", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class k implements TodayTasklistAdapter.a {
        k() {
        }

        @Override // id.anteraja.maa.agent.view.adapter.TodayTasklistAdapter.a
        public void a(DropoffTask dropoffTask) {
            kotlin.jvm.internal.j.c(dropoffTask, "task");
            String str = "RemoveOrderConfirmationDialog_" + System.currentTimeMillis();
            Bundle bundle = new Bundle();
            bundle.putSerializable("task", dropoffTask);
            RemoveOrderConfirmationDialog removeOrderConfirmationDialog = new RemoveOrderConfirmationDialog();
            removeOrderConfirmationDialog.setArguments(bundle);
            removeOrderConfirmationDialog.a(false);
            androidx.fragment.app.f fVarRequireActivity = TodayDropoffFragment.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            removeOrderConfirmationDialog.a(fVarRequireActivity.getSupportFragmentManager(), str);
        }

        @Override // id.anteraja.maa.agent.view.adapter.TodayTasklistAdapter.a
        public void b(DropoffTask dropoffTask) {
            kotlin.jvm.internal.j.c(dropoffTask, "task");
            TodayDropoffFragment.this.a().a(dropoffTask.getTaskCode(), dropoffTask.getBookingId());
        }

        @Override // id.anteraja.maa.agent.view.adapter.TodayTasklistAdapter.a
        public void c(DropoffTask dropoffTask) {
            kotlin.jvm.internal.j.c(dropoffTask, "task");
            String str = "DownloadPdfDialog_" + System.currentTimeMillis();
            Bundle bundle = new Bundle();
            bundle.putSerializable("task", dropoffTask);
            DownloadPdfDialog downloadPdfDialog = new DownloadPdfDialog();
            downloadPdfDialog.setArguments(bundle);
            androidx.fragment.app.f fVarRequireActivity = TodayDropoffFragment.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            downloadPdfDialog.a(fVarRequireActivity.getSupportFragmentManager(), str);
        }

        @Override // id.anteraja.maa.agent.view.adapter.TodayTasklistAdapter.a
        public void d(DropoffTask dropoffTask) {
            kotlin.jvm.internal.j.c(dropoffTask, "task");
            Bundle bundle = new Bundle();
            bundle.putSerializable("task", dropoffTask);
            BsdOptionsTasklistFragment bsdOptionsTasklistFragment = new BsdOptionsTasklistFragment();
            bsdOptionsTasklistFragment.setArguments(bundle);
            bsdOptionsTasklistFragment.a(true);
            bsdOptionsTasklistFragment.a(TodayDropoffFragment.this.getChildFragmentManager(), TodayDropoffFragment.this.getString(b.l.bT));
        }
    }

    private final void h() {
        b.a aVarA = com.b.a.d.a(e().f);
        TodayTasklistAdapter todayTasklistAdapter = this.f14641b;
        if (todayTasklistAdapter == null) {
            kotlin.jvm.internal.j.b("listAdapter");
        }
        com.b.a.b bVarA = aVarA.a(todayTasklistAdapter).a(true).c(15).b(false).b(1200).a(1).d(b.g.eg).a();
        kotlin.jvm.internal.j.a((Object) bVarA, "Skeleton.bind(binding.rv…item)\n            .show()");
        this.f14642c = bVarA;
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bn$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements androidx.lifecycle.x<Boolean> {
        d() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            if (bool != null) {
                bool.booleanValue();
                TodayDropoffFragment.this.f().q();
            }
        }
    }

    private final void i() {
        f().l().a(getViewLifecycleOwner(), new d());
        a().c().a(getViewLifecycleOwner(), new e());
        a().h().a(getViewLifecycleOwner(), new f());
        f().e().a(getViewLifecycleOwner(), new g());
        f().f().a(getViewLifecycleOwner(), new h());
        f().b().a(getViewLifecycleOwner(), new i());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bn$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/PaymentTaskDetailResponse;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements androidx.lifecycle.x<PaymentTaskDetailResponse> {
        e() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(PaymentTaskDetailResponse paymentTaskDetailResponse) {
            if (paymentTaskDetailResponse != null) {
                Context contextRequireContext = TodayDropoffFragment.this.requireContext();
                kotlin.jvm.internal.j.a((Object) contextRequireContext, "requireContext()");
                Intent intentC = id.anteraja.maa.common.utils.w.c(contextRequireContext, TasklistPaymentActivity.class);
                intentC.putExtra("task", paymentTaskDetailResponse.getContent());
                TodayDropoffFragment.this.startActivity(intentC);
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bn$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements androidx.lifecycle.x<Boolean> {
        f() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            TodayDropoffFragment.this.f().q();
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bn$g */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements androidx.lifecycle.x<Boolean> {
        g() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            if (bool != null) {
                boolean z = true;
                if (!bool.booleanValue() || TodayDropoffFragment.this.c() == null) {
                    TodayDropoffFragment.this.a(false);
                    List<DropoffTasklist> listA = TodayDropoffFragment.this.f().f().a();
                    if (listA != null && !listA.isEmpty()) {
                        z = false;
                    }
                    if (z) {
                        ConstraintLayout constraintLayout = TodayDropoffFragment.this.e().f11873a;
                        kotlin.jvm.internal.j.a((Object) constraintLayout, "binding.clNotFound");
                        constraintLayout.setVisibility(0);
                        return;
                    }
                    return;
                }
                ConstraintLayout constraintLayout2 = TodayDropoffFragment.this.e().f11873a;
                kotlin.jvm.internal.j.a((Object) constraintLayout2, "binding.clNotFound");
                constraintLayout2.setVisibility(8);
                TodayDropoffFragment.this.a(true);
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bn$h */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "Lid/anteraja/maa/agent/model/DropoffTasklist;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class h<T> implements androidx.lifecycle.x<List<DropoffTasklist>> {
        h() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(List<DropoffTasklist> list) {
            kotlin.jvm.internal.j.a((Object) list, "it");
            if (!list.isEmpty()) {
                TodayDropoffFragment.this.b().a(((DropoffTasklist) kotlin.collections.j.d((List) list)).getTasks());
                TextView textView = TodayDropoffFragment.this.e().h;
                kotlin.jvm.internal.j.a((Object) textView, "binding.tvDate");
                textView.setVisibility(0);
                TextView textView2 = TodayDropoffFragment.this.e().i;
                kotlin.jvm.internal.j.a((Object) textView2, "binding.tvTotalAwb");
                textView2.setVisibility(0);
                TextView textView3 = TodayDropoffFragment.this.e().h;
                kotlin.jvm.internal.j.a((Object) textView3, "binding.tvDate");
                StringUtils stringUtils = StringUtils.f16651a;
                Long date = ((DropoffTasklist) kotlin.collections.j.d((List) list)).getDate();
                textView3.setText(stringUtils.a(date != null ? date.longValue() : 0L));
                TextView textView4 = TodayDropoffFragment.this.e().i;
                kotlin.jvm.internal.j.a((Object) textView4, "binding.tvTotalAwb");
                textView4.setText(String.valueOf(((DropoffTasklist) kotlin.collections.j.d((List) list)).getTotalAwb()) + " AWB");
                ConstraintLayout constraintLayout = TodayDropoffFragment.this.e().f11873a;
                kotlin.jvm.internal.j.a((Object) constraintLayout, "binding.clNotFound");
                constraintLayout.setVisibility(8);
                return;
            }
            TodayDropoffFragment.this.b().a(new ArrayList());
            ConstraintLayout constraintLayout2 = TodayDropoffFragment.this.e().f11873a;
            kotlin.jvm.internal.j.a((Object) constraintLayout2, "binding.clNotFound");
            constraintLayout2.setVisibility(0);
            TextView textView5 = TodayDropoffFragment.this.e().h;
            kotlin.jvm.internal.j.a((Object) textView5, "binding.tvDate");
            textView5.setVisibility(8);
            TextView textView6 = TodayDropoffFragment.this.e().i;
            kotlin.jvm.internal.j.a((Object) textView6, "binding.tvTotalAwb");
            textView6.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bn$i */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class i<T> implements androidx.lifecycle.x<String> {
        i() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            if (str != null) {
                UiHelper uiHelper = UiHelper.f16652a;
                Context contextRequireContext = TodayDropoffFragment.this.requireContext();
                kotlin.jvm.internal.j.a((Object) contextRequireContext, "requireContext()");
                CoordinatorLayout coordinatorLayout = TodayDropoffFragment.this.e().f11874b;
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
        f().l().b(false);
    }
}
