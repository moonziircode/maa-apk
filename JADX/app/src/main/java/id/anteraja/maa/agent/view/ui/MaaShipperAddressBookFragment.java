package id.anteraja.maa.agent.view.ui;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.SearchView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.b.a.b;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.hr;
import id.anteraja.maa.agent.model.MaaAddress;
import id.anteraja.maa.agent.view.adapter.MaaAddressBookProfileAdapter;
import id.anteraja.maa.agent.viewmodel.MaaAddressBookViewModel;
import id.anteraja.maa.common.utils.Button;
import id.anteraja.maa.common.utils.CustomDialogListener;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.ao, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0081\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000*\u0003\u0004\u0013\u001c\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010&\u001a\u00020'H\u0002J\b\u0010(\u001a\u00020'H\u0002J\u0010\u0010)\u001a\u00020'2\u0006\u0010*\u001a\u00020+H\u0002J\u0006\u0010,\u001a\u00020'J\b\u0010-\u001a\u00020'H\u0002J\"\u0010.\u001a\u00020'2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u0002002\b\u00102\u001a\u0004\u0018\u000103H\u0016J&\u00104\u001a\u0004\u0018\u0001052\u0006\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u0001092\b\u0010:\u001a\u0004\u0018\u00010;H\u0016J\b\u0010<\u001a\u00020'H\u0016J\u001a\u0010=\u001a\u00020'2\u0006\u0010>\u001a\u0002052\b\u0010:\u001a\u0004\u0018\u00010;H\u0016J\b\u0010?\u001a\u00020'H\u0002J\b\u0010@\u001a\u00020'H\u0002J\u0010\u0010A\u001a\u00020'2\u0006\u0010B\u001a\u00020CH\u0002R\u0010\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0010\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0010\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001dR\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010 \u001a\u00020!X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006D"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaShipperAddressBookFragment;", "Landroidx/fragment/app/Fragment;", "()V", "addressListener", "id/anteraja/maa/agent/view/ui/MaaShipperAddressBookFragment$addressListener$1", "Lid/anteraja/maa/agent/view/ui/MaaShipperAddressBookFragment$addressListener$1;", "addressProfileAdapter", "Lid/anteraja/maa/agent/view/adapter/MaaAddressBookProfileAdapter;", "getAddressProfileAdapter", "()Lid/anteraja/maa/agent/view/adapter/MaaAddressBookProfileAdapter;", "setAddressProfileAdapter", "(Lid/anteraja/maa/agent/view/adapter/MaaAddressBookProfileAdapter;)V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentMaaAddressBookListBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentMaaAddressBookListBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/FragmentMaaAddressBookListBinding;)V", "delAddressListener", "id/anteraja/maa/agent/view/ui/MaaShipperAddressBookFragment$delAddressListener$1", "Lid/anteraja/maa/agent/view/ui/MaaShipperAddressBookFragment$delAddressListener$1;", "lManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "getLManager", "()Landroidx/recyclerview/widget/LinearLayoutManager;", "setLManager", "(Landroidx/recyclerview/widget/LinearLayoutManager;)V", "scrollListener", "id/anteraja/maa/agent/view/ui/MaaShipperAddressBookFragment$scrollListener$1", "Lid/anteraja/maa/agent/view/ui/MaaShipperAddressBookFragment$scrollListener$1;", "skeletonRecyclerView", "Lcom/ethanhua/skeleton/SkeletonScreen;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaAddressBookViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/MaaAddressBookViewModel;", "setViewModel", "(Lid/anteraja/maa/agent/viewmodel/MaaAddressBookViewModel;)V", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "confirmRemoveAddress", "address", "Lid/anteraja/maa/agent/model/MaaAddress;", "initSkeletonRecyclerView", "initView", "onActivityResult", "requestCode", BuildConfig.FLAVOR, "resultCode", "data", "Landroid/content/Intent;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "onViewCreated", "view", "showDialogEditSuccess", "showDialogRemoveSuccess", "showLoading", "isLoading", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaShipperAddressBookFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public hr f14376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaAddressBookProfileAdapter f14377b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public MaaAddressBookViewModel f14378c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public LinearLayoutManager f14379d;
    private com.b.a.f e;
    private final a f = new a();
    private final j g = new j();
    private final i h = new i();
    private HashMap i;

    public void e() {
        HashMap map = this.i;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        e();
    }

    public final hr a() {
        hr hrVar = this.f14376a;
        if (hrVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return hrVar;
    }

    public final MaaAddressBookProfileAdapter b() {
        MaaAddressBookProfileAdapter maaAddressBookProfileAdapter = this.f14377b;
        if (maaAddressBookProfileAdapter == null) {
            kotlin.jvm.internal.j.b("addressProfileAdapter");
        }
        return maaAddressBookProfileAdapter;
    }

    public final MaaAddressBookViewModel c() {
        MaaAddressBookViewModel maaAddressBookViewModel = this.f14378c;
        if (maaAddressBookViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaAddressBookViewModel;
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        androidx.lifecycle.ae aeVarA = new androidx.lifecycle.ah(requireActivity()).a(MaaAddressBookViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(requir…ookViewModel::class.java)");
        this.f14378c = (MaaAddressBookViewModel) aeVarA;
        hr hrVarA = hr.a(inflater, container, false);
        kotlin.jvm.internal.j.a((Object) hrVarA, "FragmentMaaAddressBookLi…flater, container, false)");
        this.f14376a = hrVarA;
        if (hrVarA == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        hrVarA.a((androidx.lifecycle.p) this);
        hr hrVar = this.f14376a;
        if (hrVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        MaaAddressBookViewModel maaAddressBookViewModel = this.f14378c;
        if (maaAddressBookViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        hrVar.a(maaAddressBookViewModel);
        MaaAddressBookViewModel maaAddressBookViewModel2 = this.f14378c;
        if (maaAddressBookViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaAddressBookViewModel2.c("SHIPPER");
        hr hrVar2 = this.f14376a;
        if (hrVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return hrVar2.d();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        f();
        h();
        g();
    }

    private final void f() {
        UiHelper uiHelper = UiHelper.f16652a;
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        uiHelper.a((Activity) fVarRequireActivity);
        this.f14377b = new MaaAddressBookProfileAdapter(this.f);
        this.f14379d = new LinearLayoutManager(requireContext(), 1, false);
        hr hrVar = this.f14376a;
        if (hrVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        RecyclerView recyclerView = hrVar.e;
        LinearLayoutManager linearLayoutManager = this.f14379d;
        if (linearLayoutManager == null) {
            kotlin.jvm.internal.j.b("lManager");
        }
        recyclerView.setLayoutManager(linearLayoutManager);
        MaaAddressBookProfileAdapter maaAddressBookProfileAdapter = this.f14377b;
        if (maaAddressBookProfileAdapter == null) {
            kotlin.jvm.internal.j.b("addressProfileAdapter");
        }
        recyclerView.setAdapter(maaAddressBookProfileAdapter);
        recyclerView.a(this.g);
        d();
    }

    public final void d() {
        hr hrVar = this.f14376a;
        if (hrVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        b.a aVarA = com.b.a.d.a(hrVar.e);
        MaaAddressBookProfileAdapter maaAddressBookProfileAdapter = this.f14377b;
        if (maaAddressBookProfileAdapter == null) {
            kotlin.jvm.internal.j.b("addressProfileAdapter");
        }
        this.e = aVarA.a(maaAddressBookProfileAdapter).a(true).c(15).b(false).b(1200).a(10).d(b.g.dQ).a();
    }

    private final void g() {
        hr hrVar = this.f14376a;
        if (hrVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        hrVar.f.setProgressBackgroundColorSchemeColor(androidx.core.content.a.c(requireActivity(), b.c.f11192c));
        hr hrVar2 = this.f14376a;
        if (hrVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        hrVar2.f.setColorSchemeColors(-1);
        hr hrVar3 = this.f14376a;
        if (hrVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        hrVar3.f.setOnRefreshListener(new b());
        hr hrVar4 = this.f14376a;
        if (hrVar4 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        hrVar4.f11555c.setOnQueryTextListener(new c());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.ao$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "onRefresh"}, k = 3, mv = {1, 1, 15})
    static final class b implements SwipeRefreshLayout.b {
        b() {
        }

        @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.b
        public final void a() {
            MaaShipperAddressBookFragment.this.c().x();
            SwipeRefreshLayout swipeRefreshLayout = MaaShipperAddressBookFragment.this.a().f;
            kotlin.jvm.internal.j.a((Object) swipeRefreshLayout, "binding.srlHistory");
            swipeRefreshLayout.setRefreshing(false);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.ao$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\b"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaShipperAddressBookFragment$bindViewEvent$2", "Landroidx/appcompat/widget/SearchView$OnQueryTextListener;", "onQueryTextChange", BuildConfig.FLAVOR, "newText", BuildConfig.FLAVOR, "onQueryTextSubmit", "query", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class c implements SearchView.b {
        c() {
        }

        @Override // androidx.appcompat.widget.SearchView.b
        public boolean a(String str) {
            UiHelper uiHelper = UiHelper.f16652a;
            androidx.fragment.app.f fVarRequireActivity = MaaShipperAddressBookFragment.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            uiHelper.a((Activity) fVarRequireActivity);
            SearchView searchView = MaaShipperAddressBookFragment.this.a().f11555c;
            kotlin.jvm.internal.j.a((Object) searchView, "binding.etSearch");
            CharSequence query = searchView.getQuery();
            if (!(query == null || query.length() == 0)) {
                MaaShipperAddressBookFragment.this.c().i().b(str);
                MaaShipperAddressBookFragment.this.c().z();
            } else {
                UiHelper uiHelper2 = UiHelper.f16652a;
                View viewD = MaaShipperAddressBookFragment.this.a().d();
                kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
                uiHelper2.a(viewD, "Input masih kosong");
            }
            return true;
        }

        @Override // androidx.appcompat.widget.SearchView.b
        public boolean b(String str) {
            if (str == null || str.length() != 0) {
                return false;
            }
            MaaShipperAddressBookFragment.this.c().C();
            MaaShipperAddressBookFragment.this.a().f11555c.clearFocus();
            return false;
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.ao$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "error", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements androidx.lifecycle.x<String> {
        d() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            UiHelper uiHelper = UiHelper.f16652a;
            View viewD = MaaShipperAddressBookFragment.this.a().d();
            kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
            String strA = MaaShipperAddressBookFragment.this.c().k().a();
            if (strA == null) {
                kotlin.jvm.internal.j.a();
            }
            kotlin.jvm.internal.j.a((Object) strA, "viewModel.errorMessage.value!!");
            uiHelper.a(viewD, strA);
        }
    }

    private final void h() {
        MaaAddressBookViewModel maaAddressBookViewModel = this.f14378c;
        if (maaAddressBookViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        MaaShipperAddressBookFragment maaShipperAddressBookFragment = this;
        maaAddressBookViewModel.k().a(maaShipperAddressBookFragment, new d());
        MaaAddressBookViewModel maaAddressBookViewModel2 = this.f14378c;
        if (maaAddressBookViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaAddressBookViewModel2.m().a(maaShipperAddressBookFragment, new e());
        MaaAddressBookViewModel maaAddressBookViewModel3 = this.f14378c;
        if (maaAddressBookViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaAddressBookViewModel3.f().a(maaShipperAddressBookFragment, new f());
        MaaAddressBookViewModel maaAddressBookViewModel4 = this.f14378c;
        if (maaAddressBookViewModel4 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaAddressBookViewModel4.e().a(maaShipperAddressBookFragment, new g());
        MaaAddressBookViewModel maaAddressBookViewModel5 = this.f14378c;
        if (maaAddressBookViewModel5 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaAddressBookViewModel5.r().a(getViewLifecycleOwner(), new h());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.ao$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements androidx.lifecycle.x<Boolean> {
        e() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                MaaShipperAddressBookFragment.this.a(true);
            } else {
                MaaShipperAddressBookFragment.this.a(false);
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.ao$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u000120\u0010\u0002\u001a,\u0012\u0004\u0012\u00020\u0004 \u0006*\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00050\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaAddress;", "Lkotlin/collections/ArrayList;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements androidx.lifecycle.x<ArrayList<MaaAddress>> {
        f() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(ArrayList<MaaAddress> arrayList) {
            kotlin.jvm.internal.j.a((Object) arrayList, "it");
            if (!arrayList.isEmpty()) {
                FontTextView fontTextView = MaaShipperAddressBookFragment.this.a().g;
                kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvSearchNotFound");
                fontTextView.setVisibility(8);
                RecyclerView recyclerView = MaaShipperAddressBookFragment.this.a().e;
                kotlin.jvm.internal.j.a((Object) recyclerView, "binding.rvDropoffOrder");
                recyclerView.setVisibility(0);
                MaaShipperAddressBookFragment.this.b().a(MaaShipperAddressBookFragment.this.c().u(), arrayList, MaaShipperAddressBookFragment.this.c().getV());
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.ao$g */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u000120\u0010\u0002\u001a,\u0012\u0004\u0012\u00020\u0004 \u0006*\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00050\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaAddress;", "Lkotlin/collections/ArrayList;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements androidx.lifecycle.x<ArrayList<MaaAddress>> {
        g() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(ArrayList<MaaAddress> arrayList) {
            kotlin.jvm.internal.j.a((Object) arrayList, "it");
            if (!arrayList.isEmpty()) {
                FontTextView fontTextView = MaaShipperAddressBookFragment.this.a().g;
                kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvSearchNotFound");
                fontTextView.setVisibility(8);
                RecyclerView recyclerView = MaaShipperAddressBookFragment.this.a().e;
                kotlin.jvm.internal.j.a((Object) recyclerView, "binding.rvDropoffOrder");
                recyclerView.setVisibility(0);
                MaaShipperAddressBookFragment.this.b().a(arrayList);
                return;
            }
            FontTextView fontTextView2 = MaaShipperAddressBookFragment.this.a().g;
            kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.tvSearchNotFound");
            fontTextView2.setVisibility(0);
            RecyclerView recyclerView2 = MaaShipperAddressBookFragment.this.a().e;
            kotlin.jvm.internal.j.a((Object) recyclerView2, "binding.rvDropoffOrder");
            recyclerView2.setVisibility(8);
            MaaShipperAddressBookFragment.this.b().a(arrayList);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.ao$h */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class h<T> implements androidx.lifecycle.x<Boolean> {
        h() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                MaaShipperAddressBookFragment.this.c().E();
                MaaShipperAddressBookFragment.this.i();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        id.anteraja.maa.common.utils.m.a((Activity) fVarRequireActivity, Integer.valueOf(b.e.v), (CharSequence) "Alamat telah terhapus", true);
    }

    private final void j() {
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        id.anteraja.maa.common.utils.m.a((Activity) fVarRequireActivity, Integer.valueOf(b.e.v), (CharSequence) "Alamat telah terupdate", true);
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.ao$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\b"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaShipperAddressBookFragment$addressListener$1", "Lid/anteraja/maa/agent/view/adapter/MaaAddressBookProfileAdapter$AddressListener;", "onClickedListener", BuildConfig.FLAVOR, "address", "Lid/anteraja/maa/agent/model/MaaAddress;", "onDeleteListener", "onEditListener", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class a implements MaaAddressBookProfileAdapter.a {
        @Override // id.anteraja.maa.agent.view.adapter.MaaAddressBookProfileAdapter.a
        public void a(MaaAddress maaAddress) {
            kotlin.jvm.internal.j.c(maaAddress, "address");
        }

        a() {
        }

        @Override // id.anteraja.maa.agent.view.adapter.MaaAddressBookProfileAdapter.a
        public void b(MaaAddress maaAddress) {
            kotlin.jvm.internal.j.c(maaAddress, "address");
            androidx.fragment.app.f fVarRequireActivity = MaaShipperAddressBookFragment.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            Intent intentC = id.anteraja.maa.common.utils.w.c(fVarRequireActivity, MaaShipperAddressEditFormActivity.class);
            intentC.putExtra("address", maaAddress);
            MaaShipperAddressBookFragment.this.startActivityForResult(intentC, 1020);
        }

        @Override // id.anteraja.maa.agent.view.adapter.MaaAddressBookProfileAdapter.a
        public void c(MaaAddress maaAddress) {
            kotlin.jvm.internal.j.c(maaAddress, "address");
            MaaShipperAddressBookFragment.this.c().a(maaAddress.getId());
            MaaShipperAddressBookFragment.this.a(maaAddress);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.ao$j */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaShipperAddressBookFragment$scrollListener$1", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "onScrollStateChanged", BuildConfig.FLAVOR, "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "newState", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class j extends RecyclerView.n {
        j() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.n
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            kotlin.jvm.internal.j.c(recyclerView, "recyclerView");
            super.onScrollStateChanged(recyclerView, newState);
            if (recyclerView.canScrollVertically(1) || MaaShipperAddressBookFragment.this.c().t()) {
                return;
            }
            MaaShipperAddressBookFragment.this.c().G();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean z) {
        if (z) {
            MaaAddressBookProfileAdapter maaAddressBookProfileAdapter = this.f14377b;
            if (maaAddressBookProfileAdapter == null) {
                kotlin.jvm.internal.j.b("addressProfileAdapter");
            }
            maaAddressBookProfileAdapter.a();
            return;
        }
        MaaAddressBookProfileAdapter maaAddressBookProfileAdapter2 = this.f14377b;
        if (maaAddressBookProfileAdapter2 == null) {
            kotlin.jvm.internal.j.b("addressProfileAdapter");
        }
        maaAddressBookProfileAdapter2.b();
        new Handler().postDelayed(new k(), 1000L);
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.ao$k */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "run"}, k = 3, mv = {1, 1, 15})
    static final class k implements Runnable {
        k() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.b.a.f fVar = MaaShipperAddressBookFragment.this.e;
            if (fVar != null) {
                fVar.b();
            }
            MaaShipperAddressBookFragment.this.e = (com.b.a.f) null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(MaaAddress maaAddress) {
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        id.anteraja.maa.common.utils.m.c(fVarRequireActivity, true, null, "Apakah anda yakin untuk menghapus alamat \"" + maaAddress.getName() + "\" ?", "Yes", "No", false, this.h);
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.ao$i */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaShipperAddressBookFragment$delAddressListener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class i implements CustomDialogListener {
        i() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (ap.$EnumSwitchMapping$0[button.ordinal()] != 1) {
                return;
            }
            MaaShipperAddressBookFragment.this.c().b(MaaShipperAddressBookFragment.this.c().getD());
        }
    }

    @Override // androidx.fragment.app.e
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (resultCode == -1 && requestCode == 1020) {
            MaaAddressBookViewModel maaAddressBookViewModel = this.f14378c;
            if (maaAddressBookViewModel == null) {
                kotlin.jvm.internal.j.b("viewModel");
            }
            maaAddressBookViewModel.F();
            j();
        }
    }

    @Override // androidx.fragment.app.e
    public void onResume() {
        super.onResume();
        MaaAddressBookViewModel maaAddressBookViewModel = this.f14378c;
        if (maaAddressBookViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaAddressBookViewModel.v();
    }
}
