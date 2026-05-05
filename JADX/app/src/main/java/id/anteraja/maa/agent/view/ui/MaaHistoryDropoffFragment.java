package id.anteraja.maa.agent.view.ui;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.b.a.b;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.iv;
import id.anteraja.maa.agent.model.MaaTask;
import id.anteraja.maa.agent.view.adapter.MaaHistoryAdapter;
import id.anteraja.maa.agent.viewmodel.MaaHistoryViewModel;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.z, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000*\u0002\u0010\u0019\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010#\u001a\u00020$H\u0002J\b\u0010%\u001a\u00020$H\u0002J\u0006\u0010&\u001a\u00020$J\b\u0010'\u001a\u00020$H\u0002J&\u0010(\u001a\u0004\u0018\u00010)2\u0006\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010-2\b\u0010.\u001a\u0004\u0018\u00010/H\u0016J\u001a\u00100\u001a\u00020$2\u0006\u00101\u001a\u00020)2\b\u0010.\u001a\u0004\u0018\u00010/H\u0016J\u0010\u00102\u001a\u00020$2\u0006\u00103\u001a\u000204H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0010\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0010\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001aR\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001d\u001a\u00020\u001eX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u00065"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaHistoryDropoffFragment;", "Landroidx/fragment/app/Fragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentMaaHistoryBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentMaaHistoryBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/FragmentMaaHistoryBinding;)V", "dropoffAdapter", "Lid/anteraja/maa/agent/view/adapter/MaaHistoryAdapter;", "getDropoffAdapter", "()Lid/anteraja/maa/agent/view/adapter/MaaHistoryAdapter;", "setDropoffAdapter", "(Lid/anteraja/maa/agent/view/adapter/MaaHistoryAdapter;)V", "dropoffListener", "id/anteraja/maa/agent/view/ui/MaaHistoryDropoffFragment$dropoffListener$1", "Lid/anteraja/maa/agent/view/ui/MaaHistoryDropoffFragment$dropoffListener$1;", "lManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "getLManager", "()Landroidx/recyclerview/widget/LinearLayoutManager;", "setLManager", "(Landroidx/recyclerview/widget/LinearLayoutManager;)V", "scrollListener", "id/anteraja/maa/agent/view/ui/MaaHistoryDropoffFragment$scrollListener$1", "Lid/anteraja/maa/agent/view/ui/MaaHistoryDropoffFragment$scrollListener$1;", "skeletonRecyclerView", "Lcom/ethanhua/skeleton/SkeletonScreen;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaHistoryViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/MaaHistoryViewModel;", "setViewModel", "(Lid/anteraja/maa/agent/viewmodel/MaaHistoryViewModel;)V", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "initSkeletonRecyclerView", "initView", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "showLoading", "isLoading", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaHistoryDropoffFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public iv f16383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaHistoryAdapter f16384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public MaaHistoryViewModel f16385c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public LinearLayoutManager f16386d;
    private com.b.a.f e;
    private final f f = new f();
    private final g g = new g();
    private HashMap h;

    public void e() {
        HashMap map = this.h;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        e();
    }

    public final iv a() {
        iv ivVar = this.f16383a;
        if (ivVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return ivVar;
    }

    public final MaaHistoryAdapter b() {
        MaaHistoryAdapter maaHistoryAdapter = this.f16384b;
        if (maaHistoryAdapter == null) {
            kotlin.jvm.internal.j.b("dropoffAdapter");
        }
        return maaHistoryAdapter;
    }

    public final MaaHistoryViewModel c() {
        MaaHistoryViewModel maaHistoryViewModel = this.f16385c;
        if (maaHistoryViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaHistoryViewModel;
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        androidx.lifecycle.ae aeVarA = new androidx.lifecycle.ah(requireActivity()).a(MaaHistoryViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(requir…oryViewModel::class.java)");
        this.f16385c = (MaaHistoryViewModel) aeVarA;
        iv ivVarA = iv.a(inflater, container, false);
        kotlin.jvm.internal.j.a((Object) ivVarA, "FragmentMaaHistoryBindin…flater, container, false)");
        this.f16383a = ivVarA;
        if (ivVarA == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        ivVarA.a((androidx.lifecycle.p) this);
        iv ivVar = this.f16383a;
        if (ivVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        MaaHistoryViewModel maaHistoryViewModel = this.f16385c;
        if (maaHistoryViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        ivVar.a(maaHistoryViewModel);
        iv ivVar2 = this.f16383a;
        if (ivVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return ivVar2.d();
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
        this.f16384b = new MaaHistoryAdapter(this.f);
        this.f16386d = new LinearLayoutManager(requireContext(), 1, false);
        iv ivVar = this.f16383a;
        if (ivVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        RecyclerView recyclerView = ivVar.f11657d;
        LinearLayoutManager linearLayoutManager = this.f16386d;
        if (linearLayoutManager == null) {
            kotlin.jvm.internal.j.b("lManager");
        }
        recyclerView.setLayoutManager(linearLayoutManager);
        MaaHistoryAdapter maaHistoryAdapter = this.f16384b;
        if (maaHistoryAdapter == null) {
            kotlin.jvm.internal.j.b("dropoffAdapter");
        }
        recyclerView.setAdapter(maaHistoryAdapter);
        recyclerView.a(this.g);
        MaaHistoryViewModel maaHistoryViewModel = this.f16385c;
        if (maaHistoryViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaHistoryViewModel.D();
        d();
    }

    public final void d() {
        iv ivVar = this.f16383a;
        if (ivVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        b.a aVarA = com.b.a.d.a(ivVar.f11657d);
        MaaHistoryAdapter maaHistoryAdapter = this.f16384b;
        if (maaHistoryAdapter == null) {
            kotlin.jvm.internal.j.b("dropoffAdapter");
        }
        this.e = aVarA.a(maaHistoryAdapter).a(true).c(15).b(false).b(1200).a(10).d(b.g.dQ).a();
    }

    private final void g() {
        iv ivVar = this.f16383a;
        if (ivVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        ivVar.e.setProgressBackgroundColorSchemeColor(androidx.core.content.a.c(requireActivity(), b.c.f11192c));
        iv ivVar2 = this.f16383a;
        if (ivVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        ivVar2.e.setColorSchemeColors(-1);
        iv ivVar3 = this.f16383a;
        if (ivVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        ivVar3.e.setOnRefreshListener(new a());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.z$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "onRefresh"}, k = 3, mv = {1, 1, 15})
    static final class a implements SwipeRefreshLayout.b {
        a() {
        }

        @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.b
        public final void a() {
            MaaHistoryDropoffFragment.this.c().D();
            SwipeRefreshLayout swipeRefreshLayout = MaaHistoryDropoffFragment.this.a().e;
            kotlin.jvm.internal.j.a((Object) swipeRefreshLayout, "binding.srlHistory");
            swipeRefreshLayout.setRefreshing(false);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.z$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "error", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class b<T> implements androidx.lifecycle.x<String> {
        b() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            UiHelper uiHelper = UiHelper.f16652a;
            View viewD = MaaHistoryDropoffFragment.this.a().d();
            kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
            String strA = MaaHistoryDropoffFragment.this.c().j().a();
            if (strA == null) {
                kotlin.jvm.internal.j.a();
            }
            kotlin.jvm.internal.j.a((Object) strA, "viewModel.errorMessage.value!!");
            uiHelper.a(viewD, strA);
        }
    }

    private final void h() {
        MaaHistoryViewModel maaHistoryViewModel = this.f16385c;
        if (maaHistoryViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        MaaHistoryDropoffFragment maaHistoryDropoffFragment = this;
        maaHistoryViewModel.j().a(maaHistoryDropoffFragment, new b());
        MaaHistoryViewModel maaHistoryViewModel2 = this.f16385c;
        if (maaHistoryViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaHistoryViewModel2.k().a(maaHistoryDropoffFragment, new c());
        MaaHistoryViewModel maaHistoryViewModel3 = this.f16385c;
        if (maaHistoryViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaHistoryViewModel3.f().a(maaHistoryDropoffFragment, new d());
        MaaHistoryViewModel maaHistoryViewModel4 = this.f16385c;
        if (maaHistoryViewModel4 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaHistoryViewModel4.e().a(maaHistoryDropoffFragment, new e());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.z$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class c<T> implements androidx.lifecycle.x<Boolean> {
        c() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                MaaHistoryDropoffFragment.this.a(true);
            } else {
                MaaHistoryDropoffFragment.this.a(false);
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.z$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u000120\u0010\u0002\u001a,\u0012\u0004\u0012\u00020\u0004 \u0006*\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00050\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaTask;", "Lkotlin/collections/ArrayList;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements androidx.lifecycle.x<ArrayList<MaaTask>> {
        d() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(ArrayList<MaaTask> arrayList) {
            kotlin.jvm.internal.j.a((Object) arrayList, "it");
            if (!arrayList.isEmpty()) {
                FontTextView fontTextView = MaaHistoryDropoffFragment.this.a().f;
                kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvSearchNotFound");
                fontTextView.setVisibility(8);
                RecyclerView recyclerView = MaaHistoryDropoffFragment.this.a().f11657d;
                kotlin.jvm.internal.j.a((Object) recyclerView, "binding.rvDropoffOrder");
                recyclerView.setVisibility(0);
                MaaHistoryDropoffFragment.this.b().a(MaaHistoryDropoffFragment.this.c().A(), arrayList, MaaHistoryDropoffFragment.this.c().getQ());
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.z$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u000120\u0010\u0002\u001a,\u0012\u0004\u0012\u00020\u0004 \u0006*\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00050\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaTask;", "Lkotlin/collections/ArrayList;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements androidx.lifecycle.x<ArrayList<MaaTask>> {
        e() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(ArrayList<MaaTask> arrayList) {
            kotlin.jvm.internal.j.a((Object) arrayList, "it");
            if (!arrayList.isEmpty()) {
                FontTextView fontTextView = MaaHistoryDropoffFragment.this.a().f;
                kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvSearchNotFound");
                fontTextView.setVisibility(8);
                RecyclerView recyclerView = MaaHistoryDropoffFragment.this.a().f11657d;
                kotlin.jvm.internal.j.a((Object) recyclerView, "binding.rvDropoffOrder");
                recyclerView.setVisibility(0);
                MaaHistoryDropoffFragment.this.b().a(arrayList);
                return;
            }
            FontTextView fontTextView2 = MaaHistoryDropoffFragment.this.a().f;
            kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.tvSearchNotFound");
            fontTextView2.setVisibility(0);
            RecyclerView recyclerView2 = MaaHistoryDropoffFragment.this.a().f11657d;
            kotlin.jvm.internal.j.a((Object) recyclerView2, "binding.rvDropoffOrder");
            recyclerView2.setVisibility(8);
            MaaHistoryDropoffFragment.this.b().a(arrayList);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.z$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaHistoryDropoffFragment$dropoffListener$1", "Lid/anteraja/maa/agent/view/adapter/MaaHistoryAdapter$HistoryListener;", "onClickedListener", BuildConfig.FLAVOR, "paket", "Lid/anteraja/maa/agent/model/MaaTask;", "onTrackingClickedListener", "awb", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class f implements MaaHistoryAdapter.b {
        f() {
        }

        @Override // id.anteraja.maa.agent.view.adapter.MaaHistoryAdapter.b
        public void a(MaaTask maaTask) {
            kotlin.jvm.internal.j.c(maaTask, "paket");
            androidx.fragment.app.f fVarRequireActivity = MaaHistoryDropoffFragment.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            Intent intentB = id.anteraja.maa.common.utils.w.b(fVarRequireActivity, MaaHistoryDropoffInfoActivity.class);
            intentB.putExtra("historyDetail", maaTask);
            MaaHistoryDropoffFragment.this.startActivity(intentB);
        }

        @Override // id.anteraja.maa.agent.view.adapter.MaaHistoryAdapter.b
        public void a(String str) {
            kotlin.jvm.internal.j.c(str, "awb");
            androidx.fragment.app.f fVarRequireActivity = MaaHistoryDropoffFragment.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            Intent intentB = id.anteraja.maa.common.utils.w.b(fVarRequireActivity, MaaTrackingActivity.class);
            intentB.putExtra("awb", str);
            MaaHistoryDropoffFragment.this.requireActivity().startActivity(intentB);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.z$g */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaHistoryDropoffFragment$scrollListener$1", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "onScrollStateChanged", BuildConfig.FLAVOR, "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "newState", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class g extends RecyclerView.n {
        g() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.n
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            kotlin.jvm.internal.j.c(recyclerView, "recyclerView");
            super.onScrollStateChanged(recyclerView, newState);
            if (recyclerView.canScrollVertically(1) || MaaHistoryDropoffFragment.this.c().z()) {
                return;
            }
            MaaHistoryDropoffFragment.this.c().B();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean z) {
        if (z) {
            MaaHistoryAdapter maaHistoryAdapter = this.f16384b;
            if (maaHistoryAdapter == null) {
                kotlin.jvm.internal.j.b("dropoffAdapter");
            }
            maaHistoryAdapter.a();
            return;
        }
        MaaHistoryAdapter maaHistoryAdapter2 = this.f16384b;
        if (maaHistoryAdapter2 == null) {
            kotlin.jvm.internal.j.b("dropoffAdapter");
        }
        maaHistoryAdapter2.b();
        new Handler().postDelayed(new h(), 1000L);
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.z$h */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "run"}, k = 3, mv = {1, 1, 15})
    static final class h implements Runnable {
        h() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.b.a.f fVar = MaaHistoryDropoffFragment.this.e;
            if (fVar != null) {
                fVar.b();
            }
            MaaHistoryDropoffFragment.this.e = (com.b.a.f) null;
        }
    }
}
