package id.anteraja.maa.agent.view.ui;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.Patterns;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ProgressBar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.lifecycle.ah;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.model.DropoffTask;
import id.anteraja.maa.agent.model.response.SummaryDlv;
import id.anteraja.maa.agent.viewmodel.PrintViewModel;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontEditText;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bg, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0002J\b\u0010\u0016\u001a\u00020\u0015H\u0002J&\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u0015H\u0016J\u0010\u0010 \u001a\u00020\u00152\u0006\u0010!\u001a\u00020\"H\u0016J\b\u0010#\u001a\u00020\u0015H\u0016J\b\u0010$\u001a\u00020\u0015H\u0016J\u001a\u0010%\u001a\u00020\u00152\u0006\u0010&\u001a\u00020\u00182\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\b\u0010'\u001a\u00020\u0015H\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\tX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011¨\u0006("}, d2 = {"Lid/anteraja/maa/agent/view/ui/SendEmailDialog;", "Landroidx/fragment/app/DialogFragment;", "()V", "_binding", "Lid/anteraja/maa/common/databinding/LayoutSendEmailDialogBinding;", "binding", "getBinding", "()Lid/anteraja/maa/common/databinding/LayoutSendEmailDialogBinding;", "task", "Lid/anteraja/maa/agent/model/DropoffTask;", "getTask", "()Lid/anteraja/maa/agent/model/DropoffTask;", "setTask", "(Lid/anteraja/maa/agent/model/DropoffTask;)V", "viewModel", "Lid/anteraja/maa/agent/viewmodel/PrintViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/PrintViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onDestroyView", "onDismiss", "dialog", "Landroid/content/DialogInterface;", "onResume", "onStart", "onViewCreated", "view", "setupUI", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class SendEmailDialog extends androidx.fragment.app.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f14566a = {kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(SendEmailDialog.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/PrintViewModel;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public DropoffTask f14567b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private id.anteraja.maa.common.b.g f14568c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Lazy f14569d = androidx.fragment.app.ae.a(this, kotlin.jvm.internal.t.b(PrintViewModel.class), new a(this), new b(this));
    private HashMap e;

    /* JADX INFO: Access modifiers changed from: private */
    public final PrintViewModel j() {
        Lazy lazy = this.f14569d;
        KProperty kProperty = f14566a[0];
        return (PrintViewModel) lazy.b();
    }

    public void h() {
        HashMap map = this.e;
        if (map != null) {
            map.clear();
        }
    }

    public SendEmailDialog() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final id.anteraja.maa.common.b.g i() {
        id.anteraja.maa.common.b.g gVar = this.f14568c;
        if (gVar == null) {
            kotlin.jvm.internal.j.a();
        }
        return gVar;
    }

    public final DropoffTask g() {
        DropoffTask dropoffTask = this.f14567b;
        if (dropoffTask == null) {
            kotlin.jvm.internal.j.b("task");
        }
        return dropoffTask;
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        this.f14568c = id.anteraja.maa.common.b.g.a(inflater, container, false);
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("task") : null;
        if (serializable == null) {
            throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.agent.model.DropoffTask");
        }
        this.f14567b = (DropoffTask) serializable;
        return i().a();
    }

    @Override // androidx.fragment.app.d, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        kotlin.jvm.internal.j.c(dialog, "dialog");
        super.onDismiss(dialog);
        getParentFragmentManager().a("dialog_dismissed", new Bundle());
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        PrintViewModel printViewModelJ = j();
        DropoffTask dropoffTask = this.f14567b;
        if (dropoffTask == null) {
            kotlin.jvm.internal.j.b("task");
        }
        printViewModelJ.b(dropoffTask);
        k();
        m();
        l();
    }

    private final void k() {
        DropoffTask dropoffTask = this.f14567b;
        if (dropoffTask == null) {
            kotlin.jvm.internal.j.b("task");
        }
        String waybillNo = dropoffTask.getWaybillNo();
        if (waybillNo != null) {
            j().c(waybillNo);
        }
        FontTextView fontTextView = i().r;
        kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvShipperInfo");
        fontTextView.setText("Loading...");
        FontTextView fontTextView2 = i().o;
        kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.tvPackageCount");
        fontTextView2.setText("Loading...");
    }

    @Override // androidx.fragment.app.d, androidx.fragment.app.e
    public void onStart() {
        Window window;
        Window window2;
        super.onStart();
        Resources resources = getResources();
        kotlin.jvm.internal.j.a((Object) resources, "resources");
        int i = (int) (32 * resources.getDisplayMetrics().density);
        Resources resources2 = getResources();
        kotlin.jvm.internal.j.a((Object) resources2, "resources");
        int i2 = resources2.getDisplayMetrics().widthPixels;
        Dialog dialogC = c();
        if (dialogC != null && (window2 = dialogC.getWindow()) != null) {
            window2.setLayout(i2 - i, -2);
        }
        Dialog dialogC2 = c();
        if (dialogC2 == null || (window = dialogC2.getWindow()) == null) {
            return;
        }
        window.setBackgroundDrawable(new ColorDrawable(0));
    }

    private final void l() {
        j().o().a(getViewLifecycleOwner(), new e());
        j().n().a(getViewLifecycleOwner(), new f());
        j().i().a(getViewLifecycleOwner(), new g());
        j().j().a(getViewLifecycleOwner(), new h());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bg$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/SummaryDlv;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements androidx.lifecycle.x<SummaryDlv> {
        e() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(SummaryDlv summaryDlv) {
            if (summaryDlv != null) {
                FontTextView fontTextView = SendEmailDialog.this.i().r;
                kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvShipperInfo");
                fontTextView.setText(summaryDlv.getShipperName());
                FontTextView fontTextView2 = SendEmailDialog.this.i().o;
                kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.tvPackageCount");
                fontTextView2.setText(summaryDlv.getCount() + " Paket");
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bg$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<androidx.lifecycle.ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f14570a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.fragment.app.e eVar) {
            super(0);
            this.f14570a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final androidx.lifecycle.ai a() {
            androidx.fragment.app.f fVarRequireActivity = this.f14570a.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            androidx.lifecycle.ai viewModelStore = fVarRequireActivity.getViewModelStore();
            kotlin.jvm.internal.j.a((Object) viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bg$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<ah.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f14571a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(androidx.fragment.app.e eVar) {
            super(0);
            this.f14571a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ah.b a() {
            androidx.fragment.app.f fVarRequireActivity = this.f14571a.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            ah.b defaultViewModelProviderFactory = fVarRequireActivity.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.j.a((Object) defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bg$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements androidx.lifecycle.x<String> {
        f() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            if (str != null) {
                UiHelper uiHelper = UiHelper.f16652a;
                androidx.fragment.app.f fVarRequireActivity = SendEmailDialog.this.requireActivity();
                kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
                CoordinatorLayout coordinatorLayout = SendEmailDialog.this.i().f16496c;
                kotlin.jvm.internal.j.a((Object) coordinatorLayout, "binding.clToast");
                uiHelper.b(fVarRequireActivity, coordinatorLayout, str);
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bg$g */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements androidx.lifecycle.x<Boolean> {
        g() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                ProgressBar progressBar = SendEmailDialog.this.i().l;
                kotlin.jvm.internal.j.a((Object) progressBar, "binding.loading");
                progressBar.setVisibility(0);
                FontButton fontButton = SendEmailDialog.this.i().f16495b;
                kotlin.jvm.internal.j.a((Object) fontButton, "binding.btnSend");
                fontButton.setEnabled(false);
                return;
            }
            ProgressBar progressBar2 = SendEmailDialog.this.i().l;
            kotlin.jvm.internal.j.a((Object) progressBar2, "binding.loading");
            progressBar2.setVisibility(8);
            FontButton fontButton2 = SendEmailDialog.this.i().f16495b;
            kotlin.jvm.internal.j.a((Object) fontButton2, "binding.btnSend");
            fontButton2.setEnabled(true);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bg$h */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class h<T> implements androidx.lifecycle.x<Boolean> {
        h() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                SendEmailDialog.this.j().j().b(false);
                SendEmailDialog.this.a();
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bg$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            FontEditText fontEditText = SendEmailDialog.this.i().h;
            kotlin.jvm.internal.j.a((Object) fontEditText, "binding.etEmail");
            String strValueOf = String.valueOf(fontEditText.getText());
            Objects.requireNonNull(strValueOf, "null cannot be cast to non-null type kotlin.CharSequence");
            String string = kotlin.text.n.b((CharSequence) strValueOf).toString();
            String str = string;
            if (str.length() == 0) {
                UiHelper uiHelper = UiHelper.f16652a;
                androidx.fragment.app.f fVarRequireActivity = SendEmailDialog.this.requireActivity();
                kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
                CoordinatorLayout coordinatorLayout = SendEmailDialog.this.i().f16496c;
                kotlin.jvm.internal.j.a((Object) coordinatorLayout, "binding.clToast");
                uiHelper.b(fVarRequireActivity, coordinatorLayout, "Email tidak boleh kosong");
                return;
            }
            if (Patterns.EMAIL_ADDRESS.matcher(str).matches()) {
                PrintViewModel printViewModelJ = SendEmailDialog.this.j();
                String waybillNo = SendEmailDialog.this.g().getWaybillNo();
                if (waybillNo == null) {
                    waybillNo = BuildConfig.FLAVOR;
                }
                printViewModelJ.b(waybillNo, string);
                return;
            }
            UiHelper uiHelper2 = UiHelper.f16652a;
            androidx.fragment.app.f fVarRequireActivity2 = SendEmailDialog.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity2, "requireActivity()");
            CoordinatorLayout coordinatorLayout2 = SendEmailDialog.this.i().f16496c;
            kotlin.jvm.internal.j.a((Object) coordinatorLayout2, "binding.clToast");
            uiHelper2.b(fVarRequireActivity2, coordinatorLayout2, "Format email tidak valid");
        }
    }

    private final void m() {
        i().f16495b.setOnClickListener(new c());
        i().f16494a.setOnClickListener(new d());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bg$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            SendEmailDialog.this.a();
        }
    }

    @Override // androidx.fragment.app.d, androidx.fragment.app.e
    public void onDestroyView() {
        super.onDestroyView();
        this.f14568c = (id.anteraja.maa.common.b.g) null;
        h();
    }

    @Override // androidx.fragment.app.e
    public void onResume() {
        super.onResume();
        FontTextView fontTextView = i().r;
        kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvShipperInfo");
        fontTextView.setText("Loading...");
        FontTextView fontTextView2 = i().o;
        kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.tvPackageCount");
        fontTextView2.setText("Loading...");
    }
}
