package id.anteraja.maa.agent.view.ui;

import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.fq;
import id.anteraja.maa.agent.model.DropoffTask;
import id.anteraja.maa.agent.model.LabelResponse;
import id.anteraja.maa.agent.model.response.PaymentTaskDetailResponse;
import id.anteraja.maa.agent.view.ui.tasklistpayment.TasklistPaymentActivity;
import id.anteraja.maa.agent.viewmodel.PrintViewModel;
import id.anteraja.maa.common.utils.Button;
import id.anteraja.maa.common.utils.CustomDialogListener;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.printer.MaaPrintState;
import id.anteraja.printer.OnPrintingListener;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.f, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0002\u0010\u0019\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010&\u001a\u00020'H\u0002J\b\u0010(\u001a\u00020'H\u0002J\u000e\u0010)\u001a\u00020'2\u0006\u0010*\u001a\u00020+J\u0010\u0010,\u001a\u00020'2\u0006\u0010-\u001a\u00020.H\u0016J\u0012\u0010/\u001a\u00020'2\b\u00100\u001a\u0004\u0018\u000101H\u0016J&\u00102\u001a\u0004\u0018\u0001032\u0006\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u0001072\b\u00100\u001a\u0004\u0018\u000101H\u0016J\u001a\u00108\u001a\u00020'2\u0006\u00109\u001a\u0002032\b\u00100\u001a\u0004\u0018\u000101H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0019\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0010\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0010\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u001cX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001b\u0010!\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\t\u001a\u0004\b#\u0010$¨\u0006:"}, d2 = {"Lid/anteraja/maa/agent/view/ui/BsdOptionsTasklistFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "Lid/anteraja/printer/OnPrintingListener;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/BsdOptionsTasklistBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/BsdOptionsTasklistBinding;", "binding$delegate", "Lkotlin/Lazy;", "bluetoothAdapter", "Landroid/bluetooth/BluetoothAdapter;", "kotlin.jvm.PlatformType", "getBluetoothAdapter", "()Landroid/bluetooth/BluetoothAdapter;", "delOrderListener", "id/anteraja/maa/agent/view/ui/BsdOptionsTasklistFragment$delOrderListener$1", "Lid/anteraja/maa/agent/view/ui/BsdOptionsTasklistFragment$delOrderListener$1;", "dialog", "Landroidx/appcompat/app/AlertDialog;", "getDialog", "()Landroidx/appcompat/app/AlertDialog;", "setDialog", "(Landroidx/appcompat/app/AlertDialog;)V", "dialogListener", "id/anteraja/maa/agent/view/ui/BsdOptionsTasklistFragment$dialogListener$1", "Lid/anteraja/maa/agent/view/ui/BsdOptionsTasklistFragment$dialogListener$1;", "task", "Lid/anteraja/maa/agent/model/DropoffTask;", "getTask", "()Lid/anteraja/maa/agent/model/DropoffTask;", "setTask", "(Lid/anteraja/maa/agent/model/DropoffTask;)V", "viewModel", "Lid/anteraja/maa/agent/viewmodel/PrintViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/PrintViewModel;", "viewModel$delegate", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "confirmRemove", "bookingId", BuildConfig.FLAVOR, "isPrinting", "state", "Lid/anteraja/printer/MaaPrintState;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class BsdOptionsTasklistFragment extends com.google.android.material.bottomsheet.b implements OnPrintingListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f15749a = {kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(BsdOptionsTasklistFragment.class), "binding", "getBinding()Lid/anteraja/maa/agent/databinding/BsdOptionsTasklistBinding;")), kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(BsdOptionsTasklistFragment.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/PrintViewModel;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.appcompat.app.c f15750b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public DropoffTask f15751c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Lazy f15752d = kotlin.i.a(new k());
    private final Lazy e;
    private final BluetoothAdapter f;
    private final m g;
    private final l h;
    private HashMap i;

    /* JADX INFO: Access modifiers changed from: private */
    public final fq j() {
        Lazy lazy = this.f15752d;
        KProperty kProperty = f15749a[0];
        return (fq) lazy.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PrintViewModel k() {
        Lazy lazy = this.e;
        KProperty kProperty = f15749a[1];
        return (PrintViewModel) lazy.b();
    }

    public void i() {
        HashMap map = this.i;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.d, androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        i();
    }

    public BsdOptionsTasklistFragment() {
        a aVar = new a(this);
        this.e = androidx.fragment.app.ae.a(this, kotlin.jvm.internal.t.b(PrintViewModel.class), new b(aVar), (Function0) null);
        this.f = BluetoothAdapter.getDefaultAdapter();
        this.g = new m();
        this.h = new l();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.f$k */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/agent/databinding/BsdOptionsTasklistBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class k extends Lambda implements Function0<fq> {
        k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final fq a() {
            return fq.a(BsdOptionsTasklistFragment.this.getLayoutInflater());
        }
    }

    public final androidx.appcompat.app.c g() {
        androidx.appcompat.app.c cVar = this.f15750b;
        if (cVar == null) {
            kotlin.jvm.internal.j.b("dialog");
        }
        return cVar;
    }

    public final DropoffTask h() {
        DropoffTask dropoffTask = this.f15751c;
        if (dropoffTask == null) {
            kotlin.jvm.internal.j.b("task");
        }
        return dropoffTask;
    }

    @Override // androidx.fragment.app.d, androidx.fragment.app.e
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        a(0, b.m.f11219a);
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("task") : null;
        if (serializable == null) {
            throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.agent.model.DropoffTask");
        }
        this.f15751c = (DropoffTask) serializable;
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        fq fqVarJ = j();
        kotlin.jvm.internal.j.a((Object) fqVarJ, "binding");
        return fqVarJ.a();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        PrintViewModel printViewModelK = k();
        DropoffTask dropoffTask = this.f15751c;
        if (dropoffTask == null) {
            kotlin.jvm.internal.j.b("task");
        }
        printViewModelK.b(dropoffTask);
        DropoffTask f2 = k().getF();
        if (kotlin.jvm.internal.j.a((Object) (f2 != null ? f2.getPaymentStatus() : null), (Object) "NOT_PAID")) {
            ConstraintLayout constraintLayout = j().f11432a;
            kotlin.jvm.internal.j.a((Object) constraintLayout, "binding.clPayment");
            constraintLayout.setVisibility(0);
            ConstraintLayout constraintLayout2 = j().f11435d;
            kotlin.jvm.internal.j.a((Object) constraintLayout2, "binding.clRemove");
            constraintLayout2.setVisibility(0);
            ConstraintLayout constraintLayout3 = j().f11433b;
            kotlin.jvm.internal.j.a((Object) constraintLayout3, "binding.clPrintAwb");
            constraintLayout3.setVisibility(8);
            ConstraintLayout constraintLayout4 = j().f11434c;
            kotlin.jvm.internal.j.a((Object) constraintLayout4, "binding.clPrintResi");
            constraintLayout4.setVisibility(8);
        } else {
            ConstraintLayout constraintLayout5 = j().f11432a;
            kotlin.jvm.internal.j.a((Object) constraintLayout5, "binding.clPayment");
            constraintLayout5.setVisibility(8);
            ConstraintLayout constraintLayout6 = j().f11435d;
            kotlin.jvm.internal.j.a((Object) constraintLayout6, "binding.clRemove");
            constraintLayout6.setVisibility(8);
            ConstraintLayout constraintLayout7 = j().f11433b;
            kotlin.jvm.internal.j.a((Object) constraintLayout7, "binding.clPrintAwb");
            constraintLayout7.setVisibility(0);
            ConstraintLayout constraintLayout8 = j().f11434c;
            kotlin.jvm.internal.j.a((Object) constraintLayout8, "binding.clPrintResi");
            constraintLayout8.setVisibility(0);
        }
        UiHelper uiHelper = UiHelper.f16652a;
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        this.f15750b = uiHelper.b(fVarRequireActivity, "Mohon Tunggu,", "Sedang Proses Printing");
        l();
        m();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.f$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/fragment/app/Fragment;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<androidx.fragment.app.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f15753a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.fragment.app.e eVar) {
            super(0);
            this.f15753a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final androidx.fragment.app.e a() {
            return this.f15753a;
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.f$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<androidx.lifecycle.ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0 f15754a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Function0 function0) {
            super(0);
            this.f15754a = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final androidx.lifecycle.ai a() {
            androidx.lifecycle.ai viewModelStore = ((androidx.lifecycle.aj) this.f15754a.a()).getViewModelStore();
            kotlin.jvm.internal.j.a((Object) viewModelStore, "ownerProducer().viewModelStore");
            return viewModelStore;
        }
    }

    private final void l() {
        j().f11435d.setOnClickListener(new c());
        j().f11432a.setOnClickListener(new d());
        j().f11434c.setOnClickListener(new e());
        j().f11433b.setOnClickListener(new f());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.f$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Bundle bundle = new Bundle();
            bundle.putSerializable("task", BsdOptionsTasklistFragment.this.h());
            RemoveOrderConfirmationDialog removeOrderConfirmationDialog = new RemoveOrderConfirmationDialog();
            removeOrderConfirmationDialog.setArguments(bundle);
            removeOrderConfirmationDialog.a(false);
            androidx.fragment.app.f fVarRequireActivity = BsdOptionsTasklistFragment.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            removeOrderConfirmationDialog.a(fVarRequireActivity.getSupportFragmentManager(), BuildConfig.FLAVOR);
            BsdOptionsTasklistFragment.this.a();
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.f$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            String taskCode;
            String bookingId;
            PrintViewModel printViewModelK = BsdOptionsTasklistFragment.this.k();
            DropoffTask f = BsdOptionsTasklistFragment.this.k().getF();
            String str = BuildConfig.FLAVOR;
            if (f == null || (taskCode = f.getTaskCode()) == null) {
                taskCode = BuildConfig.FLAVOR;
            }
            DropoffTask f2 = BsdOptionsTasklistFragment.this.k().getF();
            if (f2 != null && (bookingId = f2.getBookingId()) != null) {
                str = bookingId;
            }
            printViewModelK.a(taskCode, str);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.f$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (BsdOptionsTasklistFragment.this.k().getF() != null) {
                androidx.fragment.app.f fVarRequireActivity = BsdOptionsTasklistFragment.this.requireActivity();
                kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
                Intent intentB = id.anteraja.maa.common.utils.w.b(fVarRequireActivity, PrintActivity.class);
                intentB.putExtra("task", BsdOptionsTasklistFragment.this.k().getF());
                intentB.putExtra("labelType", "resi");
                BsdOptionsTasklistFragment.this.startActivity(intentB);
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.f$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (BsdOptionsTasklistFragment.this.k().getF() != null) {
                androidx.fragment.app.f fVarRequireActivity = BsdOptionsTasklistFragment.this.requireActivity();
                kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
                Intent intentB = id.anteraja.maa.common.utils.w.b(fVarRequireActivity, PrintActivity.class);
                intentB.putExtra("task", BsdOptionsTasklistFragment.this.k().getF());
                intentB.putExtra("labelType", "awb");
                BsdOptionsTasklistFragment.this.startActivity(intentB);
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.f$g */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements androidx.lifecycle.x<Boolean> {
        g() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            TextView textView = BsdOptionsTasklistFragment.this.j().i;
            kotlin.jvm.internal.j.a((Object) textView, "binding.tvRemove");
            kotlin.jvm.internal.j.a((Object) bool, "it");
            textView.setText(bool.booleanValue() ? "Menghapus..." : "Hapus Order");
        }
    }

    private final void m() {
        k().g().a(getViewLifecycleOwner(), new g());
        k().c().a(getViewLifecycleOwner(), new h());
        BsdOptionsTasklistFragment bsdOptionsTasklistFragment = this;
        k().n().a(bsdOptionsTasklistFragment, new i());
        k().e().a(bsdOptionsTasklistFragment, j.f15762a);
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.f$h */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/PaymentTaskDetailResponse;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class h<T> implements androidx.lifecycle.x<PaymentTaskDetailResponse> {
        h() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(PaymentTaskDetailResponse paymentTaskDetailResponse) {
            if (paymentTaskDetailResponse != null) {
                Context contextRequireContext = BsdOptionsTasklistFragment.this.requireContext();
                kotlin.jvm.internal.j.a((Object) contextRequireContext, "requireContext()");
                Intent intentC = id.anteraja.maa.common.utils.w.c(contextRequireContext, TasklistPaymentActivity.class);
                intentC.putExtra("task", paymentTaskDetailResponse.getContent());
                BsdOptionsTasklistFragment.this.a();
                BsdOptionsTasklistFragment.this.startActivity(intentC);
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.f$i */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "error", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class i<T> implements androidx.lifecycle.x<String> {
        i() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            UiHelper uiHelper = UiHelper.f16652a;
            fq fqVarJ = BsdOptionsTasklistFragment.this.j();
            kotlin.jvm.internal.j.a((Object) fqVarJ, "binding");
            LinearLayout linearLayoutA = fqVarJ.a();
            kotlin.jvm.internal.j.a((Object) linearLayoutA, "binding.root");
            uiHelper.a(linearLayoutA, str);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.f$j */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/LabelResponse;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class j<T> implements androidx.lifecycle.x<LabelResponse> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final j f15762a = new j();

        j() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(LabelResponse labelResponse) {
            String waybill = labelResponse != null ? labelResponse.getWaybill() : null;
            if (waybill != null) {
                kotlin.text.n.a((CharSequence) waybill);
            }
        }
    }

    @Override // id.anteraja.printer.OnPrintingListener
    public void a(MaaPrintState maaPrintState) {
        kotlin.jvm.internal.j.c(maaPrintState, "state");
        if (maaPrintState == MaaPrintState.PRINTING) {
            Log.d(">> PRINTING", "Print state TRUE");
            return;
        }
        d.a.a.a(">> PRINTING").a("Print state FALSE", new Object[0]);
        androidx.appcompat.app.c cVar = this.f15750b;
        if (cVar == null) {
            kotlin.jvm.internal.j.b("dialog");
        }
        cVar.dismiss();
        if (maaPrintState == MaaPrintState.FAILED) {
            androidx.fragment.app.f fVarRequireActivity = requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            id.anteraja.maa.common.utils.m.b(fVarRequireActivity, false, (32 & 4) != 0 ? (Integer) null : 0, "Print Gagal", (32 & 16) != 0 ? "Yes" : "Scan Sekarang", (32 & 32) != 0 ? "No" : null, (32 & 64) != 0, this.g);
        } else {
            androidx.fragment.app.f fVarRequireActivity2 = requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity2, "requireActivity()");
            id.anteraja.maa.common.utils.m.b(fVarRequireActivity2, false, (32 & 4) != 0 ? (Integer) null : 0, "Print AWB Berhasil", (32 & 16) != 0 ? "Yes" : "Scan Sekarang", (32 & 32) != 0 ? "No" : null, (32 & 64) != 0, this.g);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.f$m */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/BsdOptionsTasklistFragment$dialogListener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class m implements CustomDialogListener {
        m() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (button == Button.YES) {
                BsdOptionsTasklistFragment.this.g().dismiss();
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.f$l */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/BsdOptionsTasklistFragment$delOrderListener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class l implements CustomDialogListener {
        l() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            int i = id.anteraja.maa.agent.view.ui.g.$EnumSwitchMapping$0[button.ordinal()];
            if (i == 1) {
                BsdOptionsTasklistFragment.this.k().p();
            } else {
                if (i != 2) {
                    return;
                }
                BsdOptionsTasklistFragment.this.g().dismiss();
            }
        }
    }
}
