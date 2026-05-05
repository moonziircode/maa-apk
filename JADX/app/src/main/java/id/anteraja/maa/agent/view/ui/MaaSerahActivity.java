package id.anteraja.maa.agent.view.ui;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.b.a.b;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.dl;
import id.anteraja.maa.agent.model.MaaTask;
import id.anteraja.maa.agent.view.adapter.MaaSerahAdapter;
import id.anteraja.maa.agent.viewmodel.MaaSerahViewModel;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000*\u0002\u0010\u0013\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010'\u001a\u00020(H\u0002J\b\u0010)\u001a\u00020(H\u0002J\u0006\u0010*\u001a\u00020(J\b\u0010+\u001a\u00020(H\u0002J\b\u0010,\u001a\u00020(H\u0002J\u0012\u0010-\u001a\u00020(2\b\u0010.\u001a\u0004\u0018\u00010/H\u0014J\b\u00100\u001a\u00020(H\u0014J\u0010\u00101\u001a\u00020(2\u0006\u00102\u001a\u000203H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0010\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0011R\u0010\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u001cX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010!\u001a\u00020\"X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u00064"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaSerahActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityMaaSerahBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityMaaSerahBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/ActivityMaaSerahBinding;)V", "lManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "getLManager", "()Landroidx/recyclerview/widget/LinearLayoutManager;", "setLManager", "(Landroidx/recyclerview/widget/LinearLayoutManager;)V", "listener", "id/anteraja/maa/agent/view/ui/MaaSerahActivity$listener$1", "Lid/anteraja/maa/agent/view/ui/MaaSerahActivity$listener$1;", "scrollListener", "id/anteraja/maa/agent/view/ui/MaaSerahActivity$scrollListener$1", "Lid/anteraja/maa/agent/view/ui/MaaSerahActivity$scrollListener$1;", "serahAdapter", "Lid/anteraja/maa/agent/view/adapter/MaaSerahAdapter;", "getSerahAdapter", "()Lid/anteraja/maa/agent/view/adapter/MaaSerahAdapter;", "setSerahAdapter", "(Lid/anteraja/maa/agent/view/adapter/MaaSerahAdapter;)V", "skeletonRecyclerView", "Lcom/ethanhua/skeleton/SkeletonScreen;", "getSkeletonRecyclerView", "()Lcom/ethanhua/skeleton/SkeletonScreen;", "setSkeletonRecyclerView", "(Lcom/ethanhua/skeleton/SkeletonScreen;)V", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaSerahViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/MaaSerahViewModel;", "setViewModel", "(Lid/anteraja/maa/agent/viewmodel/MaaSerahViewModel;)V", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "clearFocusSearch", "initSkeletonRecyclerView", "initView", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "showLoading", "isLoading", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaSerahActivity extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public dl f13902a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaSerahAdapter f13903b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public MaaSerahViewModel f13904c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public LinearLayoutManager f13905d;
    public com.b.a.f e;
    private final i f = new i();
    private final j g = new j();

    public final dl a() {
        dl dlVar = this.f13902a;
        if (dlVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return dlVar;
    }

    public final MaaSerahAdapter b() {
        MaaSerahAdapter maaSerahAdapter = this.f13903b;
        if (maaSerahAdapter == null) {
            kotlin.jvm.internal.j.b("serahAdapter");
        }
        return maaSerahAdapter;
    }

    public final MaaSerahViewModel c() {
        MaaSerahViewModel maaSerahViewModel = this.f13904c;
        if (maaSerahViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaSerahViewModel;
    }

    public final com.b.a.f d() {
        com.b.a.f fVar = this.e;
        if (fVar == null) {
            kotlin.jvm.internal.j.b("skeletonRecyclerView");
        }
        return fVar;
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        androidx.lifecycle.ae aeVarA = new androidx.lifecycle.ah(this).a(MaaSerahViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(this).…rahViewModel::class.java)");
        this.f13904c = (MaaSerahViewModel) aeVarA;
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(this, b.g.am);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte…ayout.activity_maa_serah)");
        dl dlVar = (dl) viewDataBindingA;
        this.f13902a = dlVar;
        if (dlVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        dlVar.a((androidx.lifecycle.p) this);
        dl dlVar2 = this.f13902a;
        if (dlVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        MaaSerahViewModel maaSerahViewModel = this.f13904c;
        if (maaSerahViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        dlVar2.a(maaSerahViewModel);
        e();
        f();
        h();
        i();
    }

    private final void f() {
        this.f13903b = new MaaSerahAdapter(this.f);
        this.f13905d = new LinearLayoutManager(this, 1, false);
        g();
    }

    public final void e() {
        dl dlVar = this.f13902a;
        if (dlVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        dlVar.g.a();
        dl dlVar2 = this.f13902a;
        if (dlVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        dlVar2.g.setIconifiedByDefault(false);
        dl dlVar3 = this.f13902a;
        if (dlVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        if (dlVar3.g.isFocused()) {
            return;
        }
        dl dlVar4 = this.f13902a;
        if (dlVar4 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        dlVar4.g.clearFocus();
    }

    private final void g() {
        dl dlVar = this.f13902a;
        if (dlVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        b.a aVarA = com.b.a.d.a(dlVar.i);
        MaaSerahAdapter maaSerahAdapter = this.f13903b;
        if (maaSerahAdapter == null) {
            kotlin.jvm.internal.j.b("serahAdapter");
        }
        com.b.a.b bVarA = aVarA.a(maaSerahAdapter).a(true).c(15).b(false).b(1200).a(5).d(b.g.dQ).a();
        kotlin.jvm.internal.j.a((Object) bVarA, "Skeleton.bind(binding.rv…item)\n            .show()");
        this.e = bVarA;
    }

    private final void h() {
        dl dlVar = this.f13902a;
        if (dlVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        RecyclerView recyclerView = dlVar.i;
        LinearLayoutManager linearLayoutManager = this.f13905d;
        if (linearLayoutManager == null) {
            kotlin.jvm.internal.j.b("lManager");
        }
        recyclerView.setLayoutManager(linearLayoutManager);
        MaaSerahAdapter maaSerahAdapter = this.f13903b;
        if (maaSerahAdapter == null) {
            kotlin.jvm.internal.j.b("serahAdapter");
        }
        recyclerView.setAdapter(maaSerahAdapter);
        recyclerView.a(this.g);
        dl dlVar2 = this.f13902a;
        if (dlVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        dlVar2.j.setProgressBackgroundColorSchemeColor(androidx.core.content.a.c(this, b.c.f11192c));
        dl dlVar3 = this.f13902a;
        if (dlVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        dlVar3.j.setColorSchemeColors(-1);
        dl dlVar4 = this.f13902a;
        if (dlVar4 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        dlVar4.j.setOnRefreshListener(new a());
        dl dlVar5 = this.f13902a;
        if (dlVar5 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        dlVar5.f11341c.setOnClickListener(new b());
        dl dlVar6 = this.f13902a;
        if (dlVar6 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        dlVar6.h.setOnClickListener(new c());
        dl dlVar7 = this.f13902a;
        if (dlVar7 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        dlVar7.g.setOnQueryTextListener(new d());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "onRefresh"}, k = 3, mv = {1, 1, 15})
    static final class a implements SwipeRefreshLayout.b {
        a() {
        }

        @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.b
        public final void a() {
            MaaSerahActivity.this.c().m();
            SwipeRefreshLayout swipeRefreshLayout = MaaSerahActivity.this.a().j;
            kotlin.jvm.internal.j.a((Object) swipeRefreshLayout, "binding.srlSerah");
            swipeRefreshLayout.setRefreshing(false);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            UiHelper.f16652a.a((Activity) MaaSerahActivity.this);
            MaaSerahActivity.this.onBackPressed();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaSerahActivity.this.c().m();
            MaaSerahActivity.this.a().g.a((CharSequence) BuildConfig.FLAVOR, false);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\b"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaSerahActivity$bindViewEvent$5", "Landroidx/appcompat/widget/SearchView$OnQueryTextListener;", "onQueryTextChange", BuildConfig.FLAVOR, "newText", BuildConfig.FLAVOR, "onQueryTextSubmit", "query", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class d implements SearchView.b {
        d() {
        }

        @Override // androidx.appcompat.widget.SearchView.b
        public boolean a(String str) {
            androidx.lifecycle.w<String> wVarH = MaaSerahActivity.this.c().h();
            SearchView searchView = MaaSerahActivity.this.a().g;
            kotlin.jvm.internal.j.a((Object) searchView, "binding.etSearch");
            wVarH.b(searchView.getQuery().toString());
            String strA = MaaSerahActivity.this.c().h().a();
            if (strA == null) {
                kotlin.jvm.internal.j.a();
            }
            kotlin.jvm.internal.j.a((Object) strA, "viewModel.etSearch.value!!");
            if (!kotlin.text.n.a((CharSequence) strA)) {
                MaaSerahActivity.this.c().q();
            } else {
                UiHelper uiHelper = UiHelper.f16652a;
                ConstraintLayout constraintLayout = MaaSerahActivity.this.a().k;
                kotlin.jvm.internal.j.a((Object) constraintLayout, "binding.toolbar");
                uiHelper.a(constraintLayout, "Input masih kosong");
            }
            MaaSerahActivity.this.a().g.clearFocus();
            UiHelper.f16652a.a((Activity) MaaSerahActivity.this);
            return true;
        }

        @Override // androidx.appcompat.widget.SearchView.b
        public boolean b(String str) {
            if (str == null || str.length() != 0) {
                return false;
            }
            MaaSerahActivity.this.c().p();
            MaaSerahActivity.this.c().o();
            MaaSerahActivity.this.c().n();
            MaaSerahActivity.this.a().g.clearFocus();
            return false;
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
            View viewD = MaaSerahActivity.this.a().d();
            kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
            String strA = MaaSerahActivity.this.c().f().a();
            if (strA == null) {
                kotlin.jvm.internal.j.a();
            }
            kotlin.jvm.internal.j.a((Object) strA, "viewModel.errorMessage.value!!");
            uiHelper.a(viewD, strA);
        }
    }

    private final void i() {
        MaaSerahViewModel maaSerahViewModel = this.f13904c;
        if (maaSerahViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        MaaSerahActivity maaSerahActivity = this;
        maaSerahViewModel.f().a(maaSerahActivity, new e());
        MaaSerahViewModel maaSerahViewModel2 = this.f13904c;
        if (maaSerahViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaSerahViewModel2.g().a(maaSerahActivity, new f());
        MaaSerahViewModel maaSerahViewModel3 = this.f13904c;
        if (maaSerahViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaSerahViewModel3.c().a(maaSerahActivity, new g());
        MaaSerahViewModel maaSerahViewModel4 = this.f13904c;
        if (maaSerahViewModel4 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaSerahViewModel4.b().a(maaSerahActivity, new h());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements androidx.lifecycle.x<Boolean> {
        f() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            if (kotlin.jvm.internal.j.a((Object) bool, (Object) true)) {
                MaaSerahActivity.this.a(true);
            } else {
                MaaSerahActivity.this.a(false);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u000120\u0010\u0002\u001a,\u0012\u0004\u0012\u00020\u0004 \u0006*\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00050\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaTask;", "Lkotlin/collections/ArrayList;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements androidx.lifecycle.x<ArrayList<MaaTask>> {
        g() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(ArrayList<MaaTask> arrayList) {
            ArrayList<MaaTask> arrayList2 = arrayList;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                return;
            }
            MaaSerahActivity.this.b().a(MaaSerahActivity.this.c().l(), arrayList, MaaSerahActivity.this.c().getO());
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u000120\u0010\u0002\u001a,\u0012\u0004\u0012\u00020\u0004 \u0006*\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00050\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaTask;", "Lkotlin/collections/ArrayList;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class h<T> implements androidx.lifecycle.x<ArrayList<MaaTask>> {
        h() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(ArrayList<MaaTask> arrayList) {
            ArrayList<MaaTask> arrayList2 = arrayList;
            if (!(arrayList2 == null || arrayList2.isEmpty())) {
                FontTextView fontTextView = MaaSerahActivity.this.a().l;
                kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvSearchNotFound");
                fontTextView.setVisibility(8);
                RecyclerView recyclerView = MaaSerahActivity.this.a().i;
                kotlin.jvm.internal.j.a((Object) recyclerView, "binding.rvSerah");
                recyclerView.setVisibility(0);
                MaaSerahActivity.this.b().a(arrayList);
                return;
            }
            FontTextView fontTextView2 = MaaSerahActivity.this.a().l;
            kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.tvSearchNotFound");
            fontTextView2.setVisibility(0);
            RecyclerView recyclerView2 = MaaSerahActivity.this.a().i;
            kotlin.jvm.internal.j.a((Object) recyclerView2, "binding.rvSerah");
            recyclerView2.setVisibility(8);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaSerahActivity$listener$1", "Lid/anteraja/maa/agent/view/adapter/MaaSerahAdapter$SerahListener;", "onClickedListener", BuildConfig.FLAVOR, "serah", "Lid/anteraja/maa/agent/model/MaaTask;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class i implements MaaSerahAdapter.c {
        i() {
        }

        @Override // id.anteraja.maa.agent.view.adapter.MaaSerahAdapter.c
        public void a(MaaTask maaTask) {
            kotlin.jvm.internal.j.c(maaTask, "serah");
            Intent intentB = id.anteraja.maa.common.utils.w.b(MaaSerahActivity.this, MaaSerahInfoActivity.class);
            intentB.putExtra("serah", maaTask);
            MaaSerahActivity.this.startActivity(intentB);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaSerahActivity$scrollListener$1", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "onScrollStateChanged", BuildConfig.FLAVOR, "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "newState", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class j extends RecyclerView.n {
        j() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.n
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            kotlin.jvm.internal.j.c(recyclerView, "recyclerView");
            super.onScrollStateChanged(recyclerView, newState);
            if (recyclerView.canScrollVertically(1) || MaaSerahActivity.this.c().j()) {
                return;
            }
            MaaSerahActivity.this.c().n();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean z) {
        try {
            if (z) {
                MaaSerahViewModel maaSerahViewModel = this.f13904c;
                if (maaSerahViewModel == null) {
                    kotlin.jvm.internal.j.b("viewModel");
                }
                if (maaSerahViewModel.getL()) {
                    return;
                }
                MaaSerahAdapter maaSerahAdapter = this.f13903b;
                if (maaSerahAdapter == null) {
                    kotlin.jvm.internal.j.b("serahAdapter");
                }
                maaSerahAdapter.a();
                return;
            }
            MaaSerahViewModel maaSerahViewModel2 = this.f13904c;
            if (maaSerahViewModel2 == null) {
                kotlin.jvm.internal.j.b("viewModel");
            }
            if (maaSerahViewModel2.getL()) {
                new Handler().postDelayed(new k(), 1000L);
            }
            MaaSerahAdapter maaSerahAdapter2 = this.f13903b;
            if (maaSerahAdapter2 == null) {
                kotlin.jvm.internal.j.b("serahAdapter");
            }
            maaSerahAdapter2.b();
        } catch (Exception e2) {
            Log.d("BULANSERAHEXC", ":");
            e2.printStackTrace();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "run"}, k = 3, mv = {1, 1, 15})
    static final class k implements Runnable {
        k() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            MaaSerahActivity.this.d().b();
        }
    }

    @Override // androidx.fragment.app.f, android.app.Activity
    protected void onResume() {
        super.onResume();
        MaaSerahViewModel maaSerahViewModel = this.f13904c;
        if (maaSerahViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaSerahViewModel.m();
        e();
    }
}
