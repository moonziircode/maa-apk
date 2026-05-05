package id.anteraja.maa.agent.view.ui;

import android.R;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.b;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.lo;
import id.anteraja.maa.agent.view.adapter.ViewPagerTasklistAdapter;
import id.anteraja.maa.agent.viewmodel.MaaTaskListViewModel;
import id.anteraja.maa.common.model.MaaService;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.common.utils.ui.CustomTabLayout;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bh, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u001e\u001a\u00020\u001fJ\u0006\u0010 \u001a\u00020\u001fJ\u0006\u0010!\u001a\u00020\u001fJ&\u0010\"\u001a\u0004\u0018\u00010#2\u0006\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'2\b\u0010(\u001a\u0004\u0018\u00010)H\u0016J\b\u0010*\u001a\u00020\u001fH\u0016J\u001a\u0010+\u001a\u00020\u001f2\u0006\u0010,\u001a\u00020#2\b\u0010(\u001a\u0004\u0018\u00010)H\u0016J\u0010\u0010-\u001a\u00020\u001f2\u0006\u0010.\u001a\u00020/H\u0002J\u0010\u00100\u001a\u00020\u001f2\u0006\u00101\u001a\u00020\u0011H\u0002R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R*\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u00010\nj\b\u0012\u0004\u0012\u00020\u0001`\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R*\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u00110\nj\b\u0012\u0004\u0012\u00020\u0011`\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u000fR\u001b\u0010\u0019\u001a\u00020\u001a8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\b\u001a\u0004\b\u001b\u0010\u001c¨\u00062"}, d2 = {"Lid/anteraja/maa/agent/view/ui/TasklistFragment;", "Landroidx/fragment/app/Fragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentTasklistBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentTasklistBinding;", "binding$delegate", "Lkotlin/Lazy;", "mTabs", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getMTabs", "()Ljava/util/ArrayList;", "setMTabs", "(Ljava/util/ArrayList;)V", "msg", BuildConfig.FLAVOR, "getMsg", "()Ljava/lang/String;", "setMsg", "(Ljava/lang/String;)V", "tabs", "getTabs", "setTabs", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaTaskListViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/MaaTaskListViewModel;", "viewModel$delegate", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "initViewPager", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "onViewCreated", "view", "selectTab", "code", BuildConfig.FLAVOR, "updateScanButtonVisibility", "tabName", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class TasklistFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f14578a = {kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(TasklistFragment.class), "binding", "getBinding()Lid/anteraja/maa/agent/databinding/FragmentTasklistBinding;")), kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(TasklistFragment.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/MaaTaskListViewModel;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lazy f14579b = kotlin.i.a(new g());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f14580c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ArrayList<String> f14581d;
    private ArrayList<androidx.fragment.app.e> e;
    private String f;
    private HashMap g;

    private final lo g() {
        Lazy lazy = this.f14579b;
        KProperty kProperty = f14578a[0];
        return (lo) lazy.b();
    }

    public final MaaTaskListViewModel a() {
        Lazy lazy = this.f14580c;
        KProperty kProperty = f14578a[1];
        return (MaaTaskListViewModel) lazy.b();
    }

    public void f() {
        HashMap map = this.g;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        f();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bh$j */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "<anonymous parameter 0>", BuildConfig.FLAVOR, "<anonymous parameter 1>", "Landroid/os/Bundle;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class j extends Lambda implements Function2<String, Bundle, kotlin.v> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final j f14591a = new j();

        j() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ kotlin.v a(String str, Bundle bundle) {
            a2(str, bundle);
            return kotlin.v.f17480a;
        }

        /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
        public final void a2(String str, Bundle bundle) {
            kotlin.jvm.internal.j.c(str, "<anonymous parameter 0>");
            kotlin.jvm.internal.j.c(bundle, "<anonymous parameter 1>");
            Log.d("dialog_dismissed", "dialog_dismissed_tasklist_fragment");
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bh$g */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/agent/databinding/FragmentTasklistBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class g extends Lambda implements Function0<lo> {
        g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final lo a() {
            return lo.a(TasklistFragment.this.getLayoutInflater());
        }
    }

    public TasklistFragment() {
        a aVar = new a(this);
        this.f14580c = androidx.fragment.app.ae.a(this, kotlin.jvm.internal.t.b(MaaTaskListViewModel.class), new b(aVar), (Function0) null);
        this.f14581d = new ArrayList<>();
        this.e = new ArrayList<>();
    }

    public final ArrayList<String> b() {
        return this.f14581d;
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        lo loVarG = g();
        kotlin.jvm.internal.j.a((Object) loVarG, "binding");
        loVarG.a(getViewLifecycleOwner());
        lo loVarG2 = g();
        kotlin.jvm.internal.j.a((Object) loVarG2, "binding");
        loVarG2.a(a());
        Bundle arguments = getArguments();
        if (arguments != null) {
            MaaTaskListViewModel maaTaskListViewModelA = a();
            ArrayList<MaaService> parcelableArrayList = arguments.getParcelableArrayList("ServiceList");
            if (parcelableArrayList == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.ArrayList<id.anteraja.maa.common.model.MaaService> /* = java.util.ArrayList<id.anteraja.maa.common.model.MaaService> */");
            }
            maaTaskListViewModelA.a(parcelableArrayList);
            this.f = arguments.getString("msg");
            String string = arguments.getString("orderType");
            if (string == null) {
                string = "Dropoff";
            }
            kotlin.jvm.internal.j.a((Object) string, "args.getString(\"orderType\") ?: \"Dropoff\"");
            a().a(string, arguments.getInt("subType", 0));
        }
        a().n();
        lo loVarG3 = g();
        kotlin.jvm.internal.j.a((Object) loVarG3, "binding");
        return loVarG3.d();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        c();
        e();
        d();
        androidx.fragment.app.n childFragmentManager = getChildFragmentManager();
        kotlin.jvm.internal.j.a((Object) childFragmentManager, "childFragmentManager");
        androidx.lifecycle.p viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.j.a((Object) viewLifecycleOwner, "viewLifecycleOwner");
        androidx.fragment.app.t.a(childFragmentManager, "dialog_dismissed", viewLifecycleOwner, j.f14591a);
        String str = this.f;
        if (str == null || str.length() == 0) {
            return;
        }
        UiHelper uiHelper = UiHelper.f16652a;
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.j.a((Object) contextRequireContext, "requireContext()");
        CoordinatorLayout coordinatorLayout = g().f;
        kotlin.jvm.internal.j.a((Object) coordinatorLayout, "binding.clToast");
        CoordinatorLayout coordinatorLayout2 = coordinatorLayout;
        String str2 = this.f;
        if (str2 == null) {
            str2 = BuildConfig.FLAVOR;
        }
        uiHelper.a(contextRequireContext, coordinatorLayout2, str2);
        this.f = (String) null;
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bh$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/fragment/app/Fragment;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<androidx.fragment.app.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f14582a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.fragment.app.e eVar) {
            super(0);
            this.f14582a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final androidx.fragment.app.e a() {
            return this.f14582a;
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bh$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<androidx.lifecycle.ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0 f14583a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Function0 function0) {
            super(0);
            this.f14583a = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final androidx.lifecycle.ai a() {
            androidx.lifecycle.ai viewModelStore = ((androidx.lifecycle.aj) this.f14583a.a()).getViewModelStore();
            kotlin.jvm.internal.j.a((Object) viewModelStore, "ownerProducer().viewModelStore");
            return viewModelStore;
        }
    }

    public final void c() {
        if (kotlin.jvm.internal.j.a((Object) a().k().a(), (Object) true)) {
            this.e = kotlin.collections.j.d(new NewDropoffFragment(), new TitipPickupFragment(), new TertundaFragment(), new DeliveryFragment());
            this.f14581d = kotlin.collections.j.d("Dropoff", "Titip Pickup", "Tertunda", "Delivery");
        } else {
            this.e = kotlin.collections.j.d(new NewDropoffFragment(), new TertundaFragment(), new DeliveryFragment());
            this.f14581d = kotlin.collections.j.d("Dropoff", "Tertunda", "Delivery");
        }
        ViewPager2 viewPager2 = g().i;
        androidx.fragment.app.n childFragmentManager = getChildFragmentManager();
        kotlin.jvm.internal.j.a((Object) childFragmentManager, "childFragmentManager");
        androidx.lifecycle.i lifecycle = getLifecycle();
        kotlin.jvm.internal.j.a((Object) lifecycle, "lifecycle");
        viewPager2.setAdapter(new ViewPagerTasklistAdapter(childFragmentManager, lifecycle, this.e));
        viewPager2.setUserInputEnabled(false);
        new com.google.android.material.tabs.b(g().g, g().i, new h()).a();
        g().g.a((TabLayout.c) new i());
        CustomTabLayout customTabLayout = g().g;
        kotlin.jvm.internal.j.a((Object) customTabLayout, "binding.tlInfo");
        int selectedTabPosition = customTabLayout.getSelectedTabPosition();
        if (selectedTabPosition < 0 || selectedTabPosition >= this.f14581d.size()) {
            return;
        }
        String str = this.f14581d.get(selectedTabPosition);
        kotlin.jvm.internal.j.a((Object) str, "tabs[initialTabPosition]");
        a(str);
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bh$h */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "tab", "Lcom/google/android/material/tabs/TabLayout$Tab;", "position", BuildConfig.FLAVOR, "onConfigureTab"}, k = 3, mv = {1, 1, 15})
    static final class h implements b.InterfaceC0189b {
        h() {
        }

        @Override // com.google.android.material.tabs.b.InterfaceC0189b
        public final void a(TabLayout.f fVar, int i) {
            kotlin.jvm.internal.j.c(fVar, "tab");
            fVar.a(TasklistFragment.this.b().get(i));
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bh$i */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\b"}, d2 = {"id/anteraja/maa/agent/view/ui/TasklistFragment$initViewPager$3", "Lcom/google/android/material/tabs/TabLayout$OnTabSelectedListener;", "onTabReselected", BuildConfig.FLAVOR, "tab", "Lcom/google/android/material/tabs/TabLayout$Tab;", "onTabSelected", "onTabUnselected", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class i implements TabLayout.c {
        @Override // com.google.android.material.tabs.TabLayout.b
        public void b(TabLayout.f fVar) {
        }

        @Override // com.google.android.material.tabs.TabLayout.b
        public void c(TabLayout.f fVar) {
        }

        i() {
        }

        @Override // com.google.android.material.tabs.TabLayout.b
        public void a(TabLayout.f fVar) {
            if (fVar != null) {
                String str = TasklistFragment.this.b().get(fVar.c());
                kotlin.jvm.internal.j.a((Object) str, "tabs[it.position]");
                TasklistFragment.this.a(str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str) {
        AppCompatImageView appCompatImageView = g().f11864d;
        kotlin.jvm.internal.j.a((Object) appCompatImageView, "binding.btnScan");
        appCompatImageView.setVisibility(kotlin.jvm.internal.j.a((Object) str, (Object) "Delivery") ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i2) {
        TabLayout.f fVarA = g().g.a(i2);
        CustomTabLayout customTabLayout = g().g;
        kotlin.jvm.internal.j.a((Object) customTabLayout, "binding.tlInfo");
        customTabLayout.setTabGravity(0);
        if (fVarA == null) {
            kotlin.jvm.internal.j.a();
        }
        fVarA.f();
    }

    public final void d() {
        a().l().a(getViewLifecycleOwner(), new f());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bh$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements androidx.lifecycle.x<String> {
        f() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            if (str != null) {
                TasklistFragment tasklistFragment = TasklistFragment.this;
                tasklistFragment.a(tasklistFragment.b().indexOf(str));
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bh$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            androidx.fragment.app.f fVarRequireActivity = TasklistFragment.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            TasklistFragment.this.startActivity(id.anteraja.maa.common.utils.w.b(fVarRequireActivity, SearchTasklistActivity.class));
        }
    }

    public final void e() {
        g().e.setOnClickListener(new c());
        g().f11863c.setOnClickListener(new d());
        g().f11864d.setOnClickListener(new e());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bh$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList("services", TasklistFragment.this.a().f().a());
            BsdKelolaPaketTasklistFragment bsdKelolaPaketTasklistFragment = new BsdKelolaPaketTasklistFragment();
            bsdKelolaPaketTasklistFragment.setArguments(bundle);
            bsdKelolaPaketTasklistFragment.a(true);
            bsdKelolaPaketTasklistFragment.a(TasklistFragment.this.getChildFragmentManager(), TasklistFragment.this.getString(b.l.bT));
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bh$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            TasklistFragment.this.getParentFragmentManager().a().b(R.id.content, new ScanPaketFragment()).a((String) null).b();
        }
    }

    @Override // androidx.fragment.app.e
    public void onResume() {
        super.onResume();
        this.f = (String) null;
    }
}
