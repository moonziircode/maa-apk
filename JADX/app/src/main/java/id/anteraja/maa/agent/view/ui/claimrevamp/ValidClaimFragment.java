package id.anteraja.maa.agent.view.ui.claimrevamp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.ae;
import androidx.fragment.app.n;
import androidx.lifecycle.ah;
import androidx.lifecycle.ai;
import androidx.lifecycle.x;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.ly;
import id.anteraja.maa.agent.model.MaaTask;
import id.anteraja.maa.agent.view.adapter.ValidClaimAdapter;
import id.anteraja.maa.agent.viewmodel.DropoffClaimViewModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.i;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.t;
import kotlin.reflect.KProperty;
import kotlin.v;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.claimrevamp.g, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000U\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\n\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001d\u001a\u00020\u001eH\u0002J\b\u0010\u001f\u001a\u00020\u001eH\u0002J\b\u0010 \u001a\u00020\u001eH\u0002J&\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&2\b\u0010'\u001a\u0004\u0018\u00010(H\u0016J\u001a\u0010)\u001a\u00020\u001e2\u0006\u0010*\u001a\u00020\"2\b\u0010'\u001a\u0004\u0018\u00010(H\u0016J\b\u0010+\u001a\u00020\u001eH\u0002R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001b\u0010\u0018\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\b\u001a\u0004\b\u001a\u0010\u001b¨\u0006,"}, d2 = {"Lid/anteraja/maa/agent/view/ui/claimrevamp/ValidClaimFragment;", "Landroidx/fragment/app/Fragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentValidClaimBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentValidClaimBinding;", "binding$delegate", "Lkotlin/Lazy;", "itemListener", "id/anteraja/maa/agent/view/ui/claimrevamp/ValidClaimFragment$itemListener$1", "Lid/anteraja/maa/agent/view/ui/claimrevamp/ValidClaimFragment$itemListener$1;", "lManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "getLManager", "()Landroidx/recyclerview/widget/LinearLayoutManager;", "setLManager", "(Landroidx/recyclerview/widget/LinearLayoutManager;)V", "listAdapter", "Lid/anteraja/maa/agent/view/adapter/ValidClaimAdapter;", "getListAdapter", "()Lid/anteraja/maa/agent/view/adapter/ValidClaimAdapter;", "setListAdapter", "(Lid/anteraja/maa/agent/view/adapter/ValidClaimAdapter;)V", "viewModel", "Lid/anteraja/maa/agent/viewmodel/DropoffClaimViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/DropoffClaimViewModel;", "viewModel$delegate", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "initView", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "showOptionDialog", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class ValidClaimFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f15031a = {t.a(new r(t.b(ValidClaimFragment.class), "binding", "getBinding()Lid/anteraja/maa/agent/databinding/FragmentValidClaimBinding;")), t.a(new r(t.b(ValidClaimFragment.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/DropoffClaimViewModel;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ValidClaimAdapter f15032b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LinearLayoutManager f15033c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Lazy f15034d = i.a(new d());
    private final Lazy e = ae.a(this, t.b(DropoffClaimViewModel.class), new a(this), new b(this));
    private final e f = new e();
    private HashMap g;

    private final ly c() {
        Lazy lazy = this.f15034d;
        KProperty kProperty = f15031a[0];
        return (ly) lazy.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DropoffClaimViewModel d() {
        Lazy lazy = this.e;
        KProperty kProperty = f15031a[1];
        return (DropoffClaimViewModel) lazy.b();
    }

    private final void f() {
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

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.claimrevamp.g$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "<anonymous parameter 0>", BuildConfig.FLAVOR, "bundle", "Landroid/os/Bundle;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class f extends Lambda implements Function2<String, Bundle, v> {
        f() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ v a(String str, Bundle bundle) {
            a2(str, bundle);
            return v.f17480a;
        }

        /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
        public final void a2(String str, Bundle bundle) {
            j.c(str, "<anonymous parameter 0>");
            j.c(bundle, "bundle");
            String string = bundle.getString("selectedOpt");
            if (string == null) {
                return;
            }
            int iHashCode = string.hashCode();
            if (iHashCode != 2123274) {
                if (iHashCode == 2012838315 && string.equals("DELETE")) {
                    androidx.fragment.app.e eVarRequireParentFragment = ValidClaimFragment.this.requireParentFragment();
                    if (eVarRequireParentFragment == null) {
                        throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.agent.view.ui.claimrevamp.ScanClaimFragment");
                    }
                    ((ScanClaimFragment) eVarRequireParentFragment).a();
                    return;
                }
                return;
            }
            if (string.equals("EDIT")) {
                DropoffClaimViewModel dropoffClaimViewModelD = ValidClaimFragment.this.d();
                Serializable serializable = bundle.getSerializable("updateTask");
                if (serializable == null) {
                    throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.agent.model.MaaTask");
                }
                dropoffClaimViewModelD.a((MaaTask) serializable);
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.claimrevamp.g$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/agent/databinding/FragmentValidClaimBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class d extends Lambda implements Function0<ly> {
        d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ly a() {
            return ly.a(ValidClaimFragment.this.getLayoutInflater());
        }
    }

    public ValidClaimFragment() {
    }

    public final ValidClaimAdapter a() {
        ValidClaimAdapter validClaimAdapter = this.f15032b;
        if (validClaimAdapter == null) {
            j.b("listAdapter");
        }
        return validClaimAdapter;
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.c(inflater, "inflater");
        n childFragmentManager = getChildFragmentManager();
        j.a((Object) childFragmentManager, "childFragmentManager");
        androidx.fragment.app.t.a(childFragmentManager, "submitDialog", this, new f());
        this.f15032b = new ValidClaimAdapter(this.f);
        ly lyVarC = c();
        j.a((Object) lyVarC, "binding");
        return lyVarC.a();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        e();
        g();
        f();
    }

    private final void e() {
        this.f15032b = new ValidClaimAdapter(this.f);
        this.f15033c = new LinearLayoutManager(requireActivity(), 1, false);
        RecyclerView recyclerView = c().f11895a;
        LinearLayoutManager linearLayoutManager = this.f15033c;
        if (linearLayoutManager == null) {
            j.b("lManager");
        }
        recyclerView.setLayoutManager(linearLayoutManager);
        ValidClaimAdapter validClaimAdapter = this.f15032b;
        if (validClaimAdapter == null) {
            j.b("listAdapter");
        }
        recyclerView.setAdapter(validClaimAdapter);
        recyclerView.setHasFixedSize(true);
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.claimrevamp.g$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u000120\u0010\u0002\u001a,\u0012\u0004\u0012\u00020\u0004 \u0006*\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00050\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaTask;", "Lkotlin/collections/ArrayList;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class c<T> implements x<ArrayList<MaaTask>> {
        c() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(ArrayList<MaaTask> arrayList) {
            ValidClaimFragment.this.a().a(arrayList);
        }
    }

    private final void g() {
        d().e().a(getViewLifecycleOwner(), new c());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.claimrevamp.g$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001a\u0010\b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\t"}, d2 = {"id/anteraja/maa/agent/view/ui/claimrevamp/ValidClaimFragment$itemListener$1", "Lid/anteraja/maa/agent/view/adapter/ValidClaimAdapter$ItemListener;", "onEditItem", BuildConfig.FLAVOR, "itemList", "Lid/anteraja/maa/agent/model/MaaTask;", "position", BuildConfig.FLAVOR, "onOptionsClick", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class e implements ValidClaimAdapter.b {
        e() {
        }

        @Override // id.anteraja.maa.agent.view.adapter.ValidClaimAdapter.b
        public void a(MaaTask maaTask, int i) {
            ValidClaimFragment.this.d().b(new Pair<>(Integer.valueOf(i), "CORE"));
            Bundle bundle = new Bundle();
            bundle.putSerializable("taskInfo", maaTask);
            EditTaskBsdFragment editTaskBsdFragment = new EditTaskBsdFragment();
            editTaskBsdFragment.setArguments(bundle);
            editTaskBsdFragment.a(true);
            editTaskBsdFragment.a(ValidClaimFragment.this.getChildFragmentManager(), ValidClaimFragment.this.getString(b.l.bT));
        }

        @Override // id.anteraja.maa.agent.view.adapter.ValidClaimAdapter.b
        public void b(MaaTask maaTask, int i) {
            ValidClaimFragment.this.h();
            ValidClaimFragment.this.d().a(new Pair<>(maaTask != null ? maaTask.getWaybillNo() : null, "CORE"));
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.claimrevamp.g$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f15035a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.fragment.app.e eVar) {
            super(0);
            this.f15035a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ai a() {
            androidx.fragment.app.f fVarRequireActivity = this.f15035a.requireActivity();
            j.a((Object) fVarRequireActivity, "requireActivity()");
            ai viewModelStore = fVarRequireActivity.getViewModelStore();
            j.a((Object) viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.claimrevamp.g$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<ah.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f15036a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(androidx.fragment.app.e eVar) {
            super(0);
            this.f15036a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ah.b a() {
            androidx.fragment.app.f fVarRequireActivity = this.f15036a.requireActivity();
            j.a((Object) fVarRequireActivity, "requireActivity()");
            ah.b defaultViewModelProviderFactory = fVarRequireActivity.getDefaultViewModelProviderFactory();
            j.a((Object) defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        MoreOptionsBsdFragment moreOptionsBsdFragment = new MoreOptionsBsdFragment();
        moreOptionsBsdFragment.a(true);
        moreOptionsBsdFragment.a(getChildFragmentManager(), getString(b.l.bT));
    }
}
