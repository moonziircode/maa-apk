package id.anteraja.maa.agent.view.ui.createorder;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ae;
import androidx.lifecycle.ah;
import androidx.lifecycle.x;
import androidx.navigation.v;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.hv;
import id.anteraja.maa.agent.model.MaaTariff;
import id.anteraja.maa.agent.view.adapter.MaaDurationListAdapter;
import id.anteraja.maa.agent.viewmodel.MaaCreateOrderViewModel;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Q\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\f\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0016\u001a\u00020\u0017H\u0002J\b\u0010\u0018\u001a\u00020\u0017H\u0002J\b\u0010\u0019\u001a\u00020\u0017H\u0002J&\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\b\u0010\"\u001a\u00020\u0017H\u0016J\u001a\u0010#\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\u001b2\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\b\u0010%\u001a\u00020\u0017H\u0002J\b\u0010&\u001a\u00020\u0017H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0010\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lid/anteraja/maa/agent/view/ui/createorder/MaaCreateOrderDurationFragment;", "Landroidx/fragment/app/Fragment;", "()V", "adapterDuration", "Lid/anteraja/maa/agent/view/adapter/MaaDurationListAdapter;", "binding", "Lid/anteraja/maa/agent/databinding/FragmentMaaCreateOrderDurationBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentMaaCreateOrderDurationBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/FragmentMaaCreateOrderDurationBinding;)V", "listener", "id/anteraja/maa/agent/view/ui/createorder/MaaCreateOrderDurationFragment$listener$1", "Lid/anteraja/maa/agent/view/ui/createorder/MaaCreateOrderDurationFragment$listener$1;", "mFirebaseAnalytics", "Lcom/google/firebase/analytics/FirebaseAnalytics;", "getMFirebaseAnalytics", "()Lcom/google/firebase/analytics/FirebaseAnalytics;", "setMFirebaseAnalytics", "(Lcom/google/firebase/analytics/FirebaseAnalytics;)V", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaCreateOrderViewModel;", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "initView", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "onViewCreated", "view", "populateList", "sendLogEvent", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaCreateOrderDurationFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public hv f15042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MaaCreateOrderViewModel f15043b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MaaDurationListAdapter f15044c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private FirebaseAnalytics f15045d;
    private final g e = new g();
    private HashMap f;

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

    public static final /* synthetic */ MaaCreateOrderViewModel a(MaaCreateOrderDurationFragment maaCreateOrderDurationFragment) {
        MaaCreateOrderViewModel maaCreateOrderViewModel = maaCreateOrderDurationFragment.f15043b;
        if (maaCreateOrderViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaCreateOrderViewModel;
    }

    public static final /* synthetic */ MaaDurationListAdapter c(MaaCreateOrderDurationFragment maaCreateOrderDurationFragment) {
        MaaDurationListAdapter maaDurationListAdapter = maaCreateOrderDurationFragment.f15044c;
        if (maaDurationListAdapter == null) {
            kotlin.jvm.internal.j.b("adapterDuration");
        }
        return maaDurationListAdapter;
    }

    public final hv a() {
        hv hvVar = this.f15042a;
        if (hvVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return hvVar;
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        ae aeVarA = new ah(requireActivity()).a(MaaCreateOrderViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(requir…derViewModel::class.java)");
        this.f15043b = (MaaCreateOrderViewModel) aeVarA;
        hv hvVarA = hv.a(inflater, container, false);
        kotlin.jvm.internal.j.a((Object) hvVarA, "FragmentMaaCreateOrderDu…flater, container, false)");
        this.f15042a = hvVarA;
        if (hvVarA == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return hvVarA.d();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.f15045d = FirebaseAnalytics.getInstance(requireActivity());
        c();
        d();
        e();
    }

    private final void c() {
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        this.f15044c = new MaaDurationListAdapter(fVarRequireActivity, new ArrayList(), this.e);
        hv hvVar = this.f15042a;
        if (hvVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        RecyclerView recyclerView = hvVar.h;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
        MaaDurationListAdapter maaDurationListAdapter = this.f15044c;
        if (maaDurationListAdapter == null) {
            kotlin.jvm.internal.j.b("adapterDuration");
        }
        recyclerView.setAdapter(maaDurationListAdapter);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaCreateOrderDurationFragment.this.requireActivity().onBackPressed();
        }
    }

    private final void d() {
        hv hvVar = this.f15042a;
        if (hvVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        hvVar.f11566c.setOnClickListener(new a());
        hv hvVar2 = this.f15042a;
        if (hvVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        hvVar2.f11567d.setOnClickListener(new b());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (MaaCreateOrderDurationFragment.a(MaaCreateOrderDurationFragment.this).bg()) {
                MaaCreateOrderDurationFragment.a(MaaCreateOrderDurationFragment.this).br();
                MaaCreateOrderDurationFragment.a(MaaCreateOrderDurationFragment.this).bx();
                if (MaaCreateOrderDurationFragment.a(MaaCreateOrderDurationFragment.this).getK() != null) {
                    MaaCreateOrderDurationFragment.a(MaaCreateOrderDurationFragment.this).bu();
                    MaaCreateOrderDurationFragment.this.f();
                    if (MaaCreateOrderDurationFragment.a(MaaCreateOrderDurationFragment.this).aN()) {
                        MaaCreateOrderDurationFragment.a(MaaCreateOrderDurationFragment.this).bM();
                        androidx.navigation.o oVarC = id.anteraja.maa.agent.view.ui.createorder.a.c();
                        kotlin.jvm.internal.j.a((Object) oVarC, "MaaCreateOrderDurationFr…mOrderListFragmentFirst()");
                        v.a(view).a(oVarC);
                        MaaCreateOrderDurationFragment.a(MaaCreateOrderDurationFragment.this).a(false);
                        return;
                    }
                    MaaCreateOrderDurationFragment.a(MaaCreateOrderDurationFragment.this).bM();
                    androidx.navigation.o oVarD = id.anteraja.maa.agent.view.ui.createorder.a.d();
                    kotlin.jvm.internal.j.a((Object) oVarD, "MaaCreateOrderDurationFr…atformOrderListFragment()");
                    v.a(view).a(oVarD);
                    return;
                }
                MaaCreateOrderDurationFragment.a(MaaCreateOrderDurationFragment.this).bt();
                if (MaaCreateOrderDurationFragment.a(MaaCreateOrderDurationFragment.this).aN()) {
                    androidx.navigation.o oVarA = id.anteraja.maa.agent.view.ui.createorder.a.a();
                    kotlin.jvm.internal.j.a((Object) oVarA, "MaaCreateOrderDurationFr…oOrderListFragmentFirst()");
                    v.a(view).a(oVarA);
                    MaaCreateOrderDurationFragment.a(MaaCreateOrderDurationFragment.this).a(false);
                } else {
                    androidx.navigation.o oVarB = id.anteraja.maa.agent.view.ui.createorder.a.b();
                    kotlin.jvm.internal.j.a((Object) oVarB, "MaaCreateOrderDurationFr…mentToOrderListFragment()");
                    v.a(view).a(oVarB);
                }
                MaaCreateOrderDurationFragment.this.f();
                return;
            }
            UiHelper uiHelper = UiHelper.f16652a;
            ConstraintLayout constraintLayout = MaaCreateOrderDurationFragment.this.a().e;
            kotlin.jvm.internal.j.a((Object) constraintLayout, "binding.clCreateOrder");
            ConstraintLayout constraintLayout2 = constraintLayout;
            String strA = MaaCreateOrderDurationFragment.a(MaaCreateOrderDurationFragment.this).aK().a();
            if (strA == null) {
                kotlin.jvm.internal.j.a();
            }
            kotlin.jvm.internal.j.a((Object) strA, "viewModel.errDuration.value!!");
            uiHelper.a(constraintLayout2, strA);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "error", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class c<T> implements x<String> {
        c() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            UiHelper uiHelper = UiHelper.f16652a;
            View viewD = MaaCreateOrderDurationFragment.this.a().d();
            kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
            String strA = MaaCreateOrderDurationFragment.a(MaaCreateOrderDurationFragment.this).g().a();
            if (strA == null) {
                kotlin.jvm.internal.j.a();
            }
            kotlin.jvm.internal.j.a((Object) strA, "viewModel.errorMessage.value!!");
            uiHelper.a(viewD, strA);
        }
    }

    private final void e() {
        MaaCreateOrderViewModel maaCreateOrderViewModel = this.f15043b;
        if (maaCreateOrderViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        MaaCreateOrderDurationFragment maaCreateOrderDurationFragment = this;
        maaCreateOrderViewModel.g().a(maaCreateOrderDurationFragment, new c());
        MaaCreateOrderViewModel maaCreateOrderViewModel2 = this.f15043b;
        if (maaCreateOrderViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaCreateOrderViewModel2.af().a(maaCreateOrderDurationFragment, new d());
        MaaCreateOrderViewModel maaCreateOrderViewModel3 = this.f15043b;
        if (maaCreateOrderViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaCreateOrderViewModel3.ag().a(maaCreateOrderDurationFragment, new e());
        MaaCreateOrderViewModel maaCreateOrderViewModel4 = this.f15043b;
        if (maaCreateOrderViewModel4 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaCreateOrderViewModel4.ak().a(maaCreateOrderDurationFragment, new f());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u000120\u0010\u0002\u001a,\u0012\u0004\u0012\u00020\u0004 \u0006*\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00050\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaTariff;", "Lkotlin/collections/ArrayList;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements x<ArrayList<MaaTariff>> {
        d() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(ArrayList<MaaTariff> arrayList) {
            if (arrayList != null) {
                ArrayList<MaaTariff> arrayList2 = new ArrayList<>();
                for (T t : arrayList) {
                    if (kotlin.jvm.internal.j.a((Object) ((MaaTariff) t).getStatus(), (Object) "ACTIVE")) {
                        arrayList2.add(t);
                    }
                }
                MaaCreateOrderDurationFragment.c(MaaCreateOrderDurationFragment.this).a(arrayList2);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements x<String> {
        e() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (!(str2 == null || str2.length() == 0)) {
                FontTextView fontTextView = MaaCreateOrderDurationFragment.this.a().i;
                kotlin.jvm.internal.j.a((Object) fontTextView, "binding.serviceExceedTime");
                fontTextView.setText(MaaCreateOrderDurationFragment.this.getString(b.l.aH, MaaCreateOrderDurationFragment.a(MaaCreateOrderDurationFragment.this).y().a(), MaaCreateOrderDurationFragment.a(MaaCreateOrderDurationFragment.this).ag().a()));
                FontTextView fontTextView2 = MaaCreateOrderDurationFragment.this.a().i;
                kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.serviceExceedTime");
                fontTextView2.setVisibility(0);
                return;
            }
            FontTextView fontTextView3 = MaaCreateOrderDurationFragment.this.a().i;
            kotlin.jvm.internal.j.a((Object) fontTextView3, "binding.serviceExceedTime");
            fontTextView3.setVisibility(8);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements x<Boolean> {
        f() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                ProgressBar progressBar = MaaCreateOrderDurationFragment.this.a().g;
                kotlin.jvm.internal.j.a((Object) progressBar, "binding.progressBar");
                progressBar.setVisibility(0);
            } else {
                ProgressBar progressBar2 = MaaCreateOrderDurationFragment.this.a().g;
                kotlin.jvm.internal.j.a((Object) progressBar2, "binding.progressBar");
                progressBar2.setVisibility(8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
        Bundle bundle = new Bundle();
        MaaCreateOrderViewModel maaCreateOrderViewModel = this.f15043b;
        if (maaCreateOrderViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        MaaTariff maaTariffA = maaCreateOrderViewModel.c().a();
        bundle.putString("service_type", maaTariffA != null ? maaTariffA.getProductName() : null);
        FirebaseAnalytics firebaseAnalytics = this.f15045d;
        if (firebaseAnalytics != null) {
            firebaseAnalytics.a("confirm_service_type", bundle);
        }
    }

    private final void g() {
        MaaCreateOrderViewModel maaCreateOrderViewModel = this.f15043b;
        if (maaCreateOrderViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaCreateOrderViewModel.aV();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"id/anteraja/maa/agent/view/ui/createorder/MaaCreateOrderDurationFragment$listener$1", "Lid/anteraja/maa/agent/view/adapter/MaaDurationListAdapter$DurationListener;", "onSelectDisableDuration", BuildConfig.FLAVOR, "onSelectDuration", "tariff", "Lid/anteraja/maa/agent/model/MaaTariff;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class g implements MaaDurationListAdapter.a {
        @Override // id.anteraja.maa.agent.view.adapter.MaaDurationListAdapter.a
        public void a() {
        }

        g() {
        }

        @Override // id.anteraja.maa.agent.view.adapter.MaaDurationListAdapter.a
        public void a(MaaTariff maaTariff) {
            kotlin.jvm.internal.j.c(maaTariff, "tariff");
            MaaCreateOrderDurationFragment.a(MaaCreateOrderDurationFragment.this).a(maaTariff);
        }
    }

    @Override // androidx.fragment.app.e
    public void onResume() {
        super.onResume();
        g();
    }
}
