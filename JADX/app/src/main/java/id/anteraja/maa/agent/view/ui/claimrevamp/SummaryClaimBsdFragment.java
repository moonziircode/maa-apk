package id.anteraja.maa.agent.view.ui.claimrevamp;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.ae;
import androidx.lifecycle.ah;
import androidx.lifecycle.ai;
import androidx.lifecycle.x;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.lk;
import id.anteraja.maa.agent.model.MaaTask;
import id.anteraja.maa.agent.viewmodel.DropoffClaimViewModel;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.utils.StringUtils;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.i;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.t;
import kotlin.reflect.KProperty;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.claimrevamp.f, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001+B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0019\u001a\u00020\u001aH\u0002J\b\u0010\u001b\u001a\u00020\u001aH\u0002J\b\u0010\u001c\u001a\u00020\u001aH\u0002J\u0010\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\u0012\u0010 \u001a\u00020\u001a2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J&\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\u001a\u0010)\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020$2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\b\u001a\u0004\b\u0016\u0010\u0017¨\u0006,"}, d2 = {"Lid/anteraja/maa/agent/view/ui/claimrevamp/SummaryClaimBsdFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentSummaryClaimBsdBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentSummaryClaimBsdBinding;", "binding$delegate", "Lkotlin/Lazy;", "listener", "Lid/anteraja/maa/agent/view/ui/claimrevamp/SummaryClaimBsdFragment$OnDialogActionListener;", "totalPaket", BuildConfig.FLAVOR, "getTotalPaket", "()I", "setTotalPaket", "(I)V", "totalUnpaid", "getTotalUnpaid", "setTotalUnpaid", "viewModel", "Lid/anteraja/maa/agent/viewmodel/DropoffClaimViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/DropoffClaimViewModel;", "viewModel$delegate", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "initView", "onAttach", "context", "Landroid/content/Context;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "OnDialogActionListener", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class SummaryClaimBsdFragment extends com.google.android.material.bottomsheet.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f15020a = {t.a(new r(t.b(SummaryClaimBsdFragment.class), "binding", "getBinding()Lid/anteraja/maa/agent/databinding/FragmentSummaryClaimBsdBinding;")), t.a(new r(t.b(SummaryClaimBsdFragment.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/DropoffClaimViewModel;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lazy f15021b = i.a(new h());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f15022c = ae.a(this, t.b(DropoffClaimViewModel.class), new a(this), new b(this));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f15023d;
    private int e;
    private c f;
    private HashMap g;

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.claimrevamp.f$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lid/anteraja/maa/agent/view/ui/claimrevamp/SummaryClaimBsdFragment$OnDialogActionListener;", BuildConfig.FLAVOR, "onDialogConfirmed", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public interface c {
        void b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final lk j() {
        Lazy lazy = this.f15021b;
        KProperty kProperty = f15020a[0];
        return (lk) lazy.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DropoffClaimViewModel k() {
        Lazy lazy = this.f15022c;
        KProperty kProperty = f15020a[1];
        return (DropoffClaimViewModel) lazy.b();
    }

    public void i() {
        HashMap map = this.g;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.d, androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        i();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.claimrevamp.f$h */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/agent/databinding/FragmentSummaryClaimBsdBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class h extends Lambda implements Function0<lk> {
        h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final lk a() {
            return lk.a(SummaryClaimBsdFragment.this.getLayoutInflater());
        }
    }

    public SummaryClaimBsdFragment() {
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getF15023d() {
        return this.f15023d;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final int getE() {
        return this.e;
    }

    @Override // androidx.fragment.app.d, androidx.fragment.app.e
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.c(inflater, "inflater");
        lk lkVarJ = j();
        j.a((Object) lkVarJ, "binding");
        return lkVarJ.a();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        l();
        m();
        n();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void l() {
        int size;
        k().m().b(new Pair<>(null, null));
        Integer numA = k().b().a();
        Object objValueOf = 0;
        Integer num = numA;
        if (numA == null) {
            num = objValueOf;
        }
        int iIntValue = num.intValue();
        Integer numA2 = k().c().a();
        Integer num2 = numA2;
        if (numA2 == null) {
            num2 = objValueOf;
        }
        this.f15023d = iIntValue + num2.intValue();
        ArrayList<MaaTask> arrayListA = k().g().a();
        if (arrayListA != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : arrayListA) {
                if (!j.a((Object) ((MaaTask) obj).getPaymentStatus(), (Object) "PAID")) {
                    arrayList.add(obj);
                }
            }
            size = arrayList.size();
        } else {
            size = 0;
        }
        this.e = size;
        TextView textView = j().j;
        j.a((Object) textView, "binding.tvTotalTask");
        textView.setText(String.valueOf(this.f15023d));
        TextView textView2 = j().k;
        j.a((Object) textView2, "binding.tvTotalUnpaid");
        textView2.setText(String.valueOf(this.e));
        TextView textView3 = j().l;
        j.a((Object) textView3, "binding.tvUnpaidPrice");
        Context contextA = CommonLib.f16471b.a();
        int i = b.l.bd;
        Object[] objArr = new Object[1];
        StringUtils stringUtils = StringUtils.f16651a;
        ArrayList<MaaTask> arrayListA2 = k().g().a();
        if (arrayListA2 != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : arrayListA2) {
                if (!j.a((Object) ((MaaTask) obj2).getPaymentStatus(), (Object) "PAID")) {
                    arrayList2.add(obj2);
                }
            }
            double deliveryPrice = 0.0d;
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                deliveryPrice += ((MaaTask) it.next()).getDeliveryPrice();
            }
            objValueOf = Double.valueOf(deliveryPrice);
        }
        objArr[0] = stringUtils.d(objValueOf.toString());
        textView3.setText(contextA.getString(i, objArr));
    }

    private final void m() {
        j().f11847a.setOnClickListener(new d());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.claimrevamp.f$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (SummaryClaimBsdFragment.this.getF15023d() == 0) {
                SummaryClaimBsdFragment.this.k().a("Mohon Tambah Order", false);
                return;
            }
            if (SummaryClaimBsdFragment.this.getE() == SummaryClaimBsdFragment.this.getF15023d()) {
                UiHelper uiHelper = UiHelper.f16652a;
                Context contextRequireContext = SummaryClaimBsdFragment.this.requireContext();
                j.a((Object) contextRequireContext, "requireContext()");
                CoordinatorLayout coordinatorLayout = SummaryClaimBsdFragment.this.j().f11849c;
                j.a((Object) coordinatorLayout, "binding.clToast");
                uiHelper.b(contextRequireContext, coordinatorLayout, "Mohon selesaikan pembayaran terlebih dahulu");
                return;
            }
            if (SummaryClaimBsdFragment.this.getE() <= 0 || SummaryClaimBsdFragment.this.getF15023d() != SummaryClaimBsdFragment.this.getE()) {
                SummaryClaimBsdFragment.this.k().x();
                return;
            }
            c cVar = SummaryClaimBsdFragment.this.f;
            if (cVar != null) {
                cVar.b();
            }
            SummaryClaimBsdFragment.this.a();
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.claimrevamp.f$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f15024a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.fragment.app.e eVar) {
            super(0);
            this.f15024a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ai a() {
            androidx.fragment.app.f fVarRequireActivity = this.f15024a.requireActivity();
            j.a((Object) fVarRequireActivity, "requireActivity()");
            ai viewModelStore = fVarRequireActivity.getViewModelStore();
            j.a((Object) viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.claimrevamp.f$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<ah.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f15025a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(androidx.fragment.app.e eVar) {
            super(0);
            this.f15025a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ah.b a() {
            androidx.fragment.app.f fVarRequireActivity = this.f15025a.requireActivity();
            j.a((Object) fVarRequireActivity, "requireActivity()");
            ah.b defaultViewModelProviderFactory = fVarRequireActivity.getDefaultViewModelProviderFactory();
            j.a((Object) defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.claimrevamp.f$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements x<Boolean> {
        e() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            if (bool != null) {
                bool.booleanValue();
                c cVar = SummaryClaimBsdFragment.this.f;
                if (cVar != null) {
                    cVar.b();
                }
                SummaryClaimBsdFragment.this.a();
            }
        }
    }

    private final void n() {
        k().q().a(getViewLifecycleOwner(), new e());
        k().m().a(getViewLifecycleOwner(), new f());
        k().j().a(getViewLifecycleOwner(), new g());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.claimrevamp.f$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012.\u0010\u0002\u001a*\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005 \u0006*\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lkotlin/Pair;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements x<Pair<? extends String, ? extends Boolean>> {
        f() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Pair<String, Boolean> pair) {
            Boolean boolB = pair.b();
            if (boolB != null) {
                boolean zBooleanValue = boolB.booleanValue();
                String str = BuildConfig.FLAVOR;
                if (zBooleanValue) {
                    UiHelper uiHelper = UiHelper.f16652a;
                    Context contextRequireContext = SummaryClaimBsdFragment.this.requireContext();
                    j.a((Object) contextRequireContext, "requireContext()");
                    CoordinatorLayout coordinatorLayout = SummaryClaimBsdFragment.this.j().f11849c;
                    j.a((Object) coordinatorLayout, "binding.clToast");
                    CoordinatorLayout coordinatorLayout2 = coordinatorLayout;
                    String strA = pair.a();
                    if (strA != null) {
                        str = strA;
                    }
                    uiHelper.a(contextRequireContext, coordinatorLayout2, str);
                    return;
                }
                UiHelper uiHelper2 = UiHelper.f16652a;
                Context contextRequireContext2 = SummaryClaimBsdFragment.this.requireContext();
                j.a((Object) contextRequireContext2, "requireContext()");
                CoordinatorLayout coordinatorLayout3 = SummaryClaimBsdFragment.this.j().f11849c;
                j.a((Object) coordinatorLayout3, "binding.clToast");
                CoordinatorLayout coordinatorLayout4 = coordinatorLayout3;
                String strA2 = pair.a();
                if (strA2 != null) {
                    str = strA2;
                }
                uiHelper2.b(contextRequireContext2, coordinatorLayout4, str);
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.claimrevamp.f$g */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements x<Boolean> {
        g() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            if (bool != null) {
                if (bool.booleanValue()) {
                    ProgressBar progressBar = SummaryClaimBsdFragment.this.j().e;
                    j.a((Object) progressBar, "binding.loading");
                    progressBar.setVisibility(0);
                    ConstraintLayout constraintLayout = SummaryClaimBsdFragment.this.j().f11847a;
                    j.a((Object) constraintLayout, "binding.btnSubmit");
                    constraintLayout.setEnabled(false);
                    FontTextView fontTextView = SummaryClaimBsdFragment.this.j().f11850d;
                    j.a((Object) fontTextView, "binding.ftSubmit");
                    fontTextView.setText(BuildConfig.FLAVOR);
                    return;
                }
                ProgressBar progressBar2 = SummaryClaimBsdFragment.this.j().e;
                j.a((Object) progressBar2, "binding.loading");
                progressBar2.setVisibility(8);
                ConstraintLayout constraintLayout2 = SummaryClaimBsdFragment.this.j().f11847a;
                j.a((Object) constraintLayout2, "binding.btnSubmit");
                constraintLayout2.setEnabled(true);
                FontTextView fontTextView2 = SummaryClaimBsdFragment.this.j().f11850d;
                j.a((Object) fontTextView2, "binding.ftSubmit");
                fontTextView2.setText("Klaim Paket");
            }
        }
    }

    @Override // androidx.fragment.app.d, androidx.fragment.app.e
    public void onAttach(Context context) {
        j.c(context, "context");
        super.onAttach(context);
        androidx.lifecycle.h parentFragment = getParentFragment();
        if (!(parentFragment instanceof c)) {
            parentFragment = null;
        }
        c cVar = (c) parentFragment;
        if (cVar == null) {
            if (!(context instanceof c)) {
                context = null;
            }
            cVar = (c) context;
        }
        this.f = cVar;
    }
}
