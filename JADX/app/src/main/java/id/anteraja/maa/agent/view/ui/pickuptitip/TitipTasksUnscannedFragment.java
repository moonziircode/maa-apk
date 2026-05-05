package id.anteraja.maa.agent.view.ui.pickuptitip;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.ae;
import androidx.lifecycle.ah;
import androidx.lifecycle.ai;
import androidx.lifecycle.x;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.b.a.b;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.lw;
import id.anteraja.maa.agent.model.response.PickupAwb;
import id.anteraja.maa.agent.view.adapter.TitipTaskAdapter;
import id.anteraja.maa.agent.viewmodel.TitipPickupViewModel;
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

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.pickuptitip.d, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000g\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000*\u0001\n\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001f\u001a\u00020 H\u0002J\u0006\u0010!\u001a\u00020 J\b\u0010\"\u001a\u00020 H\u0002J\u0010\u0010#\u001a\u00020 2\u0006\u0010$\u001a\u00020%H\u0016J&\u0010&\u001a\u0004\u0018\u00010'2\u0006\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+2\b\u0010,\u001a\u0004\u0018\u00010-H\u0016J\u001a\u0010.\u001a\u00020 2\u0006\u0010/\u001a\u00020'2\b\u0010,\u001a\u0004\u0018\u00010-H\u0016J\u0010\u00100\u001a\u00020 2\u0006\u00101\u001a\u000202H\u0002R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001a\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\b\u001a\u0004\b\u001c\u0010\u001d¨\u00063"}, d2 = {"Lid/anteraja/maa/agent/view/ui/pickuptitip/TitipTasksUnscannedFragment;", "Landroidx/fragment/app/Fragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentTitipTasksBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentTitipTasksBinding;", "binding$delegate", "Lkotlin/Lazy;", "itemListener", "id/anteraja/maa/agent/view/ui/pickuptitip/TitipTasksUnscannedFragment$itemListener$1", "Lid/anteraja/maa/agent/view/ui/pickuptitip/TitipTasksUnscannedFragment$itemListener$1;", "lManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "getLManager", "()Landroidx/recyclerview/widget/LinearLayoutManager;", "setLManager", "(Landroidx/recyclerview/widget/LinearLayoutManager;)V", "listAdapter", "Lid/anteraja/maa/agent/view/adapter/TitipTaskAdapter;", "getListAdapter", "()Lid/anteraja/maa/agent/view/adapter/TitipTaskAdapter;", "setListAdapter", "(Lid/anteraja/maa/agent/view/adapter/TitipTaskAdapter;)V", "skeletonRecyclerView", "Lcom/ethanhua/skeleton/SkeletonScreen;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/TitipPickupViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/TitipPickupViewModel;", "viewModel$delegate", "bindViewModel", BuildConfig.FLAVOR, "initSkeletonRecyclerView", "initView", "onAttach", "context", "Landroid/content/Context;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "showLoading", "isLoading", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
public final class TitipTasksUnscannedFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f16147a = {t.a(new r(t.b(TitipTasksUnscannedFragment.class), "binding", "getBinding()Lid/anteraja/maa/agent/databinding/FragmentTitipTasksBinding;")), t.a(new r(t.b(TitipTasksUnscannedFragment.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/TitipPickupViewModel;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TitipTaskAdapter f16148b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LinearLayoutManager f16149c;
    private com.b.a.f f;
    private HashMap h;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Lazy f16150d = i.a(new e());
    private final Lazy e = ae.a(this, t.b(TitipPickupViewModel.class), new a(this), new b(this));
    private final f g = new f();

    private final lw d() {
        Lazy lazy = this.f16150d;
        KProperty kProperty = f16147a[0];
        return (lw) lazy.b();
    }

    private final TitipPickupViewModel e() {
        Lazy lazy = this.e;
        KProperty kProperty = f16147a[1];
        return (TitipPickupViewModel) lazy.b();
    }

    public void c() {
        HashMap map = this.h;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        c();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.pickuptitip.d$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/agent/databinding/FragmentTitipTasksBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class e extends Lambda implements Function0<lw> {
        e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final lw a() {
            return lw.a(TitipTasksUnscannedFragment.this.getLayoutInflater());
        }
    }

    public TitipTasksUnscannedFragment() {
    }

    public final TitipTaskAdapter a() {
        TitipTaskAdapter titipTaskAdapter = this.f16148b;
        if (titipTaskAdapter == null) {
            j.b("listAdapter");
        }
        return titipTaskAdapter;
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.c(inflater, "inflater");
        lw lwVarD = d();
        j.a((Object) lwVarD, "binding");
        return lwVarD.a();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        f();
        g();
    }

    private final void f() {
        this.f16148b = new TitipTaskAdapter(this.g, false);
        this.f16149c = new LinearLayoutManager(requireActivity(), 1, false);
        RecyclerView recyclerView = d().f11889a;
        LinearLayoutManager linearLayoutManager = this.f16149c;
        if (linearLayoutManager == null) {
            j.b("lManager");
        }
        recyclerView.setLayoutManager(linearLayoutManager);
        TitipTaskAdapter titipTaskAdapter = this.f16148b;
        if (titipTaskAdapter == null) {
            j.b("listAdapter");
        }
        recyclerView.setAdapter(titipTaskAdapter);
        recyclerView.setHasFixedSize(true);
        e().q();
        e().p();
    }

    public final void b() {
        b.a aVarA = com.b.a.d.a(d().f11889a);
        TitipTaskAdapter titipTaskAdapter = this.f16148b;
        if (titipTaskAdapter == null) {
            j.b("listAdapter");
        }
        this.f = aVarA.a(titipTaskAdapter).a(true).c(15).b(false).b(1200).a(10).d(b.g.eh).a();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.pickuptitip.d$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u000120\u0010\u0002\u001a,\u0012\u0004\u0012\u00020\u0004 \u0006*\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00050\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/response/PickupAwb;", "Lkotlin/collections/ArrayList;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class c<T> implements x<ArrayList<PickupAwb>> {
        c() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(ArrayList<PickupAwb> arrayList) {
            TitipTasksUnscannedFragment.this.a().a(arrayList);
        }
    }

    private final void g() {
        e().i().a(getViewLifecycleOwner(), new c());
        e().l().a(getViewLifecycleOwner(), new d());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.pickuptitip.d$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements x<Boolean> {
        d() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            TitipTasksUnscannedFragment titipTasksUnscannedFragment = TitipTasksUnscannedFragment.this;
            j.a((Object) bool, "it");
            titipTasksUnscannedFragment.a(bool.booleanValue());
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.pickuptitip.d$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"id/anteraja/maa/agent/view/ui/pickuptitip/TitipTasksUnscannedFragment$itemListener$1", "Lid/anteraja/maa/agent/view/adapter/TitipTaskAdapter$ItemListener;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class f implements TitipTaskAdapter.b {
        f() {
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.pickuptitip.d$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f16151a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.fragment.app.e eVar) {
            super(0);
            this.f16151a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ai a() {
            androidx.fragment.app.f fVarRequireActivity = this.f16151a.requireActivity();
            j.a((Object) fVarRequireActivity, "requireActivity()");
            ai viewModelStore = fVarRequireActivity.getViewModelStore();
            j.a((Object) viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.pickuptitip.d$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<ah.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f16152a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(androidx.fragment.app.e eVar) {
            super(0);
            this.f16152a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ah.b a() {
            androidx.fragment.app.f fVarRequireActivity = this.f16152a.requireActivity();
            j.a((Object) fVarRequireActivity, "requireActivity()");
            ah.b defaultViewModelProviderFactory = fVarRequireActivity.getDefaultViewModelProviderFactory();
            j.a((Object) defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @Override // androidx.fragment.app.e
    public void onAttach(Context context) {
        j.c(context, "context");
        super.onAttach(context);
        e().q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean z) {
        if (z) {
            b();
        } else {
            new Handler().postDelayed(new g(), 1000L);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.pickuptitip.d$g */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "run"}, k = 3, mv = {1, 1, 15})
    static final class g implements Runnable {
        g() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.b.a.f fVar = TitipTasksUnscannedFragment.this.f;
            if (fVar != null) {
                fVar.b();
            }
            TitipTasksUnscannedFragment.this.f = (com.b.a.f) null;
        }
    }
}
