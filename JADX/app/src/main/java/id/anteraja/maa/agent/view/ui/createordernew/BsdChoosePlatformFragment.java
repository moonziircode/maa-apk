package id.anteraja.maa.agent.view.ui.createordernew;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.ae;
import androidx.lifecycle.ah;
import androidx.lifecycle.ai;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.fm;
import id.anteraja.maa.agent.model.response.PlatformInfo;
import id.anteraja.maa.agent.viewmodel.CreateOrderViewModel;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0002J\u0012\u0010\u0012\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J&\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u001a\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u00162\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\b\u001a\u0004\b\r\u0010\u000e¨\u0006\u001d"}, d2 = {"Lid/anteraja/maa/agent/view/ui/createordernew/BsdChoosePlatformFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/BsdChoosePlatformFragmentBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/BsdChoosePlatformFragmentBinding;", "binding$delegate", "Lkotlin/Lazy;", "platform", BuildConfig.FLAVOR, "sharedViewModel", "Lid/anteraja/maa/agent/viewmodel/CreateOrderViewModel;", "getSharedViewModel", "()Lid/anteraja/maa/agent/viewmodel/CreateOrderViewModel;", "sharedViewModel$delegate", "bindViewEvent", BuildConfig.FLAVOR, "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class BsdChoosePlatformFragment extends com.google.android.material.bottomsheet.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f15223a = {kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(BsdChoosePlatformFragment.class), "binding", "getBinding()Lid/anteraja/maa/agent/databinding/BsdChoosePlatformFragmentBinding;")), kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(BsdChoosePlatformFragment.class), "sharedViewModel", "getSharedViewModel()Lid/anteraja/maa/agent/viewmodel/CreateOrderViewModel;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lazy f15224b = kotlin.i.a(new f());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f15225c = ae.a(this, kotlin.jvm.internal.t.b(CreateOrderViewModel.class), new a(this), new b(this));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f15226d;
    private HashMap e;

    /* JADX INFO: Access modifiers changed from: private */
    public final fm h() {
        Lazy lazy = this.f15224b;
        KProperty kProperty = f15223a[0];
        return (fm) lazy.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CreateOrderViewModel i() {
        Lazy lazy = this.f15225c;
        KProperty kProperty = f15223a[1];
        return (CreateOrderViewModel) lazy.b();
    }

    public void g() {
        HashMap map = this.e;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.d, androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        g();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/agent/databinding/BsdChoosePlatformFragmentBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class f extends Lambda implements Function0<fm> {
        f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final fm a() {
            return fm.a(BsdChoosePlatformFragment.this.getLayoutInflater());
        }
    }

    public BsdChoosePlatformFragment() {
    }

    @Override // androidx.fragment.app.d, androidx.fragment.app.e
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        a(0, b.m.f11219a);
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        fm fmVarH = h();
        kotlin.jvm.internal.j.a((Object) fmVarH, "binding");
        return fmVarH.a();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        j();
    }

    private final void j() {
        h().f11424c.setOnClickListener(new c());
        h().f11423b.setOnClickListener(new d());
        h().f11422a.setOnClickListener(new e());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            kotlin.jvm.internal.j.a((Object) view, "it");
            view.setBackground(androidx.core.content.a.a(BsdChoosePlatformFragment.this.requireContext(), b.e.W));
            LinearLayout linearLayout = BsdChoosePlatformFragment.this.h().f11423b;
            kotlin.jvm.internal.j.a((Object) linearLayout, "binding.clAccount1");
            linearLayout.setBackground(androidx.core.content.a.a(BsdChoosePlatformFragment.this.requireContext(), b.e.U));
            BsdChoosePlatformFragment.this.f15226d = "MAA_BIZA";
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            kotlin.jvm.internal.j.a((Object) view, "it");
            view.setBackground(androidx.core.content.a.a(BsdChoosePlatformFragment.this.requireContext(), b.e.W));
            LinearLayout linearLayout = BsdChoosePlatformFragment.this.h().f11424c;
            kotlin.jvm.internal.j.a((Object) linearLayout, "binding.clAccount2");
            linearLayout.setBackground(androidx.core.content.a.a(BsdChoosePlatformFragment.this.requireContext(), b.e.U));
            BsdChoosePlatformFragment.this.f15226d = "MAA_MAA";
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            String str = BsdChoosePlatformFragment.this.f15226d;
            if (str != null) {
                int iHashCode = str.hashCode();
                if (iHashCode != 561275264) {
                    if (iHashCode == 1542136603 && str.equals("MAA_MAA")) {
                        BsdChoosePlatformFragment.this.i().c().b(BsdChoosePlatformFragment.this.f15226d);
                        BsdChoosePlatformFragment.this.i().a(new PlatformInfo(BuildConfig.FLAVOR, BuildConfig.FLAVOR, BuildConfig.FLAVOR, BuildConfig.FLAVOR, BuildConfig.FLAVOR, BuildConfig.FLAVOR));
                        androidx.navigation.fragment.b.a(BsdChoosePlatformFragment.this).a(b.f.lk, false);
                        return;
                    }
                } else if (str.equals("MAA_BIZA")) {
                    androidx.navigation.o oVarA = id.anteraja.maa.agent.view.ui.createordernew.a.a();
                    kotlin.jvm.internal.j.a((Object) oVarA, "BsdChoosePlatformFragmen…sPickPlatformToScanBiza()");
                    androidx.navigation.fragment.b.a(BsdChoosePlatformFragment.this).a(oVarA);
                    return;
                }
            }
            androidx.navigation.fragment.b.a(BsdChoosePlatformFragment.this).a(b.f.lk, false);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f15227a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.fragment.app.e eVar) {
            super(0);
            this.f15227a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ai a() {
            androidx.fragment.app.f fVarRequireActivity = this.f15227a.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            ai viewModelStore = fVarRequireActivity.getViewModelStore();
            kotlin.jvm.internal.j.a((Object) viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<ah.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f15228a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(androidx.fragment.app.e eVar) {
            super(0);
            this.f15228a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ah.b a() {
            androidx.fragment.app.f fVarRequireActivity = this.f15228a.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            ah.b defaultViewModelProviderFactory = fVarRequireActivity.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.j.a((Object) defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }
}
