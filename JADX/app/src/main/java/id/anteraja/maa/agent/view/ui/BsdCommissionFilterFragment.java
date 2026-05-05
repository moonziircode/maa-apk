package id.anteraja.maa.agent.view.ui;

import android.os.Bundle;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.lifecycle.ah;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.gh;
import id.anteraja.maa.agent.viewmodel.CommissionViewModel;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.a, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0002J\b\u0010\u0010\u001a\u00020\u000fH\u0002J\u0010\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0013H\u0002J&\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\b\u0010 \u001a\u00020\u000fH\u0016J\u001a\u0010!\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000b\u0010\f¨\u0006#"}, d2 = {"Lid/anteraja/maa/agent/view/ui/BsdCommissionFilterFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentBsdCommissionFilterBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentBsdCommissionFilterBinding;", "binding$delegate", "Lkotlin/Lazy;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/CommissionViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/CommissionViewModel;", "viewModel$delegate", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "chooseDate", "type", BuildConfig.FLAVOR, "isDataValid", BuildConfig.FLAVOR, "start", "end", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "onViewCreated", "view", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class BsdCommissionFilterFragment extends com.google.android.material.bottomsheet.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f14186a = {kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(BsdCommissionFilterFragment.class), "binding", "getBinding()Lid/anteraja/maa/agent/databinding/FragmentBsdCommissionFilterBinding;")), kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(BsdCommissionFilterFragment.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/CommissionViewModel;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lazy f14187b = kotlin.i.a(new m());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f14188c = androidx.fragment.app.ae.a(this, kotlin.jvm.internal.t.b(CommissionViewModel.class), new a(this), new b(this));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private HashMap f14189d;

    /* JADX INFO: Access modifiers changed from: private */
    public final gh h() {
        Lazy lazy = this.f14187b;
        KProperty kProperty = f14186a[0];
        return (gh) lazy.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CommissionViewModel i() {
        Lazy lazy = this.f14188c;
        KProperty kProperty = f14186a[1];
        return (CommissionViewModel) lazy.b();
    }

    public View b(int i2) {
        if (this.f14189d == null) {
            this.f14189d = new HashMap();
        }
        View view = (View) this.f14189d.get(Integer.valueOf(i2));
        if (view != null) {
            return view;
        }
        View f14172a = getF14172a();
        if (f14172a == null) {
            return null;
        }
        View viewFindViewById = f14172a.findViewById(i2);
        this.f14189d.put(Integer.valueOf(i2), viewFindViewById);
        return viewFindViewById;
    }

    public void g() {
        HashMap map = this.f14189d;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.d, androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        g();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.a$n */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "<anonymous parameter 0>", BuildConfig.FLAVOR, "bundle", "Landroid/os/Bundle;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class n extends Lambda implements Function2<String, Bundle, kotlin.v> {
        n() {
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
            String str2 = new SimpleDateFormat("dd/MM/yyyy", Locale.US).format(new SimpleDateFormat("d/M/yyyy", Locale.US).parse(bundle.getString("filterDate")));
            CommissionViewModel commissionViewModelI = BsdCommissionFilterFragment.this.i();
            kotlin.jvm.internal.j.a((Object) str2, "filterDate");
            commissionViewModelI.b(string, str2);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.a$m */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/agent/databinding/FragmentBsdCommissionFilterBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class m extends Lambda implements Function0<gh> {
        m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final gh a() {
            return gh.a(BsdCommissionFilterFragment.this.getLayoutInflater());
        }
    }

    public BsdCommissionFilterFragment() {
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        androidx.fragment.app.n childFragmentManager = getChildFragmentManager();
        kotlin.jvm.internal.j.a((Object) childFragmentManager, "childFragmentManager");
        androidx.fragment.app.t.a(childFragmentManager, "submitFilter", this, new n());
        gh ghVarH = h();
        kotlin.jvm.internal.j.a((Object) ghVarH, "binding");
        return ghVarH.a();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        j();
        k();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.a$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "group", "Lcom/google/android/material/chip/ChipGroup;", "kotlin.jvm.PlatformType", "checkedId", BuildConfig.FLAVOR, "onCheckedChanged"}, k = 3, mv = {1, 1, 15})
    static final class c implements ChipGroup.c {
        c() {
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // com.google.android.material.chip.ChipGroup.c
        public final void a(ChipGroup chipGroup, int i) {
            Chip chip = (Chip) BsdCommissionFilterFragment.this.h().f11463d.findViewById(i);
            if (chip == null) {
                BsdCommissionFilterFragment.this.i().c().b((String) null);
                TextInputLayout textInputLayout = BsdCommissionFilterFragment.this.h().r;
                kotlin.jvm.internal.j.a((Object) textInputLayout, "binding.tilStart");
                CharSequence charSequence = (CharSequence) null;
                textInputLayout.setError(charSequence);
                TextInputLayout textInputLayout2 = BsdCommissionFilterFragment.this.h().q;
                kotlin.jvm.internal.j.a((Object) textInputLayout2, "binding.tilEnd");
                textInputLayout2.setError(charSequence);
                FontTextView fontTextView = BsdCommissionFilterFragment.this.h().s;
                kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvInvalid");
                fontTextView.setText(BuildConfig.FLAVOR);
                LinearLayoutCompat linearLayoutCompat = BsdCommissionFilterFragment.this.h().o;
                kotlin.jvm.internal.j.a((Object) linearLayoutCompat, "binding.llCustomDate");
                linearLayoutCompat.setVisibility(8);
            }
            BsdCommissionFilterFragment.this.i().c().b(chip.getTag().toString());
            String strA = BsdCommissionFilterFragment.this.i().c().a();
            if (strA == null) {
                return;
            }
            switch (strA.hashCode()) {
                case 49:
                    if (strA.equals("1")) {
                        LinearLayoutCompat linearLayoutCompat2 = BsdCommissionFilterFragment.this.h().o;
                        kotlin.jvm.internal.j.a((Object) linearLayoutCompat2, "binding.llCustomDate");
                        linearLayoutCompat2.setVisibility(8);
                    }
                    break;
                case 50:
                    if (strA.equals("2")) {
                        LinearLayoutCompat linearLayoutCompat3 = BsdCommissionFilterFragment.this.h().o;
                        kotlin.jvm.internal.j.a((Object) linearLayoutCompat3, "binding.llCustomDate");
                        linearLayoutCompat3.setVisibility(8);
                    }
                    break;
                case 51:
                    if (strA.equals("3")) {
                        LinearLayoutCompat linearLayoutCompat4 = BsdCommissionFilterFragment.this.h().o;
                        kotlin.jvm.internal.j.a((Object) linearLayoutCompat4, "binding.llCustomDate");
                        linearLayoutCompat4.setVisibility(8);
                    }
                    break;
                case 52:
                    if (strA.equals("4")) {
                        LinearLayoutCompat linearLayoutCompat5 = BsdCommissionFilterFragment.this.h().o;
                        kotlin.jvm.internal.j.a((Object) linearLayoutCompat5, "binding.llCustomDate");
                        linearLayoutCompat5.setVisibility(0);
                    }
                    break;
            }
        }
    }

    private final void j() {
        h().f11463d.setOnCheckedChangeListener(new c());
        h().f11460a.setOnClickListener(new d());
        h().r.setEndIconOnClickListener(new e());
        h().q.setEndIconOnClickListener(new f());
        h().f11462c.setOnClickListener(new g());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.a$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<androidx.lifecycle.ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f14190a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.fragment.app.e eVar) {
            super(0);
            this.f14190a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final androidx.lifecycle.ai a() {
            androidx.fragment.app.f fVarRequireActivity = this.f14190a.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            androidx.lifecycle.ai viewModelStore = fVarRequireActivity.getViewModelStore();
            kotlin.jvm.internal.j.a((Object) viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.a$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<ah.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f14191a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(androidx.fragment.app.e eVar) {
            super(0);
            this.f14191a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ah.b a() {
            androidx.fragment.app.f fVarRequireActivity = this.f14191a.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            ah.b defaultViewModelProviderFactory = fVarRequireActivity.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.j.a((Object) defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.a$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Removed duplicated region for block: B:52:0x01f9  */
        @Override // android.view.View.OnClickListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void onClick(android.view.View r10) {
            /*
                Method dump skipped, instruction units count: 570
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.view.ui.BsdCommissionFilterFragment.d.onClick(android.view.View):void");
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.a$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BsdCommissionFilterFragment.this.a("start");
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.a$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            TextInputEditText textInputEditText = (TextInputEditText) BsdCommissionFilterFragment.this.b(b.f.fU);
            kotlin.jvm.internal.j.a((Object) textInputEditText, "etStart");
            Editable text = textInputEditText.getText();
            if (!(text == null || kotlin.text.n.a(text))) {
                BsdCommissionFilterFragment.this.a("end");
                return;
            }
            TextInputLayout textInputLayout = (TextInputLayout) BsdCommissionFilterFragment.this.b(b.f.ny);
            kotlin.jvm.internal.j.a((Object) textInputLayout, "tilStart");
            textInputLayout.setError("Tgl harus diisi");
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.a$g */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BsdCommissionFilterFragment.this.h().f11463d.a();
            BsdCommissionFilterFragment.this.h().m.setText(BuildConfig.FLAVOR);
            BsdCommissionFilterFragment.this.h().l.setText(BuildConfig.FLAVOR);
            BsdCommissionFilterFragment.this.i().c().b((String) null);
            LinearLayoutCompat linearLayoutCompat = BsdCommissionFilterFragment.this.h().o;
            kotlin.jvm.internal.j.a((Object) linearLayoutCompat, "binding.llCustomDate");
            linearLayoutCompat.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.a$h */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class h<T> implements androidx.lifecycle.x<String> {
        h() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            FontTextView fontTextView = BsdCommissionFilterFragment.this.h().f11460a;
            kotlin.jvm.internal.j.a((Object) fontTextView, "binding.btnConfirm");
            String str2 = str;
            fontTextView.setEnabled(!(str2 == null || kotlin.text.n.a((CharSequence) str2)));
        }
    }

    private final void k() {
        i().c().a(getViewLifecycleOwner(), new h());
        i().f().a(getViewLifecycleOwner(), new i());
        i().g().a(getViewLifecycleOwner(), new j());
        i().m().a(getViewLifecycleOwner(), new k());
        i().j().a(getViewLifecycleOwner(), new l());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.a$i */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class i<T> implements androidx.lifecycle.x<String> {
        i() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (str2 == null || kotlin.text.n.a((CharSequence) str2)) {
                return;
            }
            TextInputLayout textInputLayout = BsdCommissionFilterFragment.this.h().r;
            kotlin.jvm.internal.j.a((Object) textInputLayout, "binding.tilStart");
            textInputLayout.setError((CharSequence) null);
            FontTextView fontTextView = BsdCommissionFilterFragment.this.h().s;
            kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvInvalid");
            fontTextView.setText(BuildConfig.FLAVOR);
            BsdCommissionFilterFragment.this.h().m.setText(str2);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.a$j */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class j<T> implements androidx.lifecycle.x<String> {
        j() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (str2 == null || kotlin.text.n.a((CharSequence) str2)) {
                return;
            }
            TextInputLayout textInputLayout = BsdCommissionFilterFragment.this.h().q;
            kotlin.jvm.internal.j.a((Object) textInputLayout, "binding.tilEnd");
            textInputLayout.setError((CharSequence) null);
            FontTextView fontTextView = BsdCommissionFilterFragment.this.h().s;
            kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvInvalid");
            fontTextView.setText(BuildConfig.FLAVOR);
            BsdCommissionFilterFragment.this.h().l.setText(str2);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.a$k */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class k<T> implements androidx.lifecycle.x<Boolean> {
        k() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                ProgressBar progressBar = BsdCommissionFilterFragment.this.h().p;
                kotlin.jvm.internal.j.a((Object) progressBar, "binding.loading");
                progressBar.setVisibility(0);
                FontTextView fontTextView = BsdCommissionFilterFragment.this.h().f11460a;
                kotlin.jvm.internal.j.a((Object) fontTextView, "binding.btnConfirm");
                fontTextView.setEnabled(false);
                FontTextView fontTextView2 = BsdCommissionFilterFragment.this.h().n;
                kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.ftSubmit");
                fontTextView2.setVisibility(8);
                return;
            }
            ProgressBar progressBar2 = BsdCommissionFilterFragment.this.h().p;
            kotlin.jvm.internal.j.a((Object) progressBar2, "binding.loading");
            progressBar2.setVisibility(8);
            FontTextView fontTextView3 = BsdCommissionFilterFragment.this.h().n;
            kotlin.jvm.internal.j.a((Object) fontTextView3, "binding.ftSubmit");
            fontTextView3.setVisibility(0);
            FontTextView fontTextView4 = BsdCommissionFilterFragment.this.h().f11460a;
            kotlin.jvm.internal.j.a((Object) fontTextView4, "binding.btnConfirm");
            fontTextView4.setEnabled(true);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.a$l */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class l<T> implements androidx.lifecycle.x<String> {
        l() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            if (str != null) {
                UiHelper uiHelper = UiHelper.f16652a;
                androidx.fragment.app.f fVarRequireActivity = BsdCommissionFilterFragment.this.requireActivity();
                kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
                CoordinatorLayout coordinatorLayout = BsdCommissionFilterFragment.this.h().k;
                kotlin.jvm.internal.j.a((Object) coordinatorLayout, "binding.clToast");
                uiHelper.b(fVarRequireActivity, coordinatorLayout, str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("dateType", str);
        bundle.putSerializable("startDate", new SimpleDateFormat("dd/MM/yyyy", Locale.US).format(new SimpleDateFormat("yyyy-MM-dd", Locale.US).parse(i().h().a())));
        BsdDatePickerCmsnFragment bsdDatePickerCmsnFragment = new BsdDatePickerCmsnFragment();
        bsdDatePickerCmsnFragment.setArguments(bundle);
        bsdDatePickerCmsnFragment.a(true);
        bsdDatePickerCmsnFragment.a(getChildFragmentManager(), getString(b.l.bT));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean a(String str, String str2) {
        String str3 = str;
        boolean z = true;
        if (str3 == null || kotlin.text.n.a((CharSequence) str3)) {
            TextInputLayout textInputLayout = h().r;
            kotlin.jvm.internal.j.a((Object) textInputLayout, "binding.tilStart");
            textInputLayout.setError("Tgl harus diisi");
            return false;
        }
        String str4 = str2;
        if (str4 == null || kotlin.text.n.a((CharSequence) str4)) {
            TextInputLayout textInputLayout2 = h().q;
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
                FontTextView fontTextView = h().s;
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

    @Override // androidx.fragment.app.e
    public void onResume() {
        super.onResume();
        h().f11463d.a();
        h().m.setText(BuildConfig.FLAVOR);
        h().l.setText(BuildConfig.FLAVOR);
        i().c().b((String) null);
    }
}
