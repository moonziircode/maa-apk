package id.anteraja.maa.agent.view.ui.monitordelivery;

import android.os.Bundle;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ah;
import androidx.lifecycle.ai;
import androidx.lifecycle.x;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.b.a.b;
import com.google.android.material.chip.Chip;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.jt;
import id.anteraja.maa.agent.model.response.MonitorDlvTasklistUi;
import id.anteraja.maa.agent.model.response.UmaxDlvDetails;
import id.anteraja.maa.agent.view.adapter.MonitorDeliveryAdapter;
import id.anteraja.maa.agent.viewmodel.DeliveryMonitorViewModel;
import id.anteraja.maa.common.utils.UiHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.t;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0002\u0010\u001d\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010&\u001a\u00020'J\u0006\u0010(\u001a\u00020'J\b\u0010)\u001a\u00020'H\u0002J\b\u0010*\u001a\u00020'H\u0002J\u0012\u0010+\u001a\u00020'2\b\u0010,\u001a\u0004\u0018\u00010-H\u0014J\b\u0010.\u001a\u00020'H\u0014J\u0010\u0010/\u001a\u00020'2\u0006\u00100\u001a\u00020\nH\u0002R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0010\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0010\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001eR\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010!\u001a\u00020\"8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\b\u001a\u0004\b#\u0010$¨\u00061"}, d2 = {"Lid/anteraja/maa/agent/view/ui/monitordelivery/MonitorDeliveryActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentMonitorDeliveryBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentMonitorDeliveryBinding;", "binding$delegate", "Lkotlin/Lazy;", "hasInitialized", BuildConfig.FLAVOR, "getHasInitialized", "()Z", "setHasInitialized", "(Z)V", "itemListener", "id/anteraja/maa/agent/view/ui/monitordelivery/MonitorDeliveryActivity$itemListener$1", "Lid/anteraja/maa/agent/view/ui/monitordelivery/MonitorDeliveryActivity$itemListener$1;", "layoutParams", "Landroid/view/ViewGroup$MarginLayoutParams;", "getLayoutParams", "()Landroid/view/ViewGroup$MarginLayoutParams;", "listAdapter", "Lid/anteraja/maa/agent/view/adapter/MonitorDeliveryAdapter;", "getListAdapter", "()Lid/anteraja/maa/agent/view/adapter/MonitorDeliveryAdapter;", "setListAdapter", "(Lid/anteraja/maa/agent/view/adapter/MonitorDeliveryAdapter;)V", "scrollListener", "id/anteraja/maa/agent/view/ui/monitordelivery/MonitorDeliveryActivity$scrollListener$1", "Lid/anteraja/maa/agent/view/ui/monitordelivery/MonitorDeliveryActivity$scrollListener$1;", "skeletonRecyclerView", "Lcom/ethanhua/skeleton/SkeletonScreen;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/DeliveryMonitorViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/DeliveryMonitorViewModel;", "viewModel$delegate", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "initSkeletonRecyclerView", "initView", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "showLoading", "isLoading", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MonitorDeliveryActivity extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f15835a = {t.a(new r(t.b(MonitorDeliveryActivity.class), "binding", "getBinding()Lid/anteraja/maa/agent/databinding/FragmentMonitorDeliveryBinding;")), t.a(new r(t.b(MonitorDeliveryActivity.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/DeliveryMonitorViewModel;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MonitorDeliveryAdapter f15836b;
    private com.b.a.f e;
    private boolean f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f15837c = kotlin.i.a(new l());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Lazy f15838d = new ViewModelLazy(t.b(DeliveryMonitorViewModel.class), new b(this), new a(this));
    private final ViewGroup.MarginLayoutParams g = new ViewGroup.MarginLayoutParams(-2, -2);
    private final n h = new n();
    private final m i = new m();

    /* JADX INFO: Access modifiers changed from: private */
    public final jt f() {
        Lazy lazy = this.f15837c;
        KProperty kProperty = f15835a[0];
        return (jt) lazy.b();
    }

    public final DeliveryMonitorViewModel a() {
        Lazy lazy = this.f15838d;
        KProperty kProperty = f15835a[1];
        return (DeliveryMonitorViewModel) lazy.b();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/agent/databinding/FragmentMonitorDeliveryBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class l extends Lambda implements Function0<jt> {
        l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final jt a() {
            return jt.a(MonitorDeliveryActivity.this.getLayoutInflater());
        }
    }

    public MonitorDeliveryActivity() {
    }

    public final MonitorDeliveryAdapter b() {
        MonitorDeliveryAdapter monitorDeliveryAdapter = this.f15836b;
        if (monitorDeliveryAdapter == null) {
            kotlin.jvm.internal.j.b("listAdapter");
        }
        return monitorDeliveryAdapter;
    }

    public final void a(boolean z) {
        this.f = z;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final ViewGroup.MarginLayoutParams getG() {
        return this.g;
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/activity/ActivityViewModelLazyKt$viewModels$factoryPromise$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<ah.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.activity.b f15839a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.activity.b bVar) {
            super(0);
            this.f15839a = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ah.b a() {
            ah.b defaultViewModelProviderFactory = this.f15839a.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.j.a((Object) defaultViewModelProviderFactory, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/activity/ActivityViewModelLazyKt$viewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.activity.b f15840a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(androidx.activity.b bVar) {
            super(0);
            this.f15840a = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ai a() {
            ai viewModelStore = this.f15840a.getViewModelStore();
            kotlin.jvm.internal.j.a((Object) viewModelStore, "viewModelStore");
            return viewModelStore;
        }
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        jt jtVarF = f();
        kotlin.jvm.internal.j.a((Object) jtVarF, "binding");
        setContentView(jtVarF.d());
        g();
        d();
        e();
    }

    private final void g() {
        this.f15836b = new MonitorDeliveryAdapter(this, false, this.i);
        RecyclerView recyclerView = f().n;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
        MonitorDeliveryAdapter monitorDeliveryAdapter = this.f15836b;
        if (monitorDeliveryAdapter == null) {
            kotlin.jvm.internal.j.b("listAdapter");
        }
        recyclerView.setAdapter(monitorDeliveryAdapter);
        recyclerView.a(this.h);
        h();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"id/anteraja/maa/agent/view/ui/monitordelivery/MonitorDeliveryActivity$scrollListener$1", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "onScrollStateChanged", BuildConfig.FLAVOR, "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "newState", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class n extends RecyclerView.n {
        n() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.n
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            kotlin.jvm.internal.j.c(recyclerView, "recyclerView");
            super.onScrollStateChanged(recyclerView, newState);
            if (recyclerView.canScrollVertically(1) || MonitorDeliveryActivity.this.a().n()) {
                return;
            }
            MonitorDeliveryActivity.this.a().m();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MonitorDeliveryActivity.this.finish();
        }
    }

    public final void d() {
        f().f11686c.setOnClickListener(new c());
        f().f11687d.setOnClickListener(new d());
        f().f11686c.setOnClickListener(new e());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Bundle bundle = new Bundle();
            bundle.putSerializable("agents", MonitorDeliveryActivity.this.a().h().a());
            bundle.putSerializable("preSelected", MonitorDeliveryActivity.this.a().f().a());
            BsdFilterMonitorDlvFragment bsdFilterMonitorDlvFragment = new BsdFilterMonitorDlvFragment();
            bsdFilterMonitorDlvFragment.setArguments(bundle);
            bsdFilterMonitorDlvFragment.a(true);
            bsdFilterMonitorDlvFragment.a(MonitorDeliveryActivity.this.getSupportFragmentManager(), BuildConfig.FLAVOR);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MonitorDeliveryActivity.this.onBackPressed();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements x<Boolean> {
        f() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            MonitorDeliveryActivity.this.b(kotlin.jvm.internal.j.a((Object) bool, (Object) true));
        }
    }

    public final void e() {
        MonitorDeliveryActivity monitorDeliveryActivity = this;
        a().e().a(monitorDeliveryActivity, new f());
        a().g().a(monitorDeliveryActivity, new g());
        a().c().a(monitorDeliveryActivity, new h());
        a().b().a(monitorDeliveryActivity, new i());
        a().i().a(monitorDeliveryActivity, new j());
        a().f().a(monitorDeliveryActivity, new k());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/UmaxDlvDetails;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements x<UmaxDlvDetails> {
        g() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(UmaxDlvDetails umaxDlvDetails) {
            int r = MonitorDeliveryActivity.this.a().getR();
            MonitorDeliveryAdapter monitorDeliveryAdapterB = MonitorDeliveryActivity.this.b();
            kotlin.jvm.internal.j.a((Object) umaxDlvDetails, "it");
            monitorDeliveryAdapterB.a(r, umaxDlvDetails);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "Lid/anteraja/maa/agent/model/response/MonitorDlvTasklistUi;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class h<T> implements x<List<MonitorDlvTasklistUi>> {
        h() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(List<MonitorDlvTasklistUi> list) {
            List<MonitorDlvTasklistUi> list2 = list;
            if (list2 == null || list2.isEmpty()) {
                return;
            }
            MonitorDeliveryActivity.this.b().a(MonitorDeliveryActivity.this.a().o(), list, MonitorDeliveryActivity.this.a().getS());
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "Lid/anteraja/maa/agent/model/response/MonitorDlvTasklistUi;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class i<T> implements x<List<MonitorDlvTasklistUi>> {
        i() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(List<MonitorDlvTasklistUi> list) {
            MonitorDeliveryActivity.this.a(true);
            MonitorDeliveryAdapter monitorDeliveryAdapterB = MonitorDeliveryActivity.this.b();
            kotlin.jvm.internal.j.a((Object) list, "it");
            monitorDeliveryAdapterB.a(list);
            if (!list.isEmpty()) {
                ConstraintLayout constraintLayout = MonitorDeliveryActivity.this.f().f;
                kotlin.jvm.internal.j.a((Object) constraintLayout, "binding.clNotFound");
                constraintLayout.setVisibility(8);
            } else {
                ConstraintLayout constraintLayout2 = MonitorDeliveryActivity.this.f().f;
                kotlin.jvm.internal.j.a((Object) constraintLayout2, "binding.clNotFound");
                constraintLayout2.setVisibility(0);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class j<T> implements x<String> {
        j() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            if (str != null) {
                UiHelper uiHelper = UiHelper.f16652a;
                MonitorDeliveryActivity monitorDeliveryActivity = MonitorDeliveryActivity.this;
                MonitorDeliveryActivity monitorDeliveryActivity2 = monitorDeliveryActivity;
                CoordinatorLayout coordinatorLayout = monitorDeliveryActivity.f().g;
                kotlin.jvm.internal.j.a((Object) coordinatorLayout, "binding.clToast");
                CoordinatorLayout coordinatorLayout2 = coordinatorLayout;
                if (str == null) {
                    str = BuildConfig.FLAVOR;
                }
                uiHelper.b(monitorDeliveryActivity2, coordinatorLayout2, str);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u000120\u0010\u0002\u001a,\u0012\u0004\u0012\u00020\u0004 \u0006*\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00050\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/util/ArrayList;", BuildConfig.FLAVOR, "Lkotlin/collections/ArrayList;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class k<T> implements x<ArrayList<String>> {
        k() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(ArrayList<String> arrayList) {
            MonitorDeliveryActivity.this.f().e.removeAllViews();
            if (arrayList != null) {
                for (String str : arrayList) {
                    if ((!kotlin.jvm.internal.j.a((Object) str, (Object) "null")) && (!kotlin.jvm.internal.j.a((Object) str, (Object) BuildConfig.FLAVOR))) {
                        Chip chip = new Chip(MonitorDeliveryActivity.this);
                        chip.setText(str);
                        chip.setTag(str);
                        chip.setId(View.generateViewId());
                        chip.setCheckable(false);
                        com.google.android.material.chip.a aVarA = com.google.android.material.chip.a.a(MonitorDeliveryActivity.this, (AttributeSet) null, 0, b.m.e);
                        kotlin.jvm.internal.j.a((Object) aVarA, "ChipDrawable.createFromA…                        )");
                        MonitorDeliveryActivity.this.getG().setMarginEnd(MonitorDeliveryActivity.this.getResources().getDimensionPixelSize(b.d.f11194a));
                        chip.setLayoutParams(MonitorDeliveryActivity.this.getG());
                        MonitorDeliveryActivity.this.getG().setMarginEnd(MonitorDeliveryActivity.this.getResources().getDimensionPixelSize(b.d.f11194a));
                        chip.setChipDrawable(aVarA);
                        chip.setTextColor(androidx.core.content.a.c(MonitorDeliveryActivity.this, b.c.f11192c));
                        MonitorDeliveryActivity.this.f().e.addView(chip);
                    }
                }
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\t"}, d2 = {"id/anteraja/maa/agent/view/ui/monitordelivery/MonitorDeliveryActivity$itemListener$1", "Lid/anteraja/maa/agent/view/adapter/MonitorDeliveryAdapter$ItemListListener;", "showInfoDetails", BuildConfig.FLAVOR, "task", "Lid/anteraja/maa/agent/model/response/MonitorDlvTasklistUi;", "position", BuildConfig.FLAVOR, "unMaskDlvInfo", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class m implements MonitorDeliveryAdapter.b {
        @Override // id.anteraja.maa.agent.view.adapter.MonitorDeliveryAdapter.b
        public void b(MonitorDlvTasklistUi monitorDlvTasklistUi, int i) {
            kotlin.jvm.internal.j.c(monitorDlvTasklistUi, "task");
        }

        m() {
        }

        @Override // id.anteraja.maa.agent.view.adapter.MonitorDeliveryAdapter.b
        public void a(MonitorDlvTasklistUi monitorDlvTasklistUi, int i) {
            kotlin.jvm.internal.j.c(monitorDlvTasklistUi, "task");
            MonitorDeliveryActivity.this.a().a(monitorDlvTasklistUi.getWaybillNo(), i);
        }
    }

    private final void h() {
        b.a aVarA = com.b.a.d.a(f().n);
        MonitorDeliveryAdapter monitorDeliveryAdapter = this.f15836b;
        if (monitorDeliveryAdapter == null) {
            kotlin.jvm.internal.j.b("listAdapter");
        }
        this.e = aVarA.a(monitorDeliveryAdapter).a(true).c(15).b(false).b(1200).a(1).d(b.g.eg).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(boolean z) {
        if (z && a().getU() > 0) {
            MonitorDeliveryAdapter monitorDeliveryAdapter = this.f15836b;
            if (monitorDeliveryAdapter == null) {
                kotlin.jvm.internal.j.b("listAdapter");
            }
            monitorDeliveryAdapter.b();
            return;
        }
        MonitorDeliveryAdapter monitorDeliveryAdapter2 = this.f15836b;
        if (monitorDeliveryAdapter2 == null) {
            kotlin.jvm.internal.j.b("listAdapter");
        }
        monitorDeliveryAdapter2.c();
        new Handler().postDelayed(new o(), 1000L);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "run"}, k = 3, mv = {1, 1, 15})
    static final class o implements Runnable {
        o() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.b.a.f fVar = MonitorDeliveryActivity.this.e;
            if (fVar != null) {
                fVar.b();
            }
            MonitorDeliveryActivity.this.e = (com.b.a.f) null;
        }
    }

    @Override // androidx.fragment.app.f, android.app.Activity
    protected void onResume() {
        super.onResume();
        a().l();
        a().m();
    }
}
