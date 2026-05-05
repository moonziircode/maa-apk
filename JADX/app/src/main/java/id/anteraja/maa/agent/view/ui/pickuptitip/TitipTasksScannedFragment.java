package id.anteraja.maa.agent.view.ui.pickuptitip;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.ae;
import androidx.fragment.app.f;
import androidx.lifecycle.ah;
import androidx.lifecycle.ai;
import androidx.lifecycle.x;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b.lw;
import id.anteraja.maa.agent.model.response.PickupAwb;
import id.anteraja.maa.agent.view.adapter.TitipTaskAdapter;
import id.anteraja.maa.agent.viewmodel.TitipPickupViewModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.i;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.t;
import kotlin.reflect.KProperty;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.pickuptitip.c, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000[\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\n\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001d\u001a\u00020\u001eH\u0002J\b\u0010\u001f\u001a\u00020\u001eH\u0002J\u0010\u0010 \u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\"H\u0016J&\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(2\b\u0010)\u001a\u0004\u0018\u00010*H\u0016J\u001a\u0010+\u001a\u00020\u001e2\u0006\u0010,\u001a\u00020$2\b\u0010)\u001a\u0004\u0018\u00010*H\u0016R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001b\u0010\u0018\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\b\u001a\u0004\b\u001a\u0010\u001b¨\u0006-"}, d2 = {"Lid/anteraja/maa/agent/view/ui/pickuptitip/TitipTasksScannedFragment;", "Landroidx/fragment/app/Fragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentTitipTasksBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentTitipTasksBinding;", "binding$delegate", "Lkotlin/Lazy;", "itemListener", "id/anteraja/maa/agent/view/ui/pickuptitip/TitipTasksScannedFragment$itemListener$1", "Lid/anteraja/maa/agent/view/ui/pickuptitip/TitipTasksScannedFragment$itemListener$1;", "lManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "getLManager", "()Landroidx/recyclerview/widget/LinearLayoutManager;", "setLManager", "(Landroidx/recyclerview/widget/LinearLayoutManager;)V", "listAdapter", "Lid/anteraja/maa/agent/view/adapter/TitipTaskAdapter;", "getListAdapter", "()Lid/anteraja/maa/agent/view/adapter/TitipTaskAdapter;", "setListAdapter", "(Lid/anteraja/maa/agent/view/adapter/TitipTaskAdapter;)V", "viewModel", "Lid/anteraja/maa/agent/viewmodel/TitipPickupViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/TitipPickupViewModel;", "viewModel$delegate", "bindViewModel", BuildConfig.FLAVOR, "initView", "onAttach", "context", "Landroid/content/Context;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class TitipTasksScannedFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f16139a = {t.a(new r(t.b(TitipTasksScannedFragment.class), "binding", "getBinding()Lid/anteraja/maa/agent/databinding/FragmentTitipTasksBinding;")), t.a(new r(t.b(TitipTasksScannedFragment.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/TitipPickupViewModel;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TitipTaskAdapter f16140b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LinearLayoutManager f16141c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Lazy f16142d = i.a(new d());
    private final Lazy e = ae.a(this, t.b(TitipPickupViewModel.class), new a(this), new b(this));
    private final e f = new e();
    private HashMap g;

    private final lw c() {
        Lazy lazy = this.f16142d;
        KProperty kProperty = f16139a[0];
        return (lw) lazy.b();
    }

    private final TitipPickupViewModel d() {
        Lazy lazy = this.e;
        KProperty kProperty = f16139a[1];
        return (TitipPickupViewModel) lazy.b();
    }

    public void b() {
        HashMap map = this.g;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        b();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.pickuptitip.c$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/agent/databinding/FragmentTitipTasksBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class d extends Lambda implements Function0<lw> {
        d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final lw a() {
            return lw.a(TitipTasksScannedFragment.this.getLayoutInflater());
        }
    }

    public TitipTasksScannedFragment() {
    }

    public final TitipTaskAdapter a() {
        TitipTaskAdapter titipTaskAdapter = this.f16140b;
        if (titipTaskAdapter == null) {
            j.b("listAdapter");
        }
        return titipTaskAdapter;
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.c(inflater, "inflater");
        this.f16140b = new TitipTaskAdapter(this.f, false);
        lw lwVarC = c();
        j.a((Object) lwVarC, "binding");
        return lwVarC.a();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        e();
        f();
    }

    private final void e() {
        this.f16140b = new TitipTaskAdapter(this.f, false);
        this.f16141c = new LinearLayoutManager(requireActivity(), 1, false);
        RecyclerView recyclerView = c().f11889a;
        LinearLayoutManager linearLayoutManager = this.f16141c;
        if (linearLayoutManager == null) {
            j.b("lManager");
        }
        recyclerView.setLayoutManager(linearLayoutManager);
        TitipTaskAdapter titipTaskAdapter = this.f16140b;
        if (titipTaskAdapter == null) {
            j.b("listAdapter");
        }
        recyclerView.setAdapter(titipTaskAdapter);
        recyclerView.setHasFixedSize(true);
        d().p();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.pickuptitip.c$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u000120\u0010\u0002\u001a,\u0012\u0004\u0012\u00020\u0004 \u0006*\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00050\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/util/ArrayList;", BuildConfig.FLAVOR, "Lkotlin/collections/ArrayList;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class c<T> implements x<ArrayList<String>> {
        c() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(ArrayList<String> arrayList) {
            TitipTaskAdapter titipTaskAdapterA = TitipTasksScannedFragment.this.a();
            j.a((Object) arrayList, "it");
            ArrayList<String> arrayList2 = arrayList;
            ArrayList arrayList3 = new ArrayList(kotlin.collections.j.a((Iterable) arrayList2, 10));
            Iterator<T> it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList3.add(new PickupAwb((String) it.next(), BuildConfig.FLAVOR, null, null, 12, null));
            }
            titipTaskAdapterA.a(arrayList3);
        }
    }

    private final void f() {
        d().h().a(getViewLifecycleOwner(), new c());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.pickuptitip.c$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"id/anteraja/maa/agent/view/ui/pickuptitip/TitipTasksScannedFragment$itemListener$1", "Lid/anteraja/maa/agent/view/adapter/TitipTaskAdapter$ItemListener;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class e implements TitipTaskAdapter.b {
        e() {
        }
    }

    @Override // androidx.fragment.app.e
    public void onAttach(Context context) {
        j.c(context, "context");
        super.onAttach(context);
        d().p();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.pickuptitip.c$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f16143a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.fragment.app.e eVar) {
            super(0);
            this.f16143a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ai a() {
            f fVarRequireActivity = this.f16143a.requireActivity();
            j.a((Object) fVarRequireActivity, "requireActivity()");
            ai viewModelStore = fVarRequireActivity.getViewModelStore();
            j.a((Object) viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.pickuptitip.c$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<ah.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f16144a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(androidx.fragment.app.e eVar) {
            super(0);
            this.f16144a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ah.b a() {
            f fVarRequireActivity = this.f16144a.requireActivity();
            j.a((Object) fVarRequireActivity, "requireActivity()");
            ah.b defaultViewModelProviderFactory = fVarRequireActivity.getDefaultViewModelProviderFactory();
            j.a((Object) defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }
}
