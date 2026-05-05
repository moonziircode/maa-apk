package id.anteraja.maa.agent.view.ui.monitordelivery;

import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.ae;
import androidx.lifecycle.ah;
import androidx.lifecycle.ai;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.hn;
import id.anteraja.maa.agent.model.response.AgentByParentContent;
import id.anteraja.maa.agent.viewmodel.DeliveryMonitorViewModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.t;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010,\u001a\u00020-H\u0002J$\u0010.\u001a\u00020-2\u001a\u0010/\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u0006H\u0002J\u0018\u00100\u001a\u00020-2\u000e\u00101\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u000102H\u0002J&\u00103\u001a\u0004\u0018\u0001042\u0006\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u0001082\b\u00109\u001a\u0004\u0018\u00010:H\u0016J\u001a\u0010;\u001a\u00020-2\u0006\u0010<\u001a\u0002042\b\u00109\u001a\u0004\u0018\u00010:H\u0016R*\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016R\u001e\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010 \u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010!\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0014\"\u0004\b#\u0010\u0016R\u001c\u0010$\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0014\"\u0004\b&\u0010\u0016R\u001b\u0010'\u001a\u00020(8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b+\u0010\u0010\u001a\u0004\b)\u0010*¨\u0006="}, d2 = {"Lid/anteraja/maa/agent/view/ui/monitordelivery/BsdFilterMonitorDlvFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "()V", "agents", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/response/AgentByParentContent;", "Lkotlin/collections/ArrayList;", "getAgents", "()Ljava/util/ArrayList;", "setAgents", "(Ljava/util/ArrayList;)V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentFilterMonitorDlvBsdBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentFilterMonitorDlvBsdBinding;", "binding$delegate", "Lkotlin/Lazy;", "cStaffId", BuildConfig.FLAVOR, "getCStaffId", "()Ljava/lang/String;", "setCStaffId", "(Ljava/lang/String;)V", "cStaffName", "getCStaffName", "setCStaffName", "duration", BuildConfig.FLAVOR, "getDuration", "()Ljava/lang/Integer;", "setDuration", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "sort", "getSort", "setSort", "state", "getState", "setState", "viewModel", "Lid/anteraja/maa/agent/viewmodel/DeliveryMonitorViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/DeliveryMonitorViewModel;", "viewModel$delegate", "bindViewEvent", BuildConfig.FLAVOR, "initChips", "opts", "initPreSelected", "filters", BuildConfig.FLAVOR, "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class BsdFilterMonitorDlvFragment extends com.google.android.material.bottomsheet.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f15822a = {t.a(new r(t.b(BsdFilterMonitorDlvFragment.class), "binding", "getBinding()Lid/anteraja/maa/agent/databinding/FragmentFilterMonitorDlvBsdBinding;")), t.a(new r(t.b(BsdFilterMonitorDlvFragment.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/DeliveryMonitorViewModel;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList<AgentByParentContent> f15823b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f15824c = kotlin.i.a(new i());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Lazy f15825d = ae.a(this, t.b(DeliveryMonitorViewModel.class), new a(this), new b(this));
    private String e;
    private String f;
    private Integer g;
    private String h;
    private String i;
    private HashMap j;

    /* JADX INFO: Access modifiers changed from: private */
    public final hn n() {
        Lazy lazy = this.f15824c;
        KProperty kProperty = f15822a[0];
        return (hn) lazy.b();
    }

    public final DeliveryMonitorViewModel g() {
        Lazy lazy = this.f15825d;
        KProperty kProperty = f15822a[1];
        return (DeliveryMonitorViewModel) lazy.b();
    }

    public void m() {
        HashMap map = this.j;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.d, androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/agent/databinding/FragmentFilterMonitorDlvBsdBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class i extends Lambda implements Function0<hn> {
        i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final hn a() {
            return hn.a(BsdFilterMonitorDlvFragment.this.getLayoutInflater());
        }
    }

    public BsdFilterMonitorDlvFragment() {
    }

    public final void a(String str) {
        this.e = str;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getE() {
        return this.e;
    }

    public final void b(String str) {
        this.f = str;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getF() {
        return this.f;
    }

    public final void a(Integer num) {
        this.g = num;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final Integer getG() {
        return this.g;
    }

    public final void c(String str) {
        this.h = str;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getH() {
        return this.h;
    }

    public final void d(String str) {
        this.i = str;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getI() {
        return this.i;
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.c(inflater, "inflater");
        hn hnVarN = n();
        j.a((Object) hnVarN, "binding");
        return hnVarN.d();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        o();
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("agents") : null;
        if (serializable == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.ArrayList<id.anteraja.maa.agent.model.response.AgentByParentContent> /* = java.util.ArrayList<id.anteraja.maa.agent.model.response.AgentByParentContent> */");
        }
        ArrayList<AgentByParentContent> arrayList = (ArrayList) serializable;
        this.f15823b = arrayList;
        if (arrayList == null) {
            j.b("agents");
        }
        a(arrayList);
        Bundle arguments2 = getArguments();
        a((List<String>) (arguments2 != null ? arguments2.getSerializable("preSelected") : null));
    }

    private final void a(List<String> list) {
        List<String> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        Map mapA = ab.a(kotlin.r.a("Sisa waktu", n().o), kotlin.r.a("Sudah telat", n().p), kotlin.r.a("Perlu dikembalikan", n().q), kotlin.r.a("Dari terbaru", n().j), kotlin.r.a("Dari terlama", n().i), kotlin.r.a("1 hari terakhir", n().k), kotlin.r.a("3 hari terakhir", n().l), kotlin.r.a("5 hari terakhir", n().m), kotlin.r.a("Lebih dari 5 hari terakhir", n().n));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Chip chip = (Chip) mapA.get((String) it.next());
            if (chip != null) {
                chip.setChecked(true);
            }
        }
        ChipGroup chipGroup = n().e;
        j.a((Object) chipGroup, "binding.cgCourier");
        int childCount = chipGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = n().e.getChildAt(i2);
            if (childAt == null) {
                throw new TypeCastException("null cannot be cast to non-null type com.google.android.material.chip.Chip");
            }
            Chip chip2 = (Chip) childAt;
            chip2.setChecked(list.contains(chip2.getText().toString()));
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f15826a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.fragment.app.e eVar) {
            super(0);
            this.f15826a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ai a() {
            androidx.fragment.app.f fVarRequireActivity = this.f15826a.requireActivity();
            j.a((Object) fVarRequireActivity, "requireActivity()");
            ai viewModelStore = fVarRequireActivity.getViewModelStore();
            j.a((Object) viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<ah.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f15827a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(androidx.fragment.app.e eVar) {
            super(0);
            this.f15827a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ah.b a() {
            androidx.fragment.app.f fVarRequireActivity = this.f15827a.requireActivity();
            j.a((Object) fVarRequireActivity, "requireActivity()");
            ah.b defaultViewModelProviderFactory = fVarRequireActivity.getDefaultViewModelProviderFactory();
            j.a((Object) defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    private final void a(ArrayList<AgentByParentContent> arrayList) {
        n().e.removeAllViews();
        if (arrayList != null) {
            for (AgentByParentContent agentByParentContent : arrayList) {
                Chip chip = new Chip(requireActivity());
                chip.setText(agentByParentContent.getName());
                chip.setTag(agentByParentContent.getAgentStaffId());
                chip.setId(View.generateViewId());
                com.google.android.material.chip.a aVarA = com.google.android.material.chip.a.a(requireActivity(), (AttributeSet) null, 0, b.m.f11222d);
                j.a((Object) aVarA, "ChipDrawable.createFromA…style.FilterDropoffChips)");
                chip.setChipDrawable(aVarA);
                chip.setTextAppearanceResource(b.m.f11222d);
                n().e.addView(chip);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "group", "Lcom/google/android/material/chip/ChipGroup;", "kotlin.jvm.PlatformType", "checkedId", BuildConfig.FLAVOR, "onCheckedChanged"}, k = 3, mv = {1, 1, 15})
    static final class c implements ChipGroup.c {
        c() {
        }

        @Override // com.google.android.material.chip.ChipGroup.c
        public final void a(ChipGroup chipGroup, int i) {
            Chip chip = (Chip) BsdFilterMonitorDlvFragment.this.n().h.findViewById(i);
            if (chip != null) {
                BsdFilterMonitorDlvFragment bsdFilterMonitorDlvFragment = BsdFilterMonitorDlvFragment.this;
                Object tag = chip.getTag();
                String str = "REMAINING";
                if (!j.a(tag, (Object) "1")) {
                    if (j.a(tag, (Object) "2")) {
                        str = "OVERDUE";
                    } else if (j.a(tag, (Object) "3")) {
                        str = "RETURN";
                    }
                }
                bsdFilterMonitorDlvFragment.a(str);
                return;
            }
            BsdFilterMonitorDlvFragment.this.a((String) null);
        }
    }

    private final void o() {
        n().h.setOnCheckedChangeListener(new c());
        n().g.setOnCheckedChangeListener(new d());
        n().f.setOnCheckedChangeListener(new e());
        n().e.setOnCheckedChangeListener(new f());
        n().f11552d.setOnClickListener(new g());
        n().f11551c.setOnClickListener(new h());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "group", "Lcom/google/android/material/chip/ChipGroup;", "kotlin.jvm.PlatformType", "checkedId", BuildConfig.FLAVOR, "onCheckedChanged"}, k = 3, mv = {1, 1, 15})
    static final class d implements ChipGroup.c {
        d() {
        }

        @Override // com.google.android.material.chip.ChipGroup.c
        public final void a(ChipGroup chipGroup, int i) {
            Chip chip = (Chip) BsdFilterMonitorDlvFragment.this.n().g.findViewById(i);
            if (chip != null) {
                BsdFilterMonitorDlvFragment bsdFilterMonitorDlvFragment = BsdFilterMonitorDlvFragment.this;
                Object tag = chip.getTag();
                String str = "DESC";
                if (!j.a(tag, (Object) "1") && j.a(tag, (Object) "2")) {
                    str = "ASC";
                }
                bsdFilterMonitorDlvFragment.b(str);
                return;
            }
            BsdFilterMonitorDlvFragment.this.b((String) null);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "group", "Lcom/google/android/material/chip/ChipGroup;", "kotlin.jvm.PlatformType", "checkedId", BuildConfig.FLAVOR, "onCheckedChanged"}, k = 3, mv = {1, 1, 15})
    static final class e implements ChipGroup.c {
        e() {
        }

        @Override // com.google.android.material.chip.ChipGroup.c
        public final void a(ChipGroup chipGroup, int i) {
            int i2;
            Chip chip = (Chip) BsdFilterMonitorDlvFragment.this.n().f.findViewById(i);
            if (chip != null) {
                BsdFilterMonitorDlvFragment bsdFilterMonitorDlvFragment = BsdFilterMonitorDlvFragment.this;
                Object tag = chip.getTag();
                if (j.a(tag, (Object) "1")) {
                    i2 = 1;
                } else if (j.a(tag, (Object) "2")) {
                    i2 = 3;
                } else if (j.a(tag, (Object) "3")) {
                    i2 = 5;
                } else {
                    i2 = j.a(tag, (Object) "4") ? 99 : 99;
                }
                bsdFilterMonitorDlvFragment.a(i2);
                return;
            }
            BsdFilterMonitorDlvFragment.this.a((Integer) null);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "group", "Lcom/google/android/material/chip/ChipGroup;", "kotlin.jvm.PlatformType", "checkedId", BuildConfig.FLAVOR, "onCheckedChanged"}, k = 3, mv = {1, 1, 15})
    static final class f implements ChipGroup.c {
        f() {
        }

        @Override // com.google.android.material.chip.ChipGroup.c
        public final void a(ChipGroup chipGroup, int i) {
            Chip chip = (Chip) BsdFilterMonitorDlvFragment.this.n().e.findViewById(i);
            if (chip != null) {
                BsdFilterMonitorDlvFragment.this.c(chip.getTag().toString());
                BsdFilterMonitorDlvFragment.this.d(chip.getText().toString());
            } else {
                String str = (String) null;
                BsdFilterMonitorDlvFragment.this.c(str);
                BsdFilterMonitorDlvFragment.this.d(str);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BsdFilterMonitorDlvFragment.this.n().h.a();
            BsdFilterMonitorDlvFragment.this.n().g.a();
            BsdFilterMonitorDlvFragment.this.n().f.a();
            BsdFilterMonitorDlvFragment.this.n().e.a();
            String str = (String) null;
            BsdFilterMonitorDlvFragment.this.a(str);
            BsdFilterMonitorDlvFragment.this.b(str);
            BsdFilterMonitorDlvFragment.this.a((Integer) null);
            BsdFilterMonitorDlvFragment.this.c(str);
            BsdFilterMonitorDlvFragment.this.d(str);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class h implements View.OnClickListener {
        h() {
        }

        /* JADX WARN: Removed duplicated region for block: B:54:0x012d  */
        @Override // android.view.View.OnClickListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void onClick(android.view.View r8) {
            /*
                Method dump skipped, instruction units count: 399
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.view.ui.monitordelivery.BsdFilterMonitorDlvFragment.h.onClick(android.view.View):void");
        }
    }
}
