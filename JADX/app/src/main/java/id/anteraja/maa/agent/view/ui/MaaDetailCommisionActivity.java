package id.anteraja.maa.agent.view.ui;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.b.a.b;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.model.MaaCommision;
import id.anteraja.maa.agent.view.adapter.MaaDetailCommisionAdapter;
import id.anteraja.maa.agent.viewmodel.MaaCommisionViewModel;
import id.anteraja.maa.common.utils.CustomFilterCommisionDialogListener;
import id.anteraja.maa.common.utils.StringUtils;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000*\u0002\n\u0019\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001f\u001a\u00020 H\u0002J\b\u0010!\u001a\u00020 H\u0002J\b\u0010\"\u001a\u00020 H\u0002J\b\u0010#\u001a\u00020 H\u0002J\u0012\u0010$\u001a\u00020 2\b\u0010%\u001a\u0004\u0018\u00010&H\u0014J\b\u0010'\u001a\u00020 H\u0014J\u0006\u0010(\u001a\u00020 J\u0010\u0010)\u001a\u00020 2\u0006\u0010*\u001a\u00020+H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0010\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001aR\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082.¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaDetailCommisionActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityMaaDetailKomisiBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityMaaDetailKomisiBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/ActivityMaaDetailKomisiBinding;)V", "dialogFilterListener", "id/anteraja/maa/agent/view/ui/MaaDetailCommisionActivity$dialogFilterListener$1", "Lid/anteraja/maa/agent/view/ui/MaaDetailCommisionActivity$dialogFilterListener$1;", "lManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "getLManager", "()Landroidx/recyclerview/widget/LinearLayoutManager;", "setLManager", "(Landroidx/recyclerview/widget/LinearLayoutManager;)V", "listAdapter", "Lid/anteraja/maa/agent/view/adapter/MaaDetailCommisionAdapter;", "getListAdapter", "()Lid/anteraja/maa/agent/view/adapter/MaaDetailCommisionAdapter;", "setListAdapter", "(Lid/anteraja/maa/agent/view/adapter/MaaDetailCommisionAdapter;)V", "scrollListener", "id/anteraja/maa/agent/view/ui/MaaDetailCommisionActivity$scrollListener$1", "Lid/anteraja/maa/agent/view/ui/MaaDetailCommisionActivity$scrollListener$1;", "skeletonRecyclerView", "Lcom/ethanhua/skeleton/SkeletonScreen;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaCommisionViewModel;", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "initSkeletonRecycleView", "initView", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "populateList", "showLoading", "isLoading", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaDetailCommisionActivity extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public id.anteraja.maa.agent.b.ak f13438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaDetailCommisionAdapter f13439b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LinearLayoutManager f13440c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MaaCommisionViewModel f13441d;
    private com.b.a.f e;
    private final i f = new i();
    private final k g = new k();

    public static final /* synthetic */ MaaCommisionViewModel b(MaaDetailCommisionActivity maaDetailCommisionActivity) {
        MaaCommisionViewModel maaCommisionViewModel = maaDetailCommisionActivity.f13441d;
        if (maaCommisionViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaCommisionViewModel;
    }

    public final id.anteraja.maa.agent.b.ak a() {
        id.anteraja.maa.agent.b.ak akVar = this.f13438a;
        if (akVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return akVar;
    }

    public final MaaDetailCommisionAdapter b() {
        MaaDetailCommisionAdapter maaDetailCommisionAdapter = this.f13439b;
        if (maaDetailCommisionAdapter == null) {
            kotlin.jvm.internal.j.b("listAdapter");
        }
        return maaDetailCommisionAdapter;
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        androidx.lifecycle.ae aeVarA = new androidx.lifecycle.ah(this).a(MaaCommisionViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(this).…ionViewModel::class.java)");
        this.f13441d = (MaaCommisionViewModel) aeVarA;
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(this, b.g.x);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte…tivity_maa_detail_komisi)");
        id.anteraja.maa.agent.b.ak akVar = (id.anteraja.maa.agent.b.ak) viewDataBindingA;
        this.f13438a = akVar;
        if (akVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        akVar.a((androidx.lifecycle.p) this);
        id.anteraja.maa.agent.b.ak akVar2 = this.f13438a;
        if (akVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        MaaCommisionViewModel maaCommisionViewModel = this.f13441d;
        if (maaCommisionViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        akVar2.a(maaCommisionViewModel);
        d();
        f();
        g();
    }

    private final void d() {
        c();
        MaaDetailCommisionActivity maaDetailCommisionActivity = this;
        this.f13440c = new LinearLayoutManager(maaDetailCommisionActivity);
        id.anteraja.maa.agent.b.ak akVar = this.f13438a;
        if (akVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        RecyclerView recyclerView = akVar.o;
        recyclerView.setLayoutManager(new LinearLayoutManager(maaDetailCommisionActivity, 1, false));
        MaaDetailCommisionAdapter maaDetailCommisionAdapter = this.f13439b;
        if (maaDetailCommisionAdapter == null) {
            kotlin.jvm.internal.j.b("listAdapter");
        }
        recyclerView.setAdapter(maaDetailCommisionAdapter);
        recyclerView.a(this.g);
        e();
    }

    private final void e() {
        id.anteraja.maa.agent.b.ak akVar = this.f13438a;
        if (akVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        b.a aVarA = com.b.a.d.a(akVar.o);
        MaaDetailCommisionAdapter maaDetailCommisionAdapter = this.f13439b;
        if (maaDetailCommisionAdapter == null) {
            kotlin.jvm.internal.j.b("listAdapter");
        }
        this.e = aVarA.a(maaDetailCommisionAdapter).a(true).c(15).b(false).b(1200).a(10).d(b.g.dP).a();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaDetailCommisionActivity.this.onBackPressed();
        }
    }

    private final void f() {
        id.anteraja.maa.agent.b.ak akVar = this.f13438a;
        if (akVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        akVar.f11241c.setOnClickListener(new a());
        id.anteraja.maa.agent.b.ak akVar2 = this.f13438a;
        if (akVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        akVar2.e.setOnClickListener(new b());
        id.anteraja.maa.agent.b.ak akVar3 = this.f13438a;
        if (akVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        akVar3.f11242d.setOnClickListener(new c());
        id.anteraja.maa.agent.b.ak akVar4 = this.f13438a;
        if (akVar4 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        akVar4.p.setProgressBackgroundColorSchemeColor(androidx.core.content.a.c(this, b.c.f11192c));
        id.anteraja.maa.agent.b.ak akVar5 = this.f13438a;
        if (akVar5 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        akVar5.p.setColorSchemeColors(-1);
        id.anteraja.maa.agent.b.ak akVar6 = this.f13438a;
        if (akVar6 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        akVar6.p.setOnRefreshListener(new d());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaDetailCommisionActivity maaDetailCommisionActivity = MaaDetailCommisionActivity.this;
            id.anteraja.maa.common.utils.m.a((Activity) maaDetailCommisionActivity, true, (CustomFilterCommisionDialogListener) maaDetailCommisionActivity.f);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaDetailCommisionActivity.b(MaaDetailCommisionActivity.this).z();
            MaaDetailCommisionActivity.b(MaaDetailCommisionActivity.this).y();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "onRefresh"}, k = 3, mv = {1, 1, 15})
    static final class d implements SwipeRefreshLayout.b {
        d() {
        }

        @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.b
        public final void a() {
            MaaDetailCommisionActivity.b(MaaDetailCommisionActivity.this).y();
            SwipeRefreshLayout swipeRefreshLayout = MaaDetailCommisionActivity.this.a().p;
            kotlin.jvm.internal.j.a((Object) swipeRefreshLayout, "binding.srlCommision");
            swipeRefreshLayout.setRefreshing(false);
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
            View viewD = MaaDetailCommisionActivity.this.a().d();
            kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
            String strA = MaaDetailCommisionActivity.b(MaaDetailCommisionActivity.this).e().a();
            if (strA == null) {
                kotlin.jvm.internal.j.a();
            }
            kotlin.jvm.internal.j.a((Object) strA, "viewModel.errorMessage.value!!");
            uiHelper.a(viewD, strA);
        }
    }

    private final void g() {
        MaaCommisionViewModel maaCommisionViewModel = this.f13441d;
        if (maaCommisionViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        MaaDetailCommisionActivity maaDetailCommisionActivity = this;
        maaCommisionViewModel.e().a(maaDetailCommisionActivity, new e());
        MaaCommisionViewModel maaCommisionViewModel2 = this.f13441d;
        if (maaCommisionViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaCommisionViewModel2.f().a(maaDetailCommisionActivity, new f());
        MaaCommisionViewModel maaCommisionViewModel3 = this.f13441d;
        if (maaCommisionViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaCommisionViewModel3.c().a(maaDetailCommisionActivity, new g());
        MaaCommisionViewModel maaCommisionViewModel4 = this.f13441d;
        if (maaCommisionViewModel4 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaCommisionViewModel4.b().a(maaDetailCommisionActivity, new h());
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
                MaaDetailCommisionActivity.this.a(true);
            } else {
                MaaDetailCommisionActivity.this.a(false);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u000120\u0010\u0002\u001a,\u0012\u0004\u0012\u00020\u0004 \u0006*\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00050\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaCommision;", "Lkotlin/collections/ArrayList;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements androidx.lifecycle.x<ArrayList<MaaCommision>> {
        g() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(ArrayList<MaaCommision> arrayList) {
            kotlin.jvm.internal.j.a((Object) arrayList, "it");
            if (!arrayList.isEmpty()) {
                MaaDetailCommisionActivity.this.b().a(MaaDetailCommisionActivity.b(MaaDetailCommisionActivity.this).u(), arrayList, MaaDetailCommisionActivity.b(MaaDetailCommisionActivity.this).getV());
            } else {
                MaaDetailCommisionActivity.this.b().a(MaaDetailCommisionActivity.b(MaaDetailCommisionActivity.this).u(), arrayList, MaaDetailCommisionActivity.b(MaaDetailCommisionActivity.this).getV());
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u000120\u0010\u0002\u001a,\u0012\u0004\u0012\u00020\u0004 \u0006*\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00050\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaCommision;", "Lkotlin/collections/ArrayList;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class h<T> implements androidx.lifecycle.x<ArrayList<MaaCommision>> {
        h() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(ArrayList<MaaCommision> arrayList) {
            kotlin.jvm.internal.j.a((Object) arrayList, "it");
            if (!arrayList.isEmpty()) {
                FontTextView fontTextView = MaaDetailCommisionActivity.this.a().s;
                kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvSearchNotFound");
                fontTextView.setVisibility(8);
                RecyclerView recyclerView = MaaDetailCommisionActivity.this.a().o;
                kotlin.jvm.internal.j.a((Object) recyclerView, "binding.rvDetailKomisi");
                recyclerView.setVisibility(0);
                MaaDetailCommisionActivity.this.b().a(arrayList);
                return;
            }
            if (kotlin.jvm.internal.j.a((Object) MaaDetailCommisionActivity.b(MaaDetailCommisionActivity.this).f().a(), (Object) false)) {
                FontTextView fontTextView2 = MaaDetailCommisionActivity.this.a().s;
                kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.tvSearchNotFound");
                fontTextView2.setVisibility(0);
                RecyclerView recyclerView2 = MaaDetailCommisionActivity.this.a().o;
                kotlin.jvm.internal.j.a((Object) recyclerView2, "binding.rvDetailKomisi");
                recyclerView2.setVisibility(8);
            }
            MaaDetailCommisionActivity.this.b().a(arrayList);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaDetailCommisionActivity$populateList$1", "Lid/anteraja/maa/agent/view/adapter/MaaDetailCommisionAdapter$ItemListener;", "onClickedListener", BuildConfig.FLAVOR, "commision", "Lid/anteraja/maa/agent/model/MaaCommision;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class j implements MaaDetailCommisionAdapter.b {
        @Override // id.anteraja.maa.agent.view.adapter.MaaDetailCommisionAdapter.b
        public void a(MaaCommision maaCommision) {
            kotlin.jvm.internal.j.c(maaCommision, "commision");
        }

        j() {
        }
    }

    public final void c() {
        this.f13439b = new MaaDetailCommisionAdapter(new j());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J8\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0016¨\u0006\r"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaDetailCommisionActivity$dialogFilterListener$1", "Lid/anteraja/maa/common/utils/CustomFilterCommisionDialogListener;", "onButtonFilterCommisionClicked", BuildConfig.FLAVOR, "startDate", "Ljava/util/Date;", "endDate", "filter", BuildConfig.FLAVOR, "pickup", BuildConfig.FLAVOR, "delivery", "dropoff", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class i implements CustomFilterCommisionDialogListener {
        i() {
        }

        @Override // id.anteraja.maa.common.utils.CustomFilterCommisionDialogListener
        public void a(Date date, Date date2, String str, boolean z, boolean z2, boolean z3) {
            kotlin.jvm.internal.j.c(date, "startDate");
            kotlin.jvm.internal.j.c(date2, "endDate");
            kotlin.jvm.internal.j.c(str, "filter");
            String strA = StringUtils.f16651a.a(date, "yyyy-MM-dd", (Locale) null);
            String strA2 = StringUtils.f16651a.a(date2, "yyyy-MM-dd", (Locale) null);
            MaaDetailCommisionActivity.b(MaaDetailCommisionActivity.this).g().b(strA);
            MaaDetailCommisionActivity.b(MaaDetailCommisionActivity.this).h().b(strA2);
            MaaDetailCommisionActivity.b(MaaDetailCommisionActivity.this).j().b(Boolean.valueOf(z3));
            MaaDetailCommisionActivity.b(MaaDetailCommisionActivity.this).k().b(Boolean.valueOf(z));
            MaaDetailCommisionActivity.b(MaaDetailCommisionActivity.this).l().b(Boolean.valueOf(z2));
            MaaDetailCommisionActivity.b(MaaDetailCommisionActivity.this).i().b("Filter Date: " + str);
            MaaDetailCommisionActivity.b(MaaDetailCommisionActivity.this).y();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaDetailCommisionActivity$scrollListener$1", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "onScrollStateChanged", BuildConfig.FLAVOR, "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "newState", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class k extends RecyclerView.n {
        k() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.n
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            kotlin.jvm.internal.j.c(recyclerView, "recyclerView");
            super.onScrollStateChanged(recyclerView, newState);
            if (recyclerView.canScrollVertically(1) || MaaDetailCommisionActivity.b(MaaDetailCommisionActivity.this).t()) {
                return;
            }
            MaaDetailCommisionActivity.b(MaaDetailCommisionActivity.this).v();
        }
    }

    @Override // androidx.fragment.app.f, android.app.Activity
    protected void onResume() {
        super.onResume();
        MaaCommisionViewModel maaCommisionViewModel = this.f13441d;
        if (maaCommisionViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaCommisionViewModel.z();
        MaaCommisionViewModel maaCommisionViewModel2 = this.f13441d;
        if (maaCommisionViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaCommisionViewModel2.y();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean z) {
        if (z) {
            MaaCommisionViewModel maaCommisionViewModel = this.f13441d;
            if (maaCommisionViewModel == null) {
                kotlin.jvm.internal.j.b("viewModel");
            }
            if (maaCommisionViewModel.getU()) {
                return;
            }
            MaaDetailCommisionAdapter maaDetailCommisionAdapter = this.f13439b;
            if (maaDetailCommisionAdapter == null) {
                kotlin.jvm.internal.j.b("listAdapter");
            }
            maaDetailCommisionAdapter.a();
            return;
        }
        MaaDetailCommisionAdapter maaDetailCommisionAdapter2 = this.f13439b;
        if (maaDetailCommisionAdapter2 == null) {
            kotlin.jvm.internal.j.b("listAdapter");
        }
        maaDetailCommisionAdapter2.b();
        MaaCommisionViewModel maaCommisionViewModel2 = this.f13441d;
        if (maaCommisionViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        if (maaCommisionViewModel2.getU()) {
            new Handler().postDelayed(new l(), 1000L);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "run"}, k = 3, mv = {1, 1, 15})
    static final class l implements Runnable {
        l() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.b.a.f fVar = MaaDetailCommisionActivity.this.e;
            if (fVar != null) {
                fVar.b();
            }
        }
    }
}
