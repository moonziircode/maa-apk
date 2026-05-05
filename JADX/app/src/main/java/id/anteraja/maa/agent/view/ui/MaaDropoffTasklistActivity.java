package id.anteraja.maa.agent.view.ui;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.b.a.b;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.model.MaaTaskList;
import id.anteraja.maa.agent.view.adapter.MaaTasklistItemAdapter;
import id.anteraja.maa.agent.viewmodel.MaaTaskListViewModel;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000U\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000*\u0001\u0018\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\"\u001a\u00020#H\u0002J\b\u0010$\u001a\u00020#H\u0002J\u0006\u0010%\u001a\u00020#J\b\u0010&\u001a\u00020#H\u0002J\u0012\u0010'\u001a\u00020#2\b\u0010(\u001a\u0004\u0018\u00010)H\u0014J\b\u0010*\u001a\u00020#H\u0014J\b\u0010+\u001a\u00020#H\u0002J\b\u0010,\u001a\u00020#H\u0002J\u0010\u0010-\u001a\u00020#2\u0006\u0010.\u001a\u00020/H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0010\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u001bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u000e\u0010 \u001a\u00020!X\u0082.¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaDropoffTasklistActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityMaaDropoffTasklistBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityMaaDropoffTasklistBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/ActivityMaaDropoffTasklistBinding;)V", "lManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "getLManager", "()Landroidx/recyclerview/widget/LinearLayoutManager;", "setLManager", "(Landroidx/recyclerview/widget/LinearLayoutManager;)V", "listAdapter", "Lid/anteraja/maa/agent/view/adapter/MaaTasklistItemAdapter;", "mFirebaseAnalytics", "Lcom/google/firebase/analytics/FirebaseAnalytics;", "getMFirebaseAnalytics", "()Lcom/google/firebase/analytics/FirebaseAnalytics;", "setMFirebaseAnalytics", "(Lcom/google/firebase/analytics/FirebaseAnalytics;)V", "scrollListener", "id/anteraja/maa/agent/view/ui/MaaDropoffTasklistActivity$scrollListener$1", "Lid/anteraja/maa/agent/view/ui/MaaDropoffTasklistActivity$scrollListener$1;", "skeletonScreen", "Lcom/ethanhua/skeleton/SkeletonScreen;", "getSkeletonScreen", "()Lcom/ethanhua/skeleton/SkeletonScreen;", "setSkeletonScreen", "(Lcom/ethanhua/skeleton/SkeletonScreen;)V", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaTaskListViewModel;", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "clearFocusSearch", "initView", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "populateList", "sendLogEvent", "showLoading", "isLoading", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaDropoffTasklistActivity extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public id.anteraja.maa.agent.b.bg f13572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LinearLayoutManager f13573b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.b.a.f f13574c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MaaTaskListViewModel f13575d;
    private MaaTasklistItemAdapter e;
    private FirebaseAnalytics f;
    private final j g = new j();

    public static final /* synthetic */ MaaTaskListViewModel b(MaaDropoffTasklistActivity maaDropoffTasklistActivity) {
        MaaTaskListViewModel maaTaskListViewModel = maaDropoffTasklistActivity.f13575d;
        if (maaTaskListViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaTaskListViewModel;
    }

    public static final /* synthetic */ MaaTasklistItemAdapter c(MaaDropoffTasklistActivity maaDropoffTasklistActivity) {
        MaaTasklistItemAdapter maaTasklistItemAdapter = maaDropoffTasklistActivity.e;
        if (maaTasklistItemAdapter == null) {
            kotlin.jvm.internal.j.b("listAdapter");
        }
        return maaTasklistItemAdapter;
    }

    public final id.anteraja.maa.agent.b.bg a() {
        id.anteraja.maa.agent.b.bg bgVar = this.f13572a;
        if (bgVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return bgVar;
    }

    public final com.b.a.f b() {
        com.b.a.f fVar = this.f13574c;
        if (fVar == null) {
            kotlin.jvm.internal.j.b("skeletonScreen");
        }
        return fVar;
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.f = FirebaseAnalytics.getInstance(this);
        androidx.lifecycle.ae aeVarA = new androidx.lifecycle.ah(this).a(MaaTaskListViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(this).…istViewModel::class.java)");
        this.f13575d = (MaaTaskListViewModel) aeVarA;
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(this, b.g.I);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte…ity_maa_dropoff_tasklist)");
        this.f13572a = (id.anteraja.maa.agent.b.bg) viewDataBindingA;
        c();
        d();
        g();
        h();
    }

    private final void d() {
        e();
        this.f13573b = new LinearLayoutManager(this);
        id.anteraja.maa.agent.b.bg bgVar = this.f13572a;
        if (bgVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        RecyclerView recyclerView = bgVar.j;
        LinearLayoutManager linearLayoutManager = this.f13573b;
        if (linearLayoutManager == null) {
            kotlin.jvm.internal.j.b("lManager");
        }
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setHasFixedSize(true);
        MaaTasklistItemAdapter maaTasklistItemAdapter = this.e;
        if (maaTasklistItemAdapter == null) {
            kotlin.jvm.internal.j.b("listAdapter");
        }
        recyclerView.setAdapter(maaTasklistItemAdapter);
        recyclerView.a(this.g);
        id.anteraja.maa.agent.b.bg bgVar2 = this.f13572a;
        if (bgVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        b.a aVarA = com.b.a.d.a(bgVar2.j);
        MaaTasklistItemAdapter maaTasklistItemAdapter2 = this.e;
        if (maaTasklistItemAdapter2 == null) {
            kotlin.jvm.internal.j.b("listAdapter");
        }
        com.b.a.b bVarA = aVarA.a(maaTasklistItemAdapter2).a(true).c(15).b(false).b(1200).a(10).d(b.g.dR).a();
        kotlin.jvm.internal.j.a((Object) bVarA, "Skeleton.bind(binding.rv…item)\n            .show()");
        this.f13574c = bVarA;
    }

    public final void c() {
        id.anteraja.maa.agent.b.bg bgVar = this.f13572a;
        if (bgVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        bgVar.f.a();
        id.anteraja.maa.agent.b.bg bgVar2 = this.f13572a;
        if (bgVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        bgVar2.f.setIconifiedByDefault(false);
        id.anteraja.maa.agent.b.bg bgVar3 = this.f13572a;
        if (bgVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        bgVar3.f.clearFocus();
        UiHelper.f16652a.a((Activity) this);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaDropoffTasklistActivity$populateList$1", "Lid/anteraja/maa/agent/view/adapter/MaaTasklistItemAdapter$taskListListener;", "onClickedListener", BuildConfig.FLAVOR, "taskList", "Lid/anteraja/maa/agent/model/MaaTaskList;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class i implements MaaTasklistItemAdapter.f {
        i() {
        }

        @Override // id.anteraja.maa.agent.view.adapter.MaaTasklistItemAdapter.f
        public void a(MaaTaskList maaTaskList) {
            kotlin.jvm.internal.j.c(maaTaskList, "taskList");
            if (kotlin.jvm.internal.j.a((Object) maaTaskList.getOrderSource(), (Object) "CORE")) {
                MaaDropoffTasklistActivity.this.f();
                Intent intentB = id.anteraja.maa.common.utils.w.b(MaaDropoffTasklistActivity.this, MaaDropoffCetakAwbTopedActivity.class);
                intentB.putExtra("task", maaTaskList.getTasks().get(0));
                MaaDropoffTasklistActivity.this.startActivity(intentB);
            }
        }
    }

    private final void e() {
        this.e = new MaaTasklistItemAdapter(new i());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
        Bundle bundle = new Bundle();
        FirebaseAnalytics firebaseAnalytics = this.f;
        if (firebaseAnalytics != null) {
            firebaseAnalytics.a("task_list", bundle);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaDropoffTasklistActivity$scrollListener$1", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "onScrollStateChanged", BuildConfig.FLAVOR, "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "newState", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class j extends RecyclerView.n {
        j() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.n
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            kotlin.jvm.internal.j.c(recyclerView, "recyclerView");
            super.onScrollStateChanged(recyclerView, newState);
            if (recyclerView.canScrollVertically(1) || MaaDropoffTasklistActivity.b(MaaDropoffTasklistActivity.this).p()) {
                return;
            }
            MaaDropoffTasklistActivity.b(MaaDropoffTasklistActivity.this).u();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            UiHelper.f16652a.a((Activity) MaaDropoffTasklistActivity.this);
            MaaDropoffTasklistActivity.this.onBackPressed();
        }
    }

    private final void g() {
        id.anteraja.maa.agent.b.bg bgVar = this.f13572a;
        if (bgVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        bgVar.f11264c.setOnClickListener(new a());
        id.anteraja.maa.agent.b.bg bgVar2 = this.f13572a;
        if (bgVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        bgVar2.k.setProgressBackgroundColorSchemeColor(androidx.core.content.a.c(this, b.c.f11192c));
        id.anteraja.maa.agent.b.bg bgVar3 = this.f13572a;
        if (bgVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        bgVar3.k.setColorSchemeColors(-1);
        id.anteraja.maa.agent.b.bg bgVar4 = this.f13572a;
        if (bgVar4 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        bgVar4.k.setOnRefreshListener(new b());
        id.anteraja.maa.agent.b.bg bgVar5 = this.f13572a;
        if (bgVar5 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        bgVar5.f.setOnQueryTextListener(new c());
        id.anteraja.maa.agent.b.bg bgVar6 = this.f13572a;
        if (bgVar6 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        bgVar6.h.setOnClickListener(new d());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "onRefresh"}, k = 3, mv = {1, 1, 15})
    static final class b implements SwipeRefreshLayout.b {
        b() {
        }

        @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.b
        public final void a() {
            MaaDropoffTasklistActivity.b(MaaDropoffTasklistActivity.this).r();
            SwipeRefreshLayout swipeRefreshLayout = MaaDropoffTasklistActivity.this.a().k;
            kotlin.jvm.internal.j.a((Object) swipeRefreshLayout, "binding.srlTaskList");
            swipeRefreshLayout.setRefreshing(false);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\b"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaDropoffTasklistActivity$bindViewEvent$3", "Landroidx/appcompat/widget/SearchView$OnQueryTextListener;", "onQueryTextChange", BuildConfig.FLAVOR, "newText", BuildConfig.FLAVOR, "onQueryTextSubmit", "query", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class c implements SearchView.b {
        c() {
        }

        @Override // androidx.appcompat.widget.SearchView.b
        public boolean a(String str) {
            androidx.lifecycle.w<String> wVarI = MaaDropoffTasklistActivity.b(MaaDropoffTasklistActivity.this).i();
            SearchView searchView = MaaDropoffTasklistActivity.this.a().f;
            kotlin.jvm.internal.j.a((Object) searchView, "binding.etSearch");
            String string = searchView.getQuery().toString();
            Objects.requireNonNull(string, "null cannot be cast to non-null type kotlin.CharSequence");
            wVarI.b(kotlin.text.n.b((CharSequence) string).toString());
            String strA = MaaDropoffTasklistActivity.b(MaaDropoffTasklistActivity.this).i().a();
            if (strA == null) {
                kotlin.jvm.internal.j.a();
            }
            kotlin.jvm.internal.j.a((Object) strA, "viewModel.etSearch.value!!");
            if (!kotlin.text.n.a((CharSequence) strA)) {
                MaaDropoffTasklistActivity.b(MaaDropoffTasklistActivity.this).s();
                MaaDropoffTasklistActivity.b(MaaDropoffTasklistActivity.this).v();
            } else {
                UiHelper uiHelper = UiHelper.f16652a;
                ConstraintLayout constraintLayout = MaaDropoffTasklistActivity.this.a().l;
                kotlin.jvm.internal.j.a((Object) constraintLayout, "binding.toolbar");
                uiHelper.a(constraintLayout, "Input masih kosong");
            }
            MaaDropoffTasklistActivity.this.a().f.clearFocus();
            UiHelper.f16652a.a((Activity) MaaDropoffTasklistActivity.this);
            return true;
        }

        @Override // androidx.appcompat.widget.SearchView.b
        public boolean b(String str) {
            if (str == null || str.length() != 0) {
                return false;
            }
            MaaDropoffTasklistActivity.b(MaaDropoffTasklistActivity.this).t();
            MaaDropoffTasklistActivity.b(MaaDropoffTasklistActivity.this).r();
            MaaDropoffTasklistActivity.this.a().f.clearFocus();
            return false;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaDropoffTasklistActivity.b(MaaDropoffTasklistActivity.this).r();
            MaaDropoffTasklistActivity.this.a().f.a((CharSequence) BuildConfig.FLAVOR, false);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "error", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements androidx.lifecycle.x<String> {
        e() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            UiHelper uiHelper = UiHelper.f16652a;
            View viewD = MaaDropoffTasklistActivity.this.a().d();
            kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
            String strA = MaaDropoffTasklistActivity.b(MaaDropoffTasklistActivity.this).e().a();
            if (strA == null) {
                kotlin.jvm.internal.j.a();
            }
            kotlin.jvm.internal.j.a((Object) strA, "viewModel.errorMessage.value!!");
            uiHelper.a(viewD, strA);
        }
    }

    private final void h() {
        MaaTaskListViewModel maaTaskListViewModel = this.f13575d;
        if (maaTaskListViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        MaaDropoffTasklistActivity maaDropoffTasklistActivity = this;
        maaTaskListViewModel.e().a(maaDropoffTasklistActivity, new e());
        MaaTaskListViewModel maaTaskListViewModel2 = this.f13575d;
        if (maaTaskListViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaTaskListViewModel2.g().a(maaDropoffTasklistActivity, new f());
        MaaTaskListViewModel maaTaskListViewModel3 = this.f13575d;
        if (maaTaskListViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaTaskListViewModel3.c().a(maaDropoffTasklistActivity, new g());
        MaaTaskListViewModel maaTaskListViewModel4 = this.f13575d;
        if (maaTaskListViewModel4 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaTaskListViewModel4.b().a(maaDropoffTasklistActivity, new h());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements androidx.lifecycle.x<Boolean> {
        f() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (!bool.booleanValue() || MaaDropoffTasklistActivity.this.b() == null) {
                MaaDropoffTasklistActivity.this.a(false);
            } else {
                MaaDropoffTasklistActivity.this.a(true);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u000120\u0010\u0002\u001a,\u0012\u0004\u0012\u00020\u0004 \u0006*\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00050\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaTaskList;", "Lkotlin/collections/ArrayList;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements androidx.lifecycle.x<ArrayList<MaaTaskList>> {
        g() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(ArrayList<MaaTaskList> arrayList) {
            MaaTasklistItemAdapter maaTasklistItemAdapterC = MaaDropoffTasklistActivity.c(MaaDropoffTasklistActivity.this);
            int iQ = MaaDropoffTasklistActivity.b(MaaDropoffTasklistActivity.this).q();
            kotlin.jvm.internal.j.a((Object) arrayList, "it");
            maaTasklistItemAdapterC.a(iQ, arrayList, MaaDropoffTasklistActivity.b(MaaDropoffTasklistActivity.this).getM());
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u000120\u0010\u0002\u001a,\u0012\u0004\u0012\u00020\u0004 \u0006*\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00050\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaTaskList;", "Lkotlin/collections/ArrayList;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class h<T> implements androidx.lifecycle.x<ArrayList<MaaTaskList>> {
        h() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(ArrayList<MaaTaskList> arrayList) {
            kotlin.jvm.internal.j.a((Object) arrayList, "it");
            if (!arrayList.isEmpty()) {
                FontTextView fontTextView = MaaDropoffTasklistActivity.this.a().m;
                kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvSearchNotFound");
                fontTextView.setVisibility(8);
                RecyclerView recyclerView = MaaDropoffTasklistActivity.this.a().j;
                kotlin.jvm.internal.j.a((Object) recyclerView, "binding.rvTaskList");
                recyclerView.setVisibility(0);
                MaaDropoffTasklistActivity.c(MaaDropoffTasklistActivity.this).a(arrayList);
                return;
            }
            FontTextView fontTextView2 = MaaDropoffTasklistActivity.this.a().m;
            kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.tvSearchNotFound");
            fontTextView2.setVisibility(0);
            RecyclerView recyclerView2 = MaaDropoffTasklistActivity.this.a().j;
            kotlin.jvm.internal.j.a((Object) recyclerView2, "binding.rvTaskList");
            recyclerView2.setVisibility(8);
            MaaDropoffTasklistActivity.c(MaaDropoffTasklistActivity.this).a(arrayList);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean z) {
        if (z) {
            MaaTaskListViewModel maaTaskListViewModel = this.f13575d;
            if (maaTaskListViewModel == null) {
                kotlin.jvm.internal.j.b("viewModel");
            }
            if (maaTaskListViewModel.getL()) {
                return;
            }
            MaaTasklistItemAdapter maaTasklistItemAdapter = this.e;
            if (maaTasklistItemAdapter == null) {
                kotlin.jvm.internal.j.b("listAdapter");
            }
            maaTasklistItemAdapter.a();
            return;
        }
        MaaTaskListViewModel maaTaskListViewModel2 = this.f13575d;
        if (maaTaskListViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        if (maaTaskListViewModel2.getL()) {
            new Handler().postDelayed(new k(), 1000L);
        }
        MaaTasklistItemAdapter maaTasklistItemAdapter2 = this.e;
        if (maaTasklistItemAdapter2 == null) {
            kotlin.jvm.internal.j.b("listAdapter");
        }
        maaTasklistItemAdapter2.b();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "run"}, k = 3, mv = {1, 1, 15})
    static final class k implements Runnable {
        k() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            MaaDropoffTasklistActivity.this.b().b();
        }
    }

    @Override // androidx.fragment.app.f, android.app.Activity
    protected void onResume() {
        super.onResume();
        MaaTaskListViewModel maaTaskListViewModel = this.f13575d;
        if (maaTaskListViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaTaskListViewModel.r();
    }
}
