package id.anteraja.maa.agent.view.ui;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ProgressBar;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.gk;
import id.anteraja.maa.agent.viewmodel.TransactionReportViewModel;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.utils.StringUtils;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.common.utils.ui.FontTextView;
import id.anteraja.maa.db.service.model.MaaUser;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.h, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010!\u001a\u00020\"H\u0002J\b\u0010#\u001a\u00020\"H\u0002J\u0010\u0010$\u001a\u00020\"2\u0006\u0010%\u001a\u00020\nH\u0002J\u0018\u0010&\u001a\u00020\"2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\nH\u0002J\b\u0010*\u001a\u00020\"H\u0002J\u0018\u0010+\u001a\u00020(2\u0006\u0010,\u001a\u00020\n2\u0006\u0010-\u001a\u00020\nH\u0002J\u0018\u0010.\u001a\u00020(2\u0006\u0010,\u001a\u00020\n2\u0006\u0010-\u001a\u00020\nH\u0002J\b\u0010/\u001a\u00020\"H\u0002J&\u00100\u001a\u0004\u0018\u0001012\u0006\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u0001052\b\u00106\u001a\u0004\u0018\u000107H\u0016J\b\u00108\u001a\u00020\"H\u0016J\u001a\u00109\u001a\u00020\"2\u0006\u0010:\u001a\u0002012\b\u00106\u001a\u0004\u0018\u000107H\u0016R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR*\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\n0\u0013j\b\u0012\u0004\u0012\u00020\n`\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\f\"\u0004\b\u001b\u0010\u000eR\u001b\u0010\u001c\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\b\u001a\u0004\b\u001e\u0010\u001f¨\u0006;"}, d2 = {"Lid/anteraja/maa/agent/view/ui/BsdTransactionReportFilterFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentBsdTransactionReportFilterBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentBsdTransactionReportFilterBinding;", "binding$delegate", "Lkotlin/Lazy;", "endDate", BuildConfig.FLAVOR, "getEndDate", "()Ljava/lang/String;", "setEndDate", "(Ljava/lang/String;)V", "periode", "getPeriode", "setPeriode", "products", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getProducts", "()Ljava/util/ArrayList;", "setProducts", "(Ljava/util/ArrayList;)V", "strtDate", "getStrtDate", "setStrtDate", "viewModel", "Lid/anteraja/maa/agent/viewmodel/TransactionReportViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/TransactionReportViewModel;", "viewModel$delegate", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "chooseDate", "type", "handleProductSelection", "isChecked", BuildConfig.FLAVOR, "product", "initView", "isDataValid", "start", "end", "isDateValid", "isFilterValid", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "onViewCreated", "view", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class BsdTransactionReportFilterFragment extends com.google.android.material.bottomsheet.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f15766a = {kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(BsdTransactionReportFilterFragment.class), "binding", "getBinding()Lid/anteraja/maa/agent/databinding/FragmentBsdTransactionReportFilterBinding;")), kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(BsdTransactionReportFilterFragment.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/TransactionReportViewModel;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lazy f15767b = kotlin.i.a(new q());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f15768c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f15769d;
    private ArrayList<String> e;
    private String f;
    private String g;
    private HashMap h;

    /* JADX INFO: Access modifiers changed from: private */
    public final gk j() {
        Lazy lazy = this.f15767b;
        KProperty kProperty = f15766a[0];
        return (gk) lazy.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TransactionReportViewModel k() {
        Lazy lazy = this.f15768c;
        KProperty kProperty = f15766a[1];
        return (TransactionReportViewModel) lazy.b();
    }

    public void i() {
        HashMap map = this.h;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.d, androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        i();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.h$r */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "<anonymous parameter 0>", BuildConfig.FLAVOR, "bundle", "Landroid/os/Bundle;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class r extends Lambda implements Function2<String, Bundle, kotlin.v> {
        r() {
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
            kotlin.jvm.internal.j.c(bundle, "bundle");
            String string = bundle.getString("dateType");
            if (string == null) {
                string = "start";
            }
            kotlin.jvm.internal.j.a((Object) string, "bundle.getString(\"dateType\") ?: \"start\"");
            String str2 = new SimpleDateFormat("dd/MM/yyyy", Locale.US).format(new SimpleDateFormat("dd/MM/yyyy", Locale.US).parse(bundle.getString("filterDate")));
            TransactionReportViewModel transactionReportViewModelK = BsdTransactionReportFilterFragment.this.k();
            kotlin.jvm.internal.j.a((Object) str2, "filterDate");
            transactionReportViewModelK.a(string, str2);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.h$q */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/agent/databinding/FragmentBsdTransactionReportFilterBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class q extends Lambda implements Function0<gk> {
        q() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final gk a() {
            return gk.a(BsdTransactionReportFilterFragment.this.getLayoutInflater());
        }
    }

    public BsdTransactionReportFilterFragment() {
        a aVar = new a(this);
        this.f15768c = androidx.fragment.app.ae.a(this, kotlin.jvm.internal.t.b(TransactionReportViewModel.class), new b(aVar), (Function0) null);
        this.f15769d = BuildConfig.FLAVOR;
        this.e = new ArrayList<>();
        this.f = BuildConfig.FLAVOR;
        this.g = BuildConfig.FLAVOR;
    }

    public final void a(String str) {
        kotlin.jvm.internal.j.c(str, "<set-?>");
        this.f15769d = str;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getF15769d() {
        return this.f15769d;
    }

    public final void a(ArrayList<String> arrayList) {
        kotlin.jvm.internal.j.c(arrayList, "<set-?>");
        this.e = arrayList;
    }

    public final ArrayList<String> h() {
        return this.e;
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        androidx.fragment.app.n childFragmentManager = getChildFragmentManager();
        kotlin.jvm.internal.j.a((Object) childFragmentManager, "childFragmentManager");
        androidx.fragment.app.t.a(childFragmentManager, "submitFilter", this, new r());
        gk gkVarJ = j();
        kotlin.jvm.internal.j.a((Object) gkVarJ, "binding");
        return gkVarJ.a();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.h$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/fragment/app/Fragment;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<androidx.fragment.app.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f15770a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.fragment.app.e eVar) {
            super(0);
            this.f15770a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final androidx.fragment.app.e a() {
            return this.f15770a;
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.h$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<androidx.lifecycle.ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0 f15771a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Function0 function0) {
            super(0);
            this.f15771a = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final androidx.lifecycle.ai a() {
            androidx.lifecycle.ai viewModelStore = ((androidx.lifecycle.aj) this.f15771a.a()).getViewModelStore();
            kotlin.jvm.internal.j.a((Object) viewModelStore, "ownerProducer().viewModelStore");
            return viewModelStore;
        }
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        l();
        m();
        n();
    }

    private final void l() {
        FontTextView fontTextView = j().y;
        Context contextA = CommonLib.f16471b.a();
        int i2 = b.l.f;
        Object[] objArr = new Object[1];
        MaaUser maaUserA = k().g().a();
        objArr[0] = maaUserA != null ? maaUserA.getEmail() : null;
        fontTextView.setText(contextA.getString(i2, objArr));
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.h$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BsdTransactionReportFilterFragment.this.j().f11474c.a();
            BsdTransactionReportFilterFragment.this.j().f11475d.a();
            BsdTransactionReportFilterFragment.this.h().clear();
            BsdTransactionReportFilterFragment.this.a(BuildConfig.FLAVOR);
            BsdTransactionReportFilterFragment.this.j().q.setText(BuildConfig.FLAVOR);
            BsdTransactionReportFilterFragment.this.j().p.setText(BuildConfig.FLAVOR);
            LinearLayoutCompat linearLayoutCompat = BsdTransactionReportFilterFragment.this.j().s;
            kotlin.jvm.internal.j.a((Object) linearLayoutCompat, "binding.llCustomDate");
            linearLayoutCompat.setVisibility(8);
            FontTextView fontTextView = BsdTransactionReportFilterFragment.this.j().w;
            kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvInvalid");
            fontTextView.setText(BuildConfig.FLAVOR);
            BsdTransactionReportFilterFragment.this.k().c().b((String) null);
            BsdTransactionReportFilterFragment.this.k().b().b((String) null);
            BsdTransactionReportFilterFragment.this.o();
        }
    }

    private final void m() {
        j().f11473b.setOnClickListener(new c());
        j().f11474c.setOnCheckedChangeListener(new d());
        Chip chip = (Chip) j().f11475d.findViewById(b.f.cD);
        Chip chip2 = (Chip) j().f11475d.findViewById(b.f.cO);
        Chip chip3 = (Chip) j().f11475d.findViewById(b.f.cN);
        Chip chip4 = (Chip) j().f11475d.findViewById(b.f.cB);
        chip.setOnCheckedChangeListener(new e());
        chip2.setOnCheckedChangeListener(new f());
        chip3.setOnCheckedChangeListener(new g());
        chip4.setOnCheckedChangeListener(new h());
        j().f11472a.setOnClickListener(new i());
        j().v.setEndIconOnClickListener(new j());
        j().u.setEndIconOnClickListener(new k());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.h$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "group", "Lcom/google/android/material/chip/ChipGroup;", "kotlin.jvm.PlatformType", "checkedId", BuildConfig.FLAVOR, "onCheckedChanged"}, k = 3, mv = {1, 1, 15})
    static final class d implements ChipGroup.c {
        d() {
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // com.google.android.material.chip.ChipGroup.c
        public final void a(ChipGroup chipGroup, int i) {
            Chip chip = (Chip) BsdTransactionReportFilterFragment.this.j().f11474c.findViewById(i);
            if (chip != null) {
                BsdTransactionReportFilterFragment.this.a(chip.getTag().toString());
                String f15769d = BsdTransactionReportFilterFragment.this.getF15769d();
                switch (f15769d.hashCode()) {
                    case 49:
                        if (f15769d.equals("1")) {
                            LinearLayoutCompat linearLayoutCompat = BsdTransactionReportFilterFragment.this.j().s;
                            kotlin.jvm.internal.j.a((Object) linearLayoutCompat, "binding.llCustomDate");
                            linearLayoutCompat.setVisibility(8);
                        }
                        break;
                    case 50:
                        if (f15769d.equals("2")) {
                            LinearLayoutCompat linearLayoutCompat2 = BsdTransactionReportFilterFragment.this.j().s;
                            kotlin.jvm.internal.j.a((Object) linearLayoutCompat2, "binding.llCustomDate");
                            linearLayoutCompat2.setVisibility(8);
                        }
                        break;
                    case 51:
                        if (f15769d.equals("3")) {
                            LinearLayoutCompat linearLayoutCompat3 = BsdTransactionReportFilterFragment.this.j().s;
                            kotlin.jvm.internal.j.a((Object) linearLayoutCompat3, "binding.llCustomDate");
                            linearLayoutCompat3.setVisibility(8);
                        }
                        break;
                    case 52:
                        if (f15769d.equals("4")) {
                            LinearLayoutCompat linearLayoutCompat4 = BsdTransactionReportFilterFragment.this.j().s;
                            kotlin.jvm.internal.j.a((Object) linearLayoutCompat4, "binding.llCustomDate");
                            linearLayoutCompat4.setVisibility(0);
                        }
                        break;
                }
            } else {
                BsdTransactionReportFilterFragment.this.a(BuildConfig.FLAVOR);
                TextInputLayout textInputLayout = BsdTransactionReportFilterFragment.this.j().v;
                kotlin.jvm.internal.j.a((Object) textInputLayout, "binding.tilStart");
                CharSequence charSequence = (CharSequence) null;
                textInputLayout.setError(charSequence);
                TextInputLayout textInputLayout2 = BsdTransactionReportFilterFragment.this.j().u;
                kotlin.jvm.internal.j.a((Object) textInputLayout2, "binding.tilEnd");
                textInputLayout2.setError(charSequence);
                FontTextView fontTextView = BsdTransactionReportFilterFragment.this.j().w;
                kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvInvalid");
                fontTextView.setText(BuildConfig.FLAVOR);
                LinearLayoutCompat linearLayoutCompat5 = BsdTransactionReportFilterFragment.this.j().s;
                kotlin.jvm.internal.j.a((Object) linearLayoutCompat5, "binding.llCustomDate");
                linearLayoutCompat5.setVisibility(8);
            }
            BsdTransactionReportFilterFragment.this.o();
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.h$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "<anonymous parameter 0>", "Landroid/widget/CompoundButton;", "kotlin.jvm.PlatformType", "isChecked", BuildConfig.FLAVOR, "onCheckedChanged"}, k = 3, mv = {1, 1, 15})
    static final class e implements CompoundButton.OnCheckedChangeListener {
        e() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            BsdTransactionReportFilterFragment.this.a(z, "DROP_OFF_MANUAL;DROP_OFF_OTOMATIS");
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.h$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "<anonymous parameter 0>", "Landroid/widget/CompoundButton;", "kotlin.jvm.PlatformType", "isChecked", BuildConfig.FLAVOR, "onCheckedChanged"}, k = 3, mv = {1, 1, 15})
    static final class f implements CompoundButton.OnCheckedChangeListener {
        f() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            BsdTransactionReportFilterFragment.this.a(z, "TITIP_PICKUP");
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.h$g */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "<anonymous parameter 0>", "Landroid/widget/CompoundButton;", "kotlin.jvm.PlatformType", "isChecked", BuildConfig.FLAVOR, "onCheckedChanged"}, k = 3, mv = {1, 1, 15})
    static final class g implements CompoundButton.OnCheckedChangeListener {
        g() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            BsdTransactionReportFilterFragment.this.a(z, "TITIP_DELIVERY");
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.h$h */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "<anonymous parameter 0>", "Landroid/widget/CompoundButton;", "kotlin.jvm.PlatformType", "isChecked", BuildConfig.FLAVOR, "onCheckedChanged"}, k = 3, mv = {1, 1, 15})
    static final class h implements CompoundButton.OnCheckedChangeListener {
        h() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            BsdTransactionReportFilterFragment.this.a(z, "DISPATCH_DELIVERY");
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.h$i */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class i implements View.OnClickListener {
        i() {
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            String strA;
            String strB;
            String strB2;
            String f15769d = BsdTransactionReportFilterFragment.this.getF15769d();
            int iHashCode = f15769d.hashCode();
            String strA2 = BuildConfig.FLAVOR;
            switch (iHashCode) {
                case 49:
                    if (f15769d.equals("1")) {
                        strA2 = StringUtils.f16651a.a();
                        strA = StringUtils.f16651a.a();
                    } else {
                        strA = BuildConfig.FLAVOR;
                    }
                    break;
                case 50:
                    if (f15769d.equals("2")) {
                        strB = StringUtils.f16651a.b(StringUtils.f16651a.a(6, "dd MMM yyyy"), "dd MMM yyyy", "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
                        StringUtils stringUtils = StringUtils.f16651a;
                        String strI = StringUtils.f16651a.i("dd MMM yyyy");
                        if (strI != null) {
                            strA2 = strI;
                        }
                        strB2 = stringUtils.b(strA2, "dd MMM yyyy", "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
                        String str = strB2;
                        strA2 = strB;
                        strA = str;
                    } else {
                        strA = BuildConfig.FLAVOR;
                    }
                    break;
                case 51:
                    if (f15769d.equals("3")) {
                        strB = StringUtils.f16651a.b(StringUtils.f16651a.a(29, "dd MMM yyyy"), "dd MMM yyyy", "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
                        StringUtils stringUtils2 = StringUtils.f16651a;
                        String strI2 = StringUtils.f16651a.i("dd MMM yyyy");
                        if (strI2 != null) {
                            strA2 = strI2;
                        }
                        strB2 = stringUtils2.b(strA2, "dd MMM yyyy", "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
                        String str2 = strB2;
                        strA2 = strB;
                        strA = str2;
                    } else {
                        strA = BuildConfig.FLAVOR;
                    }
                    break;
                case 52:
                    if (f15769d.equals("4")) {
                        BsdTransactionReportFilterFragment bsdTransactionReportFilterFragment = BsdTransactionReportFilterFragment.this;
                        TextInputEditText textInputEditText = bsdTransactionReportFilterFragment.j().q;
                        kotlin.jvm.internal.j.a((Object) textInputEditText, "binding.etStart");
                        String strValueOf = String.valueOf(textInputEditText.getText());
                        TextInputEditText textInputEditText2 = BsdTransactionReportFilterFragment.this.j().p;
                        kotlin.jvm.internal.j.a((Object) textInputEditText2, "binding.etEnd");
                        if (bsdTransactionReportFilterFragment.a(strValueOf, String.valueOf(textInputEditText2.getText()))) {
                            StringUtils stringUtils3 = StringUtils.f16651a;
                            TextInputEditText textInputEditText3 = BsdTransactionReportFilterFragment.this.j().q;
                            kotlin.jvm.internal.j.a((Object) textInputEditText3, "binding.etStart");
                            strB = stringUtils3.b(String.valueOf(textInputEditText3.getText()), "dd/MM/yyyy", "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
                            StringUtils stringUtils4 = StringUtils.f16651a;
                            TextInputEditText textInputEditText4 = BsdTransactionReportFilterFragment.this.j().p;
                            kotlin.jvm.internal.j.a((Object) textInputEditText4, "binding.etEnd");
                            strB2 = stringUtils4.b(String.valueOf(textInputEditText4.getText()), "dd/MM/yyyy", "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
                            String str22 = strB2;
                            strA2 = strB;
                            strA = str22;
                        } else {
                            strA = BuildConfig.FLAVOR;
                        }
                    } else {
                        strA = BuildConfig.FLAVOR;
                    }
                    break;
                default:
                    strA = BuildConfig.FLAVOR;
                    break;
            }
            BsdTransactionReportFilterFragment.this.a(new ArrayList<>());
            ChipGroup chipGroup = BsdTransactionReportFilterFragment.this.j().f11475d;
            kotlin.jvm.internal.j.a((Object) chipGroup, "binding.cgProduct");
            int childCount = chipGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = BsdTransactionReportFilterFragment.this.j().f11475d.getChildAt(i);
                if (childAt == null) {
                    throw new TypeCastException("null cannot be cast to non-null type com.google.android.material.chip.Chip");
                }
                if (((Chip) childAt).isChecked()) {
                    if (i == 0) {
                        BsdTransactionReportFilterFragment.this.h().add("DROP_OFF_MANUAL;DROP_OFF_OTOMATIS");
                    } else if (i == 1) {
                        BsdTransactionReportFilterFragment.this.h().add("TITIP_PICKUP");
                    } else if (i == 2) {
                        BsdTransactionReportFilterFragment.this.h().add("TITIP_DELIVERY");
                    } else if (i != 3) {
                        BsdTransactionReportFilterFragment.this.h().add("DROP_OFF_MANUAL;DROP_OFF_OTOMATIS");
                    } else {
                        BsdTransactionReportFilterFragment.this.h().add("DISPATCH_DELIVERY");
                    }
                }
            }
            BsdTransactionReportFilterFragment.this.k().a(kotlin.collections.j.a(BsdTransactionReportFilterFragment.this.h(), ";", null, null, 0, null, null, 62, null), BsdTransactionReportFilterFragment.this.getF15769d(), strA2, strA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.h$j */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class j implements View.OnClickListener {
        j() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BsdTransactionReportFilterFragment.this.b("start");
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.h$k */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class k implements View.OnClickListener {
        k() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            TextInputEditText textInputEditText = BsdTransactionReportFilterFragment.this.j().q;
            kotlin.jvm.internal.j.a((Object) textInputEditText, "binding.etStart");
            Editable text = textInputEditText.getText();
            if (!(text == null || kotlin.text.n.a(text))) {
                BsdTransactionReportFilterFragment.this.b("end");
                return;
            }
            TextInputLayout textInputLayout = BsdTransactionReportFilterFragment.this.j().v;
            kotlin.jvm.internal.j.a((Object) textInputLayout, "binding.tilStart");
            textInputLayout.setError("Tgl harus diisi");
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.h$l */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class l<T> implements androidx.lifecycle.x<String> {
        l() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (str2 == null || kotlin.text.n.a((CharSequence) str2)) {
                return;
            }
            TextInputLayout textInputLayout = BsdTransactionReportFilterFragment.this.j().v;
            kotlin.jvm.internal.j.a((Object) textInputLayout, "binding.tilStart");
            textInputLayout.setError((CharSequence) null);
            FontTextView fontTextView = BsdTransactionReportFilterFragment.this.j().w;
            kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvInvalid");
            fontTextView.setText(BuildConfig.FLAVOR);
            BsdTransactionReportFilterFragment.this.j().q.setText(str2);
        }
    }

    private final void n() {
        k().e().a(getViewLifecycleOwner(), new l());
        k().f().a(getViewLifecycleOwner(), new m());
        k().h().a(getViewLifecycleOwner(), new n());
        k().i().a(getViewLifecycleOwner(), new o());
        k().j().a(getViewLifecycleOwner(), new p());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.h$m */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class m<T> implements androidx.lifecycle.x<String> {
        m() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (str2 == null || kotlin.text.n.a((CharSequence) str2)) {
                return;
            }
            TextInputLayout textInputLayout = BsdTransactionReportFilterFragment.this.j().u;
            kotlin.jvm.internal.j.a((Object) textInputLayout, "binding.tilEnd");
            textInputLayout.setError((CharSequence) null);
            FontTextView fontTextView = BsdTransactionReportFilterFragment.this.j().w;
            kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvInvalid");
            fontTextView.setText(BuildConfig.FLAVOR);
            BsdTransactionReportFilterFragment.this.j().p.setText(str2);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.h$n */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class n<T> implements androidx.lifecycle.x<Boolean> {
        n() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            if (kotlin.jvm.internal.j.a((Object) bool, (Object) true)) {
                BsdTransactionReportFilterFragment.this.a();
                androidx.fragment.app.n parentFragmentManager = BsdTransactionReportFilterFragment.this.getParentFragmentManager();
                TextInputEditText textInputEditText = BsdTransactionReportFilterFragment.this.j().q;
                kotlin.jvm.internal.j.a((Object) textInputEditText, "binding.etStart");
                TextInputEditText textInputEditText2 = BsdTransactionReportFilterFragment.this.j().p;
                kotlin.jvm.internal.j.a((Object) textInputEditText2, "binding.etEnd");
                parentFragmentManager.a("submitFilter", androidx.core.c.a.a(kotlin.r.a("product", BsdTransactionReportFilterFragment.this.h()), kotlin.r.a("periode", BsdTransactionReportFilterFragment.this.getF15769d()), kotlin.r.a("strtDate", textInputEditText.getText()), kotlin.r.a("endDate", textInputEditText2.getText())));
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.h$o */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class o<T> implements androidx.lifecycle.x<Boolean> {
        o() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                ProgressBar progressBar = BsdTransactionReportFilterFragment.this.j().t;
                kotlin.jvm.internal.j.a((Object) progressBar, "binding.loading");
                progressBar.setVisibility(0);
                ConstraintLayout constraintLayout = BsdTransactionReportFilterFragment.this.j().f11472a;
                kotlin.jvm.internal.j.a((Object) constraintLayout, "binding.btnConfirm");
                constraintLayout.setEnabled(false);
                FontTextView fontTextView = BsdTransactionReportFilterFragment.this.j().r;
                kotlin.jvm.internal.j.a((Object) fontTextView, "binding.ftSubmit");
                fontTextView.setVisibility(8);
                return;
            }
            ProgressBar progressBar2 = BsdTransactionReportFilterFragment.this.j().t;
            kotlin.jvm.internal.j.a((Object) progressBar2, "binding.loading");
            progressBar2.setVisibility(8);
            FontTextView fontTextView2 = BsdTransactionReportFilterFragment.this.j().r;
            kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.ftSubmit");
            fontTextView2.setVisibility(0);
            ConstraintLayout constraintLayout2 = BsdTransactionReportFilterFragment.this.j().f11472a;
            kotlin.jvm.internal.j.a((Object) constraintLayout2, "binding.btnConfirm");
            constraintLayout2.setEnabled(true);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.h$p */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class p<T> implements androidx.lifecycle.x<String> {
        p() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            if (str != null) {
                UiHelper uiHelper = UiHelper.f16652a;
                androidx.fragment.app.f fVarRequireActivity = BsdTransactionReportFilterFragment.this.requireActivity();
                kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
                CoordinatorLayout coordinatorLayout = BsdTransactionReportFilterFragment.this.j().o;
                kotlin.jvm.internal.j.a((Object) coordinatorLayout, "binding.clToast");
                uiHelper.b(fVarRequireActivity, coordinatorLayout, str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o() {
        ConstraintLayout constraintLayout = j().f11472a;
        kotlin.jvm.internal.j.a((Object) constraintLayout, "binding.btnConfirm");
        String str = this.f15769d;
        boolean z = false;
        if (!(str == null || kotlin.text.n.a((CharSequence) str)) && (!this.e.isEmpty())) {
            z = true;
        }
        constraintLayout.setEnabled(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean z, String str) {
        if (z) {
            this.e.add(str);
        } else {
            this.e.remove(str);
        }
        o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean a(String str, String str2) {
        String str3 = str;
        boolean z = true;
        if (str3 == null || kotlin.text.n.a((CharSequence) str3)) {
            TextInputLayout textInputLayout = j().v;
            kotlin.jvm.internal.j.a((Object) textInputLayout, "binding.tilStart");
            textInputLayout.setError("Tgl harus diisi");
            return false;
        }
        String str4 = str2;
        if (str4 == null || kotlin.text.n.a((CharSequence) str4)) {
            TextInputLayout textInputLayout2 = j().u;
            kotlin.jvm.internal.j.a((Object) textInputLayout2, "binding.tilEnd");
            textInputLayout2.setError("Tgl harus diisi");
            return false;
        }
        try {
            Date date = new SimpleDateFormat("d/M/yyyy", Locale.US).parse(str);
            if (date == null) {
                throw new IllegalArgumentException("Invalid date format");
            }
            Date date2 = new SimpleDateFormat("d/M/yyyy", Locale.US).parse(str2);
            if (date2 == null) {
                throw new IllegalArgumentException("Invalid date format");
            }
            if (date2.compareTo(date) < 0) {
                FontTextView fontTextView = j().w;
                kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvInvalid");
                fontTextView.setText("* Tanggal Sampai harus lebih besar");
                z = false;
            }
            return z;
        } catch (Exception e2) {
            System.out.println((Object) ("Error parsing dates: " + e2.getMessage()));
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(String str) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("dateType", str);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy", Locale.US);
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("dd/MM/yyyy", Locale.US);
        String strA = k().e().a();
        bundle.putSerializable("startDate", simpleDateFormat.format(simpleDateFormat2.parse(strA == null || kotlin.text.n.a((CharSequence) strA) ? StringUtils.f16651a.i("dd/MM/yyyy") : k().e().a())));
        BsdDatePickerCmsnFragment bsdDatePickerCmsnFragment = new BsdDatePickerCmsnFragment();
        bsdDatePickerCmsnFragment.setArguments(bundle);
        bsdDatePickerCmsnFragment.a(true);
        bsdDatePickerCmsnFragment.a(getChildFragmentManager(), getString(b.l.bT));
    }

    @Override // androidx.fragment.app.e
    public void onResume() {
        super.onResume();
        j().f11474c.a();
        j().f11475d.a();
        j().q.setText(BuildConfig.FLAVOR);
        j().p.setText(BuildConfig.FLAVOR);
        k().b().b((String) null);
        k().c().b((String) null);
    }
}
