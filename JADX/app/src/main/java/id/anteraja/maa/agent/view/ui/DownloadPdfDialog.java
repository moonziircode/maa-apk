package id.anteraja.maa.agent.view.ui;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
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
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.l, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\b\u0018\u0000 12\u00020\u0001:\u00011B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0002J\b\u0010\u0016\u001a\u00020\u0015H\u0002J&\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u0015H\u0016J\u0010\u0010 \u001a\u00020\u00152\u0006\u0010!\u001a\u00020\"H\u0016J-\u0010#\u001a\u00020\u00152\u0006\u0010$\u001a\u00020%2\u000e\u0010&\u001a\n\u0012\u0006\b\u0001\u0012\u00020(0'2\u0006\u0010)\u001a\u00020*H\u0016¢\u0006\u0002\u0010+J\b\u0010,\u001a\u00020\u0015H\u0016J\b\u0010-\u001a\u00020\u0015H\u0016J\u001a\u0010.\u001a\u00020\u00152\u0006\u0010/\u001a\u00020\u00182\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\b\u00100\u001a\u00020\u0015H\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\tX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011¨\u00062"}, d2 = {"Lid/anteraja/maa/agent/view/ui/DownloadPdfDialog;", "Landroidx/fragment/app/DialogFragment;", "()V", "_binding", "Lid/anteraja/maa/common/databinding/LayoutDownloadPdfDialogBinding;", "binding", "getBinding", "()Lid/anteraja/maa/common/databinding/LayoutDownloadPdfDialogBinding;", "task", "Lid/anteraja/maa/agent/model/DropoffTask;", "getTask", "()Lid/anteraja/maa/agent/model/DropoffTask;", "setTask", "(Lid/anteraja/maa/agent/model/DropoffTask;)V", "viewModel", "Lid/anteraja/maa/agent/viewmodel/PrintViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/PrintViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onDestroyView", "onDismiss", "dialog", "Landroid/content/DialogInterface;", "onRequestPermissionsResult", "requestCode", BuildConfig.FLAVOR, "permissions", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "grantResults", BuildConfig.FLAVOR, "(I[Ljava/lang/String;[I)V", "onResume", "onStart", "onViewCreated", "view", "setupUI", "Companion", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class DownloadPdfDialog extends androidx.fragment.app.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f15810a = {kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(DownloadPdfDialog.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/PrintViewModel;"))};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f15811c = new c(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public DropoffTask f15812b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private id.anteraja.maa.common.b.d f15813d;
    private final Lazy e = androidx.fragment.app.ae.a(this, kotlin.jvm.internal.t.b(PrintViewModel.class), new a(this), new b(this));
    private HashMap f;

    /* JADX INFO: Access modifiers changed from: private */
    public final PrintViewModel i() {
        Lazy lazy = this.e;
        KProperty kProperty = f15810a[0];
        return (PrintViewModel) lazy.b();
    }

    public void g() {
        HashMap map = this.f;
        if (map != null) {
            map.clear();
        }
    }

    public DownloadPdfDialog() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final id.anteraja.maa.common.b.d h() {
        id.anteraja.maa.common.b.d dVar = this.f15813d;
        if (dVar == null) {
            kotlin.jvm.internal.j.a();
        }
        return dVar;
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.l$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/ui/DownloadPdfDialog$Companion;", BuildConfig.FLAVOR, "()V", "STORAGE_PERMISSION_REQUEST_CODE", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class c {
        private c() {
        }

        public /* synthetic */ c(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        this.f15813d = id.anteraja.maa.common.b.d.a(inflater, container, false);
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("task") : null;
        if (serializable == null) {
            throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.agent.model.DropoffTask");
        }
        this.f15812b = (DropoffTask) serializable;
        return h().a();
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
        StringBuilder sb = new StringBuilder();
        sb.append("Task received - waybill: ");
        DropoffTask dropoffTask = this.f15812b;
        if (dropoffTask == null) {
            kotlin.jvm.internal.j.b("task");
        }
        sb.append(dropoffTask.getWaybillNo());
        sb.append(", bookingId: ");
        DropoffTask dropoffTask2 = this.f15812b;
        if (dropoffTask2 == null) {
            kotlin.jvm.internal.j.b("task");
        }
        sb.append(dropoffTask2.getBookingId());
        Log.d("DownloadPdfDialog", sb.toString());
        PrintViewModel printViewModelI = i();
        DropoffTask dropoffTask3 = this.f15812b;
        if (dropoffTask3 == null) {
            kotlin.jvm.internal.j.b("task");
        }
        printViewModelI.b(dropoffTask3);
        j();
        l();
        k();
    }

    @Override // androidx.fragment.app.d, androidx.fragment.app.e
    public void onStart() {
        Window window;
        Window window2;
        super.onStart();
        Resources resources = getResources();
        kotlin.jvm.internal.j.a((Object) resources, "resources");
        int i2 = (int) (32 * resources.getDisplayMetrics().density);
        Resources resources2 = getResources();
        kotlin.jvm.internal.j.a((Object) resources2, "resources");
        int i3 = resources2.getDisplayMetrics().widthPixels;
        Dialog dialogC = c();
        if (dialogC != null && (window2 = dialogC.getWindow()) != null) {
            window2.setLayout(i3 - i2, -2);
        }
        Dialog dialogC2 = c();
        if (dialogC2 == null || (window = dialogC2.getWindow()) == null) {
            return;
        }
        window.setBackgroundDrawable(new ColorDrawable(0));
    }

    private final void j() {
        DropoffTask dropoffTask = this.f15812b;
        if (dropoffTask == null) {
            kotlin.jvm.internal.j.b("task");
        }
        String waybillNo = dropoffTask.getWaybillNo();
        if (waybillNo != null) {
            i().c(waybillNo);
        }
        FontTextView fontTextView = h().p;
        kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvShipperInfo");
        fontTextView.setText("Loading...");
        FontTextView fontTextView2 = h().m;
        kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.tvPackageCount");
        fontTextView2.setText("Loading...");
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.l$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<androidx.lifecycle.ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f15814a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.fragment.app.e eVar) {
            super(0);
            this.f15814a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final androidx.lifecycle.ai a() {
            androidx.fragment.app.f fVarRequireActivity = this.f15814a.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            androidx.lifecycle.ai viewModelStore = fVarRequireActivity.getViewModelStore();
            kotlin.jvm.internal.j.a((Object) viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.l$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<ah.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f15815a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(androidx.fragment.app.e eVar) {
            super(0);
            this.f15815a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ah.b a() {
            androidx.fragment.app.f fVarRequireActivity = this.f15815a.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            ah.b defaultViewModelProviderFactory = fVarRequireActivity.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.j.a((Object) defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    private final void k() {
        i().o().a(getViewLifecycleOwner(), new f());
        i().n().a(getViewLifecycleOwner(), new g());
        i().k().a(getViewLifecycleOwner(), new h());
        i().l().a(getViewLifecycleOwner(), new i());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.l$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "summary", "Lid/anteraja/maa/agent/model/response/SummaryDlv;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements androidx.lifecycle.x<SummaryDlv> {
        f() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(SummaryDlv summaryDlv) {
            if (summaryDlv != null) {
                FontTextView fontTextView = DownloadPdfDialog.this.h().p;
                kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvShipperInfo");
                fontTextView.setText(summaryDlv.getShipperName());
                FontTextView fontTextView2 = DownloadPdfDialog.this.h().m;
                kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.tvPackageCount");
                fontTextView2.setText(summaryDlv.getCount() + " Paket");
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.l$g */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements androidx.lifecycle.x<String> {
        g() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            if (str != null) {
                Log.d("DownloadPdfDialog", "Error message: " + str);
                UiHelper uiHelper = UiHelper.f16652a;
                androidx.fragment.app.f fVarRequireActivity = DownloadPdfDialog.this.requireActivity();
                kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
                CoordinatorLayout coordinatorLayout = DownloadPdfDialog.this.h().f16486c;
                kotlin.jvm.internal.j.a((Object) coordinatorLayout, "binding.clToast");
                uiHelper.b(fVarRequireActivity, coordinatorLayout, str);
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.l$h */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "isDownloading", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class h<T> implements androidx.lifecycle.x<Boolean> {
        h() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "isDownloading");
            if (bool.booleanValue()) {
                ProgressBar progressBar = DownloadPdfDialog.this.h().k;
                kotlin.jvm.internal.j.a((Object) progressBar, "binding.loading");
                progressBar.setVisibility(0);
                FontButton fontButton = DownloadPdfDialog.this.h().f16485b;
                kotlin.jvm.internal.j.a((Object) fontButton, "binding.btnDownload");
                fontButton.setEnabled(false);
                FontButton fontButton2 = DownloadPdfDialog.this.h().f16485b;
                kotlin.jvm.internal.j.a((Object) fontButton2, "binding.btnDownload");
                fontButton2.setText((CharSequence) null);
                return;
            }
            ProgressBar progressBar2 = DownloadPdfDialog.this.h().k;
            kotlin.jvm.internal.j.a((Object) progressBar2, "binding.loading");
            progressBar2.setVisibility(8);
            FontButton fontButton3 = DownloadPdfDialog.this.h().f16485b;
            kotlin.jvm.internal.j.a((Object) fontButton3, "binding.btnDownload");
            fontButton3.setEnabled(true);
            FontButton fontButton4 = DownloadPdfDialog.this.h().f16485b;
            kotlin.jvm.internal.j.a((Object) fontButton4, "binding.btnDownload");
            fontButton4.setText("Download PDF");
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.l$i */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "isDownloaded", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class i<T> implements androidx.lifecycle.x<Boolean> {
        i() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "isDownloaded");
            if (bool.booleanValue()) {
                DownloadPdfDialog.this.i().l().b(false);
                String strA = DownloadPdfDialog.this.i().m().a();
                if (strA != null) {
                    UiHelper uiHelper = UiHelper.f16652a;
                    androidx.fragment.app.f fVarRequireActivity = DownloadPdfDialog.this.requireActivity();
                    kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
                    CoordinatorLayout coordinatorLayout = DownloadPdfDialog.this.h().f16486c;
                    kotlin.jvm.internal.j.a((Object) coordinatorLayout, "binding.clToast");
                    kotlin.jvm.internal.j.a((Object) strA, "message");
                    uiHelper.a(fVarRequireActivity, coordinatorLayout, strA);
                }
                DownloadPdfDialog.this.a();
            }
        }
    }

    private final void l() {
        h().f16485b.setOnClickListener(new d());
        h().f16484a.setOnClickListener(new e());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.l$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (Build.VERSION.SDK_INT >= 29) {
                PrintViewModel printViewModelI = DownloadPdfDialog.this.i();
                Context contextRequireContext = DownloadPdfDialog.this.requireContext();
                kotlin.jvm.internal.j.a((Object) contextRequireContext, "requireContext()");
                printViewModelI.a(contextRequireContext);
                return;
            }
            if (androidx.core.content.a.b(DownloadPdfDialog.this.requireContext(), "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
                PrintViewModel printViewModelI2 = DownloadPdfDialog.this.i();
                Context contextRequireContext2 = DownloadPdfDialog.this.requireContext();
                kotlin.jvm.internal.j.a((Object) contextRequireContext2, "requireContext()");
                printViewModelI2.a(contextRequireContext2);
                return;
            }
            DownloadPdfDialog.this.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 1001);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.l$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            DownloadPdfDialog.this.a();
        }
    }

    @Override // androidx.fragment.app.e
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        kotlin.jvm.internal.j.c(permissions, "permissions");
        kotlin.jvm.internal.j.c(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 1001) {
            if ((!(grantResults.length == 0)) && grantResults[0] == 0) {
                PrintViewModel printViewModelI = i();
                Context contextRequireContext = requireContext();
                kotlin.jvm.internal.j.a((Object) contextRequireContext, "requireContext()");
                printViewModelI.a(contextRequireContext);
                return;
            }
            UiHelper uiHelper = UiHelper.f16652a;
            androidx.fragment.app.f fVarRequireActivity = requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            CoordinatorLayout coordinatorLayout = h().f16486c;
            kotlin.jvm.internal.j.a((Object) coordinatorLayout, "binding.clToast");
            uiHelper.b(fVarRequireActivity, coordinatorLayout, "Izin penyimpanan diperlukan untuk mengunduh PDF");
        }
    }

    @Override // androidx.fragment.app.d, androidx.fragment.app.e
    public void onDestroyView() {
        super.onDestroyView();
        this.f15813d = (id.anteraja.maa.common.b.d) null;
        g();
    }

    @Override // androidx.fragment.app.e
    public void onResume() {
        super.onResume();
        FontTextView fontTextView = h().p;
        kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvShipperInfo");
        fontTextView.setText("Loading...");
        FontTextView fontTextView2 = h().m;
        kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.tvPackageCount");
        fontTextView2.setText("Loading...");
    }
}
