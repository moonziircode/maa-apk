package id.anteraja.maa.agent.view.ui;

import android.bluetooth.BluetoothAdapter;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.ProgressBar;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ah;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.eu;
import id.anteraja.maa.agent.model.DropoffTask;
import id.anteraja.maa.agent.model.LabelResponse;
import id.anteraja.maa.agent.viewmodel.PrintViewModel;
import id.anteraja.maa.common.utils.Button;
import id.anteraja.maa.common.utils.CustomDialogListener;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.common.utils.ui.FontTextView;
import id.anteraja.printer.BluetoothPrinterExecuteActivity;
import id.anteraja.printer.MaaPrintState;
import id.anteraja.printer.OnPrintingListener;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000W\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010!\u001a\u00020\"H\u0002J\u0010\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020%H\u0016J\u0012\u0010&\u001a\u00020\"2\b\u0010'\u001a\u0004\u0018\u00010(H\u0014J\b\u0010)\u001a\u00020\"H\u0014J\b\u0010*\u001a\u00020\"H\u0014R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0019\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0010\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001b\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010\u001e¨\u0006+"}, d2 = {"Lid/anteraja/maa/agent/view/ui/PrintActivity;", "Lid/anteraja/printer/BluetoothPrinterExecuteActivity;", "Lid/anteraja/printer/OnPrintingListener;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityPrintBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityPrintBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/ActivityPrintBinding;)V", "bluetoothAdapter", "Landroid/bluetooth/BluetoothAdapter;", "kotlin.jvm.PlatformType", "getBluetoothAdapter", "()Landroid/bluetooth/BluetoothAdapter;", "dialog", "Landroidx/appcompat/app/AlertDialog;", "getDialog", "()Landroidx/appcompat/app/AlertDialog;", "setDialog", "(Landroidx/appcompat/app/AlertDialog;)V", "dialogListener", "id/anteraja/maa/agent/view/ui/PrintActivity$dialogListener$1", "Lid/anteraja/maa/agent/view/ui/PrintActivity$dialogListener$1;", "mLabelType", BuildConfig.FLAVOR, "mTaskCode", "viewModel", "Lid/anteraja/maa/agent/viewmodel/PrintViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/PrintViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "bindViewModel", BuildConfig.FLAVOR, "isPrinting", "state", "Lid/anteraja/printer/MaaPrintState;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onPause", "onResume", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class PrintActivity extends BluetoothPrinterExecuteActivity implements OnPrintingListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f14059a = {kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(PrintActivity.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/PrintViewModel;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.appcompat.app.c f14060b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public eu f14061c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final BluetoothAdapter f14062d = BluetoothAdapter.getDefaultAdapter();
    private final Lazy e = new ViewModelLazy(kotlin.jvm.internal.t.b(PrintViewModel.class), new b(this), new a(this));
    private String g = "resi";
    private String h = BuildConfig.FLAVOR;
    private final f i = new f();

    /* JADX INFO: Access modifiers changed from: private */
    public final PrintViewModel d() {
        Lazy lazy = this.e;
        KProperty kProperty = f14059a[0];
        return (PrintViewModel) lazy.b();
    }

    public PrintActivity() {
    }

    public final androidx.appcompat.app.c a() {
        androidx.appcompat.app.c cVar = this.f14060b;
        if (cVar == null) {
            kotlin.jvm.internal.j.b("dialog");
        }
        return cVar;
    }

    public final eu b() {
        eu euVar = this.f14061c;
        if (euVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return euVar;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final BluetoothAdapter getF14062d() {
        return this.f14062d;
    }

    @Override // id.anteraja.printer.OnPrintingListener
    public void a(MaaPrintState maaPrintState) {
        kotlin.jvm.internal.j.c(maaPrintState, "state");
        if (maaPrintState == MaaPrintState.PRINTING) {
            d.a.a.a(">> PRINTING").a("Print state TRUE", new Object[0]);
            return;
        }
        d.a.a.a(">> PRINTING").a("Print state FALSE", new Object[0]);
        androidx.appcompat.app.c cVar = this.f14060b;
        if (cVar == null) {
            kotlin.jvm.internal.j.b("dialog");
        }
        cVar.dismiss();
        onBackPressed();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/activity/ActivityViewModelLazyKt$viewModels$factoryPromise$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<ah.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.activity.b f14063a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.activity.b bVar) {
            super(0);
            this.f14063a = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ah.b a() {
            ah.b defaultViewModelProviderFactory = this.f14063a.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.j.a((Object) defaultViewModelProviderFactory, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        String taskCode;
        super.onCreate(savedInstanceState);
        PrintActivity printActivity = this;
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(printActivity, b.g.aH);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte… R.layout.activity_print)");
        this.f14061c = (eu) viewDataBindingA;
        this.f14060b = UiHelper.f16652a.b(printActivity, "Mohon Tunggu,", "Sedang Proses Printing");
        e();
        String stringExtra = getIntent().getStringExtra("labelType");
        kotlin.jvm.internal.j.a((Object) stringExtra, "intent.getStringExtra(\"labelType\")");
        this.g = stringExtra;
        PrintViewModel printViewModelD = d();
        Serializable serializableExtra = getIntent().getSerializableExtra("task");
        if (serializableExtra == null) {
            throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.agent.model.DropoffTask");
        }
        printViewModelD.a((DropoffTask) serializableExtra);
        PrintViewModel printViewModelD2 = d();
        DropoffTask f2 = d().getF();
        if (f2 == null || (taskCode = f2.getTaskCode()) == null) {
            taskCode = BuildConfig.FLAVOR;
        }
        printViewModelD2.a(taskCode);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/activity/ActivityViewModelLazyKt$viewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<androidx.lifecycle.ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.activity.b f14064a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(androidx.activity.b bVar) {
            super(0);
            this.f14064a = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final androidx.lifecycle.ai a() {
            androidx.lifecycle.ai viewModelStore = this.f14064a.getViewModelStore();
            kotlin.jvm.internal.j.a((Object) viewModelStore, "viewModelStore");
            return viewModelStore;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class c<T> implements androidx.lifecycle.x<Boolean> {
        c() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                ProgressBar progressBar = PrintActivity.this.b().f11392c;
                kotlin.jvm.internal.j.a((Object) progressBar, "binding.loading");
                progressBar.setVisibility(0);
                return;
            }
            ProgressBar progressBar2 = PrintActivity.this.b().f11392c;
            kotlin.jvm.internal.j.a((Object) progressBar2, "binding.loading");
            progressBar2.setVisibility(8);
            LabelResponse labelResponseA = PrintActivity.this.d().e().a();
            String waybill = labelResponseA != null ? labelResponseA.getWaybill() : null;
            if (waybill == null || kotlin.text.n.a((CharSequence) waybill)) {
                FontTextView fontTextView = PrintActivity.this.b().f11393d;
                kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvNotFound");
                fontTextView.setVisibility(0);
            } else {
                FontTextView fontTextView2 = PrintActivity.this.b().f11393d;
                kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.tvNotFound");
                fontTextView2.setVisibility(8);
            }
        }
    }

    private final void e() {
        PrintActivity printActivity = this;
        d().f().a(printActivity, new c());
        d().n().a(printActivity, new d());
        d().e().a(printActivity, new e());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "error", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements androidx.lifecycle.x<String> {
        d() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            PrintActivity.this.a().dismiss();
            id.anteraja.maa.common.utils.m.b(PrintActivity.this, false, (32 & 4) != 0 ? (Integer) null : 0, str2, (32 & 16) != 0 ? "Yes" : "Tutup", (32 & 32) != 0 ? "No" : null, (32 & 64) != 0, PrintActivity.this.i);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/LabelResponse;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements androidx.lifecycle.x<LabelResponse> {
        e() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(LabelResponse labelResponse) {
            String waybill = labelResponse != null ? labelResponse.getWaybill() : null;
            if (waybill == null || kotlin.text.n.a((CharSequence) waybill)) {
                return;
            }
            FontTextView fontTextView = PrintActivity.this.b().f11393d;
            kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvNotFound");
            fontTextView.setVisibility(8);
            BluetoothAdapter f14062d = PrintActivity.this.getF14062d();
            kotlin.jvm.internal.j.a((Object) f14062d, "bluetoothAdapter");
            if (!f14062d.isEnabled()) {
                PrintActivity.this.startActivityForResult(new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"), 1010);
                UiHelper uiHelper = UiHelper.f16652a;
                View viewD = PrintActivity.this.b().d();
                kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
                uiHelper.a(viewD, "Bluetooth belum aktif");
                PrintActivity.this.finish();
            }
            if (!PrintActivity.this.a().isShowing()) {
                PrintActivity.this.a().show();
            }
            new Handler().postDelayed(new Runnable() { // from class: id.anteraja.maa.agent.view.ui.PrintActivity.e.1
                @Override // java.lang.Runnable
                public final void run() throws UnsupportedEncodingException {
                    PrintActivity.this.d().a(kotlin.jvm.internal.j.a((Object) PrintActivity.this.g, (Object) "awb"), kotlin.jvm.internal.j.a((Object) PrintActivity.this.g, (Object) "resi"));
                }
            }, 1000L);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/PrintActivity$dialogListener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class f implements CustomDialogListener {
        f() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (button == Button.YES) {
                PrintActivity.this.onBackPressed();
            }
        }
    }

    @Override // androidx.fragment.app.f, android.app.Activity
    protected void onResume() {
        super.onResume();
        d().a((OnPrintingListener) this);
    }

    @Override // androidx.fragment.app.f, android.app.Activity
    protected void onPause() {
        super.onPause();
        d().q();
    }
}
