package id.anteraja.maa.agent.view.ui.createorder;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.ae;
import androidx.lifecycle.ah;
import androidx.lifecycle.p;
import androidx.lifecycle.x;
import androidx.navigation.v;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.hz;
import id.anteraja.maa.agent.model.SenderRecipient;
import id.anteraja.maa.agent.model.request.MaaCreateBizaTaskReqBody;
import id.anteraja.maa.agent.view.adapter.PlatformCreateOrderListAdapter;
import id.anteraja.maa.agent.view.ui.MaaDropoffTasklistActivity;
import id.anteraja.maa.agent.view.ui.editorder.MaaEditOrderActivity;
import id.anteraja.maa.agent.viewmodel.MaaCreateOrderViewModel;
import id.anteraja.maa.common.utils.Button;
import id.anteraja.maa.common.utils.CustomDialogListener;
import id.anteraja.maa.common.utils.CustomNoIconDialogListener;
import id.anteraja.maa.common.utils.StringUtils;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.common.utils.ui.FontTextView;
import id.anteraja.maa.common.utils.w;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TypeCastException;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000}\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0005\u0010\u0013\u0016\u001f\"\u0018\u0000 A2\u00020\u0001:\u0001AB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010&\u001a\u00020'H\u0002J\b\u0010(\u001a\u00020'H\u0002J\b\u0010)\u001a\u00020'H\u0002J\b\u0010*\u001a\u00020'H\u0002J\b\u0010+\u001a\u00020'H\u0002J\"\u0010,\u001a\u00020'2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020.2\b\u00100\u001a\u0004\u0018\u000101H\u0016J\u0010\u00102\u001a\u00020'2\u0006\u00103\u001a\u000204H\u0016J&\u00105\u001a\u0004\u0018\u0001062\u0006\u00107\u001a\u0002082\b\u00109\u001a\u0004\u0018\u00010:2\b\u0010;\u001a\u0004\u0018\u00010<H\u0016J\u001a\u0010=\u001a\u00020'2\u0006\u0010>\u001a\u0002062\b\u0010;\u001a\u0004\u0018\u00010<H\u0016J\b\u0010?\u001a\u00020'H\u0002J\b\u0010@\u001a\u00020'H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0010\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0011R\u0010\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0014R\u0010\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0017R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0010\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010 R\u0010\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0004\n\u0002\u0010#R\u000e\u0010$\u001a\u00020%X\u0082.¢\u0006\u0002\n\u0000¨\u0006B"}, d2 = {"Lid/anteraja/maa/agent/view/ui/createorder/PlatformCreateOrderListFragment;", "Landroidx/fragment/app/Fragment;", "()V", "adapterList", "Lid/anteraja/maa/agent/view/adapter/PlatformCreateOrderListAdapter;", "getAdapterList", "()Lid/anteraja/maa/agent/view/adapter/PlatformCreateOrderListAdapter;", "setAdapterList", "(Lid/anteraja/maa/agent/view/adapter/PlatformCreateOrderListAdapter;)V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentMaaCreateOrderListBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentMaaCreateOrderListBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/FragmentMaaCreateOrderListBinding;)V", "confirmListener", "id/anteraja/maa/agent/view/ui/createorder/PlatformCreateOrderListFragment$confirmListener$1", "Lid/anteraja/maa/agent/view/ui/createorder/PlatformCreateOrderListFragment$confirmListener$1;", "deleteListener", "id/anteraja/maa/agent/view/ui/createorder/PlatformCreateOrderListFragment$deleteListener$1", "Lid/anteraja/maa/agent/view/ui/createorder/PlatformCreateOrderListFragment$deleteListener$1;", "exitListener", "id/anteraja/maa/agent/view/ui/createorder/PlatformCreateOrderListFragment$exitListener$1", "Lid/anteraja/maa/agent/view/ui/createorder/PlatformCreateOrderListFragment$exitListener$1;", "mFirebaseAnalytics", "Lcom/google/firebase/analytics/FirebaseAnalytics;", "getMFirebaseAnalytics", "()Lcom/google/firebase/analytics/FirebaseAnalytics;", "setMFirebaseAnalytics", "(Lcom/google/firebase/analytics/FirebaseAnalytics;)V", "orderListener", "id/anteraja/maa/agent/view/ui/createorder/PlatformCreateOrderListFragment$orderListener$1", "Lid/anteraja/maa/agent/view/ui/createorder/PlatformCreateOrderListFragment$orderListener$1;", "rejectedListener", "id/anteraja/maa/agent/view/ui/createorder/PlatformCreateOrderListFragment$rejectedListener$1", "Lid/anteraja/maa/agent/view/ui/createorder/PlatformCreateOrderListFragment$rejectedListener$1;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaCreateOrderViewModel;", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "createExitDialog", "deleteOrderList", "initView", "onActivityResult", "requestCode", BuildConfig.FLAVOR, "resultCode", "data", "Landroid/content/Intent;", "onAttach", "context", "Landroid/content/Context;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "sendLogEvent", "showDialogRejected", "Companion", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class PlatformCreateOrderListFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f15152c = new a(null);
    private static int k = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public hz f15153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public PlatformCreateOrderListAdapter f15154b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MaaCreateOrderViewModel f15155d;
    private FirebaseAnalytics e;
    private final n f = new n();
    private final j g = new j();
    private final k h = new k();
    private final l i = new l();
    private final o j = new o();
    private HashMap l;

    public void c() {
        HashMap map = this.l;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        c();
    }

    public static final /* synthetic */ MaaCreateOrderViewModel b(PlatformCreateOrderListFragment platformCreateOrderListFragment) {
        MaaCreateOrderViewModel maaCreateOrderViewModel = platformCreateOrderListFragment.f15155d;
        if (maaCreateOrderViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaCreateOrderViewModel;
    }

    public final hz a() {
        hz hzVar = this.f15153a;
        if (hzVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return hzVar;
    }

    public final PlatformCreateOrderListAdapter b() {
        PlatformCreateOrderListAdapter platformCreateOrderListAdapter = this.f15154b;
        if (platformCreateOrderListAdapter == null) {
            kotlin.jvm.internal.j.b("adapterList");
        }
        return platformCreateOrderListAdapter;
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/ui/createorder/PlatformCreateOrderListFragment$Companion;", BuildConfig.FLAVOR, "()V", "selectedPosition", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        ae aeVarA = new ah(requireActivity()).a(MaaCreateOrderViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(requir…derViewModel::class.java)");
        this.f15155d = (MaaCreateOrderViewModel) aeVarA;
        hz hzVarA = hz.a(inflater, container, false);
        kotlin.jvm.internal.j.a((Object) hzVarA, "FragmentMaaCreateOrderLi…flater, container, false)");
        this.f15153a = hzVarA;
        if (hzVarA == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        MaaCreateOrderViewModel maaCreateOrderViewModel = this.f15155d;
        if (maaCreateOrderViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        hzVarA.a(maaCreateOrderViewModel);
        hz hzVar = this.f15153a;
        if (hzVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        hzVar.a((p) this);
        hz hzVar2 = this.f15153a;
        if (hzVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return hzVar2.d();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.e = FirebaseAnalytics.getInstance(requireActivity());
        d();
        e();
        f();
    }

    private final void d() {
        this.f15154b = new PlatformCreateOrderListAdapter(new ArrayList(), this.f);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PlatformCreateOrderListFragment.this.requireActivity().onBackPressed();
        }
    }

    private final void e() {
        hz hzVar = this.f15153a;
        if (hzVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        hzVar.f11582c.setOnClickListener(new b());
        hz hzVar2 = this.f15153a;
        if (hzVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        RecyclerView recyclerView = hzVar2.j;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
        PlatformCreateOrderListAdapter platformCreateOrderListAdapter = this.f15154b;
        if (platformCreateOrderListAdapter == null) {
            kotlin.jvm.internal.j.b("adapterList");
        }
        recyclerView.setAdapter(platformCreateOrderListAdapter);
        hz hzVar3 = this.f15153a;
        if (hzVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        hzVar3.f11583d.setOnClickListener(new c());
        hz hzVar4 = this.f15153a;
        if (hzVar4 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        hzVar4.h.setOnClickListener(new d());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            androidx.fragment.app.f fVarRequireActivity = PlatformCreateOrderListFragment.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            androidx.fragment.app.f fVar = fVarRequireActivity;
            Integer numValueOf = Integer.valueOf(b.e.v);
            String string = PlatformCreateOrderListFragment.this.getString(b.l.by);
            kotlin.jvm.internal.j.a((Object) string, "getString(R.string.maa_msg_confirm_order)");
            String string2 = PlatformCreateOrderListFragment.this.getString(b.l.C);
            kotlin.jvm.internal.j.a((Object) string2, "getString(R.string.maa_btn_yes)");
            String string3 = PlatformCreateOrderListFragment.this.getString(b.l.z);
            kotlin.jvm.internal.j.a((Object) string3, "getString(R.string.maa_btn_no)");
            id.anteraja.maa.common.utils.m.b(fVar, true, numValueOf, string, string2, string3, false, PlatformCreateOrderListFragment.this.g);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PlatformCreateOrderListFragment.b(PlatformCreateOrderListFragment.this).aY();
            PlatformCreateOrderListFragment.b(PlatformCreateOrderListFragment.this).bx();
            androidx.navigation.o oVarA = id.anteraja.maa.agent.view.ui.createorder.k.a();
            kotlin.jvm.internal.j.a((Object) oVarA, "PlatformCreateOrderListF…mentToRecipientFragment()");
            v.a(view).a(oVarA);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "error", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements x<String> {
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
            View viewD = PlatformCreateOrderListFragment.this.a().d();
            kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
            String strA = PlatformCreateOrderListFragment.b(PlatformCreateOrderListFragment.this).g().a();
            if (strA == null) {
                kotlin.jvm.internal.j.a();
            }
            kotlin.jvm.internal.j.a((Object) strA, "viewModel.errorMessage.value!!");
            uiHelper.a(viewD, strA);
        }
    }

    private final void f() {
        MaaCreateOrderViewModel maaCreateOrderViewModel = this.f15155d;
        if (maaCreateOrderViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaCreateOrderViewModel.g().a(getViewLifecycleOwner(), new e());
        MaaCreateOrderViewModel maaCreateOrderViewModel2 = this.f15155d;
        if (maaCreateOrderViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaCreateOrderViewModel2.f().a(getViewLifecycleOwner(), new f());
        MaaCreateOrderViewModel maaCreateOrderViewModel3 = this.f15155d;
        if (maaCreateOrderViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaCreateOrderViewModel3.aj().a(getViewLifecycleOwner(), new g());
        MaaCreateOrderViewModel maaCreateOrderViewModel4 = this.f15155d;
        if (maaCreateOrderViewModel4 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaCreateOrderViewModel4.b().a(getViewLifecycleOwner(), new h());
        MaaCreateOrderViewModel maaCreateOrderViewModel5 = this.f15155d;
        if (maaCreateOrderViewModel5 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaCreateOrderViewModel5.i().a(getViewLifecycleOwner(), new i());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u000120\u0010\u0002\u001a,\u0012\u0004\u0012\u00020\u0004 \u0006*\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00050\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/request/MaaCreateBizaTaskReqBody;", "Lkotlin/collections/ArrayList;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements x<ArrayList<MaaCreateBizaTaskReqBody>> {
        f() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(ArrayList<MaaCreateBizaTaskReqBody> arrayList) {
            if (arrayList.isEmpty()) {
                PlatformCreateOrderListFragment.this.requireActivity().finish();
                return;
            }
            PlatformCreateOrderListAdapter platformCreateOrderListAdapterB = PlatformCreateOrderListFragment.this.b();
            kotlin.jvm.internal.j.a((Object) arrayList, "it");
            platformCreateOrderListAdapterB.a(arrayList);
            PlatformCreateOrderListFragment.b(PlatformCreateOrderListFragment.this).bj();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "result", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements x<Boolean> {
        g() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            PlatformCreateOrderListFragment.this.g();
            kotlin.jvm.internal.j.a((Object) bool, "result");
            if (bool.booleanValue()) {
                PlatformCreateOrderListFragment.this.requireActivity().startActivity(new Intent(PlatformCreateOrderListFragment.this.getContext(), (Class<?>) MaaDropoffTasklistActivity.class));
                PlatformCreateOrderListFragment.this.requireActivity().finish();
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "shipper", "Lid/anteraja/maa/agent/model/SenderRecipient;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class h<T> implements x<SenderRecipient> {
        h() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(SenderRecipient senderRecipient) {
            FontTextView fontTextView = PlatformCreateOrderListFragment.this.a().n;
            kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvSenderName");
            fontTextView.setText(PlatformCreateOrderListFragment.this.getString(b.l.bk, senderRecipient.getName()));
            FontTextView fontTextView2 = PlatformCreateOrderListFragment.this.a().m;
            kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.tvPhone");
            fontTextView2.setText(StringUtils.f16651a.e(senderRecipient.getPhone()));
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class i<T> implements x<String> {
        i() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            PlatformCreateOrderListFragment.this.j();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g() {
        Bundle bundle = new Bundle();
        FirebaseAnalytics firebaseAnalytics = this.e;
        if (firebaseAnalytics != null) {
            firebaseAnalytics.a("confirm_order", bundle);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"id/anteraja/maa/agent/view/ui/createorder/PlatformCreateOrderListFragment$orderListener$1", "Lid/anteraja/maa/agent/view/adapter/PlatformCreateOrderListAdapter$InformasiOrderListener;", "onDeleteListener", BuildConfig.FLAVOR, "position", BuildConfig.FLAVOR, "onEditListener", "task", "Lid/anteraja/maa/agent/model/request/MaaCreateBizaTaskReqBody;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class n implements PlatformCreateOrderListAdapter.a {
        n() {
        }

        @Override // id.anteraja.maa.agent.view.adapter.PlatformCreateOrderListAdapter.a
        public void a(int i, MaaCreateBizaTaskReqBody maaCreateBizaTaskReqBody) {
            kotlin.jvm.internal.j.c(maaCreateBizaTaskReqBody, "task");
            androidx.fragment.app.f fVarRequireActivity = PlatformCreateOrderListFragment.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            Intent intentC = w.c(fVarRequireActivity, MaaEditOrderActivity.class);
            intentC.putExtra("position", i);
            intentC.putExtra("task", maaCreateBizaTaskReqBody);
            intentC.putExtra("MAA_MAA", true);
            intentC.putExtra("clientInfo", new com.google.gson.f().a(PlatformCreateOrderListFragment.b(PlatformCreateOrderListFragment.this).getK()));
            PlatformCreateOrderListFragment.this.startActivityForResult(intentC, 1005);
        }

        @Override // id.anteraja.maa.agent.view.adapter.PlatformCreateOrderListAdapter.a
        public void a(int i) {
            PlatformCreateOrderListFragment.k = i;
            androidx.fragment.app.f fVarRequireActivity = PlatformCreateOrderListFragment.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            androidx.fragment.app.f fVar = fVarRequireActivity;
            Integer numValueOf = Integer.valueOf(b.e.I);
            String string = PlatformCreateOrderListFragment.this.getString(b.l.bC);
            kotlin.jvm.internal.j.a((Object) string, "getString(R.string.maa_msg_delete_order)");
            String string2 = PlatformCreateOrderListFragment.this.getString(b.l.C);
            kotlin.jvm.internal.j.a((Object) string2, "getString(R.string.maa_btn_yes)");
            String string3 = PlatformCreateOrderListFragment.this.getString(b.l.z);
            kotlin.jvm.internal.j.a((Object) string3, "getString(R.string.maa_btn_no)");
            id.anteraja.maa.common.utils.m.b(fVar, true, numValueOf, string, string2, string3, false, PlatformCreateOrderListFragment.this.h);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/createorder/PlatformCreateOrderListFragment$confirmListener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class j implements CustomDialogListener {
        j() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (id.anteraja.maa.agent.view.ui.createorder.j.$EnumSwitchMapping$0[button.ordinal()] != 1) {
                return;
            }
            PlatformCreateOrderListFragment.b(PlatformCreateOrderListFragment.this).aQ();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/createorder/PlatformCreateOrderListFragment$deleteListener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class k implements CustomDialogListener {
        k() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (id.anteraja.maa.agent.view.ui.createorder.j.$EnumSwitchMapping$1[button.ordinal()] != 1) {
                return;
            }
            PlatformCreateOrderListFragment.this.h();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        MaaCreateOrderViewModel maaCreateOrderViewModel = this.f15155d;
        if (maaCreateOrderViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaCreateOrderViewModel.b(k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        androidx.fragment.app.f fVar = fVarRequireActivity;
        SpannableString spannableString = new SpannableString(getString(b.l.bE));
        spannableString.setSpan(new StyleSpan(2), 31, spannableString.length(), 33);
        String string = getString(b.l.C);
        kotlin.jvm.internal.j.a((Object) string, "getString(R.string.maa_btn_yes)");
        String string2 = getString(b.l.z);
        kotlin.jvm.internal.j.a((Object) string2, "getString(R.string.maa_btn_no)");
        id.anteraja.maa.common.utils.m.b(fVar, true, (32 & 4) != 0 ? (Integer) null : null, spannableString, (32 & 16) != 0 ? "Yes" : string, (32 & 32) != 0 ? "No" : string2, (32 & 64) != 0, this.i);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/createorder/PlatformCreateOrderListFragment$exitListener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class l implements CustomDialogListener {
        l() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (button == Button.YES) {
                PlatformCreateOrderListFragment.this.requireActivity().finish();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        androidx.fragment.app.f fVar = fVarRequireActivity;
        MaaCreateOrderViewModel maaCreateOrderViewModel = this.f15155d;
        if (maaCreateOrderViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        SpannableString spannableString = new SpannableString(maaCreateOrderViewModel.i().a());
        spannableString.setSpan(new StyleSpan(1), 0, 69, 33);
        id.anteraja.maa.common.utils.m.a((Activity) fVar, false, (CharSequence) str, (CharSequence) spannableString, "Tutup", BuildConfig.FLAVOR, true, (CustomNoIconDialogListener) this.j);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/createorder/PlatformCreateOrderListFragment$rejectedListener$1", "Lid/anteraja/maa/common/utils/CustomNoIconDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class o implements CustomNoIconDialogListener {
        o() {
        }

        @Override // id.anteraja.maa.common.utils.CustomNoIconDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (button == Button.YES) {
                PlatformCreateOrderListFragment.b(PlatformCreateOrderListFragment.this).i().b((String) null);
            }
        }
    }

    @Override // androidx.fragment.app.e
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1005 && resultCode == -1) {
            Integer numValueOf = data != null ? Integer.valueOf(data.getIntExtra("position", -1)) : null;
            MaaCreateOrderViewModel maaCreateOrderViewModel = this.f15155d;
            if (maaCreateOrderViewModel == null) {
                kotlin.jvm.internal.j.b("viewModel");
            }
            if (numValueOf == null) {
                kotlin.jvm.internal.j.a();
            }
            int iIntValue = numValueOf.intValue();
            Serializable serializableExtra = data.getSerializableExtra("onFinishUpdate");
            if (serializableExtra != null) {
                maaCreateOrderViewModel.a(iIntValue, (MaaCreateBizaTaskReqBody) serializableExtra);
                MaaCreateOrderViewModel maaCreateOrderViewModel2 = this.f15155d;
                if (maaCreateOrderViewModel2 == null) {
                    kotlin.jvm.internal.j.b("viewModel");
                }
                maaCreateOrderViewModel2.bv();
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.agent.model.request.MaaCreateBizaTaskReqBody");
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"id/anteraja/maa/agent/view/ui/createorder/PlatformCreateOrderListFragment$onAttach$callback$1", "Landroidx/activity/OnBackPressedCallback;", "handleOnBackPressed", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class m extends androidx.activity.c {
        m(boolean z) {
            super(z);
        }

        @Override // androidx.activity.c
        public void c() {
            PlatformCreateOrderListFragment.this.i();
        }
    }

    @Override // androidx.fragment.app.e
    public void onAttach(Context context) {
        kotlin.jvm.internal.j.c(context, "context");
        super.onAttach(context);
        m mVar = new m(true);
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        fVarRequireActivity.getOnBackPressedDispatcher().a(this, mVar);
    }
}
