package id.anteraja.maa.agent.view.ui.delivery;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.SearchView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.ae;
import androidx.lifecycle.ah;
import androidx.lifecycle.ai;
import androidx.lifecycle.x;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b.hl;
import id.anteraja.maa.agent.model.response.DlvExcpRemark;
import id.anteraja.maa.agent.view.adapter.DlvExcpRemarkAdapter;
import id.anteraja.maa.agent.viewmodel.DeliveryViewModel;
import id.anteraja.maa.common.utils.UiHelper;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.i;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.t;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000M\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0010\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0002J\b\u0010\u0019\u001a\u00020\u0018H\u0002J\b\u0010\u001a\u001a\u00020\u0018H\u0002J&\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\u001a\u0010#\u001a\u00020\u00182\u0006\u0010$\u001a\u00020\u001c2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0010\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0011R\u001b\u0010\u0012\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\b\u001a\u0004\b\u0014\u0010\u0015¨\u0006%"}, d2 = {"Lid/anteraja/maa/agent/view/ui/delivery/FragmentExceptionDlvRemark;", "Landroidx/fragment/app/Fragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentExcpDlvRemarkBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentExcpDlvRemarkBinding;", "binding$delegate", "Lkotlin/Lazy;", "listAdapter", "Lid/anteraja/maa/agent/view/adapter/DlvExcpRemarkAdapter;", "getListAdapter", "()Lid/anteraja/maa/agent/view/adapter/DlvExcpRemarkAdapter;", "setListAdapter", "(Lid/anteraja/maa/agent/view/adapter/DlvExcpRemarkAdapter;)V", "listener", "id/anteraja/maa/agent/view/ui/delivery/FragmentExceptionDlvRemark$listener$1", "Lid/anteraja/maa/agent/view/ui/delivery/FragmentExceptionDlvRemark$listener$1;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/DeliveryViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/DeliveryViewModel;", "viewModel$delegate", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "initView", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class FragmentExceptionDlvRemark extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f15586a = {t.a(new r(t.b(FragmentExceptionDlvRemark.class), "binding", "getBinding()Lid/anteraja/maa/agent/databinding/FragmentExcpDlvRemarkBinding;")), t.a(new r(t.b(FragmentExceptionDlvRemark.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/DeliveryViewModel;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public DlvExcpRemarkAdapter f15587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f15588c = i.a(new f());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Lazy f15589d = ae.a(this, t.b(DeliveryViewModel.class), new a(this), new b(this));
    private final g e = new g();
    private HashMap f;

    /* JADX INFO: Access modifiers changed from: private */
    public final hl c() {
        Lazy lazy = this.f15588c;
        KProperty kProperty = f15586a[0];
        return (hl) lazy.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DeliveryViewModel d() {
        Lazy lazy = this.f15589d;
        KProperty kProperty = f15586a[1];
        return (DeliveryViewModel) lazy.b();
    }

    public void b() {
        HashMap map = this.f;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        b();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/agent/databinding/FragmentExcpDlvRemarkBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class f extends Lambda implements Function0<hl> {
        f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final hl a() {
            return hl.a(FragmentExceptionDlvRemark.this.getLayoutInflater());
        }
    }

    public FragmentExceptionDlvRemark() {
    }

    public final DlvExcpRemarkAdapter a() {
        DlvExcpRemarkAdapter dlvExcpRemarkAdapter = this.f15587b;
        if (dlvExcpRemarkAdapter == null) {
            j.b("listAdapter");
        }
        return dlvExcpRemarkAdapter;
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.c(inflater, "inflater");
        hl hlVarC = c();
        j.a((Object) hlVarC, "binding");
        return hlVarC.a();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        e();
        f();
        g();
    }

    private final void e() {
        this.f15587b = new DlvExcpRemarkAdapter(this.e);
        RecyclerView recyclerView = c().g;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
        DlvExcpRemarkAdapter dlvExcpRemarkAdapter = this.f15587b;
        if (dlvExcpRemarkAdapter == null) {
            j.b("listAdapter");
        }
        recyclerView.setAdapter(dlvExcpRemarkAdapter);
        d().B();
    }

    private final void f() {
        c().f11543a.setOnClickListener(new c());
        c().h.setOnQueryTextListener(new d());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            androidx.navigation.fragment.b.a(FragmentExceptionDlvRemark.this).c();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\b"}, d2 = {"id/anteraja/maa/agent/view/ui/delivery/FragmentExceptionDlvRemark$bindViewEvent$2", "Landroidx/appcompat/widget/SearchView$OnQueryTextListener;", "onQueryTextChange", BuildConfig.FLAVOR, "newText", BuildConfig.FLAVOR, "onQueryTextSubmit", "query", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class d implements SearchView.b {
        @Override // androidx.appcompat.widget.SearchView.b
        public boolean b(String str) {
            return false;
        }

        d() {
        }

        @Override // androidx.appcompat.widget.SearchView.b
        public boolean a(String str) {
            SearchView searchView = FragmentExceptionDlvRemark.this.c().h;
            j.a((Object) searchView, "binding.svKey");
            CharSequence query = searchView.getQuery();
            if (!(query == null || query.length() == 0)) {
                FragmentExceptionDlvRemark.this.d().B();
                UiHelper uiHelper = UiHelper.f16652a;
                androidx.fragment.app.f fVarRequireActivity = FragmentExceptionDlvRemark.this.requireActivity();
                j.a((Object) fVarRequireActivity, "requireActivity()");
                uiHelper.a((Activity) fVarRequireActivity);
            } else {
                UiHelper uiHelper2 = UiHelper.f16652a;
                hl hlVarC = FragmentExceptionDlvRemark.this.c();
                j.a((Object) hlVarC, "binding");
                ConstraintLayout constraintLayoutA = hlVarC.a();
                j.a((Object) constraintLayoutA, "binding.root");
                uiHelper2.a(constraintLayoutA, "Input masih kosong");
            }
            return true;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f15590a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.fragment.app.e eVar) {
            super(0);
            this.f15590a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ai a() {
            androidx.fragment.app.f fVarRequireActivity = this.f15590a.requireActivity();
            j.a((Object) fVarRequireActivity, "requireActivity()");
            ai viewModelStore = fVarRequireActivity.getViewModelStore();
            j.a((Object) viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<ah.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f15591a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(androidx.fragment.app.e eVar) {
            super(0);
            this.f15591a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ah.b a() {
            androidx.fragment.app.f fVarRequireActivity = this.f15591a.requireActivity();
            j.a((Object) fVarRequireActivity, "requireActivity()");
            ah.b defaultViewModelProviderFactory = fVarRequireActivity.getDefaultViewModelProviderFactory();
            j.a((Object) defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u000120\u0010\u0002\u001a,\u0012\u0004\u0012\u00020\u0004 \u0006*\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00050\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/response/DlvExcpRemark;", "Lkotlin/collections/ArrayList;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements x<ArrayList<DlvExcpRemark>> {
        e() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(ArrayList<DlvExcpRemark> arrayList) {
            ArrayList<DlvExcpRemark> arrayList2 = arrayList;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                return;
            }
            FragmentExceptionDlvRemark.this.a().a(arrayList);
        }
    }

    private final void g() {
        d().r().a(getViewLifecycleOwner(), new e());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/delivery/FragmentExceptionDlvRemark$listener$1", "Lid/anteraja/maa/agent/view/adapter/DlvExcpRemarkAdapter$RemarksListener;", "onRemarkSelected", BuildConfig.FLAVOR, "remark", "Lid/anteraja/maa/agent/model/response/DlvExcpRemark;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class g implements DlvExcpRemarkAdapter.b {
        g() {
        }

        @Override // id.anteraja.maa.agent.view.adapter.DlvExcpRemarkAdapter.b
        public void a(DlvExcpRemark dlvExcpRemark) {
            j.c(dlvExcpRemark, "remark");
            FragmentExceptionDlvRemark.this.d().a(dlvExcpRemark);
            androidx.navigation.fragment.b.a(FragmentExceptionDlvRemark.this).c();
        }
    }
}
