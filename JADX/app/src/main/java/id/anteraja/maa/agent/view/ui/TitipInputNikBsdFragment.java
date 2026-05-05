package id.anteraja.maa.agent.view.ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.textfield.TextInputLayout;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b.lu;
import id.anteraja.maa.agent.view.ui.pickuptitip.PickupTitipActivity;
import id.anteraja.maa.agent.viewmodel.TitipPickupViewModel;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.common.utils.ui.FontEditText;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bj, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0002J\b\u0010\u0011\u001a\u00020\u0010H\u0002J\b\u0010\u0012\u001a\u00020\u0010H\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0002J&\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\u001a\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u00162\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\f¨\u0006\u001f"}, d2 = {"Lid/anteraja/maa/agent/view/ui/TitipInputNikBsdFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentTitipInputNikBsdBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentTitipInputNikBsdBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/FragmentTitipInputNikBsdBinding;)V", "viewModel", "Lid/anteraja/maa/agent/viewmodel/TitipPickupViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/TitipPickupViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "initView", "isNikValid", BuildConfig.FLAVOR, "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class TitipInputNikBsdFragment extends com.google.android.material.bottomsheet.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f14600a = {kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(TitipInputNikBsdFragment.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/TitipPickupViewModel;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public lu f14601b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f14602c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private HashMap f14603d;

    /* JADX INFO: Access modifiers changed from: private */
    public final TitipPickupViewModel i() {
        Lazy lazy = this.f14602c;
        KProperty kProperty = f14600a[0];
        return (TitipPickupViewModel) lazy.b();
    }

    public void h() {
        HashMap map = this.f14603d;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.d, androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        h();
    }

    public TitipInputNikBsdFragment() {
        a aVar = new a(this);
        this.f14602c = androidx.fragment.app.ae.a(this, kotlin.jvm.internal.t.b(TitipPickupViewModel.class), new b(aVar), (Function0) null);
    }

    public final lu g() {
        lu luVar = this.f14601b;
        if (luVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return luVar;
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        lu luVarA = lu.a(inflater, container, false);
        kotlin.jvm.internal.j.a((Object) luVarA, "FragmentTitipInputNikBsd…flater, container, false)");
        this.f14601b = luVarA;
        if (luVarA == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return luVarA.a();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        j();
        k();
        m();
    }

    private final void j() {
        i().o();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bj$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (TitipInputNikBsdFragment.this.l()) {
                TitipPickupViewModel titipPickupViewModelI = TitipInputNikBsdFragment.this.i();
                FontEditText fontEditText = TitipInputNikBsdFragment.this.g().e;
                kotlin.jvm.internal.j.a((Object) fontEditText, "binding.etNik");
                titipPickupViewModelI.a(String.valueOf(fontEditText.getText()));
                TitipInputNikBsdFragment.this.i().q();
            }
        }
    }

    private final void k() {
        lu luVar = this.f14601b;
        if (luVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        luVar.f11882b.setOnClickListener(new c());
        lu luVar2 = this.f14601b;
        if (luVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        luVar2.f11881a.setOnClickListener(new d());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bj$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            TitipInputNikBsdFragment.this.a();
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bj$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/fragment/app/Fragment;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<androidx.fragment.app.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f14604a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.fragment.app.e eVar) {
            super(0);
            this.f14604a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final androidx.fragment.app.e a() {
            return this.f14604a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean l() {
        lu luVar = this.f14601b;
        if (luVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        FontEditText fontEditText = luVar.e;
        kotlin.jvm.internal.j.a((Object) fontEditText, "binding.etNik");
        Editable text = fontEditText.getText();
        if (!(text == null || kotlin.text.n.a(text))) {
            return true;
        }
        lu luVar2 = this.f14601b;
        if (luVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        TextInputLayout textInputLayout = luVar2.i;
        kotlin.jvm.internal.j.a((Object) textInputLayout, "binding.tilNik");
        textInputLayout.setError("Mohon isi NIK");
        return false;
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bj$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<androidx.lifecycle.ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0 f14605a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Function0 function0) {
            super(0);
            this.f14605a = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final androidx.lifecycle.ai a() {
            androidx.lifecycle.ai viewModelStore = ((androidx.lifecycle.aj) this.f14605a.a()).getViewModelStore();
            kotlin.jvm.internal.j.a((Object) viewModelStore, "ownerProducer().viewModelStore");
            return viewModelStore;
        }
    }

    private final void m() {
        i().n().a(getViewLifecycleOwner(), new e());
        i().e().a(getViewLifecycleOwner(), new f());
        i().l().a(getViewLifecycleOwner(), new g());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bj$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements androidx.lifecycle.x<String> {
        e() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            if (str != null) {
                UiHelper uiHelper = UiHelper.f16652a;
                androidx.fragment.app.f fVarRequireActivity = TitipInputNikBsdFragment.this.requireActivity();
                kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
                CoordinatorLayout coordinatorLayout = TitipInputNikBsdFragment.this.g().f11884d;
                kotlin.jvm.internal.j.a((Object) coordinatorLayout, "binding.clToast");
                uiHelper.b(fVarRequireActivity, coordinatorLayout, str);
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bj$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Integer;)V"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements androidx.lifecycle.x<Integer> {
        f() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Integer num) {
            if (num != null) {
                int iIntValue = num.intValue();
                if (iIntValue > 0) {
                    androidx.fragment.app.f fVarRequireActivity = TitipInputNikBsdFragment.this.requireActivity();
                    kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
                    Intent intentB = id.anteraja.maa.common.utils.w.b(fVarRequireActivity, PickupTitipActivity.class);
                    FontEditText fontEditText = TitipInputNikBsdFragment.this.g().e;
                    kotlin.jvm.internal.j.a((Object) fontEditText, "binding.etNik");
                    intentB.putExtra("nikSatria", String.valueOf(fontEditText.getText()));
                    TitipInputNikBsdFragment.this.requireActivity().startActivity(intentB);
                    TitipInputNikBsdFragment.this.a();
                    return;
                }
                if (iIntValue == 0) {
                    UiHelper uiHelper = UiHelper.f16652a;
                    androidx.fragment.app.f fVarRequireActivity2 = TitipInputNikBsdFragment.this.requireActivity();
                    kotlin.jvm.internal.j.a((Object) fVarRequireActivity2, "requireActivity()");
                    CoordinatorLayout coordinatorLayout = TitipInputNikBsdFragment.this.g().f11884d;
                    kotlin.jvm.internal.j.a((Object) coordinatorLayout, "binding.clToast");
                    uiHelper.b(fVarRequireActivity2, coordinatorLayout, "Belum ada AWB tersedia");
                }
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bj$g */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements androidx.lifecycle.x<Boolean> {
        g() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                ProgressBar progressBar = TitipInputNikBsdFragment.this.g().h;
                kotlin.jvm.internal.j.a((Object) progressBar, "binding.loading");
                progressBar.setVisibility(0);
                FontTextView fontTextView = TitipInputNikBsdFragment.this.g().f;
                kotlin.jvm.internal.j.a((Object) fontTextView, "binding.ftSubmit");
                fontTextView.setVisibility(8);
                return;
            }
            ProgressBar progressBar2 = TitipInputNikBsdFragment.this.g().h;
            kotlin.jvm.internal.j.a((Object) progressBar2, "binding.loading");
            progressBar2.setVisibility(8);
            FontTextView fontTextView2 = TitipInputNikBsdFragment.this.g().f;
            kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.ftSubmit");
            fontTextView2.setVisibility(0);
        }
    }
}
