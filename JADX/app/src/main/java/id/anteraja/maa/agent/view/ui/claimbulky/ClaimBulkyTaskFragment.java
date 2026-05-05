package id.anteraja.maa.agent.view.ui.claimbulky;

import android.app.Activity;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.fragment.app.ae;
import androidx.lifecycle.ah;
import androidx.lifecycle.ai;
import androidx.lifecycle.p;
import androidx.lifecycle.x;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b.gw;
import id.anteraja.maa.agent.model.response.TaskBulkyDetail;
import id.anteraja.maa.agent.view.adapter.BulkyOrderAdapter;
import id.anteraja.maa.agent.viewmodel.ClaimBulkyViewModel;
import id.anteraja.maa.common.utils.Button;
import id.anteraja.maa.common.utils.CustomNoIconDialogListener;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.t;
import kotlin.reflect.KProperty;
import kotlin.v;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000*\u0004\n\r\u0012\u0018\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001f\u001a\u00020 H\u0002J\b\u0010!\u001a\u00020 H\u0002J\b\u0010\"\u001a\u00020 H\u0002J&\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(2\b\u0010)\u001a\u0004\u0018\u00010*H\u0016J\u001a\u0010+\u001a\u00020 2\u0006\u0010,\u001a\u00020$2\b\u0010)\u001a\u0004\u0018\u00010*H\u0016J\u0010\u0010-\u001a\u00020 2\u0006\u0010.\u001a\u00020/H\u0002J\u0018\u00100\u001a\u00020 2\u0006\u0010.\u001a\u00020/2\u0006\u00101\u001a\u00020/H\u0002J\u0010\u00102\u001a\u00020 2\u0006\u0010.\u001a\u00020/H\u0002J$\u00103\u001a\u00020 *\u00020$2\b\b\u0002\u00104\u001a\u0002052\f\u00101\u001a\b\u0012\u0004\u0012\u00020 06H\u0002R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u0010\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0013R\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0016R\u0010\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0019R\u001b\u0010\u001a\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\b\u001a\u0004\b\u001c\u0010\u001d¨\u00067"}, d2 = {"Lid/anteraja/maa/agent/view/ui/claimbulky/ClaimBulkyTaskFragment;", "Landroidx/fragment/app/Fragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentClaimBulkyTaskBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentClaimBulkyTaskBinding;", "binding$delegate", "Lkotlin/Lazy;", "deleteListener", "id/anteraja/maa/agent/view/ui/claimbulky/ClaimBulkyTaskFragment$deleteListener$1", "Lid/anteraja/maa/agent/view/ui/claimbulky/ClaimBulkyTaskFragment$deleteListener$1;", "infoListener", "id/anteraja/maa/agent/view/ui/claimbulky/ClaimBulkyTaskFragment$infoListener$1", "Lid/anteraja/maa/agent/view/ui/claimbulky/ClaimBulkyTaskFragment$infoListener$1;", "listAdapter", "Lid/anteraja/maa/agent/view/adapter/BulkyOrderAdapter;", "listener", "id/anteraja/maa/agent/view/ui/claimbulky/ClaimBulkyTaskFragment$listener$1", "Lid/anteraja/maa/agent/view/ui/claimbulky/ClaimBulkyTaskFragment$listener$1;", "mPosition", BuildConfig.FLAVOR, "Ljava/lang/Integer;", "successListener", "id/anteraja/maa/agent/view/ui/claimbulky/ClaimBulkyTaskFragment$successListener$1", "Lid/anteraja/maa/agent/view/ui/claimbulky/ClaimBulkyTaskFragment$successListener$1;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/ClaimBulkyViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/ClaimBulkyViewModel;", "viewModel$delegate", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "initView", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "showConfirmDelete", "msg", BuildConfig.FLAVOR, "showDialogInfo", "action", "showDialogSuccess", "blockingClickListener", "debounceTime", BuildConfig.FLAVOR, "Lkotlin/Function0;", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class ClaimBulkyTaskFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f14801a = {t.a(new r(t.b(ClaimBulkyTaskFragment.class), "binding", "getBinding()Lid/anteraja/maa/agent/databinding/FragmentClaimBulkyTaskBinding;")), t.a(new r(t.b(ClaimBulkyTaskFragment.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/ClaimBulkyViewModel;"))};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private BulkyOrderAdapter f14804d;
    private Integer e;
    private HashMap j;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lazy f14802b = kotlin.i.a(new i());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f14803c = ae.a(this, t.b(ClaimBulkyViewModel.class), new a(this), new b(this));
    private final l f = new l();
    private final n g = new n();
    private final k h = new k();
    private final m i = new m();

    /* JADX INFO: Access modifiers changed from: private */
    public final gw b() {
        Lazy lazy = this.f14802b;
        KProperty kProperty = f14801a[0];
        return (gw) lazy.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ClaimBulkyViewModel c() {
        Lazy lazy = this.f14803c;
        KProperty kProperty = f14801a[1];
        return (ClaimBulkyViewModel) lazy.b();
    }

    public void a() {
        HashMap map = this.j;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        a();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "invoke"}, k = 3, mv = {1, 1, 15})
    static final class e extends Lambda implements Function0<v> {
        e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* synthetic */ v a() {
            b();
            return v.f17480a;
        }

        public final void b() {
            if (ClaimBulkyTaskFragment.this.c().b().a() != null) {
                ArrayList<TaskBulkyDetail> arrayListA = ClaimBulkyTaskFragment.this.c().b().a();
                if ((arrayListA != null ? arrayListA.size() : 0) > 0) {
                    ClaimBulkyTaskFragment.this.c().v();
                    return;
                } else {
                    ClaimBulkyTaskFragment.this.c().o().b("Mohon Tambah Order");
                    return;
                }
            }
            ClaimBulkyTaskFragment.this.c().o().b("Mohon Tambah Order");
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/agent/databinding/FragmentClaimBulkyTaskBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class i extends Lambda implements Function0<gw> {
        i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final gw a() {
            return gw.a(ClaimBulkyTaskFragment.this.getLayoutInflater());
        }
    }

    public ClaimBulkyTaskFragment() {
    }

    public static final /* synthetic */ BulkyOrderAdapter a(ClaimBulkyTaskFragment claimBulkyTaskFragment) {
        BulkyOrderAdapter bulkyOrderAdapter = claimBulkyTaskFragment.f14804d;
        if (bulkyOrderAdapter == null) {
            kotlin.jvm.internal.j.b("listAdapter");
        }
        return bulkyOrderAdapter;
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        gw gwVarB = b();
        kotlin.jvm.internal.j.a((Object) gwVarB, "binding");
        gwVarB.a(c());
        gw gwVarB2 = b();
        kotlin.jvm.internal.j.a((Object) gwVarB2, "binding");
        gwVarB2.a((p) this);
        gw gwVarB3 = b();
        kotlin.jvm.internal.j.a((Object) gwVarB3, "binding");
        return gwVarB3.d();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        d();
        e();
        f();
    }

    private final void d() {
        this.f14804d = new BulkyOrderAdapter(new ArrayList(), this.i);
        RecyclerView recyclerView = b().i;
        recyclerView.setLayoutManager(new LinearLayoutManager(requireActivity(), 1, false));
        BulkyOrderAdapter bulkyOrderAdapter = this.f14804d;
        if (bulkyOrderAdapter == null) {
            kotlin.jvm.internal.j.b("listAdapter");
        }
        recyclerView.setAdapter(bulkyOrderAdapter);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements x<String> {
        f() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            ClaimBulkyTaskFragment.this.a(str, "OK");
        }
    }

    private final void e() {
        c().o().a(getViewLifecycleOwner(), new f());
        c().b().a(getViewLifecycleOwner(), new g());
        c().p().a(getViewLifecycleOwner(), new h());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u000120\u0010\u0002\u001a,\u0012\u0004\u0012\u00020\u0004 \u0006*\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00050\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/response/TaskBulkyDetail;", "Lkotlin/collections/ArrayList;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements x<ArrayList<TaskBulkyDetail>> {
        g() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(ArrayList<TaskBulkyDetail> arrayList) {
            BulkyOrderAdapter bulkyOrderAdapterA = ClaimBulkyTaskFragment.a(ClaimBulkyTaskFragment.this);
            kotlin.jvm.internal.j.a((Object) arrayList, "it");
            bulkyOrderAdapterA.a(arrayList);
            FontTextView fontTextView = ClaimBulkyTaskFragment.this.b().g;
            kotlin.jvm.internal.j.a((Object) fontTextView, "binding.ftvOrderCount");
            fontTextView.setText("Total Order: " + arrayList.size());
            FontButton fontButton = ClaimBulkyTaskFragment.this.b().e;
            kotlin.jvm.internal.j.a((Object) fontButton, "binding.btnConfirm");
            fontButton.setText("Klaim " + arrayList.size() + " Order");
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f14805a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.fragment.app.e eVar) {
            super(0);
            this.f14805a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ai a() {
            androidx.fragment.app.f fVarRequireActivity = this.f14805a.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            ai viewModelStore = fVarRequireActivity.getViewModelStore();
            kotlin.jvm.internal.j.a((Object) viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<ah.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f14806a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(androidx.fragment.app.e eVar) {
            super(0);
            this.f14806a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ah.b a() {
            androidx.fragment.app.f fVarRequireActivity = this.f14806a.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            ah.b defaultViewModelProviderFactory = fVarRequireActivity.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.j.a((Object) defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class h<T> implements x<String> {
        h() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            Boolean boolA;
            String str2 = str;
            if ((str2 == null || str2.length() == 0) || (boolA = ClaimBulkyTaskFragment.this.c().s().a()) == null) {
                return;
            }
            kotlin.jvm.internal.j.a((Object) boolA, "status");
            if (boolA.booleanValue()) {
                ClaimBulkyTaskFragment claimBulkyTaskFragment = ClaimBulkyTaskFragment.this;
                String strA = claimBulkyTaskFragment.c().p().a();
                claimBulkyTaskFragment.a(strA != null ? strA : "Unknown Error");
            } else {
                ClaimBulkyTaskFragment claimBulkyTaskFragment2 = ClaimBulkyTaskFragment.this;
                String strA2 = claimBulkyTaskFragment2.c().p().a();
                claimBulkyTaskFragment2.a(strA2 != null ? strA2 : "Unknown Error", "Coba Lagi");
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ClaimBulkyTaskFragment.this.requireActivity().onBackPressed();
        }
    }

    private final void f() {
        b().f11510d.setOnClickListener(new c());
        b().f11509c.setOnClickListener(new d());
        FontButton fontButton = b().e;
        kotlin.jvm.internal.j.a((Object) fontButton, "binding.btnConfirm");
        a(this, fontButton, 0L, new e(), 1, null);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ClaimBulkyTaskFragment.this.requireActivity().onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, String str2) {
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        id.anteraja.maa.common.utils.m.a((Activity) fVarRequireActivity, false, (CharSequence) BuildConfig.FLAVOR, (CharSequence) str, str2, BuildConfig.FLAVOR, false, (CustomNoIconDialogListener) this.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str) {
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        id.anteraja.maa.common.utils.m.a((Activity) fVarRequireActivity, false, (CharSequence) BuildConfig.FLAVOR, (CharSequence) str, "Tutup", BuildConfig.FLAVOR, false, (CustomNoIconDialogListener) this.g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(String str) {
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        id.anteraja.maa.common.utils.m.a((Activity) fVarRequireActivity, true, (CharSequence) BuildConfig.FLAVOR, (CharSequence) str, "Iya", "Tidak", false, (CustomNoIconDialogListener) this.h);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/claimbulky/ClaimBulkyTaskFragment$infoListener$1", "Lid/anteraja/maa/common/utils/CustomNoIconDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class l implements CustomNoIconDialogListener {
        l() {
        }

        @Override // id.anteraja.maa.common.utils.CustomNoIconDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (button == Button.YES) {
                ClaimBulkyTaskFragment.this.c().C();
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/claimbulky/ClaimBulkyTaskFragment$successListener$1", "Lid/anteraja/maa/common/utils/CustomNoIconDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class n implements CustomNoIconDialogListener {
        n() {
        }

        @Override // id.anteraja.maa.common.utils.CustomNoIconDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (button == Button.YES) {
                ClaimBulkyTaskFragment.this.c().C();
                ClaimBulkyTaskFragment.this.requireActivity().finish();
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/claimbulky/ClaimBulkyTaskFragment$deleteListener$1", "Lid/anteraja/maa/common/utils/CustomNoIconDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class k implements CustomNoIconDialogListener {
        k() {
        }

        @Override // id.anteraja.maa.common.utils.CustomNoIconDialogListener
        public void a(Button button) {
            Integer num;
            kotlin.jvm.internal.j.c(button, "button");
            if (button != Button.YES || (num = ClaimBulkyTaskFragment.this.e) == null) {
                return;
            }
            ClaimBulkyTaskFragment.this.c().a(num.intValue());
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\t"}, d2 = {"id/anteraja/maa/agent/view/ui/claimbulky/ClaimBulkyTaskFragment$listener$1", "Lid/anteraja/maa/agent/view/adapter/BulkyOrderAdapter$ItemListListener;", "onDeleteListener", BuildConfig.FLAVOR, "task", "Lid/anteraja/maa/agent/model/response/TaskBulkyDetail;", "position", BuildConfig.FLAVOR, "onDetailClickedListener", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class m implements BulkyOrderAdapter.a {
        m() {
        }

        @Override // id.anteraja.maa.agent.view.adapter.BulkyOrderAdapter.a
        public void a(TaskBulkyDetail taskBulkyDetail, int i) {
            kotlin.jvm.internal.j.c(taskBulkyDetail, "task");
            Toast.makeText(ClaimBulkyTaskFragment.this.getContext(), "Permission granted, please retry download", 0).show();
        }

        @Override // id.anteraja.maa.agent.view.adapter.BulkyOrderAdapter.a
        public void b(TaskBulkyDetail taskBulkyDetail, int i) {
            kotlin.jvm.internal.j.c(taskBulkyDetail, "task");
            ClaimBulkyTaskFragment.this.e = Integer.valueOf(i);
            ClaimBulkyTaskFragment.this.b("Yakin menghapus booking id : {" + taskBulkyDetail.getSourceOrderNo() + '}');
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"id/anteraja/maa/agent/view/ui/claimbulky/ClaimBulkyTaskFragment$blockingClickListener$1", "Landroid/view/View$OnClickListener;", "lastClickTime", BuildConfig.FLAVOR, "onClick", BuildConfig.FLAVOR, "v", "Landroid/view/View;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class j implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f14814a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function0 f14815b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f14816c;

        j(long j, Function0 function0) {
            this.f14814a = j;
            this.f14815b = function0;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            kotlin.jvm.internal.j.c(v, "v");
            if (SystemClock.elapsedRealtime() - this.f14816c < this.f14814a) {
                return;
            }
            this.f14815b.a();
            this.f14816c = SystemClock.elapsedRealtime();
        }
    }

    static /* synthetic */ void a(ClaimBulkyTaskFragment claimBulkyTaskFragment, View view, long j2, Function0 function0, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = 1200;
        }
        claimBulkyTaskFragment.a(view, j2, (Function0<v>) function0);
    }

    private final void a(View view, long j2, Function0<v> function0) {
        view.setOnClickListener(new j(j2, function0));
    }
}
