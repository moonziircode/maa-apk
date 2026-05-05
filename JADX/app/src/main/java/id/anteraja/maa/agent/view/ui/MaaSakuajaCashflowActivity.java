package id.anteraja.maa.agent.view.ui;

import android.content.Intent;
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
import id.anteraja.maa.agent.b.di;
import id.anteraja.maa.agent.model.response.MaaCashflowDetails;
import id.anteraja.maa.agent.view.adapter.MaaSakuajaCashflowAdapter;
import id.anteraja.maa.agent.viewmodel.MaaSakuajaCashflowViewModel;
import id.anteraja.maa.common.utils.CustomFilterCommisionDialogListener;
import id.anteraja.maa.common.utils.StringUtils;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000*\u0002\n\u0019\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001f\u001a\u00020 H\u0002J\b\u0010!\u001a\u00020 H\u0002J\b\u0010\"\u001a\u00020 H\u0002J\b\u0010#\u001a\u00020 H\u0002J\u0012\u0010$\u001a\u00020 2\b\u0010%\u001a\u0004\u0018\u00010&H\u0014J\b\u0010'\u001a\u00020 H\u0014J\u0006\u0010(\u001a\u00020 J\u0006\u0010)\u001a\u00020 J\u0010\u0010*\u001a\u00020 2\u0006\u0010+\u001a\u00020,H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0010\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001aR\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082.¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaSakuajaCashflowActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityMaaSakuajaCashflowBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityMaaSakuajaCashflowBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/ActivityMaaSakuajaCashflowBinding;)V", "dialogFilterListener", "id/anteraja/maa/agent/view/ui/MaaSakuajaCashflowActivity$dialogFilterListener$1", "Lid/anteraja/maa/agent/view/ui/MaaSakuajaCashflowActivity$dialogFilterListener$1;", "lManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "getLManager", "()Landroidx/recyclerview/widget/LinearLayoutManager;", "setLManager", "(Landroidx/recyclerview/widget/LinearLayoutManager;)V", "listAdapter", "Lid/anteraja/maa/agent/view/adapter/MaaSakuajaCashflowAdapter;", "getListAdapter", "()Lid/anteraja/maa/agent/view/adapter/MaaSakuajaCashflowAdapter;", "setListAdapter", "(Lid/anteraja/maa/agent/view/adapter/MaaSakuajaCashflowAdapter;)V", "scrollListener", "id/anteraja/maa/agent/view/ui/MaaSakuajaCashflowActivity$scrollListener$1", "Lid/anteraja/maa/agent/view/ui/MaaSakuajaCashflowActivity$scrollListener$1;", "skeletonRecyclerView", "Lcom/ethanhua/skeleton/SkeletonScreen;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaSakuajaCashflowViewModel;", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "initSkeletonRecycleView", "initView", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "populateList", "pullDownRefresh", "showLoading", "isLoading", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaSakuajaCashflowActivity extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public di f13886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaSakuajaCashflowAdapter f13887b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LinearLayoutManager f13888c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MaaSakuajaCashflowViewModel f13889d;
    private com.b.a.f e;
    private final h f = new h();
    private final k g = new k();

    public static final /* synthetic */ MaaSakuajaCashflowViewModel a(MaaSakuajaCashflowActivity maaSakuajaCashflowActivity) {
        MaaSakuajaCashflowViewModel maaSakuajaCashflowViewModel = maaSakuajaCashflowActivity.f13889d;
        if (maaSakuajaCashflowViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaSakuajaCashflowViewModel;
    }

    public final di a() {
        di diVar = this.f13886a;
        if (diVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return diVar;
    }

    public final MaaSakuajaCashflowAdapter b() {
        MaaSakuajaCashflowAdapter maaSakuajaCashflowAdapter = this.f13887b;
        if (maaSakuajaCashflowAdapter == null) {
            kotlin.jvm.internal.j.b("listAdapter");
        }
        return maaSakuajaCashflowAdapter;
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        androidx.lifecycle.ae aeVarA = new androidx.lifecycle.ah(this).a(MaaSakuajaCashflowViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(this).…lowViewModel::class.java)");
        this.f13889d = (MaaSakuajaCashflowViewModel) aeVarA;
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(this, b.g.ak);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte…ity_maa_sakuaja_cashflow)");
        di diVar = (di) viewDataBindingA;
        this.f13886a = diVar;
        if (diVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        diVar.a((androidx.lifecycle.p) this);
        di diVar2 = this.f13886a;
        if (diVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        MaaSakuajaCashflowViewModel maaSakuajaCashflowViewModel = this.f13889d;
        if (maaSakuajaCashflowViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        diVar2.a(maaSakuajaCashflowViewModel);
        e();
        g();
        h();
    }

    private final void e() {
        c();
        MaaSakuajaCashflowActivity maaSakuajaCashflowActivity = this;
        this.f13888c = new LinearLayoutManager(maaSakuajaCashflowActivity);
        di diVar = this.f13886a;
        if (diVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        RecyclerView recyclerView = diVar.o;
        recyclerView.setLayoutManager(new LinearLayoutManager(maaSakuajaCashflowActivity, 1, false));
        MaaSakuajaCashflowAdapter maaSakuajaCashflowAdapter = this.f13887b;
        if (maaSakuajaCashflowAdapter == null) {
            kotlin.jvm.internal.j.b("listAdapter");
        }
        recyclerView.setAdapter(maaSakuajaCashflowAdapter);
        recyclerView.a(this.g);
        f();
    }

    private final void f() {
        di diVar = this.f13886a;
        if (diVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        b.a aVarA = com.b.a.d.a(diVar.o);
        MaaSakuajaCashflowAdapter maaSakuajaCashflowAdapter = this.f13887b;
        if (maaSakuajaCashflowAdapter == null) {
            kotlin.jvm.internal.j.b("listAdapter");
        }
        this.e = aVarA.a(maaSakuajaCashflowAdapter).a(true).c(15).b(false).b(1200).a(10).d(b.g.dP).a();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaSakuajaCashflowActivity.this.onBackPressed();
        }
    }

    private final void g() {
        di diVar = this.f13886a;
        if (diVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        diVar.f11335c.setOnClickListener(new a());
        di diVar2 = this.f13886a;
        if (diVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        diVar2.g.setOnClickListener(new b());
        di diVar3 = this.f13886a;
        if (diVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        diVar3.f11336d.setOnClickListener(new c());
        d();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Intent intent = new Intent(MaaSakuajaCashflowActivity.this, (Class<?>) MaaSetorCashActivity.class);
            intent.putExtra("initialCashInPlace", MaaSakuajaCashflowActivity.a(MaaSakuajaCashflowActivity.this).p().a());
            Double dA = MaaSakuajaCashflowActivity.a(MaaSakuajaCashflowActivity.this).m().a();
            intent.putExtra("curCashBalance", dA != null ? Double.valueOf(dA.doubleValue()) : null);
            MaaSakuajaCashflowActivity.this.startActivity(intent);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaSakuajaCashflowActivity.this.startActivity(new Intent(MaaSakuajaCashflowActivity.this, (Class<?>) MaaCashOpnameActivity.class));
        }
    }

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
            View viewD = MaaSakuajaCashflowActivity.this.a().d();
            kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
            String strA = MaaSakuajaCashflowActivity.a(MaaSakuajaCashflowActivity.this).e().a();
            if (strA == null) {
                kotlin.jvm.internal.j.a();
            }
            kotlin.jvm.internal.j.a((Object) strA, "viewModel.errorMessage.value!!");
            uiHelper.a(viewD, strA);
        }
    }

    private final void h() {
        MaaSakuajaCashflowViewModel maaSakuajaCashflowViewModel = this.f13889d;
        if (maaSakuajaCashflowViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        MaaSakuajaCashflowActivity maaSakuajaCashflowActivity = this;
        maaSakuajaCashflowViewModel.e().a(maaSakuajaCashflowActivity, new d());
        MaaSakuajaCashflowViewModel maaSakuajaCashflowViewModel2 = this.f13889d;
        if (maaSakuajaCashflowViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaSakuajaCashflowViewModel2.f().a(maaSakuajaCashflowActivity, new e());
        MaaSakuajaCashflowViewModel maaSakuajaCashflowViewModel3 = this.f13889d;
        if (maaSakuajaCashflowViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaSakuajaCashflowViewModel3.c().a(maaSakuajaCashflowActivity, new f());
        MaaSakuajaCashflowViewModel maaSakuajaCashflowViewModel4 = this.f13889d;
        if (maaSakuajaCashflowViewModel4 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaSakuajaCashflowViewModel4.b().a(maaSakuajaCashflowActivity, new g());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements androidx.lifecycle.x<Boolean> {
        e() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                MaaSakuajaCashflowActivity.this.a(true);
            } else {
                MaaSakuajaCashflowActivity.this.a(false);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u000120\u0010\u0002\u001a,\u0012\u0004\u0012\u00020\u0004 \u0006*\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00050\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/response/MaaCashflowDetails;", "Lkotlin/collections/ArrayList;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements androidx.lifecycle.x<ArrayList<MaaCashflowDetails>> {
        f() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(ArrayList<MaaCashflowDetails> arrayList) {
            kotlin.jvm.internal.j.a((Object) arrayList, "it");
            if (!arrayList.isEmpty()) {
                FontTextView fontTextView = MaaSakuajaCashflowActivity.this.a().r;
                kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvSearchNotFound");
                fontTextView.setVisibility(8);
                RecyclerView recyclerView = MaaSakuajaCashflowActivity.this.a().o;
                kotlin.jvm.internal.j.a((Object) recyclerView, "binding.rvDetailKomisi");
                recyclerView.setVisibility(0);
                MaaSakuajaCashflowActivity.this.b().a(MaaSakuajaCashflowActivity.a(MaaSakuajaCashflowActivity.this).v(), arrayList, MaaSakuajaCashflowActivity.a(MaaSakuajaCashflowActivity.this).getY());
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u000120\u0010\u0002\u001a,\u0012\u0004\u0012\u00020\u0004 \u0006*\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00050\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/response/MaaCashflowDetails;", "Lkotlin/collections/ArrayList;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements androidx.lifecycle.x<ArrayList<MaaCashflowDetails>> {
        g() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(ArrayList<MaaCashflowDetails> arrayList) {
            kotlin.jvm.internal.j.a((Object) arrayList, "it");
            if (!arrayList.isEmpty()) {
                FontTextView fontTextView = MaaSakuajaCashflowActivity.this.a().r;
                kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvSearchNotFound");
                fontTextView.setVisibility(8);
                RecyclerView recyclerView = MaaSakuajaCashflowActivity.this.a().o;
                kotlin.jvm.internal.j.a((Object) recyclerView, "binding.rvDetailKomisi");
                recyclerView.setVisibility(0);
                MaaSakuajaCashflowActivity.this.b().a(arrayList);
                return;
            }
            if (kotlin.jvm.internal.j.a((Object) MaaSakuajaCashflowActivity.a(MaaSakuajaCashflowActivity.this).f().a(), (Object) false)) {
                FontTextView fontTextView2 = MaaSakuajaCashflowActivity.this.a().r;
                kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.tvSearchNotFound");
                fontTextView2.setVisibility(0);
                RecyclerView recyclerView2 = MaaSakuajaCashflowActivity.this.a().o;
                kotlin.jvm.internal.j.a((Object) recyclerView2, "binding.rvDetailKomisi");
                recyclerView2.setVisibility(8);
            }
            MaaSakuajaCashflowActivity.this.b().a(arrayList);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaSakuajaCashflowActivity$populateList$1", "Lid/anteraja/maa/agent/view/adapter/MaaSakuajaCashflowAdapter$ItemListener;", "onClickedListener", BuildConfig.FLAVOR, "cashflow", "Lid/anteraja/maa/agent/model/response/MaaCashflowDetails;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class i implements MaaSakuajaCashflowAdapter.b {
        i() {
        }

        @Override // id.anteraja.maa.agent.view.adapter.MaaSakuajaCashflowAdapter.b
        public void a(MaaCashflowDetails maaCashflowDetails) {
            kotlin.jvm.internal.j.c(maaCashflowDetails, "cashflow");
            Intent intent = new Intent(MaaSakuajaCashflowActivity.this, (Class<?>) MaaBuktiSetorCashActivity.class);
            intent.putExtra("historyDetails", maaCashflowDetails);
            MaaSakuajaCashflowActivity.this.startActivity(intent);
        }
    }

    public final void c() {
        this.f13887b = new MaaSakuajaCashflowAdapter(new i());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J8\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0016¨\u0006\r"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaSakuajaCashflowActivity$dialogFilterListener$1", "Lid/anteraja/maa/common/utils/CustomFilterCommisionDialogListener;", "onButtonFilterCommisionClicked", BuildConfig.FLAVOR, "startDate", "Ljava/util/Date;", "endDate", "filter", BuildConfig.FLAVOR, "pickup", BuildConfig.FLAVOR, "delivery", "dropoff", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class h implements CustomFilterCommisionDialogListener {
        h() {
        }

        @Override // id.anteraja.maa.common.utils.CustomFilterCommisionDialogListener
        public void a(Date date, Date date2, String str, boolean z, boolean z2, boolean z3) {
            kotlin.jvm.internal.j.c(date, "startDate");
            kotlin.jvm.internal.j.c(date2, "endDate");
            kotlin.jvm.internal.j.c(str, "filter");
            String strA = StringUtils.f16651a.a(date, "yyyy-MM-dd", (Locale) null);
            String strA2 = StringUtils.f16651a.a(date2, "yyyy-MM-dd", (Locale) null);
            MaaSakuajaCashflowActivity.a(MaaSakuajaCashflowActivity.this).g().b(strA);
            MaaSakuajaCashflowActivity.a(MaaSakuajaCashflowActivity.this).h().b(strA2);
            MaaSakuajaCashflowActivity.a(MaaSakuajaCashflowActivity.this).j().b(Boolean.valueOf(z3));
            MaaSakuajaCashflowActivity.a(MaaSakuajaCashflowActivity.this).k().b(Boolean.valueOf(z));
            MaaSakuajaCashflowActivity.a(MaaSakuajaCashflowActivity.this).l().b(Boolean.valueOf(z2));
            MaaSakuajaCashflowActivity.a(MaaSakuajaCashflowActivity.this).i().b("Filter Date: " + str);
        }
    }

    public final void d() {
        di diVar = this.f13886a;
        if (diVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        diVar.p.setProgressBackgroundColorSchemeColor(androidx.core.content.a.c(this, b.c.f11192c));
        di diVar2 = this.f13886a;
        if (diVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        diVar2.p.setColorSchemeColors(-1);
        di diVar3 = this.f13886a;
        if (diVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        diVar3.p.setOnRefreshListener(new j());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "onRefresh"}, k = 3, mv = {1, 1, 15})
    static final class j implements SwipeRefreshLayout.b {
        j() {
        }

        @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.b
        public final void a() {
            MaaSakuajaCashflowActivity.a(MaaSakuajaCashflowActivity.this).z();
            SwipeRefreshLayout swipeRefreshLayout = MaaSakuajaCashflowActivity.this.a().p;
            kotlin.jvm.internal.j.a((Object) swipeRefreshLayout, "binding.srlCashflow");
            swipeRefreshLayout.setRefreshing(false);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaSakuajaCashflowActivity$scrollListener$1", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "onScrollStateChanged", BuildConfig.FLAVOR, "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "newState", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class k extends RecyclerView.n {
        k() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.n
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            kotlin.jvm.internal.j.c(recyclerView, "recyclerView");
            super.onScrollStateChanged(recyclerView, newState);
            if (recyclerView.canScrollVertically(1) || MaaSakuajaCashflowActivity.a(MaaSakuajaCashflowActivity.this).u()) {
                return;
            }
            MaaSakuajaCashflowActivity.a(MaaSakuajaCashflowActivity.this).w();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean z) {
        if (z) {
            MaaSakuajaCashflowViewModel maaSakuajaCashflowViewModel = this.f13889d;
            if (maaSakuajaCashflowViewModel == null) {
                kotlin.jvm.internal.j.b("viewModel");
            }
            if (maaSakuajaCashflowViewModel.getX()) {
                return;
            }
            MaaSakuajaCashflowAdapter maaSakuajaCashflowAdapter = this.f13887b;
            if (maaSakuajaCashflowAdapter == null) {
                kotlin.jvm.internal.j.b("listAdapter");
            }
            maaSakuajaCashflowAdapter.a();
            return;
        }
        MaaSakuajaCashflowAdapter maaSakuajaCashflowAdapter2 = this.f13887b;
        if (maaSakuajaCashflowAdapter2 == null) {
            kotlin.jvm.internal.j.b("listAdapter");
        }
        maaSakuajaCashflowAdapter2.b();
        MaaSakuajaCashflowViewModel maaSakuajaCashflowViewModel2 = this.f13889d;
        if (maaSakuajaCashflowViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        if (maaSakuajaCashflowViewModel2.getX()) {
            new Handler().postDelayed(new l(), 1000L);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "run"}, k = 3, mv = {1, 1, 15})
    static final class l implements Runnable {
        l() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.b.a.f fVar = MaaSakuajaCashflowActivity.this.e;
            if (fVar != null) {
                fVar.b();
            }
        }
    }

    @Override // androidx.fragment.app.f, android.app.Activity
    protected void onResume() {
        super.onResume();
        MaaSakuajaCashflowViewModel maaSakuajaCashflowViewModel = this.f13889d;
        if (maaSakuajaCashflowViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaSakuajaCashflowViewModel.A();
        MaaSakuajaCashflowViewModel maaSakuajaCashflowViewModel2 = this.f13889d;
        if (maaSakuajaCashflowViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaSakuajaCashflowViewModel2.z();
    }
}
