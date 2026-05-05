package id.anteraja.maa.agent.view.ui.claimrevamp;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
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
import com.b.a.b;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.ly;
import id.anteraja.maa.agent.model.MaaTask;
import id.anteraja.maa.agent.view.adapter.AaClaimAdapter;
import id.anteraja.maa.agent.view.ui.paymentclaim.ClaimPaymentActivity;
import id.anteraja.maa.agent.viewmodel.DropoffClaimViewModel;
import id.anteraja.maa.common.utils.w;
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

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.claimrevamp.a, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000{\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\n\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010#\u001a\u00020$J\u0006\u0010%\u001a\u00020$J\b\u0010&\u001a\u00020$H\u0002J\u0006\u0010'\u001a\u00020$J\"\u0010(\u001a\u00020$2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020*2\b\u0010,\u001a\u0004\u0018\u00010-H\u0016J\u0010\u0010.\u001a\u00020$2\u0006\u0010/\u001a\u000200H\u0016J&\u00101\u001a\u0004\u0018\u0001022\u0006\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u0001062\b\u00107\u001a\u0004\u0018\u000108H\u0016J\u001a\u00109\u001a\u00020$2\u0006\u0010:\u001a\u0002022\b\u00107\u001a\u0004\u0018\u000108H\u0016J\u0010\u0010;\u001a\u00020$2\u0006\u0010<\u001a\u00020=H\u0002J\b\u0010>\u001a\u00020$H\u0002R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001b\u0010\u001e\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\b\u001a\u0004\b \u0010!¨\u0006?"}, d2 = {"Lid/anteraja/maa/agent/view/ui/claimrevamp/AaClaimFragment;", "Landroidx/fragment/app/Fragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentValidClaimBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentValidClaimBinding;", "binding$delegate", "Lkotlin/Lazy;", "itemListener", "id/anteraja/maa/agent/view/ui/claimrevamp/AaClaimFragment$itemListener$1", "Lid/anteraja/maa/agent/view/ui/claimrevamp/AaClaimFragment$itemListener$1;", "lManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "getLManager", "()Landroidx/recyclerview/widget/LinearLayoutManager;", "setLManager", "(Landroidx/recyclerview/widget/LinearLayoutManager;)V", "listAdapter", "Lid/anteraja/maa/agent/view/adapter/AaClaimAdapter;", "getListAdapter", "()Lid/anteraja/maa/agent/view/adapter/AaClaimAdapter;", "setListAdapter", "(Lid/anteraja/maa/agent/view/adapter/AaClaimAdapter;)V", "skeletonRecyclerView", "Lcom/ethanhua/skeleton/SkeletonScreen;", "getSkeletonRecyclerView", "()Lcom/ethanhua/skeleton/SkeletonScreen;", "setSkeletonRecyclerView", "(Lcom/ethanhua/skeleton/SkeletonScreen;)V", "viewModel", "Lid/anteraja/maa/agent/viewmodel/DropoffClaimViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/DropoffClaimViewModel;", "viewModel$delegate", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "initSkeletonRecyclerView", "initView", "onActivityResult", "requestCode", BuildConfig.FLAVOR, "resultCode", "data", "Landroid/content/Intent;", "onAttach", "context", "Landroid/content/Context;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "showLoading", "isLoading", BuildConfig.FLAVOR, "showOptionDialog", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class AaClaimFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f14989a = {t.a(new r(t.b(AaClaimFragment.class), "binding", "getBinding()Lid/anteraja/maa/agent/databinding/FragmentValidClaimBinding;")), t.a(new r(t.b(AaClaimFragment.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/DropoffClaimViewModel;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AaClaimAdapter f14990b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LinearLayoutManager f14991c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.b.a.f f14992d;
    private final Lazy e = i.a(new e());
    private final Lazy f = ae.a(this, t.b(DropoffClaimViewModel.class), new a(this), new b(this));
    private final f g = new f();
    private HashMap h;

    private final ly g() {
        Lazy lazy = this.e;
        KProperty kProperty = f14989a[0];
        return (ly) lazy.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DropoffClaimViewModel h() {
        Lazy lazy = this.f;
        KProperty kProperty = f14989a[1];
        return (DropoffClaimViewModel) lazy.b();
    }

    public final void d() {
    }

    public void f() {
        HashMap map = this.h;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        f();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.claimrevamp.a$g */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "<anonymous parameter 0>", BuildConfig.FLAVOR, "bundle", "Landroid/os/Bundle;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class g extends Lambda implements Function2<String, Bundle, v> {
        g() {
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
                    androidx.fragment.app.e eVarRequireParentFragment = AaClaimFragment.this.requireParentFragment();
                    if (eVarRequireParentFragment == null) {
                        throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.agent.view.ui.claimrevamp.ScanClaimFragment");
                    }
                    ((ScanClaimFragment) eVarRequireParentFragment).a();
                    return;
                }
                return;
            }
            if (string.equals("EDIT")) {
                DropoffClaimViewModel dropoffClaimViewModelH = AaClaimFragment.this.h();
                Serializable serializable = bundle.getSerializable("updateTask");
                if (serializable == null) {
                    throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.agent.model.MaaTask");
                }
                dropoffClaimViewModelH.a((MaaTask) serializable);
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.claimrevamp.a$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/agent/databinding/FragmentValidClaimBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class e extends Lambda implements Function0<ly> {
        e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ly a() {
            return ly.a(AaClaimFragment.this.getLayoutInflater());
        }
    }

    public AaClaimFragment() {
    }

    public final AaClaimAdapter a() {
        AaClaimAdapter aaClaimAdapter = this.f14990b;
        if (aaClaimAdapter == null) {
            j.b("listAdapter");
        }
        return aaClaimAdapter;
    }

    public final com.b.a.f b() {
        com.b.a.f fVar = this.f14992d;
        if (fVar == null) {
            j.b("skeletonRecyclerView");
        }
        return fVar;
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.c(inflater, "inflater");
        n childFragmentManager = getChildFragmentManager();
        j.a((Object) childFragmentManager, "childFragmentManager");
        androidx.fragment.app.t.a(childFragmentManager, "submitDialog", this, new g());
        c();
        j();
        ly lyVarG = g();
        j.a((Object) lyVarG, "binding");
        return lyVarG.a();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        d();
        e();
    }

    public final void c() {
        Context contextRequireContext = requireContext();
        j.a((Object) contextRequireContext, "requireContext()");
        this.f14990b = new AaClaimAdapter(contextRequireContext, this.g);
        this.f14991c = new LinearLayoutManager(requireActivity(), 1, false);
        RecyclerView recyclerView = g().f11895a;
        LinearLayoutManager linearLayoutManager = this.f14991c;
        if (linearLayoutManager == null) {
            j.b("lManager");
        }
        recyclerView.setLayoutManager(linearLayoutManager);
        AaClaimAdapter aaClaimAdapter = this.f14990b;
        if (aaClaimAdapter == null) {
            j.b("listAdapter");
        }
        recyclerView.setAdapter(aaClaimAdapter);
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.claimrevamp.a$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f14993a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.fragment.app.e eVar) {
            super(0);
            this.f14993a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ai a() {
            androidx.fragment.app.f fVarRequireActivity = this.f14993a.requireActivity();
            j.a((Object) fVarRequireActivity, "requireActivity()");
            ai viewModelStore = fVarRequireActivity.getViewModelStore();
            j.a((Object) viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.claimrevamp.a$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<ah.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f14994a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(androidx.fragment.app.e eVar) {
            super(0);
            this.f14994a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ah.b a() {
            androidx.fragment.app.f fVarRequireActivity = this.f14994a.requireActivity();
            j.a((Object) fVarRequireActivity, "requireActivity()");
            ah.b defaultViewModelProviderFactory = fVarRequireActivity.getDefaultViewModelProviderFactory();
            j.a((Object) defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    public final void e() {
        h().g().a(getViewLifecycleOwner(), new c());
        h().k().a(getViewLifecycleOwner(), new d());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.claimrevamp.a$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u000120\u0010\u0002\u001a,\u0012\u0004\u0012\u00020\u0004 \u0006*\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00050\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaTask;", "Lkotlin/collections/ArrayList;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class c<T> implements x<ArrayList<MaaTask>> {
        c() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(ArrayList<MaaTask> arrayList) {
            if (arrayList != null) {
                AaClaimFragment.this.a().a(arrayList);
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.claimrevamp.a$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements x<Boolean> {
        d() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            if (bool != null) {
                AaClaimFragment.this.a(bool.booleanValue());
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.claimrevamp.a$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001a\u0010\b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001a\u0010\t\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\n"}, d2 = {"id/anteraja/maa/agent/view/ui/claimrevamp/AaClaimFragment$itemListener$1", "Lid/anteraja/maa/agent/view/adapter/AaClaimAdapter$ItemListener;", "onEditClick", BuildConfig.FLAVOR, "itemList", "Lid/anteraja/maa/agent/model/MaaTask;", "position", BuildConfig.FLAVOR, "onOptionsClick", "onPayClick", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class f implements AaClaimAdapter.b {
        f() {
        }

        @Override // id.anteraja.maa.agent.view.adapter.AaClaimAdapter.b
        public void a(MaaTask maaTask, int i) {
            AaClaimFragment.this.i();
            AaClaimFragment.this.h().a(new Pair<>(maaTask != null ? maaTask.getSourceOrderNo() : null, "ACA"));
        }

        @Override // id.anteraja.maa.agent.view.adapter.AaClaimAdapter.b
        public void b(MaaTask maaTask, int i) {
            AaClaimFragment.this.h().b(new Pair<>(Integer.valueOf(i), "ACA"));
            Bundle bundle = new Bundle();
            bundle.putSerializable("taskInfo", maaTask);
            EditTaskBsdFragment editTaskBsdFragment = new EditTaskBsdFragment();
            editTaskBsdFragment.setArguments(bundle);
            editTaskBsdFragment.a(true);
            editTaskBsdFragment.a(AaClaimFragment.this.getChildFragmentManager(), AaClaimFragment.this.getString(b.l.bT));
        }

        @Override // id.anteraja.maa.agent.view.adapter.AaClaimAdapter.b
        public void c(MaaTask maaTask, int i) {
            AaClaimFragment.this.h().b(new Pair<>(Integer.valueOf(i), "ACA"));
            Context contextRequireContext = AaClaimFragment.this.requireContext();
            j.a((Object) contextRequireContext, "requireContext()");
            Intent intentC = w.c(contextRequireContext, ClaimPaymentActivity.class);
            intentC.putExtra("task", maaTask);
            AaClaimFragment.this.startActivityForResult(intentC, 1021);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        MoreOptionsBsdFragment moreOptionsBsdFragment = new MoreOptionsBsdFragment();
        moreOptionsBsdFragment.a(true);
        moreOptionsBsdFragment.a(getChildFragmentManager(), getString(b.l.bT));
    }

    private final void j() {
        b.a aVarA = com.b.a.d.a(g().f11895a);
        AaClaimAdapter aaClaimAdapter = this.f14990b;
        if (aaClaimAdapter == null) {
            j.b("listAdapter");
        }
        com.b.a.b bVarA = aVarA.a(aaClaimAdapter).a(true).c(15).b(false).b(1200).a(1).d(b.g.eg).a();
        j.a((Object) bVarA, "Skeleton.bind(binding.rv…item)\n            .show()");
        this.f14992d = bVarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean z) {
        try {
            if (!z) {
                new Handler().postDelayed(new h(), 1000L);
                return;
            }
            com.b.a.f fVar = this.f14992d;
            if (fVar == null) {
                j.b("skeletonRecyclerView");
            }
            fVar.a();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.claimrevamp.a$h */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "run"}, k = 3, mv = {1, 1, 15})
    static final class h implements Runnable {
        h() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            AaClaimFragment.this.b().b();
        }
    }

    @Override // androidx.fragment.app.e
    public void onAttach(Context context) {
        j.c(context, "context");
        super.onAttach(context);
        if (h().g().a() == null || !(!r2.isEmpty())) {
            return;
        }
        h().v();
    }

    @Override // androidx.fragment.app.e
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1021 && resultCode == -1) {
            DropoffClaimViewModel dropoffClaimViewModelH = h();
            if (data == null) {
                j.a();
            }
            Serializable serializableExtra = data.getSerializableExtra("task");
            if (serializableExtra == null) {
                throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.agent.model.MaaTask");
            }
            dropoffClaimViewModelH.a((MaaTask) serializableExtra);
        }
    }
}
