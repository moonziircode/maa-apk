package id.anteraja.maa.agent.view.ui;

import android.app.Activity;
import android.bluetooth.BluetoothAdapter;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.eh;
import id.anteraja.maa.agent.model.MaaTask;
import id.anteraja.maa.agent.model.SenderRecipient;
import id.anteraja.maa.agent.viewmodel.MaaDropoffViewAndEditViewModel;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.utils.Button;
import id.anteraja.maa.common.utils.CustomDialogListener;
import id.anteraja.maa.common.utils.CustomReprintDialogListener;
import id.anteraja.maa.common.utils.SingleEditextDialogListener;
import id.anteraja.maa.common.utils.StringUtils;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.common.utils.ui.FontTextView;
import id.anteraja.printer.BluetoothPrinterExecuteActivity;
import id.anteraja.printer.MaaPrintState;
import id.anteraja.printer.OnPrintingListener;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import kotlin.Metadata;
import kotlin.TypeCastException;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000*\u0004\u0016\u0019\u001c\u001f\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010'\u001a\u00020(H\u0002J\b\u0010)\u001a\u00020(H\u0002J\b\u0010*\u001a\u00020(H\u0002J\b\u0010+\u001a\u00020(H\u0002J\u0010\u0010,\u001a\u00020(2\u0006\u0010-\u001a\u00020.H\u0016J\"\u0010/\u001a\u00020(2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u0002012\b\u00103\u001a\u0004\u0018\u000104H\u0014J\u0012\u00105\u001a\u00020(2\b\u00106\u001a\u0004\u0018\u000107H\u0014J\b\u00108\u001a\u00020(H\u0014J\b\u00109\u001a\u00020(H\u0014J\u0010\u0010:\u001a\u00020(2\u0006\u0010;\u001a\u00020<H\u0002R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0019\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0010\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0017R\u0010\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001aR\u0010\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001dR\u0010\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010 R\u001a\u0010!\u001a\u00020\"X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006="}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaTransactionReceiptActivity;", "Lid/anteraja/printer/BluetoothPrinterExecuteActivity;", "Lid/anteraja/printer/OnPrintingListener;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityMaaTransactionReceiptRevampBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityMaaTransactionReceiptRevampBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/ActivityMaaTransactionReceiptRevampBinding;)V", "bluetoothAdapter", "Landroid/bluetooth/BluetoothAdapter;", "kotlin.jvm.PlatformType", "getBluetoothAdapter", "()Landroid/bluetooth/BluetoothAdapter;", "dialog", "Landroidx/appcompat/app/AlertDialog;", "getDialog", "()Landroidx/appcompat/app/AlertDialog;", "setDialog", "(Landroidx/appcompat/app/AlertDialog;)V", "dialogEmailListener", "id/anteraja/maa/agent/view/ui/MaaTransactionReceiptActivity$dialogEmailListener$1", "Lid/anteraja/maa/agent/view/ui/MaaTransactionReceiptActivity$dialogEmailListener$1;", "dialogListener", "id/anteraja/maa/agent/view/ui/MaaTransactionReceiptActivity$dialogListener$1", "Lid/anteraja/maa/agent/view/ui/MaaTransactionReceiptActivity$dialogListener$1;", "dialogPrintListener", "id/anteraja/maa/agent/view/ui/MaaTransactionReceiptActivity$dialogPrintListener$1", "Lid/anteraja/maa/agent/view/ui/MaaTransactionReceiptActivity$dialogPrintListener$1;", "listener", "id/anteraja/maa/agent/view/ui/MaaTransactionReceiptActivity$listener$1", "Lid/anteraja/maa/agent/view/ui/MaaTransactionReceiptActivity$listener$1;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaDropoffViewAndEditViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/MaaDropoffViewAndEditViewModel;", "setViewModel", "(Lid/anteraja/maa/agent/viewmodel/MaaDropoffViewAndEditViewModel;)V", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "createCustomDialog", "initView", "isPrinting", "state", "Lid/anteraja/printer/MaaPrintState;", "onActivityResult", "requestCode", BuildConfig.FLAVOR, "resultCode", "data", "Landroid/content/Intent;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onPause", "onResume", "successDialog", "message", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaTransactionReceiptActivity extends BluetoothPrinterExecuteActivity implements OnPrintingListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public eh f14026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaDropoffViewAndEditViewModel f14027b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.appcompat.app.c f14028c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final BluetoothAdapter f14029d = BluetoothAdapter.getDefaultAdapter();
    private final m e = new m();
    private final k g = new k();
    private final j h = new j();
    private final l i = new l();

    public final eh a() {
        eh ehVar = this.f14026a;
        if (ehVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return ehVar;
    }

    public final MaaDropoffViewAndEditViewModel b() {
        MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = this.f14027b;
        if (maaDropoffViewAndEditViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaDropoffViewAndEditViewModel;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final BluetoothAdapter getF14029d() {
        return this.f14029d;
    }

    public final androidx.appcompat.app.c d() {
        androidx.appcompat.app.c cVar = this.f14028c;
        if (cVar == null) {
            kotlin.jvm.internal.j.b("dialog");
        }
        return cVar;
    }

    @Override // id.anteraja.printer.OnPrintingListener
    public void a(MaaPrintState maaPrintState) {
        kotlin.jvm.internal.j.c(maaPrintState, "state");
        if (maaPrintState == MaaPrintState.PRINTING) {
            Log.d(">> PRINTING", "Print state TRUE");
            return;
        }
        Log.d(">> PRINTING", "Print state FALSE");
        androidx.appcompat.app.c cVar = this.f14028c;
        if (cVar == null) {
            kotlin.jvm.internal.j.b("dialog");
        }
        cVar.dismiss();
        if (maaPrintState == MaaPrintState.FAILED) {
            id.anteraja.maa.common.utils.m.b(this, false, (32 & 4) != 0 ? (Integer) null : 0, "Print Gagal", (32 & 16) != 0 ? "Yes" : "Scan Sekarang", (32 & 32) != 0 ? "No" : null, (32 & 64) != 0, this.g);
            MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = this.f14027b;
            if (maaDropoffViewAndEditViewModel == null) {
                kotlin.jvm.internal.j.b("viewModel");
            }
            maaDropoffViewAndEditViewModel.aw();
        } else {
            id.anteraja.maa.common.utils.m.b(this, false, (32 & 4) != 0 ? (Integer) null : 0, "Print AWB Berhasil", (32 & 16) != 0 ? "Yes" : "Scan Sekarang", (32 & 32) != 0 ? "No" : null, (32 & 64) != 0, this.g);
        }
        MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel2 = this.f14027b;
        if (maaDropoffViewAndEditViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaDropoffViewAndEditViewModel2.aw();
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        MaaTransactionReceiptActivity maaTransactionReceiptActivity = this;
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(maaTransactionReceiptActivity, b.g.ay);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte…ansaction_receipt_revamp)");
        this.f14026a = (eh) viewDataBindingA;
        androidx.lifecycle.ae aeVarA = new androidx.lifecycle.ah(this).a(MaaDropoffViewAndEditViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(this).…ditViewModel::class.java)");
        MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = (MaaDropoffViewAndEditViewModel) aeVarA;
        this.f14027b = maaDropoffViewAndEditViewModel;
        if (maaDropoffViewAndEditViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        Serializable serializableExtra = getIntent().getSerializableExtra("task");
        if (serializableExtra == null) {
            throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.agent.model.MaaTask");
        }
        maaDropoffViewAndEditViewModel.a((MaaTask) serializableExtra);
        eh ehVar = this.f14026a;
        if (ehVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel2 = this.f14027b;
        if (maaDropoffViewAndEditViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        ehVar.a(maaDropoffViewAndEditViewModel2);
        eh ehVar2 = this.f14026a;
        if (ehVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        ehVar2.a((androidx.lifecycle.p) this);
        this.f14028c = UiHelper.f16652a.b(maaTransactionReceiptActivity, "Mohon Tunggu,", "Sedang Proses Printing");
        e();
        g();
        h();
    }

    private final void e() {
        MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = this.f14027b;
        if (maaDropoffViewAndEditViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaDropoffViewAndEditViewModel.aA();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaTransactionReceiptActivity.this.onBackPressed();
        }
    }

    private final void g() {
        eh ehVar = this.f14026a;
        if (ehVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        ehVar.f11374c.setOnClickListener(new a());
        eh ehVar2 = this.f14026a;
        if (ehVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        ehVar2.k.setOnClickListener(new b());
        eh ehVar3 = this.f14026a;
        if (ehVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        ehVar3.e.setOnClickListener(new c());
        eh ehVar4 = this.f14026a;
        if (ehVar4 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        ehVar4.f11375d.setOnClickListener(new d());
        eh ehVar5 = this.f14026a;
        if (ehVar5 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        ehVar5.f.setOnClickListener(new e());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Object systemService = CommonLib.f16471b.a().getSystemService("clipboard");
            if (systemService == null) {
                throw new TypeCastException("null cannot be cast to non-null type android.content.ClipboardManager");
            }
            FontTextView fontTextView = MaaTransactionReceiptActivity.this.a().o;
            kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvAwb");
            ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("awbCopied", fontTextView.getText()));
            UiHelper uiHelper = UiHelper.f16652a;
            View viewD = MaaTransactionReceiptActivity.this.a().d();
            kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
            String string = new CommonLib().a().getString(b.l.bU);
            kotlin.jvm.internal.j.a((Object) string, "CommonLib().getContext()…tring.maa_trc_awb_copied)");
            uiHelper.a(viewD, string);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            UiHelper.f16652a.a((Activity) MaaTransactionReceiptActivity.this);
            Intent intentC = id.anteraja.maa.common.utils.w.c(MaaTransactionReceiptActivity.this, MaaRemarksActivity.class);
            intentC.putExtra("taskCode", MaaTransactionReceiptActivity.this.b().an().getTaskCode());
            MaaTransactionReceiptActivity.this.startActivityForResult(intentC, 1011);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BluetoothAdapter f14029d = MaaTransactionReceiptActivity.this.getF14029d();
            kotlin.jvm.internal.j.a((Object) f14029d, "bluetoothAdapter");
            if (!f14029d.isEnabled()) {
                MaaTransactionReceiptActivity.this.startActivityForResult(new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"), 1010);
            } else if (MaaTransactionReceiptActivity.this.b().ak() && MaaTransactionReceiptActivity.this.f()) {
                MaaTransactionReceiptActivity maaTransactionReceiptActivity = MaaTransactionReceiptActivity.this;
                String string = CommonLib.f16471b.a().getString(b.l.ax);
                kotlin.jvm.internal.j.a((Object) string, "CommonLib.mContext.getSt…R.string.maa_label_cetak)");
                id.anteraja.maa.common.utils.m.a((Activity) maaTransactionReceiptActivity, true, BuildConfig.FLAVOR, string, (CustomReprintDialogListener) MaaTransactionReceiptActivity.this.i);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaTransactionReceiptActivity maaTransactionReceiptActivity = MaaTransactionReceiptActivity.this;
            id.anteraja.maa.common.utils.m.a(maaTransactionReceiptActivity, true, "Mohon masukkan alamat email Anda", "Kirim", 1, maaTransactionReceiptActivity.h);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "error", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements androidx.lifecycle.x<String> {
        f() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            MaaTransactionReceiptActivity.this.d().dismiss();
            UiHelper uiHelper = UiHelper.f16652a;
            View viewD = MaaTransactionReceiptActivity.this.a().d();
            kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
            uiHelper.a(viewD, str);
        }
    }

    private final void h() {
        MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = this.f14027b;
        if (maaDropoffViewAndEditViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        MaaTransactionReceiptActivity maaTransactionReceiptActivity = this;
        maaDropoffViewAndEditViewModel.ag().a(maaTransactionReceiptActivity, new f());
        MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel2 = this.f14027b;
        if (maaDropoffViewAndEditViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaDropoffViewAndEditViewModel2.ae().a(maaTransactionReceiptActivity, new g());
        MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel3 = this.f14027b;
        if (maaDropoffViewAndEditViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaDropoffViewAndEditViewModel3.k().a(maaTransactionReceiptActivity, new h());
        MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel4 = this.f14027b;
        if (maaDropoffViewAndEditViewModel4 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaDropoffViewAndEditViewModel4.b().a(maaTransactionReceiptActivity, new i());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements androidx.lifecycle.x<Boolean> {
        g() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) throws UnsupportedEncodingException {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModelB = MaaTransactionReceiptActivity.this.b();
                Boolean boolA = MaaTransactionReceiptActivity.this.b().m().a();
                if (boolA == null) {
                    kotlin.jvm.internal.j.a();
                }
                kotlin.jvm.internal.j.a((Object) boolA, "viewModel.awbSelected.value!!");
                boolean zBooleanValue = boolA.booleanValue();
                Boolean boolA2 = MaaTransactionReceiptActivity.this.b().n().a();
                if (boolA2 == null) {
                    kotlin.jvm.internal.j.a();
                }
                kotlin.jvm.internal.j.a((Object) boolA2, "viewModel.resiSelected.value!!");
                maaDropoffViewAndEditViewModelB.a(zBooleanValue, boolA2.booleanValue());
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class h<T> implements androidx.lifecycle.x<Boolean> {
        h() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                MaaTransactionReceiptActivity.this.a("Detail Transaksi sudah dikirim ke email Anda\n" + MaaTransactionReceiptActivity.this.b().l().a());
                MaaTransactionReceiptActivity.this.b().k().b(false);
                MaaTransactionReceiptActivity.this.b().l().b((String) null);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "maaTask", "Lid/anteraja/maa/agent/model/MaaTask;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class i<T> implements androidx.lifecycle.x<MaaTask> {
        i() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(MaaTask maaTask) {
            SenderRecipient shipperInfo;
            String phone;
            if (maaTask == null || (shipperInfo = maaTask.getShipperInfo()) == null || (phone = shipperInfo.getPhone()) == null) {
                return;
            }
            FontTextView fontTextView = MaaTransactionReceiptActivity.this.a().E;
            kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvTelp");
            fontTextView.setText(StringUtils.f16651a.e(phone));
        }
    }

    private final void i() {
        Integer numValueOf = Integer.valueOf(b.e.v);
        String string = getString(b.l.bD);
        kotlin.jvm.internal.j.a((Object) string, "getString(R.string.maa_msg_dropoff_success)");
        String string2 = getString(b.l.D);
        kotlin.jvm.internal.j.a((Object) string2, "getString(R.string.maa_button_close)");
        id.anteraja.maa.common.utils.m.b(this, false, (32 & 4) != 0 ? (Integer) null : numValueOf, string, (32 & 16) != 0 ? "Yes" : string2, (32 & 32) != 0 ? "No" : null, (32 & 64) != 0, this.e);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaTransactionReceiptActivity$listener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class m implements CustomDialogListener {
        m() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (button == Button.YES) {
                MaaTransactionReceiptActivity.this.finish();
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaTransactionReceiptActivity$dialogListener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class k implements CustomDialogListener {
        k() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (button == Button.YES) {
                Intent intentC = id.anteraja.maa.common.utils.w.c(MaaTransactionReceiptActivity.this, MaaRevampDropoffScanActivity.class);
                intentC.putExtra("label", MaaTransactionReceiptActivity.this.b().am());
                intentC.putExtra("task", MaaTransactionReceiptActivity.this.b().an());
                MaaTransactionReceiptActivity.this.startActivityForResult(intentC, 1007);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaTransactionReceiptActivity$dialogEmailListener$1", "Lid/anteraja/maa/common/utils/SingleEditextDialogListener;", "onButtonYesClicked", BuildConfig.FLAVOR, "shipperEmail", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class j implements SingleEditextDialogListener {
        j() {
        }

        @Override // id.anteraja.maa.common.utils.SingleEditextDialogListener
        public void a(String str) {
            kotlin.jvm.internal.j.c(str, "shipperEmail");
            MaaTransactionReceiptActivity.this.b().l().b(str);
            MaaTransactionReceiptActivity.this.b().a(str);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¨\u0006\u0007"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaTransactionReceiptActivity$dialogPrintListener$1", "Lid/anteraja/maa/common/utils/CustomReprintDialogListener;", "onButtonReprintClicked", BuildConfig.FLAVOR, "isAwbChecked", BuildConfig.FLAVOR, "isResihecked", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class l implements CustomReprintDialogListener {
        l() {
        }

        @Override // id.anteraja.maa.common.utils.CustomReprintDialogListener
        public void a(boolean z, boolean z2) {
            MaaTransactionReceiptActivity.this.b().b(z, z2);
            MaaTransactionReceiptActivity.this.b().au();
            if (MaaTransactionReceiptActivity.this.d().isShowing()) {
                return;
            }
            MaaTransactionReceiptActivity.this.d().show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str) {
        id.anteraja.maa.common.utils.m.a((Activity) this, Integer.valueOf(b.e.v), (CharSequence) str, true);
    }

    @Override // androidx.fragment.app.f, androidx.activity.b, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == -1 && requestCode == 1007) {
            i();
        } else if (resultCode == -1 && requestCode == 1011) {
            finish();
        }
    }

    @Override // androidx.fragment.app.f, android.app.Activity
    protected void onResume() {
        super.onResume();
        MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = this.f14027b;
        if (maaDropoffViewAndEditViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaDropoffViewAndEditViewModel.a((OnPrintingListener) this);
    }

    @Override // androidx.fragment.app.f, android.app.Activity
    protected void onPause() {
        super.onPause();
        MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = this.f14027b;
        if (maaDropoffViewAndEditViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaDropoffViewAndEditViewModel.az();
    }
}
