package id.anteraja.maa.agent.view.ui;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.PopupMenu;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b.lr;
import id.anteraja.maa.agent.view.adapter.ViewPagerChipTasklistAdapter;
import id.anteraja.maa.agent.viewmodel.TasklistViewModel;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.aw, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010 \u001a\u00020!H\u0002J\b\u0010\"\u001a\u00020!H\u0002J\b\u0010#\u001a\u00020!H\u0002J&\u0010$\u001a\u0004\u0018\u00010%2\u0006\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)2\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J\u001a\u0010,\u001a\u00020!2\u0006\u0010-\u001a\u00020%2\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J\b\u0010.\u001a\u00020!H\u0002R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001b\u0010\u001b\u001a\u00020\u001c8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\b\u001a\u0004\b\u001d\u0010\u001e¨\u0006/"}, d2 = {"Lid/anteraja/maa/agent/view/ui/NewDropoffFragment;", "Landroidx/fragment/app/Fragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentTasklistTertundaBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentTasklistTertundaBinding;", "binding$delegate", "Lkotlin/Lazy;", "lManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "getLManager", "()Landroidx/recyclerview/widget/LinearLayoutManager;", "setLManager", "(Landroidx/recyclerview/widget/LinearLayoutManager;)V", "listAdapter", "Lid/anteraja/maa/agent/view/adapter/ExpandableListAdapter;", "getListAdapter", "()Lid/anteraja/maa/agent/view/adapter/ExpandableListAdapter;", "setListAdapter", "(Lid/anteraja/maa/agent/view/adapter/ExpandableListAdapter;)V", "skeletonRecyclerView", "Lcom/ethanhua/skeleton/SkeletonScreen;", "getSkeletonRecyclerView", "()Lcom/ethanhua/skeleton/SkeletonScreen;", "setSkeletonRecyclerView", "(Lcom/ethanhua/skeleton/SkeletonScreen;)V", "viewModel", "Lid/anteraja/maa/agent/viewmodel/TasklistViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/TasklistViewModel;", "viewModel$delegate", "bindViewModel", BuildConfig.FLAVOR, "initView", "initViewPager", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "setupPaymentFilterButton", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class NewDropoffFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f14422a = {kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(NewDropoffFragment.class), "binding", "getBinding()Lid/anteraja/maa/agent/databinding/FragmentTasklistTertundaBinding;")), kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(NewDropoffFragment.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/TasklistViewModel;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lazy f14423b = kotlin.i.a(new d());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f14424c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private HashMap f14425d;

    /* JADX INFO: Access modifiers changed from: private */
    public final lr c() {
        Lazy lazy = this.f14423b;
        KProperty kProperty = f14422a[0];
        return (lr) lazy.b();
    }

    public final TasklistViewModel a() {
        Lazy lazy = this.f14424c;
        KProperty kProperty = f14422a[1];
        return (TasklistViewModel) lazy.b();
    }

    public void b() {
        HashMap map = this.f14425d;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        b();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.aw$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "<anonymous parameter 0>", BuildConfig.FLAVOR, "<anonymous parameter 1>", "Landroid/os/Bundle;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class f extends Lambda implements Function2<String, Bundle, kotlin.v> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f14431a = new f();

        f() {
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
            Log.d("dialog_dismissed", "dialog_dismissed_new_dropoff");
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.aw$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/agent/databinding/FragmentTasklistTertundaBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class d extends Lambda implements Function0<lr> {
        d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final lr a() {
            return lr.a(NewDropoffFragment.this.getLayoutInflater());
        }
    }

    public NewDropoffFragment() {
        a aVar = new a(this);
        this.f14424c = androidx.fragment.app.ae.a(this, kotlin.jvm.internal.t.b(TasklistViewModel.class), new b(aVar), (Function0) null);
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        lr lrVarC = c();
        kotlin.jvm.internal.j.a((Object) lrVarC, "binding");
        return lrVarC.a();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        d();
        g();
        f();
        androidx.fragment.app.n childFragmentManager = getChildFragmentManager();
        kotlin.jvm.internal.j.a((Object) childFragmentManager, "childFragmentManager");
        androidx.lifecycle.p viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.j.a((Object) viewLifecycleOwner, "viewLifecycleOwner");
        androidx.fragment.app.t.a(childFragmentManager, "dialog_dismissed", viewLifecycleOwner, f.f14431a);
        Button button = c().f11869a;
        kotlin.jvm.internal.j.a((Object) button, "binding.btnPaymentFilter");
        button.setText("Filter");
    }

    private final void d() {
        ChipGroup chipGroup = c().f11872d;
        kotlin.jvm.internal.j.a((Object) chipGroup, "binding.cgFilter");
        View childAt = chipGroup.getChildAt(0);
        if (childAt == null) {
            throw new TypeCastException("null cannot be cast to non-null type com.google.android.material.chip.Chip");
        }
        ((Chip) childAt).setChecked(true);
        Button button = c().f11869a;
        kotlin.jvm.internal.j.a((Object) button, "binding.btnPaymentFilter");
        button.setVisibility(0);
        e();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.aw$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/fragment/app/Fragment;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<androidx.fragment.app.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f14426a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.fragment.app.e eVar) {
            super(0);
            this.f14426a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final androidx.fragment.app.e a() {
            return this.f14426a;
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.aw$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<androidx.lifecycle.ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0 f14427a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Function0 function0) {
            super(0);
            this.f14427a = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final androidx.lifecycle.ai a() {
            androidx.lifecycle.ai viewModelStore = ((androidx.lifecycle.aj) this.f14427a.a()).getViewModelStore();
            kotlin.jvm.internal.j.a((Object) viewModelStore, "ownerProducer().viewModelStore");
            return viewModelStore;
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.aw$g */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "view", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PopupMenu popupMenu = new PopupMenu(NewDropoffFragment.this.requireContext(), view);
            popupMenu.getMenu().add(0, 0, 0, "Semua");
            popupMenu.getMenu().add(0, 1, 1, "Sudah Bayar");
            popupMenu.getMenu().add(0, 2, 2, "Belum Bayar");
            popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() { // from class: id.anteraja.maa.agent.view.ui.aw.g.1
                /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
                @Override // android.widget.PopupMenu.OnMenuItemClickListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final boolean onMenuItemClick(android.view.MenuItem r4) {
                    /*
                        r3 = this;
                        java.lang.String r0 = "menuItem"
                        kotlin.jvm.internal.j.a(r4, r0)
                        java.lang.CharSequence r0 = r4.getTitle()
                        java.lang.String r0 = r0.toString()
                        int r1 = r0.hashCode()
                        r2 = -1960159860(0xffffffff8b2a558c, float:-3.2805167E-32)
                        if (r1 == r2) goto L27
                        r2 = -357096300(0xffffffffeab72494, float:-1.1070308E26)
                        if (r1 == r2) goto L1c
                        goto L32
                    L1c:
                        java.lang.String r1 = "Sudah Bayar"
                        boolean r0 = r0.equals(r1)
                        if (r0 == 0) goto L32
                        java.lang.String r0 = "PAID"
                        goto L33
                    L27:
                        java.lang.String r1 = "Belum Bayar"
                        boolean r0 = r0.equals(r1)
                        if (r0 == 0) goto L32
                        java.lang.String r0 = "NOT_PAID"
                        goto L33
                    L32:
                        r0 = 0
                    L33:
                        id.anteraja.maa.agent.view.ui.aw$g r1 = id.anteraja.maa.agent.view.ui.NewDropoffFragment.g.this
                        id.anteraja.maa.agent.view.ui.aw r1 = id.anteraja.maa.agent.view.ui.NewDropoffFragment.this
                        id.anteraja.maa.agent.b.lr r1 = id.anteraja.maa.agent.view.ui.NewDropoffFragment.a(r1)
                        android.widget.Button r1 = r1.f11869a
                        java.lang.String r2 = "binding.btnPaymentFilter"
                        kotlin.jvm.internal.j.a(r1, r2)
                        java.lang.CharSequence r4 = r4.getTitle()
                        java.lang.String r4 = r4.toString()
                        java.lang.CharSequence r4 = (java.lang.CharSequence) r4
                        r1.setText(r4)
                        id.anteraja.maa.agent.view.ui.aw$g r4 = id.anteraja.maa.agent.view.ui.NewDropoffFragment.g.this
                        id.anteraja.maa.agent.view.ui.aw r4 = id.anteraja.maa.agent.view.ui.NewDropoffFragment.this
                        id.anteraja.maa.agent.f.do r4 = r4.a()
                        androidx.lifecycle.w r4 = r4.m()
                        r4.b(r0)
                        r4 = 1
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.view.ui.NewDropoffFragment.g.AnonymousClass1.onMenuItemClick(android.view.MenuItem):boolean");
                }
            });
            popupMenu.show();
        }
    }

    private final void e() {
        c().f11869a.setOnClickListener(new g());
    }

    private final void f() {
        a().m().a(getViewLifecycleOwner(), new c());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.aw$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class c<T> implements androidx.lifecycle.x<String> {
        c() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            NewDropoffFragment.this.a().q();
        }
    }

    private final void g() {
        ViewPager2 viewPager2 = c().f;
        androidx.fragment.app.n childFragmentManager = getChildFragmentManager();
        kotlin.jvm.internal.j.a((Object) childFragmentManager, "childFragmentManager");
        androidx.lifecycle.i lifecycle = getLifecycle();
        kotlin.jvm.internal.j.a((Object) lifecycle, "lifecycle");
        viewPager2.setAdapter(new ViewPagerChipTasklistAdapter(childFragmentManager, lifecycle, kotlin.collections.j.d(new TodayDropoffFragment(), new PastDropoffFragment())));
        viewPager2.setUserInputEnabled(false);
        c().f11872d.setOnCheckedChangeListener(new e());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.aw$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "group", "Lcom/google/android/material/chip/ChipGroup;", "kotlin.jvm.PlatformType", "checkedId", BuildConfig.FLAVOR, "onCheckedChanged"}, k = 3, mv = {1, 1, 15})
    static final class e implements ChipGroup.c {
        e() {
        }

        @Override // com.google.android.material.chip.ChipGroup.c
        public final void a(ChipGroup chipGroup, int i) {
            Chip chip = NewDropoffFragment.this.c().f11870b;
            kotlin.jvm.internal.j.a((Object) chip, "binding.cToday");
            if (i == chip.getId()) {
                NewDropoffFragment.this.c().f.setCurrentItem(0);
                return;
            }
            Chip chip2 = NewDropoffFragment.this.c().f11871c;
            kotlin.jvm.internal.j.a((Object) chip2, "binding.cYesterday");
            if (i == chip2.getId()) {
                NewDropoffFragment.this.c().f.setCurrentItem(1);
            }
        }
    }
}
