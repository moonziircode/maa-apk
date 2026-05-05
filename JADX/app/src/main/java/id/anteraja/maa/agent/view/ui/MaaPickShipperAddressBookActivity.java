package id.anteraja.maa.agent.view.ui;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.b.a.b;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.cb;
import id.anteraja.maa.agent.model.MaaAddress;
import id.anteraja.maa.agent.view.adapter.MaaPickAddressBookAdapter;
import id.anteraja.maa.agent.viewmodel.MaaAddressBookViewModel;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.NotImplementedError;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000*\u0002\n\u0019\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010#\u001a\u00020$H\u0002J\b\u0010%\u001a\u00020$H\u0002J\u0006\u0010&\u001a\u00020$J\b\u0010'\u001a\u00020$H\u0002J\u0012\u0010(\u001a\u00020$2\b\u0010)\u001a\u0004\u0018\u00010*H\u0014J\u0010\u0010+\u001a\u00020$2\u0006\u0010,\u001a\u00020-H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0010\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001aR\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001d\u001a\u00020\u001eX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006."}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaPickShipperAddressBookActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "addressAdapter", "Lid/anteraja/maa/agent/view/adapter/MaaPickAddressBookAdapter;", "getAddressAdapter", "()Lid/anteraja/maa/agent/view/adapter/MaaPickAddressBookAdapter;", "setAddressAdapter", "(Lid/anteraja/maa/agent/view/adapter/MaaPickAddressBookAdapter;)V", "addressListener", "id/anteraja/maa/agent/view/ui/MaaPickShipperAddressBookActivity$addressListener$1", "Lid/anteraja/maa/agent/view/ui/MaaPickShipperAddressBookActivity$addressListener$1;", "binding", "Lid/anteraja/maa/agent/databinding/ActivityMaaPickAddressBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityMaaPickAddressBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/ActivityMaaPickAddressBinding;)V", "lManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "getLManager", "()Landroidx/recyclerview/widget/LinearLayoutManager;", "setLManager", "(Landroidx/recyclerview/widget/LinearLayoutManager;)V", "scrollListener", "id/anteraja/maa/agent/view/ui/MaaPickShipperAddressBookActivity$scrollListener$1", "Lid/anteraja/maa/agent/view/ui/MaaPickShipperAddressBookActivity$scrollListener$1;", "skeletonRecyclerView", "Lcom/ethanhua/skeleton/SkeletonScreen;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaAddressBookViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/MaaAddressBookViewModel;", "setViewModel", "(Lid/anteraja/maa/agent/viewmodel/MaaAddressBookViewModel;)V", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "initSkeletonRecyclerView", "initView", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "showLoading", "isLoading", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaPickShipperAddressBookActivity extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public cb f13690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaPickAddressBookAdapter f13691b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public MaaAddressBookViewModel f13692c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public LinearLayoutManager f13693d;
    private com.b.a.f e;
    private final a f = new a();
    private final i g = new i();

    public final cb a() {
        cb cbVar = this.f13690a;
        if (cbVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return cbVar;
    }

    public final MaaPickAddressBookAdapter b() {
        MaaPickAddressBookAdapter maaPickAddressBookAdapter = this.f13691b;
        if (maaPickAddressBookAdapter == null) {
            kotlin.jvm.internal.j.b("addressAdapter");
        }
        return maaPickAddressBookAdapter;
    }

    public final MaaAddressBookViewModel c() {
        MaaAddressBookViewModel maaAddressBookViewModel = this.f13692c;
        if (maaAddressBookViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaAddressBookViewModel;
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        androidx.lifecycle.ae aeVarA = new androidx.lifecycle.ah(this).a(MaaAddressBookViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(this).…ookViewModel::class.java)");
        this.f13692c = (MaaAddressBookViewModel) aeVarA;
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(this, b.g.U);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte…ctivity_maa_pick_address)");
        cb cbVar = (cb) viewDataBindingA;
        this.f13690a = cbVar;
        if (cbVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        cbVar.a((androidx.lifecycle.p) this);
        cb cbVar2 = this.f13690a;
        if (cbVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        MaaAddressBookViewModel maaAddressBookViewModel = this.f13692c;
        if (maaAddressBookViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        cbVar2.a(maaAddressBookViewModel);
        e();
        g();
        f();
    }

    private final void e() {
        UiHelper.f16652a.a((Activity) this);
        MaaAddressBookViewModel maaAddressBookViewModel = this.f13692c;
        if (maaAddressBookViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        String stringExtra = getIntent().getStringExtra("labelTitle");
        kotlin.jvm.internal.j.a((Object) stringExtra, "intent.getStringExtra(\"labelTitle\")");
        maaAddressBookViewModel.a(stringExtra);
        this.f13691b = new MaaPickAddressBookAdapter(this.f);
        this.f13693d = new LinearLayoutManager(this, 1, false);
        cb cbVar = this.f13690a;
        if (cbVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        RecyclerView recyclerView = cbVar.j;
        LinearLayoutManager linearLayoutManager = this.f13693d;
        if (linearLayoutManager == null) {
            kotlin.jvm.internal.j.b("lManager");
        }
        recyclerView.setLayoutManager(linearLayoutManager);
        MaaPickAddressBookAdapter maaPickAddressBookAdapter = this.f13691b;
        if (maaPickAddressBookAdapter == null) {
            kotlin.jvm.internal.j.b("addressAdapter");
        }
        recyclerView.setAdapter(maaPickAddressBookAdapter);
        recyclerView.a(this.g);
        MaaAddressBookViewModel maaAddressBookViewModel2 = this.f13692c;
        if (maaAddressBookViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaAddressBookViewModel2.c("SHIPPER");
        MaaAddressBookViewModel maaAddressBookViewModel3 = this.f13692c;
        if (maaAddressBookViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaAddressBookViewModel3.x();
        d();
    }

    public final void d() {
        cb cbVar = this.f13690a;
        if (cbVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        b.a aVarA = com.b.a.d.a(cbVar.j);
        MaaPickAddressBookAdapter maaPickAddressBookAdapter = this.f13691b;
        if (maaPickAddressBookAdapter == null) {
            kotlin.jvm.internal.j.b("addressAdapter");
        }
        this.e = aVarA.a(maaPickAddressBookAdapter).a(true).b(false).b(1200).a(10).d(b.g.dQ).a();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaPickShipperAddressBookActivity.this.onBackPressed();
            UiHelper.f16652a.a((Activity) MaaPickShipperAddressBookActivity.this);
        }
    }

    private final void f() {
        cb cbVar = this.f13690a;
        if (cbVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        cbVar.f11295c.setOnClickListener(new b());
        cb cbVar2 = this.f13690a;
        if (cbVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        cbVar2.k.setProgressBackgroundColorSchemeColor(androidx.core.content.a.c(this, b.c.f11192c));
        cb cbVar3 = this.f13690a;
        if (cbVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        cbVar3.k.setColorSchemeColors(-1);
        cb cbVar4 = this.f13690a;
        if (cbVar4 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        cbVar4.k.setOnRefreshListener(new c());
        cb cbVar5 = this.f13690a;
        if (cbVar5 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        cbVar5.g.setOnQueryTextListener(new d());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "onRefresh"}, k = 3, mv = {1, 1, 15})
    static final class c implements SwipeRefreshLayout.b {
        c() {
        }

        @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.b
        public final void a() {
            MaaPickShipperAddressBookActivity.this.c().x();
            SwipeRefreshLayout swipeRefreshLayout = MaaPickShipperAddressBookActivity.this.a().k;
            kotlin.jvm.internal.j.a((Object) swipeRefreshLayout, "binding.srlHistory");
            swipeRefreshLayout.setRefreshing(false);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\b"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaPickShipperAddressBookActivity$bindViewEvent$3", "Landroidx/appcompat/widget/SearchView$OnQueryTextListener;", "onQueryTextChange", BuildConfig.FLAVOR, "newText", BuildConfig.FLAVOR, "onQueryTextSubmit", "query", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class d implements SearchView.b {
        d() {
        }

        @Override // androidx.appcompat.widget.SearchView.b
        public boolean a(String str) {
            UiHelper.f16652a.a((Activity) MaaPickShipperAddressBookActivity.this);
            SearchView searchView = MaaPickShipperAddressBookActivity.this.a().g;
            kotlin.jvm.internal.j.a((Object) searchView, "binding.etSearch");
            CharSequence query = searchView.getQuery();
            if (!(query == null || query.length() == 0)) {
                MaaPickShipperAddressBookActivity.this.c().i().b(str);
                MaaPickShipperAddressBookActivity.this.c().y();
            } else {
                UiHelper uiHelper = UiHelper.f16652a;
                View viewD = MaaPickShipperAddressBookActivity.this.a().d();
                kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
                uiHelper.a(viewD, "Input masih kosong");
            }
            return true;
        }

        @Override // androidx.appcompat.widget.SearchView.b
        public boolean b(String str) {
            if (str == null || str.length() != 0) {
                return false;
            }
            MaaPickShipperAddressBookActivity.this.c().D();
            MaaPickShipperAddressBookActivity.this.a().g.clearFocus();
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
            View viewD = MaaPickShipperAddressBookActivity.this.a().d();
            kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
            String strA = MaaPickShipperAddressBookActivity.this.c().k().a();
            if (strA == null) {
                kotlin.jvm.internal.j.a();
            }
            kotlin.jvm.internal.j.a((Object) strA, "viewModel.errorMessage.value!!");
            uiHelper.a(viewD, strA);
        }
    }

    private final void g() {
        MaaAddressBookViewModel maaAddressBookViewModel = this.f13692c;
        if (maaAddressBookViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        MaaPickShipperAddressBookActivity maaPickShipperAddressBookActivity = this;
        maaAddressBookViewModel.k().a(maaPickShipperAddressBookActivity, new e());
        MaaAddressBookViewModel maaAddressBookViewModel2 = this.f13692c;
        if (maaAddressBookViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaAddressBookViewModel2.l().a(maaPickShipperAddressBookActivity, new f());
        MaaAddressBookViewModel maaAddressBookViewModel3 = this.f13692c;
        if (maaAddressBookViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaAddressBookViewModel3.c().a(maaPickShipperAddressBookActivity, new g());
        MaaAddressBookViewModel maaAddressBookViewModel4 = this.f13692c;
        if (maaAddressBookViewModel4 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaAddressBookViewModel4.b().a(maaPickShipperAddressBookActivity, new h());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements androidx.lifecycle.x<Boolean> {
        f() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                MaaPickShipperAddressBookActivity.this.a(true);
            } else {
                MaaPickShipperAddressBookActivity.this.a(false);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u000120\u0010\u0002\u001a,\u0012\u0004\u0012\u00020\u0004 \u0006*\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00050\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaAddress;", "Lkotlin/collections/ArrayList;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements androidx.lifecycle.x<ArrayList<MaaAddress>> {
        g() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(ArrayList<MaaAddress> arrayList) {
            kotlin.jvm.internal.j.a((Object) arrayList, "it");
            if (!arrayList.isEmpty()) {
                FontTextView fontTextView = MaaPickShipperAddressBookActivity.this.a().m;
                kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvSearchNotFound");
                fontTextView.setVisibility(8);
                RecyclerView recyclerView = MaaPickShipperAddressBookActivity.this.a().j;
                kotlin.jvm.internal.j.a((Object) recyclerView, "binding.rvDropoffOrder");
                recyclerView.setVisibility(0);
                MaaPickShipperAddressBookActivity.this.b().a(MaaPickShipperAddressBookActivity.this.c().u(), arrayList, MaaPickShipperAddressBookActivity.this.c().getV());
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u000120\u0010\u0002\u001a,\u0012\u0004\u0012\u00020\u0004 \u0006*\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00050\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaAddress;", "Lkotlin/collections/ArrayList;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class h<T> implements androidx.lifecycle.x<ArrayList<MaaAddress>> {
        h() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(ArrayList<MaaAddress> arrayList) {
            kotlin.jvm.internal.j.a((Object) arrayList, "it");
            if (!arrayList.isEmpty()) {
                FontTextView fontTextView = MaaPickShipperAddressBookActivity.this.a().m;
                kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvSearchNotFound");
                fontTextView.setVisibility(8);
                RecyclerView recyclerView = MaaPickShipperAddressBookActivity.this.a().j;
                kotlin.jvm.internal.j.a((Object) recyclerView, "binding.rvDropoffOrder");
                recyclerView.setVisibility(0);
                MaaPickShipperAddressBookActivity.this.b().a(arrayList);
                return;
            }
            FontTextView fontTextView2 = MaaPickShipperAddressBookActivity.this.a().m;
            kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.tvSearchNotFound");
            fontTextView2.setVisibility(0);
            RecyclerView recyclerView2 = MaaPickShipperAddressBookActivity.this.a().j;
            kotlin.jvm.internal.j.a((Object) recyclerView2, "binding.rvDropoffOrder");
            recyclerView2.setVisibility(8);
            MaaPickShipperAddressBookActivity.this.b().a(arrayList);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¨\u0006\t"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaPickShipperAddressBookActivity$addressListener$1", "Lid/anteraja/maa/agent/view/adapter/MaaPickAddressBookAdapter$AddressListener;", "onClickedListener", BuildConfig.FLAVOR, "address", "Lid/anteraja/maa/agent/model/MaaAddress;", "onDeleteListener", "paket", "onEditListener", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class a implements MaaPickAddressBookAdapter.a {
        a() {
        }

        @Override // id.anteraja.maa.agent.view.adapter.MaaPickAddressBookAdapter.a
        public void a(MaaAddress maaAddress) {
            kotlin.jvm.internal.j.c(maaAddress, "address");
            MaaPickShipperAddressBookActivity.this.getIntent().putExtra("selectedAddress", maaAddress);
            MaaPickShipperAddressBookActivity maaPickShipperAddressBookActivity = MaaPickShipperAddressBookActivity.this;
            maaPickShipperAddressBookActivity.setResult(-1, maaPickShipperAddressBookActivity.getIntent());
            MaaPickShipperAddressBookActivity.this.finish();
        }

        @Override // id.anteraja.maa.agent.view.adapter.MaaPickAddressBookAdapter.a
        public void b(MaaAddress maaAddress) {
            kotlin.jvm.internal.j.c(maaAddress, "paket");
            throw new NotImplementedError("An operation is not implemented: Not yet implemented");
        }

        @Override // id.anteraja.maa.agent.view.adapter.MaaPickAddressBookAdapter.a
        public void c(MaaAddress maaAddress) {
            kotlin.jvm.internal.j.c(maaAddress, "paket");
            throw new NotImplementedError("An operation is not implemented: Not yet implemented");
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaPickShipperAddressBookActivity$scrollListener$1", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "onScrollStateChanged", BuildConfig.FLAVOR, "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "newState", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class i extends RecyclerView.n {
        i() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.n
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            kotlin.jvm.internal.j.c(recyclerView, "recyclerView");
            super.onScrollStateChanged(recyclerView, newState);
            if (recyclerView.canScrollVertically(1) || MaaPickShipperAddressBookActivity.this.c().t()) {
                return;
            }
            MaaPickShipperAddressBookActivity.this.c().G();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean z) {
        if (z) {
            MaaPickAddressBookAdapter maaPickAddressBookAdapter = this.f13691b;
            if (maaPickAddressBookAdapter == null) {
                kotlin.jvm.internal.j.b("addressAdapter");
            }
            maaPickAddressBookAdapter.a();
            return;
        }
        MaaPickAddressBookAdapter maaPickAddressBookAdapter2 = this.f13691b;
        if (maaPickAddressBookAdapter2 == null) {
            kotlin.jvm.internal.j.b("addressAdapter");
        }
        maaPickAddressBookAdapter2.b();
        new Handler().postDelayed(new j(), 1000L);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "run"}, k = 3, mv = {1, 1, 15})
    static final class j implements Runnable {
        j() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.b.a.f fVar = MaaPickShipperAddressBookActivity.this.e;
            if (fVar != null) {
                fVar.b();
            }
            MaaPickShipperAddressBookActivity.this.e = (com.b.a.f) null;
        }
    }
}
