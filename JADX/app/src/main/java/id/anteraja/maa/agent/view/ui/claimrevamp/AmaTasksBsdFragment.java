package id.anteraja.maa.agent.view.ui.claimrevamp;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ProgressBar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.ae;
import androidx.lifecycle.ah;
import androidx.lifecycle.ai;
import androidx.lifecycle.x;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b.gg;
import id.anteraja.maa.agent.model.MaaTask;
import id.anteraja.maa.agent.view.adapter.AmaTasksBsdAdapter;
import id.anteraja.maa.agent.viewmodel.DropoffClaimViewModel;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.common.utils.ui.FontButton;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.i;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000k\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0018\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010'\u001a\u00020(J\u0006\u0010)\u001a\u00020(J\u0006\u0010*\u001a\u00020(J&\u0010+\u001a\u0004\u0018\u00010,2\u0006\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u0001002\b\u00101\u001a\u0004\u0018\u000102H\u0016J\u001a\u00103\u001a\u00020(2\u0006\u00104\u001a\u00020,2\b\u00101\u001a\u0004\u0018\u000102H\u0016J\u0006\u00105\u001a\u00020(R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0010\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0019R*\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u001c0\u001bj\b\u0012\u0004\u0012\u00020\u001c`\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001b\u0010\"\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\b\u001a\u0004\b$\u0010%¨\u00066"}, d2 = {"Lid/anteraja/maa/agent/view/ui/claimrevamp/AmaTasksBsdFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentAmaTasksBsdBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentAmaTasksBsdBinding;", "binding$delegate", "Lkotlin/Lazy;", "lManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "getLManager", "()Landroidx/recyclerview/widget/LinearLayoutManager;", "setLManager", "(Landroidx/recyclerview/widget/LinearLayoutManager;)V", "listAdapter", "Lid/anteraja/maa/agent/view/adapter/AmaTasksBsdAdapter;", "phone", BuildConfig.FLAVOR, "getPhone", "()Ljava/lang/String;", "setPhone", "(Ljava/lang/String;)V", "rvListener", "id/anteraja/maa/agent/view/ui/claimrevamp/AmaTasksBsdFragment$rvListener$1", "Lid/anteraja/maa/agent/view/ui/claimrevamp/AmaTasksBsdFragment$rvListener$1;", "selectedItem", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaTask;", "Lkotlin/collections/ArrayList;", "getSelectedItem", "()Ljava/util/ArrayList;", "setSelectedItem", "(Ljava/util/ArrayList;)V", "viewModel", "Lid/anteraja/maa/agent/viewmodel/DropoffClaimViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/DropoffClaimViewModel;", "viewModel$delegate", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "initView", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "populateList", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class AmaTasksBsdFragment extends com.google.android.material.bottomsheet.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f14900a = {t.a(new r(t.b(AmaTasksBsdFragment.class), "binding", "getBinding()Lid/anteraja/maa/agent/databinding/FragmentAmaTasksBsdBinding;")), t.a(new r(t.b(AmaTasksBsdFragment.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/DropoffClaimViewModel;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LinearLayoutManager f14901b;
    private AmaTasksBsdAdapter e;
    private HashMap i;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f14902c = i.a(new g());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Lazy f14903d = ae.a(this, t.b(DropoffClaimViewModel.class), new a(this), new b(this));
    private ArrayList<MaaTask> f = new ArrayList<>();
    private String g = BuildConfig.FLAVOR;
    private final h h = new h();

    /* JADX INFO: Access modifiers changed from: private */
    public final gg n() {
        Lazy lazy = this.f14902c;
        KProperty kProperty = f14900a[0];
        return (gg) lazy.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DropoffClaimViewModel o() {
        Lazy lazy = this.f14903d;
        KProperty kProperty = f14900a[1];
        return (DropoffClaimViewModel) lazy.b();
    }

    public void m() {
        HashMap map = this.i;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.d, androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/agent/databinding/FragmentAmaTasksBsdBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class g extends Lambda implements Function0<gg> {
        g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final gg a() {
            return gg.a(AmaTasksBsdFragment.this.getLayoutInflater());
        }
    }

    public AmaTasksBsdFragment() {
    }

    public static final /* synthetic */ AmaTasksBsdAdapter a(AmaTasksBsdFragment amaTasksBsdFragment) {
        AmaTasksBsdAdapter amaTasksBsdAdapter = amaTasksBsdFragment.e;
        if (amaTasksBsdAdapter == null) {
            j.b("listAdapter");
        }
        return amaTasksBsdAdapter;
    }

    public final void a(ArrayList<MaaTask> arrayList) {
        j.c(arrayList, "<set-?>");
        this.f = arrayList;
    }

    public final ArrayList<MaaTask> g() {
        return this.f;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getG() {
        return this.g;
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.c(inflater, "inflater");
        gg ggVarN = n();
        j.a((Object) ggVarN, "binding");
        return ggVarN.a();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        o().j().b((Boolean) null);
        i();
        j();
        l();
    }

    public final void i() {
        k();
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("phoneNumber");
            if (string == null) {
                string = BuildConfig.FLAVOR;
            }
            this.g = string;
        }
        this.f14901b = new LinearLayoutManager(requireActivity());
        RecyclerView recyclerView = n().g;
        LinearLayoutManager linearLayoutManager = this.f14901b;
        if (linearLayoutManager == null) {
            j.b("lManager");
        }
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setHasFixedSize(true);
        AmaTasksBsdAdapter amaTasksBsdAdapter = this.e;
        if (amaTasksBsdAdapter == null) {
            j.b("listAdapter");
        }
        recyclerView.setAdapter(amaTasksBsdAdapter);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (view != null) {
                if (((CheckBox) view).isChecked()) {
                    AmaTasksBsdAdapter amaTasksBsdAdapterA = AmaTasksBsdFragment.a(AmaTasksBsdFragment.this);
                    ArrayList<MaaTask> arrayListA = AmaTasksBsdFragment.this.o().f().a();
                    if (arrayListA == null) {
                        j.a();
                    }
                    j.a((Object) arrayListA, "viewModel.aaTasksTemp.value!!");
                    amaTasksBsdAdapterA.b(arrayListA);
                    return;
                }
                AmaTasksBsdAdapter amaTasksBsdAdapterA2 = AmaTasksBsdFragment.a(AmaTasksBsdFragment.this);
                ArrayList<MaaTask> arrayListA2 = AmaTasksBsdFragment.this.o().f().a();
                if (arrayListA2 == null) {
                    j.a();
                }
                j.a((Object) arrayListA2, "viewModel.aaTasksTemp.value!!");
                amaTasksBsdAdapterA2.c(arrayListA2);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.widget.CheckBox");
        }
    }

    public final void j() {
        n().f11457b.setOnClickListener(new c());
        n().f11456a.setOnClickListener(new d());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            AmaTasksBsdFragment.this.a(new ArrayList<>());
            ArrayList<MaaTask> arrayListG = AmaTasksBsdFragment.this.g();
            ArrayList<MaaTask> arrayListA = AmaTasksBsdFragment.a(AmaTasksBsdFragment.this).a();
            if (arrayListA != null) {
                arrayListG.addAll(w.c(arrayListA));
                AmaTasksBsdFragment.this.o().a(AmaTasksBsdFragment.this.g(), AmaTasksBsdFragment.this.getG());
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.MutableList<id.anteraja.maa.agent.model.MaaTask>");
        }
    }

    public final void k() {
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        j.a((Object) fVarRequireActivity, "requireActivity()");
        this.e = new AmaTasksBsdAdapter(fVarRequireActivity, this.h);
        if (o().f().a() == null || !(!r0.isEmpty())) {
            return;
        }
        AmaTasksBsdAdapter amaTasksBsdAdapter = this.e;
        if (amaTasksBsdAdapter == null) {
            j.b("listAdapter");
        }
        ArrayList<MaaTask> arrayListA = o().f().a();
        if (arrayListA == null) {
            j.a();
        }
        j.a((Object) arrayListA, "viewModel.aaTasksTemp.value!!");
        amaTasksBsdAdapter.a(arrayListA);
        FontButton fontButton = n().f11456a;
        j.a((Object) fontButton, "binding.btnSubmit");
        fontButton.setEnabled(true);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f14904a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.fragment.app.e eVar) {
            super(0);
            this.f14904a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ai a() {
            androidx.fragment.app.f fVarRequireActivity = this.f14904a.requireActivity();
            j.a((Object) fVarRequireActivity, "requireActivity()");
            ai viewModelStore = fVarRequireActivity.getViewModelStore();
            j.a((Object) viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<ah.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f14905a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(androidx.fragment.app.e eVar) {
            super(0);
            this.f14905a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ah.b a() {
            androidx.fragment.app.f fVarRequireActivity = this.f14905a.requireActivity();
            j.a((Object) fVarRequireActivity, "requireActivity()");
            ah.b defaultViewModelProviderFactory = fVarRequireActivity.getDefaultViewModelProviderFactory();
            j.a((Object) defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012.\u0010\u0002\u001a*\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005 \u0006*\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lkotlin/Pair;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements x<Pair<? extends String, ? extends Boolean>> {
        e() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Pair<String, Boolean> pair) {
            Boolean boolB = pair.b();
            if (boolB != null) {
                if (boolB.booleanValue()) {
                    AmaTasksBsdFragment.this.a();
                    return;
                }
                UiHelper uiHelper = UiHelper.f16652a;
                Context contextRequireContext = AmaTasksBsdFragment.this.requireContext();
                j.a((Object) contextRequireContext, "requireContext()");
                CoordinatorLayout coordinatorLayout = AmaTasksBsdFragment.this.n().f11459d;
                j.a((Object) coordinatorLayout, "binding.clToast");
                CoordinatorLayout coordinatorLayout2 = coordinatorLayout;
                String strA = pair.a();
                if (strA == null) {
                    strA = BuildConfig.FLAVOR;
                }
                uiHelper.b(contextRequireContext, coordinatorLayout2, strA);
                AmaTasksBsdFragment.this.o().m().b(new Pair<>(null, null));
            }
        }
    }

    public final void l() {
        o().m().a(getViewLifecycleOwner(), new e());
        o().j().a(getViewLifecycleOwner(), new f());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements x<Boolean> {
        f() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            if (bool == null) {
                FontButton fontButton = AmaTasksBsdFragment.this.n().f11456a;
                j.a((Object) fontButton, "binding.btnSubmit");
                fontButton.setEnabled(false);
                return;
            }
            if (bool.booleanValue()) {
                FontButton fontButton2 = AmaTasksBsdFragment.this.n().f11456a;
                j.a((Object) fontButton2, "binding.btnSubmit");
                fontButton2.setText(BuildConfig.FLAVOR);
                FontButton fontButton3 = AmaTasksBsdFragment.this.n().f11456a;
                j.a((Object) fontButton3, "binding.btnSubmit");
                fontButton3.setEnabled(false);
                ProgressBar progressBar = AmaTasksBsdFragment.this.n().f;
                j.a((Object) progressBar, "binding.loading");
                progressBar.setVisibility(0);
                return;
            }
            FontButton fontButton4 = AmaTasksBsdFragment.this.n().f11456a;
            j.a((Object) fontButton4, "binding.btnSubmit");
            fontButton4.setText("Klaim paket");
            FontButton fontButton5 = AmaTasksBsdFragment.this.n().f11456a;
            j.a((Object) fontButton5, "binding.btnSubmit");
            fontButton5.setEnabled(true);
            ProgressBar progressBar2 = AmaTasksBsdFragment.this.n().f;
            j.a((Object) progressBar2, "binding.loading");
            progressBar2.setVisibility(8);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\t"}, d2 = {"id/anteraja/maa/agent/view/ui/claimrevamp/AmaTasksBsdFragment$rvListener$1", "Lid/anteraja/maa/agent/view/adapter/AmaTasksBsdAdapter$AmaTaskBsdListener;", "onCheckItem", BuildConfig.FLAVOR, "position", BuildConfig.FLAVOR, "isAllCheck", BuildConfig.FLAVOR, "isChecked", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class h implements AmaTasksBsdAdapter.a {
        h() {
        }

        @Override // id.anteraja.maa.agent.view.adapter.AmaTasksBsdAdapter.a
        public void a(int i, boolean z, boolean z2) {
            AmaTasksBsdFragment.this.a(new ArrayList<>());
            ArrayList<MaaTask> arrayListG = AmaTasksBsdFragment.this.g();
            ArrayList<MaaTask> arrayListA = AmaTasksBsdFragment.a(AmaTasksBsdFragment.this).a();
            if (arrayListA != null) {
                arrayListG.addAll(w.c(arrayListA));
                CheckBox checkBox = AmaTasksBsdFragment.this.n().f11457b;
                j.a((Object) checkBox, "binding.cbAll");
                checkBox.setChecked(z);
                FontButton fontButton = AmaTasksBsdFragment.this.n().f11456a;
                j.a((Object) fontButton, "binding.btnSubmit");
                fontButton.setEnabled(z2);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.MutableList<id.anteraja.maa.agent.model.MaaTask>");
        }
    }
}
