package id.anteraja.maa.agent.view.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.lifecycle.ah;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.b.a.b;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.gz;
import id.anteraja.maa.agent.model.response.DeliveryTasklistUi;
import id.anteraja.maa.agent.model.response.UmaxDlvDetails;
import id.anteraja.maa.agent.view.adapter.DeliveryTasklistAdapter;
import id.anteraja.maa.agent.view.ui.delivery.DetailDeliveryActivity;
import id.anteraja.maa.agent.viewmodel.TasklistViewModel;
import id.anteraja.maa.common.utils.UiHelper;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bm, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000*\u0002\n\u000f\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0018\u001a\u00020\u0019H\u0002J\b\u0010\u001a\u001a\u00020\u0019H\u0002J\b\u0010\u001b\u001a\u00020\u0019H\u0002J$\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\b\u0010$\u001a\u00020\u0019H\u0016J\b\u0010%\u001a\u00020\u0019H\u0016J\u001a\u0010&\u001a\u00020\u00192\u0006\u0010'\u001a\u00020\u001d2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\u0010\u0010(\u001a\u00020\u00192\u0006\u0010)\u001a\u00020*H\u0002R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0010R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\b\u001a\u0004\b\u0015\u0010\u0016¨\u0006+"}, d2 = {"Lid/anteraja/maa/agent/view/ui/TodayDeliveryFragment;", "Landroidx/fragment/app/Fragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentDeliveryBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentDeliveryBinding;", "binding$delegate", "Lkotlin/Lazy;", "itemListener", "id/anteraja/maa/agent/view/ui/TodayDeliveryFragment$itemListener$1", "Lid/anteraja/maa/agent/view/ui/TodayDeliveryFragment$itemListener$1;", "listAdapter", "Lid/anteraja/maa/agent/view/adapter/DeliveryTasklistAdapter;", "scrollListener", "id/anteraja/maa/agent/view/ui/TodayDeliveryFragment$scrollListener$1", "Lid/anteraja/maa/agent/view/ui/TodayDeliveryFragment$scrollListener$1;", "skeletonRecyclerView", "Lcom/ethanhua/skeleton/SkeletonScreen;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/TasklistViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/TasklistViewModel;", "viewModel$delegate", "bindViewModel", BuildConfig.FLAVOR, "initRecycler", "initSkeleton", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onPause", "onResume", "onViewCreated", "view", "showLoading", "isLoading", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
public final class TodayDeliveryFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f14625a = {kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(TodayDeliveryFragment.class), "binding", "getBinding()Lid/anteraja/maa/agent/databinding/FragmentDeliveryBinding;")), kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(TodayDeliveryFragment.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/TasklistViewModel;"))};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private DeliveryTasklistAdapter f14628d;
    private com.b.a.f e;
    private HashMap h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lazy f14626b = kotlin.i.a(new h());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f14627c = androidx.fragment.app.ae.a(this, kotlin.jvm.internal.t.b(TasklistViewModel.class), new a(this), new b(this));
    private final j f = new j();
    private final i g = new i();

    /* JADX INFO: Access modifiers changed from: private */
    public final gz b() {
        Lazy lazy = this.f14626b;
        KProperty kProperty = f14625a[0];
        return (gz) lazy.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TasklistViewModel c() {
        Lazy lazy = this.f14627c;
        KProperty kProperty = f14625a[1];
        return (TasklistViewModel) lazy.b();
    }

    public void a() {
        HashMap map = this.h;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        a();
    }

    public TodayDeliveryFragment() {
    }

    public static final /* synthetic */ DeliveryTasklistAdapter a(TodayDeliveryFragment todayDeliveryFragment) {
        DeliveryTasklistAdapter deliveryTasklistAdapter = todayDeliveryFragment.f14628d;
        if (deliveryTasklistAdapter == null) {
            kotlin.jvm.internal.j.b("listAdapter");
        }
        return deliveryTasklistAdapter;
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bm$h */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/agent/databinding/FragmentDeliveryBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class h extends Lambda implements Function0<gz> {
        h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final gz a() {
            return gz.a(TodayDeliveryFragment.this.getLayoutInflater());
        }
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        gz gzVarB = b();
        kotlin.jvm.internal.j.a((Object) gzVarB, "binding");
        ConstraintLayout constraintLayoutA = gzVarB.a();
        kotlin.jvm.internal.j.a((Object) constraintLayoutA, "binding.root");
        return constraintLayoutA;
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        d();
        e();
        f();
    }

    private final void d() {
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.j.a((Object) contextRequireContext, "requireContext()");
        this.f14628d = new DeliveryTasklistAdapter(contextRequireContext, false, this.g);
        RecyclerView recyclerView = b().f;
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        DeliveryTasklistAdapter deliveryTasklistAdapter = this.f14628d;
        if (deliveryTasklistAdapter == null) {
            kotlin.jvm.internal.j.b("listAdapter");
        }
        recyclerView.setAdapter(deliveryTasklistAdapter);
        recyclerView.a(this.f);
    }

    private final void e() {
        b.a aVarA = com.b.a.d.a(b().f);
        DeliveryTasklistAdapter deliveryTasklistAdapter = this.f14628d;
        if (deliveryTasklistAdapter == null) {
            kotlin.jvm.internal.j.b("listAdapter");
        }
        this.e = aVarA.a(deliveryTasklistAdapter).a(true).c(15).b(false).b(1200).a(1).d(b.g.eg).a();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bm$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class c<T> implements androidx.lifecycle.x<Boolean> {
        c() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            TodayDeliveryFragment.this.a(kotlin.jvm.internal.j.a((Object) bool, (Object) true));
        }
    }

    private final void f() {
        c().e().a(getViewLifecycleOwner(), new c());
        c().g().a(getViewLifecycleOwner(), new d());
        c().h().a(getViewLifecycleOwner(), new e());
        c().i().a(getViewLifecycleOwner(), new f());
        c().b().a(getViewLifecycleOwner(), new g());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bm$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<androidx.lifecycle.ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f14629a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.fragment.app.e eVar) {
            super(0);
            this.f14629a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final androidx.lifecycle.ai a() {
            androidx.fragment.app.f fVarRequireActivity = this.f14629a.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            androidx.lifecycle.ai viewModelStore = fVarRequireActivity.getViewModelStore();
            kotlin.jvm.internal.j.a((Object) viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bm$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<ah.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f14630a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(androidx.fragment.app.e eVar) {
            super(0);
            this.f14630a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ah.b a() {
            androidx.fragment.app.f fVarRequireActivity = this.f14630a.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            ah.b defaultViewModelProviderFactory = fVarRequireActivity.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.j.a((Object) defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bm$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "Lid/anteraja/maa/agent/model/response/DeliveryTasklistUi;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements androidx.lifecycle.x<List<DeliveryTasklistUi>> {
        d() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(List<DeliveryTasklistUi> list) {
            DeliveryTasklistAdapter deliveryTasklistAdapterA = TodayDeliveryFragment.a(TodayDeliveryFragment.this);
            kotlin.jvm.internal.j.a((Object) list, "it");
            deliveryTasklistAdapterA.a(list);
            if (!list.isEmpty()) {
                ConstraintLayout constraintLayout = TodayDeliveryFragment.this.b().f11515a;
                kotlin.jvm.internal.j.a((Object) constraintLayout, "binding.clNotFound");
                constraintLayout.setVisibility(8);
            } else {
                ConstraintLayout constraintLayout2 = TodayDeliveryFragment.this.b().f11515a;
                kotlin.jvm.internal.j.a((Object) constraintLayout2, "binding.clNotFound");
                constraintLayout2.setVisibility(0);
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bm$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "Lid/anteraja/maa/agent/model/response/DeliveryTasklistUi;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements androidx.lifecycle.x<List<DeliveryTasklistUi>> {
        e() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(List<DeliveryTasklistUi> list) {
            List<DeliveryTasklistUi> list2 = list;
            if (list2 == null || list2.isEmpty()) {
                return;
            }
            TodayDeliveryFragment.a(TodayDeliveryFragment.this).a(TodayDeliveryFragment.this.c().s(), list, TodayDeliveryFragment.this.c().getW());
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bm$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "info", "Lid/anteraja/maa/agent/model/response/UmaxDlvDetails;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements androidx.lifecycle.x<UmaxDlvDetails> {
        f() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(UmaxDlvDetails umaxDlvDetails) {
            Integer s = TodayDeliveryFragment.this.c().getS();
            if (s != null) {
                int iIntValue = s.intValue();
                DeliveryTasklistAdapter deliveryTasklistAdapterA = TodayDeliveryFragment.a(TodayDeliveryFragment.this);
                kotlin.jvm.internal.j.a((Object) umaxDlvDetails, "info");
                deliveryTasklistAdapterA.a(iIntValue, umaxDlvDetails);
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bm$g */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "msg", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements androidx.lifecycle.x<String> {
        g() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            UiHelper uiHelper = UiHelper.f16652a;
            Context contextRequireContext = TodayDeliveryFragment.this.requireContext();
            kotlin.jvm.internal.j.a((Object) contextRequireContext, "requireContext()");
            CoordinatorLayout coordinatorLayout = TodayDeliveryFragment.this.b().f11516b;
            kotlin.jvm.internal.j.a((Object) coordinatorLayout, "binding.clToast");
            CoordinatorLayout coordinatorLayout2 = coordinatorLayout;
            if (str == null) {
                str = BuildConfig.FLAVOR;
            }
            uiHelper.b(contextRequireContext, coordinatorLayout2, str);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bm$j */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"id/anteraja/maa/agent/view/ui/TodayDeliveryFragment$scrollListener$1", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "onScrollStateChanged", BuildConfig.FLAVOR, "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "newState", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class j extends RecyclerView.n {
        j() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.n
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            kotlin.jvm.internal.j.c(recyclerView, "recyclerView");
            super.onScrollStateChanged(recyclerView, newState);
            if (recyclerView.canScrollVertically(1) || TodayDeliveryFragment.this.c().r()) {
                return;
            }
            TodayDeliveryFragment.this.c().o();
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bm$i */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\t"}, d2 = {"id/anteraja/maa/agent/view/ui/TodayDeliveryFragment$itemListener$1", "Lid/anteraja/maa/agent/view/adapter/DeliveryTasklistAdapter$ItemListListener;", "showInfoDetails", BuildConfig.FLAVOR, "task", "Lid/anteraja/maa/agent/model/response/DeliveryTasklistUi;", "position", BuildConfig.FLAVOR, "unMaskDlvInfo", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class i implements DeliveryTasklistAdapter.b {
        i() {
        }

        @Override // id.anteraja.maa.agent.view.adapter.DeliveryTasklistAdapter.b
        public void a(DeliveryTasklistUi deliveryTasklistUi, int i) {
            kotlin.jvm.internal.j.c(deliveryTasklistUi, "task");
            TodayDeliveryFragment.this.c().a(deliveryTasklistUi.getWaybillNo(), i);
        }

        @Override // id.anteraja.maa.agent.view.adapter.DeliveryTasklistAdapter.b
        public void b(DeliveryTasklistUi deliveryTasklistUi, int i) {
            kotlin.jvm.internal.j.c(deliveryTasklistUi, "task");
            Intent intent = new Intent(TodayDeliveryFragment.this.requireContext(), (Class<?>) DetailDeliveryActivity.class);
            intent.putExtra("dlvInfoWaybill", deliveryTasklistUi.getWaybillNo());
            TodayDeliveryFragment.this.startActivity(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean z) {
        if (z && c().getU() > 0) {
            DeliveryTasklistAdapter deliveryTasklistAdapter = this.f14628d;
            if (deliveryTasklistAdapter == null) {
                kotlin.jvm.internal.j.b("listAdapter");
            }
            deliveryTasklistAdapter.b();
            return;
        }
        DeliveryTasklistAdapter deliveryTasklistAdapter2 = this.f14628d;
        if (deliveryTasklistAdapter2 == null) {
            kotlin.jvm.internal.j.b("listAdapter");
        }
        deliveryTasklistAdapter2.c();
        new Handler().postDelayed(new k(), 1000L);
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bm$k */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "run"}, k = 3, mv = {1, 1, 15})
    static final class k implements Runnable {
        k() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.b.a.f fVar = TodayDeliveryFragment.this.e;
            if (fVar != null) {
                fVar.b();
            }
            TodayDeliveryFragment.this.e = (com.b.a.f) null;
        }
    }

    @Override // androidx.fragment.app.e
    public void onResume() {
        super.onResume();
        c().n();
        c().o();
    }

    @Override // androidx.fragment.app.e
    public void onPause() {
        super.onPause();
        c().a((Integer) null);
    }
}
