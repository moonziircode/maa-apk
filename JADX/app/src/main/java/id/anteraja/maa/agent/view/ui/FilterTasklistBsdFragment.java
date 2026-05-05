package id.anteraja.maa.agent.view.ui;

import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.textfield.TextInputEditText;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.fn;
import id.anteraja.maa.common.model.MaaService;
import id.anteraja.maa.common.utils.StringUtils;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.n, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0002J\b\u0010\u0010\u001a\u00020\u000fH\u0002J\b\u0010\u0011\u001a\u00020\u000fH\u0002J&\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u001a\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u00132\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\b\u0010\u001c\u001a\u00020\u000fH\u0002J\b\u0010\u001d\u001a\u00020\u000fH\u0002J\b\u0010\u001e\u001a\u00020\u000fH\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lid/anteraja/maa/agent/view/ui/FilterTasklistBsdFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/BsdFilterTasklistFragmentBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/BsdFilterTasklistFragmentBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/BsdFilterTasklistFragmentBinding;)V", "endDate", BuildConfig.FLAVOR, "service", "sort", "startDate", "bindViewEvent", BuildConfig.FLAVOR, "chooseDate", "initView", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "setChipsOptions", "setHintDate", "setPreSelectedDate", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class FilterTasklistBsdFragment extends com.google.android.material.bottomsheet.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public fn f15854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f15855b = "Terbaru";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f15856c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f15857d;
    private String e;
    private HashMap f;

    public void h() {
        HashMap map = this.f;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.d, androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        h();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.n$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "<anonymous parameter 0>", BuildConfig.FLAVOR, "bundle", "Landroid/os/Bundle;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class f extends Lambda implements Function2<String, Bundle, kotlin.v> {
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
            kotlin.jvm.internal.j.c(bundle, "bundle");
            FilterTasklistBsdFragment.this.f15857d = bundle.getString("startDate");
            FilterTasklistBsdFragment.this.e = bundle.getString("endDate");
            FilterTasklistBsdFragment.this.g().k.setText(FilterTasklistBsdFragment.this.f15857d + " - " + FilterTasklistBsdFragment.this.e);
        }
    }

    public final fn g() {
        fn fnVar = this.f15854a;
        if (fnVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return fnVar;
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        androidx.fragment.app.n childFragmentManager = getChildFragmentManager();
        kotlin.jvm.internal.j.a((Object) childFragmentManager, "childFragmentManager");
        androidx.fragment.app.t.a(childFragmentManager, "selectDate", this, new f());
        fn fnVarA = fn.a(inflater, container, false);
        kotlin.jvm.internal.j.a((Object) fnVarA, "BsdFilterTasklistFragmen…flater, container, false)");
        this.f15854a = fnVarA;
        if (fnVarA == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return fnVarA.d();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        i();
        j();
    }

    private final void i() {
        m();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.n$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            FilterTasklistBsdFragment.this.getParentFragmentManager().a("submitFilter", androidx.core.c.a.a(kotlin.r.a("sort", FilterTasklistBsdFragment.this.f15855b), kotlin.r.a("service", FilterTasklistBsdFragment.this.f15856c), kotlin.r.a("startDate", FilterTasklistBsdFragment.this.f15857d), kotlin.r.a("endDate", FilterTasklistBsdFragment.this.e)));
            FilterTasklistBsdFragment.this.a();
        }
    }

    private final void j() {
        fn fnVar = this.f15854a;
        if (fnVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        fnVar.f11426c.setOnClickListener(new a());
        fn fnVar2 = this.f15854a;
        if (fnVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        fnVar2.k.setOnClickListener(new b());
        fn fnVar3 = this.f15854a;
        if (fnVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        fnVar3.f11427d.setOnClickListener(new c());
        fn fnVar4 = this.f15854a;
        if (fnVar4 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        fnVar4.f.setOnCheckedChangeListener(new d());
        fn fnVar5 = this.f15854a;
        if (fnVar5 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        fnVar5.e.setOnCheckedChangeListener(new e());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.n$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            FilterTasklistBsdFragment.this.k();
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.n$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Chip chip = FilterTasklistBsdFragment.this.g().g;
            kotlin.jvm.internal.j.a((Object) chip, "binding.chipAsc");
            boolean z = true;
            chip.setChecked(true);
            String str = FilterTasklistBsdFragment.this.f15856c;
            if (str != null && !kotlin.text.n.a((CharSequence) str)) {
                z = false;
            }
            if (!z) {
                FilterTasklistBsdFragment.this.g().e.a();
                FilterTasklistBsdFragment.this.f15856c = (String) null;
            }
            FilterTasklistBsdFragment.this.g().k.setText(BuildConfig.FLAVOR);
            FilterTasklistBsdFragment.this.l();
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.n$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "group", "Lcom/google/android/material/chip/ChipGroup;", "kotlin.jvm.PlatformType", "checkedId", BuildConfig.FLAVOR, "onCheckedChanged"}, k = 3, mv = {1, 1, 15})
    static final class d implements ChipGroup.c {
        d() {
        }

        @Override // com.google.android.material.chip.ChipGroup.c
        public final void a(ChipGroup chipGroup, int i) {
            Chip chip = (Chip) FilterTasklistBsdFragment.this.g().f.findViewById(i);
            if (chip != null) {
                FilterTasklistBsdFragment.this.f15855b = chip.getText().toString();
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.n$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "group", "Lcom/google/android/material/chip/ChipGroup;", "kotlin.jvm.PlatformType", "checkedId", BuildConfig.FLAVOR, "onCheckedChanged"}, k = 3, mv = {1, 1, 15})
    static final class e implements ChipGroup.c {
        e() {
        }

        @Override // com.google.android.material.chip.ChipGroup.c
        public final void a(ChipGroup chipGroup, int i) {
            Chip chip = (Chip) FilterTasklistBsdFragment.this.g().e.findViewById(i);
            if (chip != null) {
                FilterTasklistBsdFragment.this.f15856c = chip.getText().toString();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k() {
        CustomBsdDatePickerFragment.f15788a.a(false, null).a(getChildFragmentManager(), (String) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l() {
        String strJ = StringUtils.f16651a.j("dd/MM/yyyy");
        fn fnVar = this.f15854a;
        if (fnVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        TextInputEditText textInputEditText = fnVar.k;
        kotlin.jvm.internal.j.a((Object) textInputEditText, "binding.etDate");
        textInputEditText.setHint(String.valueOf(strJ) + " - " + String.valueOf(strJ));
    }

    private final void m() {
        ArrayList<MaaService> arrayList = new ArrayList();
        Bundle arguments = getArguments();
        if (arguments != null) {
            arrayList = arguments.getParcelableArrayList("services");
            if (arrayList == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.ArrayList<id.anteraja.maa.common.model.MaaService> /* = java.util.ArrayList<id.anteraja.maa.common.model.MaaService> */");
            }
            String string = arguments.getString("sort");
            if (string == null) {
                string = "Terbaru";
            }
            this.f15855b = string;
            String string2 = arguments.getString("service");
            this.f15856c = string2 == null || string2.length() == 0 ? BuildConfig.FLAVOR : arguments.getString("service");
        }
        fn fnVar = this.f15854a;
        if (fnVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        fnVar.e.removeAllViews();
        for (MaaService maaService : arrayList) {
            Chip chip = new Chip(requireActivity());
            chip.setText(maaService.getName());
            chip.setTag(maaService.getName());
            chip.setId(View.generateViewId());
            com.google.android.material.chip.a aVarA = com.google.android.material.chip.a.a(requireActivity(), (AttributeSet) null, 0, b.m.f11222d);
            kotlin.jvm.internal.j.a((Object) aVarA, "ChipDrawable.createFromA…ropoffChips\n            )");
            chip.setChipDrawable(aVarA);
            chip.setTextAppearanceResource(b.m.f11222d);
            fn fnVar2 = this.f15854a;
            if (fnVar2 == null) {
                kotlin.jvm.internal.j.b("binding");
            }
            fnVar2.e.addView(chip);
        }
        fn fnVar3 = this.f15854a;
        if (fnVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        View viewFindViewWithTag = fnVar3.f.findViewWithTag(this.f15855b);
        kotlin.jvm.internal.j.a((Object) viewFindViewWithTag, "binding.cgSort.findViewWithTag<Chip>(sort)");
        ((Chip) viewFindViewWithTag).setChecked(true);
        fn fnVar4 = this.f15854a;
        if (fnVar4 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        fnVar4.e.a();
        String str = this.f15856c;
        if (!(str == null || kotlin.text.n.a((CharSequence) str))) {
            fn fnVar5 = this.f15854a;
            if (fnVar5 == null) {
                kotlin.jvm.internal.j.b("binding");
            }
            View viewFindViewWithTag2 = fnVar5.e.findViewWithTag(this.f15856c);
            kotlin.jvm.internal.j.a((Object) viewFindViewWithTag2, "binding.cgService.findViewWithTag<Chip>(service)");
            ((Chip) viewFindViewWithTag2).setChecked(true);
        }
        n();
    }

    private final void n() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("dd/MM/yyyy");
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("startDate");
            String string2 = arguments.getString("endDate");
            kotlin.v vVar = null;
            String str = (String) null;
            String str2 = string != null ? simpleDateFormat2.format(simpleDateFormat.parse(string)) : str;
            if (string2 != null) {
                str = simpleDateFormat2.format(simpleDateFormat.parse(string2));
            }
            if (str2 != null) {
                fn fnVar = this.f15854a;
                if (fnVar == null) {
                    kotlin.jvm.internal.j.b("binding");
                }
                fnVar.k.setText(str2 + " - " + str);
                vVar = kotlin.v.f17480a;
            }
            if (vVar != null) {
                return;
            }
        }
        l();
        kotlin.v vVar2 = kotlin.v.f17480a;
    }
}
