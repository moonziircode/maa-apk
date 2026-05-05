package id.anteraja.maa.agent.view.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.fp;
import id.anteraja.maa.agent.view.ui.claimrevamp.NewClaimActivity;
import id.anteraja.maa.agent.view.ui.createordernew.CreateOrderActivity;
import id.anteraja.maa.agent.view.ui.pickupserah.PickupSerahActivity;
import id.anteraja.maa.agent.viewmodel.MaaTaskListViewModel;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.e, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0002J\b\u0010\u0012\u001a\u00020\u0011H\u0002J\u0012\u0010\u0013\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J&\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u001a\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u00172\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u001e\u001a\u00020\u0011H\u0002R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000b\u001a\u00020\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\b\u001a\u0004\b\r\u0010\u000e¨\u0006\u001f"}, d2 = {"Lid/anteraja/maa/agent/view/ui/BsdKelolaPaketTasklistFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/BsdKelolaPaketTasklistBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/BsdKelolaPaketTasklistBinding;", "binding$delegate", "Lkotlin/Lazy;", "selected", BuildConfig.FLAVOR, "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaTaskListViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/MaaTaskListViewModel;", "viewModel$delegate", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "resetButton", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class BsdKelolaPaketTasklistFragment extends com.google.android.material.bottomsheet.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f15662a = {kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(BsdKelolaPaketTasklistFragment.class), "binding", "getBinding()Lid/anteraja/maa/agent/databinding/BsdKelolaPaketTasklistBinding;")), kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(BsdKelolaPaketTasklistFragment.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/MaaTaskListViewModel;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lazy f15663b = kotlin.i.a(new i());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f15664c = BuildConfig.FLAVOR;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Lazy f15665d;
    private HashMap e;

    /* JADX INFO: Access modifiers changed from: private */
    public final fp i() {
        Lazy lazy = this.f15663b;
        KProperty kProperty = f15662a[0];
        return (fp) lazy.b();
    }

    public final MaaTaskListViewModel g() {
        Lazy lazy = this.f15665d;
        KProperty kProperty = f15662a[1];
        return (MaaTaskListViewModel) lazy.b();
    }

    public void h() {
        HashMap map = this.e;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.d, androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        h();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.e$i */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/agent/databinding/BsdKelolaPaketTasklistBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class i extends Lambda implements Function0<fp> {
        i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final fp a() {
            return fp.a(BsdKelolaPaketTasklistFragment.this.getLayoutInflater());
        }
    }

    public BsdKelolaPaketTasklistFragment() {
        a aVar = new a(this);
        this.f15665d = androidx.fragment.app.ae.a(this, kotlin.jvm.internal.t.b(MaaTaskListViewModel.class), new b(aVar), (Function0) null);
    }

    @Override // androidx.fragment.app.d, androidx.fragment.app.e
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        a(0, b.m.f11219a);
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        fp fpVarI = i();
        kotlin.jvm.internal.j.a((Object) fpVarI, "binding");
        return fpVarI.a();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        j();
        k();
        g().n();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.e$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BsdKelolaPaketTasklistFragment.this.l();
            kotlin.jvm.internal.j.a((Object) view, "it");
            view.setBackground(androidx.core.content.a.a(BsdKelolaPaketTasklistFragment.this.requireContext(), b.e.M));
            FontTextView fontTextView = BsdKelolaPaketTasklistFragment.this.i().f11428a;
            kotlin.jvm.internal.j.a((Object) fontTextView, "binding.btnConfirm");
            fontTextView.setEnabled(true);
            BsdKelolaPaketTasklistFragment.this.f15664c = "Create";
        }
    }

    private final void j() {
        i().f11429b.setOnClickListener(new c());
        i().f11430c.setOnClickListener(new d());
        i().f11431d.setOnClickListener(new e());
        i().e.setOnClickListener(new f());
        i().f11428a.setOnClickListener(new g());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.e$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BsdKelolaPaketTasklistFragment.this.l();
            kotlin.jvm.internal.j.a((Object) view, "it");
            view.setBackground(androidx.core.content.a.a(BsdKelolaPaketTasklistFragment.this.requireContext(), b.e.M));
            FontTextView fontTextView = BsdKelolaPaketTasklistFragment.this.i().f11428a;
            kotlin.jvm.internal.j.a((Object) fontTextView, "binding.btnConfirm");
            fontTextView.setEnabled(true);
            BsdKelolaPaketTasklistFragment.this.f15664c = "Claim";
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.e$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/fragment/app/Fragment;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<androidx.fragment.app.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f15666a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.fragment.app.e eVar) {
            super(0);
            this.f15666a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final androidx.fragment.app.e a() {
            return this.f15666a;
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.e$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<androidx.lifecycle.ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0 f15667a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Function0 function0) {
            super(0);
            this.f15667a = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final androidx.lifecycle.ai a() {
            androidx.lifecycle.ai viewModelStore = ((androidx.lifecycle.aj) this.f15667a.a()).getViewModelStore();
            kotlin.jvm.internal.j.a((Object) viewModelStore, "ownerProducer().viewModelStore");
            return viewModelStore;
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.e$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BsdKelolaPaketTasklistFragment.this.l();
            kotlin.jvm.internal.j.a((Object) view, "it");
            view.setBackground(androidx.core.content.a.a(BsdKelolaPaketTasklistFragment.this.requireContext(), b.e.M));
            FontTextView fontTextView = BsdKelolaPaketTasklistFragment.this.i().f11428a;
            kotlin.jvm.internal.j.a((Object) fontTextView, "binding.btnConfirm");
            fontTextView.setEnabled(true);
            BsdKelolaPaketTasklistFragment.this.f15664c = "Serah";
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.e$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BsdKelolaPaketTasklistFragment.this.l();
            kotlin.jvm.internal.j.a((Object) view, "it");
            view.setBackground(androidx.core.content.a.a(BsdKelolaPaketTasklistFragment.this.requireContext(), b.e.M));
            FontTextView fontTextView = BsdKelolaPaketTasklistFragment.this.i().f11428a;
            kotlin.jvm.internal.j.a((Object) fontTextView, "binding.btnConfirm");
            fontTextView.setEnabled(true);
            BsdKelolaPaketTasklistFragment.this.f15664c = "Titip";
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.e$g */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class g implements View.OnClickListener {
        g() {
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            String str = BsdKelolaPaketTasklistFragment.this.f15664c;
            switch (str.hashCode()) {
                case 65189916:
                    if (str.equals("Claim")) {
                        Context contextRequireContext = BsdKelolaPaketTasklistFragment.this.requireContext();
                        kotlin.jvm.internal.j.a((Object) contextRequireContext, "this.requireContext()");
                        BsdKelolaPaketTasklistFragment.this.startActivity(id.anteraja.maa.common.utils.w.b(contextRequireContext, NewClaimActivity.class));
                        BsdKelolaPaketTasklistFragment.this.a();
                    }
                    break;
                case 79773799:
                    if (str.equals("Serah")) {
                        Context contextRequireContext2 = BsdKelolaPaketTasklistFragment.this.requireContext();
                        kotlin.jvm.internal.j.a((Object) contextRequireContext2, "requireContext()");
                        BsdKelolaPaketTasklistFragment.this.requireActivity().startActivity(id.anteraja.maa.common.utils.w.b(contextRequireContext2, PickupSerahActivity.class));
                        BsdKelolaPaketTasklistFragment.this.a();
                    }
                    break;
                case 80818662:
                    if (str.equals("Titip")) {
                        TitipInputNikBsdFragment titipInputNikBsdFragment = new TitipInputNikBsdFragment();
                        titipInputNikBsdFragment.a(true);
                        androidx.fragment.app.f fVarRequireActivity = BsdKelolaPaketTasklistFragment.this.requireActivity();
                        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
                        titipInputNikBsdFragment.a(fVarRequireActivity.getSupportFragmentManager(), BuildConfig.FLAVOR);
                    }
                    break;
                case 2026540316:
                    if (str.equals("Create")) {
                        Context contextRequireContext3 = BsdKelolaPaketTasklistFragment.this.requireContext();
                        kotlin.jvm.internal.j.a((Object) contextRequireContext3, "this.requireContext()");
                        BsdKelolaPaketTasklistFragment.this.startActivity(id.anteraja.maa.common.utils.w.b(contextRequireContext3, CreateOrderActivity.class));
                        BsdKelolaPaketTasklistFragment.this.a();
                    }
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.e$h */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class h<T> implements androidx.lifecycle.x<Boolean> {
        h() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            if (bool != null) {
                if (bool.booleanValue()) {
                    ConstraintLayout constraintLayout = BsdKelolaPaketTasklistFragment.this.i().e;
                    kotlin.jvm.internal.j.a((Object) constraintLayout, "binding.clTitip");
                    constraintLayout.setVisibility(0);
                    FontTextView fontTextView = BsdKelolaPaketTasklistFragment.this.i().l;
                    kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvHandOverLabel");
                    fontTextView.setVisibility(0);
                    ConstraintLayout constraintLayout2 = BsdKelolaPaketTasklistFragment.this.i().f11431d;
                    kotlin.jvm.internal.j.a((Object) constraintLayout2, "binding.clSerah");
                    constraintLayout2.setVisibility(0);
                    return;
                }
                ConstraintLayout constraintLayout3 = BsdKelolaPaketTasklistFragment.this.i().e;
                kotlin.jvm.internal.j.a((Object) constraintLayout3, "binding.clTitip");
                constraintLayout3.setVisibility(8);
                FontTextView fontTextView2 = BsdKelolaPaketTasklistFragment.this.i().l;
                kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.tvHandOverLabel");
                fontTextView2.setVisibility(8);
                ConstraintLayout constraintLayout4 = BsdKelolaPaketTasklistFragment.this.i().f11431d;
                kotlin.jvm.internal.j.a((Object) constraintLayout4, "binding.clSerah");
                constraintLayout4.setVisibility(8);
            }
        }
    }

    private final void k() {
        g().k().a(getViewLifecycleOwner(), new h());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l() {
        ConstraintLayout constraintLayout = i().f11429b;
        kotlin.jvm.internal.j.a((Object) constraintLayout, "binding.clCreateOrder");
        constraintLayout.setBackground(androidx.core.content.a.a(requireContext(), b.e.L));
        ConstraintLayout constraintLayout2 = i().f11430c;
        kotlin.jvm.internal.j.a((Object) constraintLayout2, "binding.clKlaimPaket");
        constraintLayout2.setBackground(androidx.core.content.a.a(requireContext(), b.e.L));
        ConstraintLayout constraintLayout3 = i().e;
        kotlin.jvm.internal.j.a((Object) constraintLayout3, "binding.clTitip");
        constraintLayout3.setBackground(androidx.core.content.a.a(requireContext(), b.e.L));
        ConstraintLayout constraintLayout4 = i().f11431d;
        kotlin.jvm.internal.j.a((Object) constraintLayout4, "binding.clSerah");
        constraintLayout4.setBackground(androidx.core.content.a.a(requireContext(), b.e.L));
        FontTextView fontTextView = i().f11428a;
        kotlin.jvm.internal.j.a((Object) fontTextView, "binding.btnConfirm");
        fontTextView.setEnabled(false);
    }
}
