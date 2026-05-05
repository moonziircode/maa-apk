package id.anteraja.maa.agent.view.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ah;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.b.a.b;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.model.response.CmsnInfo;
import id.anteraja.maa.agent.model.response.CmsnSum;
import id.anteraja.maa.agent.model.response.DailyCmsn;
import id.anteraja.maa.agent.view.adapter.CommisionAdapter;
import id.anteraja.maa.agent.view.ui.BsdDownloadCommissionInfoFragment;
import id.anteraja.maa.agent.view.ui.searchcommission.MaaSearchCommisionActivity;
import id.anteraja.maa.agent.viewmodel.CommissionViewModel;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.utils.StringUtils;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.common.utils.ui.FontTextView;
import id.anteraja.maa.db.service.model.MaaUser;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u001d\u001a\u00020\u001eH\u0002J\b\u0010\u001f\u001a\u00020\u001eH\u0002J\u0006\u0010 \u001a\u00020\u001eJ\u0006\u0010!\u001a\u00020\u001eJ\b\u0010\"\u001a\u00020\u001eH\u0002J\u0010\u0010#\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020%H\u0016J\u0012\u0010&\u001a\u00020\u001e2\b\u0010'\u001a\u0004\u0018\u00010(H\u0014J\u0006\u0010)\u001a\u00020\u001eJ\b\u0010*\u001a\u00020\u001eH\u0002J\u0010\u0010+\u001a\u00020\u001e2\u0006\u0010,\u001a\u00020-H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\u00020\u000bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0018\u001a\u00020\u00198FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\t\u001a\u0004\b\u001a\u0010\u001b¨\u0006."}, d2 = {"Lid/anteraja/maa/agent/view/ui/CommissionActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "Lid/anteraja/maa/agent/view/ui/BsdDownloadCommissionInfoFragment$BottomSheetListener;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityCommissionBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityCommissionBinding;", "binding$delegate", "Lkotlin/Lazy;", "lManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "getLManager", "()Landroidx/recyclerview/widget/LinearLayoutManager;", "setLManager", "(Landroidx/recyclerview/widget/LinearLayoutManager;)V", "listAdapter", "Lid/anteraja/maa/agent/view/adapter/CommisionAdapter;", "getListAdapter", "()Lid/anteraja/maa/agent/view/adapter/CommisionAdapter;", "setListAdapter", "(Lid/anteraja/maa/agent/view/adapter/CommisionAdapter;)V", "skeletonRecyclerView", "Lcom/ethanhua/skeleton/SkeletonScreen;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/CommissionViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/CommissionViewModel;", "viewModel$delegate", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "initFilter", "initSkeletonRecyclerView", "initView", "onActionTaken", "data", BuildConfig.FLAVOR, "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "pullDownRefresh", "showFilterToast", "showLoading", "isLoading", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
public final class CommissionActivity extends androidx.appcompat.app.d implements BsdDownloadCommissionInfoFragment.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f13265a = {kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(CommissionActivity.class), "binding", "getBinding()Lid/anteraja/maa/agent/databinding/ActivityCommissionBinding;")), kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(CommissionActivity.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/CommissionViewModel;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public CommisionAdapter f13266b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LinearLayoutManager f13267c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Lazy f13268d = kotlin.i.a(new j());
    private final Lazy e = new ViewModelLazy(kotlin.jvm.internal.t.b(CommissionViewModel.class), new b(this), new a(this));
    private com.b.a.f f;

    public final id.anteraja.maa.agent.b.j a() {
        Lazy lazy = this.f13268d;
        KProperty kProperty = f13265a[0];
        return (id.anteraja.maa.agent.b.j) lazy.b();
    }

    public final CommissionViewModel c() {
        Lazy lazy = this.e;
        KProperty kProperty = f13265a[1];
        return (CommissionViewModel) lazy.b();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/agent/databinding/ActivityCommissionBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class j extends Lambda implements Function0<id.anteraja.maa.agent.b.j> {
        j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final id.anteraja.maa.agent.b.j a() {
            return id.anteraja.maa.agent.b.j.a(CommissionActivity.this.getLayoutInflater());
        }
    }

    public CommissionActivity() {
    }

    public final CommisionAdapter b() {
        CommisionAdapter commisionAdapter = this.f13266b;
        if (commisionAdapter == null) {
            kotlin.jvm.internal.j.b("listAdapter");
        }
        return commisionAdapter;
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        id.anteraja.maa.agent.b.j jVarA = a();
        kotlin.jvm.internal.j.a((Object) jVarA, "binding");
        setContentView(jVarA.a());
        c().n();
        h();
        g();
        i();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/activity/ActivityViewModelLazyKt$viewModels$factoryPromise$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<ah.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.activity.b f13269a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.activity.b bVar) {
            super(0);
            this.f13269a = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ah.b a() {
            ah.b defaultViewModelProviderFactory = this.f13269a.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.j.a((Object) defaultViewModelProviderFactory, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    private final void g() {
        this.f13266b = new CommisionAdapter();
        CommissionActivity commissionActivity = this;
        this.f13267c = new LinearLayoutManager(commissionActivity);
        RecyclerView recyclerView = a().q;
        recyclerView.setLayoutManager(new LinearLayoutManager(commissionActivity, 1, false));
        CommisionAdapter commisionAdapter = this.f13266b;
        if (commisionAdapter == null) {
            kotlin.jvm.internal.j.b("listAdapter");
        }
        recyclerView.setAdapter(commisionAdapter);
        e();
        d();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/activity/ActivityViewModelLazyKt$viewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<androidx.lifecycle.ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.activity.b f13270a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(androidx.activity.b bVar) {
            super(0);
            this.f13270a = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final androidx.lifecycle.ai a() {
            androidx.lifecycle.ai viewModelStore = this.f13270a.getViewModelStore();
            kotlin.jvm.internal.j.a((Object) viewModelStore, "viewModelStore");
            return viewModelStore;
        }
    }

    public final void d() {
        String strI = StringUtils.f16651a.i("dd MMM yyyy");
        if (strI == null) {
            strI = BuildConfig.FLAVOR;
        }
        c().a(strI);
        c().a(strI, strI);
        c().o();
    }

    public final void e() {
        b.a aVarA = com.b.a.d.a(a().q);
        CommisionAdapter commisionAdapter = this.f13266b;
        if (commisionAdapter == null) {
            kotlin.jvm.internal.j.b("listAdapter");
        }
        this.f = aVarA.a(commisionAdapter).a(true).c(15).b(false).b(1200).a(10).d(b.g.ef).a();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CommissionActivity.this.onBackPressed();
        }
    }

    private final void h() {
        a().f11662a.setOnClickListener(new c());
        a().k.setOnClickListener(new d());
        a().m.setOnClickListener(new e());
        a().l.setOnClickListener(new f());
        f();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BsdCommissionFilterFragment bsdCommissionFilterFragment = new BsdCommissionFilterFragment();
            bsdCommissionFilterFragment.a(true);
            bsdCommissionFilterFragment.a(CommissionActivity.this.getSupportFragmentManager(), CommissionActivity.this.getString(b.l.bT));
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CommissionActivity.this.startActivity(id.anteraja.maa.common.utils.w.b(CommissionActivity.this, MaaSearchCommisionActivity.class));
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Bundle bundle = new Bundle();
            MaaUser maaUserA = CommissionActivity.this.c().i().a();
            bundle.putString("email", maaUserA != null ? maaUserA.getEmail() : null);
            BsdDownloadCommissionInfoFragment bsdDownloadCommissionInfoFragment = new BsdDownloadCommissionInfoFragment();
            bsdDownloadCommissionInfoFragment.setArguments(bundle);
            bsdDownloadCommissionInfoFragment.a(true);
            bsdDownloadCommissionInfoFragment.a(CommissionActivity.this.getSupportFragmentManager(), CommissionActivity.this.getString(b.l.bT));
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements androidx.lifecycle.x<String> {
        g() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (str2 == null || kotlin.text.n.a((CharSequence) str2)) {
                return;
            }
            FontTextView fontTextView = CommissionActivity.this.a().x;
            kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvFilter");
            fontTextView.setText(str2);
            SwipeRefreshLayout swipeRefreshLayout = CommissionActivity.this.a().r;
            kotlin.jvm.internal.j.a((Object) swipeRefreshLayout, "binding.srlCommission");
            swipeRefreshLayout.setRefreshing(false);
        }
    }

    private final void i() {
        CommissionActivity commissionActivity = this;
        c().e().a(commissionActivity, new g());
        c().k().a(commissionActivity, new h());
        c().m().a(commissionActivity, new i());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/CmsnInfo;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class h<T> implements androidx.lifecycle.x<CmsnInfo> {
        h() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(CmsnInfo cmsnInfo) {
            if (cmsnInfo != null) {
                CmsnSum cmsnSum = (CmsnSum) kotlin.collections.j.d((List) cmsnInfo.getSummary());
                double d2 = 0;
                if (cmsnSum.getTtWaybillNoAll() > d2) {
                    FontTextView fontTextView = CommissionActivity.this.a().t;
                    kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvAwbTotal");
                    fontTextView.setText(CommonLib.f16471b.a().getString(b.l.cr, Integer.valueOf((int) cmsnSum.getTtWaybillNoAll())));
                } else {
                    FontTextView fontTextView2 = CommissionActivity.this.a().t;
                    kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.tvAwbTotal");
                    fontTextView2.setText("0 Paket");
                }
                if (cmsnSum.getTtCmsnAll() > d2) {
                    FontTextView fontTextView3 = CommissionActivity.this.a().C;
                    kotlin.jvm.internal.j.a((Object) fontTextView3, "binding.tvOrderAmount");
                    fontTextView3.setText(CommonLib.f16471b.a().getString(b.l.bd, StringUtils.f16651a.d(String.valueOf(cmsnSum.getTtCmsnAll()))));
                } else {
                    FontTextView fontTextView4 = CommissionActivity.this.a().C;
                    kotlin.jvm.internal.j.a((Object) fontTextView4, "binding.tvOrderAmount");
                    fontTextView4.setText("Rp 0");
                }
                if (cmsnSum.getTtWaybillDropoff() > d2) {
                    FontTextView fontTextView5 = CommissionActivity.this.a().v;
                    kotlin.jvm.internal.j.a((Object) fontTextView5, "binding.tvDropoffCount");
                    fontTextView5.setText(CommonLib.f16471b.a().getString(b.l.cr, Integer.valueOf((int) cmsnSum.getTtWaybillDropoff())));
                } else {
                    FontTextView fontTextView6 = CommissionActivity.this.a().v;
                    kotlin.jvm.internal.j.a((Object) fontTextView6, "binding.tvDropoffCount");
                    fontTextView6.setText("0 Paket");
                }
                if (cmsnSum.getTtWaybillTitip() > d2) {
                    FontTextView fontTextView7 = CommissionActivity.this.a().E;
                    kotlin.jvm.internal.j.a((Object) fontTextView7, "binding.tvTitipCount");
                    fontTextView7.setText(CommonLib.f16471b.a().getString(b.l.cr, Integer.valueOf((int) cmsnSum.getTtWaybillTitip())));
                } else {
                    FontTextView fontTextView8 = CommissionActivity.this.a().E;
                    kotlin.jvm.internal.j.a((Object) fontTextView8, "binding.tvTitipCount");
                    fontTextView8.setText("0 Paket");
                }
                if (cmsnSum.getTtCmsnDropoff() > d2) {
                    FontTextView fontTextView9 = CommissionActivity.this.a().u;
                    kotlin.jvm.internal.j.a((Object) fontTextView9, "binding.tvDropoffCommission");
                    fontTextView9.setText(CommonLib.f16471b.a().getString(b.l.bd, StringUtils.f16651a.d(String.valueOf(cmsnSum.getTtCmsnDropoff()))));
                } else {
                    FontTextView fontTextView10 = CommissionActivity.this.a().u;
                    kotlin.jvm.internal.j.a((Object) fontTextView10, "binding.tvDropoffCommission");
                    fontTextView10.setText("Rp 0");
                }
                if (cmsnSum.getTtCmsnTitip() > d2) {
                    FontTextView fontTextView11 = CommissionActivity.this.a().D;
                    kotlin.jvm.internal.j.a((Object) fontTextView11, "binding.tvTitipCommission");
                    fontTextView11.setText(CommonLib.f16471b.a().getString(b.l.bd, StringUtils.f16651a.d(String.valueOf(cmsnSum.getTtCmsnTitip()))));
                } else {
                    FontTextView fontTextView12 = CommissionActivity.this.a().D;
                    kotlin.jvm.internal.j.a((Object) fontTextView12, "binding.tvTitipCommission");
                    fontTextView12.setText("Rp 0");
                }
                if (cmsnSum.getTtCmsnNonApp() > d2) {
                    ConstraintLayout constraintLayout = CommissionActivity.this.a().f11665d;
                    kotlin.jvm.internal.j.a((Object) constraintLayout, "binding.clNonApp");
                    constraintLayout.setVisibility(0);
                    FontTextView fontTextView13 = CommissionActivity.this.a().z;
                    kotlin.jvm.internal.j.a((Object) fontTextView13, "binding.tvNonAppCommission");
                    fontTextView13.setText(CommonLib.f16471b.a().getString(b.l.bd, StringUtils.f16651a.d(String.valueOf(cmsnSum.getTtCmsnNonApp()))));
                } else {
                    ConstraintLayout constraintLayout2 = CommissionActivity.this.a().f11665d;
                    kotlin.jvm.internal.j.a((Object) constraintLayout2, "binding.clNonApp");
                    constraintLayout2.setVisibility(8);
                    FontTextView fontTextView14 = CommissionActivity.this.a().z;
                    kotlin.jvm.internal.j.a((Object) fontTextView14, "binding.tvNonAppCommission");
                    fontTextView14.setText("Rp 0");
                }
                CommissionActivity.this.b().a(cmsnInfo.getCombine());
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class i<T> implements androidx.lifecycle.x<Boolean> {
        i() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            ArrayList<DailyCmsn> combine;
            if (bool != null) {
                if (!bool.booleanValue() || CommissionActivity.this.f == null) {
                    CommissionActivity.this.a(false);
                    CmsnInfo cmsnInfoA = CommissionActivity.this.c().k().a();
                    if (cmsnInfoA == null || (combine = cmsnInfoA.getCombine()) == null || !combine.isEmpty()) {
                        return;
                    }
                    ConstraintLayout constraintLayout = CommissionActivity.this.a().e;
                    kotlin.jvm.internal.j.a((Object) constraintLayout, "binding.clNotFound");
                    constraintLayout.setVisibility(0);
                    return;
                }
                ConstraintLayout constraintLayout2 = CommissionActivity.this.a().e;
                kotlin.jvm.internal.j.a((Object) constraintLayout2, "binding.clNotFound");
                constraintLayout2.setVisibility(8);
                CommissionActivity.this.a(true);
            }
        }
    }

    public final void f() {
        a().r.setProgressBackgroundColorSchemeColor(androidx.core.content.a.c(this, b.c.f11192c));
        a().r.setColorSchemeColors(-1);
        a().r.setOnRefreshListener(new k());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "onRefresh"}, k = 3, mv = {1, 1, 15})
    static final class k implements SwipeRefreshLayout.b {
        k() {
        }

        @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.b
        public final void a() {
            CommissionViewModel commissionViewModelC = CommissionActivity.this.c();
            String strI = StringUtils.f16651a.i("dd MMM yyyy");
            if (strI == null) {
                strI = BuildConfig.FLAVOR;
            }
            commissionViewModelC.c(strI);
            SwipeRefreshLayout swipeRefreshLayout = CommissionActivity.this.a().r;
            kotlin.jvm.internal.j.a((Object) swipeRefreshLayout, "binding.srlCommission");
            swipeRefreshLayout.setRefreshing(false);
        }
    }

    private final void j() {
        UiHelper uiHelper = UiHelper.f16652a;
        LayoutInflater layoutInflater = getLayoutInflater();
        kotlin.jvm.internal.j.a((Object) layoutInflater, "layoutInflater");
        uiHelper.a(layoutInflater, this, "Permintaan terkirim, silahkan cek email berkala!");
    }

    @Override // id.anteraja.maa.agent.view.ui.BsdDownloadCommissionInfoFragment.c
    public void a(String str) {
        kotlin.jvm.internal.j.c(str, "data");
        j();
        c().b().b((Boolean) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean z) {
        if (z) {
            com.b.a.f fVar = this.f;
            if (fVar != null) {
                fVar.a();
                return;
            }
            return;
        }
        com.b.a.f fVar2 = this.f;
        if (fVar2 != null) {
            fVar2.b();
        }
    }
}
