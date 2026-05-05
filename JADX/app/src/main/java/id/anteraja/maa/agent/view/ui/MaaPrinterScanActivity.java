package id.anteraja.maa.agent.view.ui;

import android.app.Activity;
import android.bluetooth.BluetoothDevice;
import android.content.Intent;
import android.media.Image;
import android.os.Bundle;
import android.os.Handler;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.widget.Toast;
import androidx.camera.a.am;
import androidx.camera.a.aw;
import androidx.camera.a.m;
import androidx.camera.a.v;
import androidx.camera.view.PreviewView;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.textfield.TextInputEditText;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.cr;
import id.anteraja.maa.agent.viewmodel.MaaPrinterScanViewModel;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.utils.Button;
import id.anteraja.maa.common.utils.CustomDialogListener;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.printer.BluetoothPrinterActivity;
import id.anteraja.printer.MaaBluetoothService;
import id.anteraja.printer.MaaPrinterDevice;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 I2\u00020\u0001:\u0001IB\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u000fH\u0003J\b\u0010+\u001a\u00020)H\u0002J\b\u0010,\u001a\u00020)H\u0002J\u0010\u0010-\u001a\u00020)2\u0006\u0010.\u001a\u00020!H\u0002J\b\u0010/\u001a\u00020)H\u0002J\b\u00100\u001a\u00020\u0017H\u0002J\"\u00101\u001a\u00020)2\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u0002032\b\u00105\u001a\u0004\u0018\u000106H\u0014J\b\u00107\u001a\u00020)H\u0016J\u0012\u00108\u001a\u00020)2\b\u00109\u001a\u0004\u0018\u00010:H\u0014J\b\u0010;\u001a\u00020)H\u0014J-\u0010<\u001a\u00020)2\u0006\u00102\u001a\u0002032\u000e\u0010=\u001a\n\u0012\u0006\b\u0001\u0012\u00020!0>2\u0006\u0010?\u001a\u00020@H\u0016¢\u0006\u0002\u0010AJ\b\u0010B\u001a\u00020)H\u0014J\u0018\u0010C\u001a\u00020)2\u0006\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020GH\u0003J\b\u0010H\u001a\u00020)H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n \r*\u0004\u0018\u00010\f0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u00020\u0011X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\u00020\u00198TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u001d8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010 \u001a\u0004\u0018\u00010!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u000e\u0010&\u001a\u00020'X\u0082.¢\u0006\u0002\n\u0000¨\u0006J"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaPrinterScanActivity;", "Lid/anteraja/printer/BluetoothPrinterActivity;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityMaaPrinterScanBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityMaaPrinterScanBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/ActivityMaaPrinterScanBinding;)V", "camera", "Landroidx/camera/core/Camera;", "cameraExecutor", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "cameraProvider", "Landroidx/camera/lifecycle/ProcessCameraProvider;", "dialog", "Landroidx/appcompat/app/AlertDialog;", "getDialog", "()Landroidx/appcompat/app/AlertDialog;", "setDialog", "(Landroidx/appcompat/app/AlertDialog;)V", "isCaptured", BuildConfig.FLAVOR, "onDiscoveryBluetoothListener", "Lid/anteraja/printer/MaaBluetoothService$OnDiscoveryBluetoothListener;", "getOnDiscoveryBluetoothListener", "()Lid/anteraja/printer/MaaBluetoothService$OnDiscoveryBluetoothListener;", "onPairDeviceListener", "Lid/anteraja/printer/MaaBluetoothService$OnPairDeviceListener;", "getOnPairDeviceListener", "()Lid/anteraja/printer/MaaBluetoothService$OnPairDeviceListener;", "scanResult", BuildConfig.FLAVOR, "getScanResult", "()Ljava/lang/String;", "setScanResult", "(Ljava/lang/String;)V", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaPrinterScanViewModel;", "bindPreview", BuildConfig.FLAVOR, "camProvider", "bindViewEvent", "bindViewModel", "createBondDialog", "string", "initView", "isCameraPermissionGranted", "onActivityResult", "requestCode", BuildConfig.FLAVOR, "resultCode", "data", "Landroid/content/Intent;", "onBackPressed", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onRequestPermissionsResult", "permissions", BuildConfig.FLAVOR, "grantResults", BuildConfig.FLAVOR, "(I[Ljava/lang/String;[I)V", "onResume", "processImageProxy", "barcodeScanner", "Lcom/google/mlkit/vision/barcode/BarcodeScanner;", "imageProxy", "Landroidx/camera/core/ImageProxy;", "startCamera", "Companion", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaPrinterScanActivity extends BluetoothPrinterActivity {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f13746c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public cr f13747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.appcompat.app.c f13748b;
    private MaaPrinterScanViewModel e;
    private boolean f;
    private androidx.camera.a.g g;
    private androidx.camera.lifecycle.b h;
    private final ExecutorService i = Executors.newSingleThreadExecutor();

    public static final /* synthetic */ MaaPrinterScanViewModel a(MaaPrinterScanActivity maaPrinterScanActivity) {
        MaaPrinterScanViewModel maaPrinterScanViewModel = maaPrinterScanActivity.e;
        if (maaPrinterScanViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaPrinterScanViewModel;
    }

    public static final /* synthetic */ androidx.camera.lifecycle.b e(MaaPrinterScanActivity maaPrinterScanActivity) {
        androidx.camera.lifecycle.b bVar = maaPrinterScanActivity.h;
        if (bVar == null) {
            kotlin.jvm.internal.j.b("cameraProvider");
        }
        return bVar;
    }

    public final cr a() {
        cr crVar = this.f13747a;
        if (crVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return crVar;
    }

    public final androidx.appcompat.app.c b() {
        androidx.appcompat.app.c cVar = this.f13748b;
        if (cVar == null) {
            kotlin.jvm.internal.j.b("dialog");
        }
        return cVar;
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaPrinterScanActivity$Companion;", BuildConfig.FLAVOR, "()V", "DELAY", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaPrinterScanActivity$onDiscoveryBluetoothListener$1", "Lid/anteraja/printer/MaaBluetoothService$OnDiscoveryBluetoothListener;", "onActionDiscoveryFinished", BuildConfig.FLAVOR, "onActionFound", "device", "Landroid/bluetooth/BluetoothDevice;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class k implements MaaBluetoothService.a {
        @Override // id.anteraja.printer.MaaBluetoothService.a
        public void a() {
        }

        @Override // id.anteraja.printer.MaaBluetoothService.a
        public void a(BluetoothDevice bluetoothDevice) {
            kotlin.jvm.internal.j.c(bluetoothDevice, "device");
        }

        k() {
        }
    }

    @Override // id.anteraja.printer.BluetoothPrinterActivity
    protected MaaBluetoothService.a c() {
        return new k();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaPrinterScanActivity$onPairDeviceListener$1", "Lid/anteraja/printer/MaaBluetoothService$OnPairDeviceListener;", "onActionPairingSuccess", BuildConfig.FLAVOR, "status", BuildConfig.FLAVOR, "device", "Landroid/bluetooth/BluetoothDevice;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class l implements MaaBluetoothService.b {
        l() {
        }

        @Override // id.anteraja.printer.MaaBluetoothService.b
        public void a(boolean z, BluetoothDevice bluetoothDevice) {
            kotlin.jvm.internal.j.c(bluetoothDevice, "device");
            if (z) {
                MaaPrinterScanActivity.a(MaaPrinterScanActivity.this).c().b(CommonLib.f16471b.a().getString(b.l.bJ));
                String name = bluetoothDevice.getName();
                kotlin.jvm.internal.j.a((Object) name, "device.name");
                String address = bluetoothDevice.getAddress();
                kotlin.jvm.internal.j.a((Object) address, "device.address");
                id.anteraja.printer.b.a.a(name, address);
            } else {
                MaaPrinterScanActivity.a(MaaPrinterScanActivity.this).c().b(CommonLib.f16471b.a().getString(b.l.bI));
            }
            MaaPrinterScanActivity.a(MaaPrinterScanActivity.this).g().b(false);
            MaaPrinterScanActivity.a(MaaPrinterScanActivity.this).e().b(false);
        }
    }

    @Override // id.anteraja.printer.BluetoothPrinterActivity
    protected MaaBluetoothService.b d() {
        return new l();
    }

    @Override // id.anteraja.printer.BluetoothPrinterActivity, androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) throws InterruptedException {
        super.onCreate(savedInstanceState);
        androidx.lifecycle.ae aeVarA = new androidx.lifecycle.ah(this).a(MaaPrinterScanViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(this).…canViewModel::class.java)");
        this.e = (MaaPrinterScanViewModel) aeVarA;
        MaaPrinterScanActivity maaPrinterScanActivity = this;
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(maaPrinterScanActivity, b.g.ac);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte…ctivity_maa_printer_scan)");
        cr crVar = (cr) viewDataBindingA;
        this.f13747a = crVar;
        if (crVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        MaaPrinterScanViewModel maaPrinterScanViewModel = this.e;
        if (maaPrinterScanViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        crVar.a(maaPrinterScanViewModel);
        cr crVar2 = this.f13747a;
        if (crVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        crVar2.a((androidx.lifecycle.p) this);
        Thread.sleep(100L);
        e();
        k();
        l();
        this.f13748b = UiHelper.f16652a.b(maaPrinterScanActivity, "Mohon Tunggu,", "Menghubungkan Printer");
    }

    private final void e() {
        f();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaPrinterScanActivity.this.onBackPressed();
        }
    }

    private final void k() {
        cr crVar = this.f13747a;
        if (crVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        crVar.f11311c.setOnClickListener(new c());
        cr crVar2 = this.f13747a;
        if (crVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        crVar2.f11312d.setOnClickListener(new d());
        cr crVar3 = this.f13747a;
        if (crVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        crVar3.e.setOnClickListener(new e());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            UiHelper.f16652a.a((Activity) MaaPrinterScanActivity.this);
            Boolean boolA = MaaPrinterScanActivity.a(MaaPrinterScanActivity.this).e().a();
            if (boolA == null) {
                kotlin.jvm.internal.j.a();
            }
            kotlin.jvm.internal.j.a((Object) boolA, "viewModel.isProgressRunning.value!!");
            if (boolA.booleanValue()) {
                return;
            }
            Pair<Boolean, String> pairI = MaaPrinterScanActivity.a(MaaPrinterScanActivity.this).i();
            if (pairI.a().booleanValue()) {
                MaaPrinterScanActivity maaPrinterScanActivity = MaaPrinterScanActivity.this;
                String strB = pairI.b();
                if (strB == null) {
                    kotlin.jvm.internal.j.a();
                }
                maaPrinterScanActivity.a(strB);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            UiHelper.f16652a.a((Activity) MaaPrinterScanActivity.this);
            Boolean boolA = MaaPrinterScanActivity.a(MaaPrinterScanActivity.this).e().a();
            if (boolA == null) {
                kotlin.jvm.internal.j.a();
            }
            kotlin.jvm.internal.j.a((Object) boolA, "viewModel.isProgressRunning.value!!");
            if (!boolA.booleanValue() && MaaPrinterScanActivity.this.f) {
                MaaPrinterScanActivity.this.a().h.setText(BuildConfig.FLAVOR);
                MaaPrinterScanActivity.this.n();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str) {
        MaaPrinterScanActivity maaPrinterScanActivity = this;
        Integer numValueOf = Integer.valueOf(b.e.E);
        int i2 = b.l.aX;
        Object[] objArr = new Object[1];
        cr crVar = this.f13747a;
        if (crVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        TextInputEditText textInputEditText = crVar.h;
        kotlin.jvm.internal.j.a((Object) textInputEditText, "binding.etMacAddress");
        objArr[0] = String.valueOf(textInputEditText.getText());
        String string = getString(i2, objArr);
        kotlin.jvm.internal.j.a((Object) string, "getString(\n             ….toString()\n            )");
        String string2 = getString(b.l.C);
        kotlin.jvm.internal.j.a((Object) string2, "getString(R.string.maa_btn_yes)");
        String string3 = getString(b.l.z);
        kotlin.jvm.internal.j.a((Object) string3, "getString(R.string.maa_btn_no)");
        id.anteraja.maa.common.utils.m.b(maaPrinterScanActivity, true, numValueOf, string, string2, string3, false, new j(str));
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaPrinterScanActivity$createBondDialog$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class j implements CustomDialogListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f13760b;

        j(String str) {
            this.f13760b = str;
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (button == Button.YES) {
                MaaPrinterDevice maaPrinterDevice = new MaaPrinterDevice(BuildConfig.FLAVOR, this.f13760b);
                MaaPrinterScanActivity.a(MaaPrinterScanActivity.this).e().b(true);
                MaaPrinterScanActivity.a(MaaPrinterScanActivity.this).f().b(Boolean.valueOf(MaaPrinterScanActivity.this.g()));
                Boolean boolA = MaaPrinterScanActivity.a(MaaPrinterScanActivity.this).f().a();
                if (boolA == null) {
                    kotlin.jvm.internal.j.a();
                }
                if (boolA.booleanValue()) {
                    if (MaaPrinterScanActivity.this.b(maaPrinterDevice)) {
                        MaaPrinterScanActivity.a(MaaPrinterScanActivity.this).e().b(false);
                        MaaPrinterScanActivity.a(MaaPrinterScanActivity.this).c().b(CommonLib.f16471b.a().getString(b.l.bv));
                        return;
                    } else {
                        MaaPrinterScanActivity.a(MaaPrinterScanActivity.this).g().b(true);
                        MaaPrinterScanActivity.this.c(maaPrinterDevice);
                        return;
                    }
                }
                MaaPrinterScanActivity.a(MaaPrinterScanActivity.this).e().b(false);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements androidx.lifecycle.x<Boolean> {
        f() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                MaaPrinterScanActivity.this.b().show();
            } else {
                MaaPrinterScanActivity.this.b().dismiss();
            }
        }
    }

    private final void l() {
        MaaPrinterScanViewModel maaPrinterScanViewModel = this.e;
        if (maaPrinterScanViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        androidx.lifecycle.w<Boolean> wVarG = maaPrinterScanViewModel.g();
        if (wVarG != null) {
            wVarG.a(this, new f());
        }
        MaaPrinterScanViewModel maaPrinterScanViewModel2 = this.e;
        if (maaPrinterScanViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        MaaPrinterScanActivity maaPrinterScanActivity = this;
        maaPrinterScanViewModel2.f().a(maaPrinterScanActivity, new g());
        MaaPrinterScanViewModel maaPrinterScanViewModel3 = this.e;
        if (maaPrinterScanViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaPrinterScanViewModel3.c().a(maaPrinterScanActivity, new h());
        MaaPrinterScanViewModel maaPrinterScanViewModel4 = this.e;
        if (maaPrinterScanViewModel4 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaPrinterScanViewModel4.b().a(maaPrinterScanActivity, new i());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements androidx.lifecycle.x<Boolean> {
        g() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            if (bool.booleanValue()) {
                return;
            }
            MaaPrinterScanActivity.this.startActivityForResult(new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"), 1010);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class h<T> implements androidx.lifecycle.x<String> {
        h() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            Toast.makeText(MaaPrinterScanActivity.this, str2, 1).show();
            if (kotlin.jvm.internal.j.a((Object) str, (Object) MaaPrinterScanActivity.this.getString(b.l.bJ))) {
                new Handler().postDelayed(new Runnable() { // from class: id.anteraja.maa.agent.view.ui.MaaPrinterScanActivity.h.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        MaaPrinterScanActivity.this.onBackPressed();
                    }
                }, 2000L);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class i<T> implements androidx.lifecycle.x<String> {
        i() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String strA = MaaPrinterScanActivity.a(MaaPrinterScanActivity.this).h().a();
            if (strA == null || strA.length() == 0) {
                return;
            }
            MaaPrinterScanActivity.a(MaaPrinterScanActivity.this).h().b((String) null);
        }
    }

    @Override // id.anteraja.printer.BluetoothPrinterActivity, androidx.fragment.app.f, androidx.activity.b, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode != 1010) {
            return;
        }
        if (resultCode == -1) {
            MaaPrinterScanViewModel maaPrinterScanViewModel = this.e;
            if (maaPrinterScanViewModel == null) {
                kotlin.jvm.internal.j.b("viewModel");
            }
            if (maaPrinterScanViewModel.a(g())) {
                return;
            }
            finish();
            return;
        }
        finish();
    }

    private final boolean m() {
        return androidx.core.content.a.b(getBaseContext(), "android.permission.CAMERA") == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n() {
        this.f = false;
        MaaPrinterScanActivity maaPrinterScanActivity = this;
        com.google.a.a.a.a<androidx.camera.lifecycle.b> aVarA = androidx.camera.lifecycle.b.a(maaPrinterScanActivity);
        kotlin.jvm.internal.j.a((Object) aVarA, "ProcessCameraProvider.getInstance(this)");
        aVarA.a(new p(aVarA), androidx.core.content.a.d(maaPrinterScanActivity));
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "run"}, k = 3, mv = {1, 1, 15})
    static final class p implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.a.a.a.a f13774b;

        p(com.google.a.a.a.a aVar) {
            this.f13774b = aVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            try {
                androidx.camera.lifecycle.b bVar = (androidx.camera.lifecycle.b) this.f13774b.get();
                MaaPrinterScanActivity maaPrinterScanActivity = MaaPrinterScanActivity.this;
                kotlin.jvm.internal.j.a((Object) bVar, "cameraProvider");
                maaPrinterScanActivity.a(bVar);
            } catch (RuntimeException unused) {
                UiHelper uiHelper = UiHelper.f16652a;
                View viewD = MaaPrinterScanActivity.this.a().d();
                kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
                uiHelper.a(viewD, "Scanner tidak didukung, mohon input manual");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(androidx.camera.lifecycle.b bVar) {
        this.h = bVar;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        cr crVar = this.f13747a;
        if (crVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        PreviewView previewView = crVar.i;
        kotlin.jvm.internal.j.a((Object) previewView, "binding.previewView");
        previewView.getDisplay().getRealMetrics(displayMetrics);
        int iA = id.anteraja.maa.common.utils.b.a.a(displayMetrics);
        am.a aVar = new am.a();
        cr crVar2 = this.f13747a;
        if (crVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        PreviewView previewView2 = crVar2.i;
        kotlin.jvm.internal.j.a((Object) previewView2, "binding.previewView");
        Display display = previewView2.getDisplay();
        kotlin.jvm.internal.j.a((Object) display, "binding.previewView.display");
        androidx.camera.a.am amVarC = aVar.d(display.getRotation()).a(iA).c();
        cr crVar3 = this.f13747a;
        if (crVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        PreviewView previewView3 = crVar3.i;
        kotlin.jvm.internal.j.a((Object) previewView3, "binding.previewView");
        amVarC.a(previewView3.getSurfaceProvider());
        kotlin.jvm.internal.j.a((Object) amVarC, "Preview.Builder()\n      …ceProvider)\n            }");
        com.google.mlkit.vision.barcode.b bVarA = com.google.mlkit.vision.barcode.d.a();
        kotlin.jvm.internal.j.a((Object) bVarA, "BarcodeScanning.getClient()");
        v.c cVar = new v.c();
        cr crVar4 = this.f13747a;
        if (crVar4 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        PreviewView previewView4 = crVar4.i;
        kotlin.jvm.internal.j.a((Object) previewView4, "binding.previewView");
        Display display2 = previewView4.getDisplay();
        kotlin.jvm.internal.j.a((Object) display2, "binding.previewView.display");
        androidx.camera.a.v vVarC = cVar.d(display2.getRotation()).a(iA).c();
        vVarC.a(this.i, new b(bVarA));
        kotlin.jvm.internal.j.a((Object) vVarC, "ImageAnalysis.Builder()\n…         })\n            }");
        androidx.camera.a.aw awVarA = new aw.a().a(amVarC).a(vVarC).a();
        kotlin.jvm.internal.j.a((Object) awVarA, "UseCaseGroup.Builder().a…UseCase\n        ).build()");
        try {
            androidx.camera.lifecycle.b bVar2 = this.h;
            if (bVar2 == null) {
                kotlin.jvm.internal.j.b("cameraProvider");
            }
            bVar2.a();
            androidx.camera.lifecycle.b bVar3 = this.h;
            if (bVar3 == null) {
                kotlin.jvm.internal.j.b("cameraProvider");
            }
            androidx.camera.a.g gVarA = bVar3.a(this, new m.a().a(1).a(), awVarA);
            kotlin.jvm.internal.j.a((Object) gVarA, "cameraProvider.bindToLif…seCaseGroup\n            )");
            this.g = gVarA;
        } catch (Exception unused) {
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "imageProxy", "Landroidx/camera/core/ImageProxy;", "analyze", "id/anteraja/maa/agent/view/ui/MaaPrinterScanActivity$bindPreview$analysisUseCase$1$1"}, k = 3, mv = {1, 1, 15})
    static final class b implements v.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.mlkit.vision.barcode.b f13750b;

        b(com.google.mlkit.vision.barcode.b bVar) {
            this.f13750b = bVar;
        }

        @Override // androidx.camera.a.v.a
        public final void analyze(androidx.camera.a.ac acVar) {
            kotlin.jvm.internal.j.c(acVar, "imageProxy");
            MaaPrinterScanActivity.this.a(this.f13750b, acVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(com.google.mlkit.vision.barcode.b bVar, androidx.camera.a.ac acVar) {
        Image imageG = acVar.g();
        if (imageG != null) {
            androidx.camera.a.ab abVarF = acVar.f();
            kotlin.jvm.internal.j.a((Object) abVarF, "imageProxy.imageInfo");
            com.google.mlkit.vision.common.a aVarA = com.google.mlkit.vision.common.a.a(imageG, abVarF.c());
            kotlin.jvm.internal.j.a((Object) aVarA, "InputImage.fromMediaImag…mageInfo.rotationDegrees)");
            bVar.a(aVarA).a(new m(acVar, bVar)).a(new n(imageG, this, acVar, bVar)).a(new o(imageG, this, acVar, bVar));
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00060\u0003H\n¢\u0006\u0002\b\u0007¨\u0006\b"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "barcodeList", BuildConfig.FLAVOR, "Lcom/google/mlkit/vision/barcode/Barcode;", "kotlin.jvm.PlatformType", BuildConfig.FLAVOR, "onSuccess", "id/anteraja/maa/agent/view/ui/MaaPrinterScanActivity$processImageProxy$1$1"}, k = 3, mv = {1, 1, 15})
    static final class m<TResult> implements com.google.android.gms.j.h<List<com.google.mlkit.vision.barcode.a>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.camera.a.ac f13763b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.google.mlkit.vision.barcode.b f13764c;

        m(androidx.camera.a.ac acVar, com.google.mlkit.vision.barcode.b bVar) {
            this.f13763b = acVar;
            this.f13764c = bVar;
        }

        @Override // com.google.android.gms.j.h
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onSuccess(List<com.google.mlkit.vision.barcode.a> list) {
            List<com.google.mlkit.vision.barcode.a> list2 = list;
            if (list2 == null || list2.isEmpty()) {
                return;
            }
            com.google.mlkit.vision.barcode.a aVar = list.get(0);
            kotlin.jvm.internal.j.a((Object) aVar, "barcodeList[0]");
            String strA = aVar.a();
            if (strA == null || strA.length() == 0) {
                return;
            }
            MaaPrinterScanActivity.this.f = true;
            com.google.mlkit.vision.barcode.a aVar2 = list.get(0);
            kotlin.jvm.internal.j.a((Object) aVar2, "barcodeList[0]");
            int iB = aVar2.b();
            com.google.mlkit.vision.barcode.a aVar3 = list.get(0);
            kotlin.jvm.internal.j.a((Object) aVar3, "barcodeList[0]");
            String strA2 = aVar3.a();
            if ((iB == 1 || iB == 2) && strA2 != null) {
                MaaPrinterScanActivity.this.a().h.setText(strA2);
            }
            MaaPrinterScanActivity.e(MaaPrinterScanActivity.this).a();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/lang/Exception;", "onFailure", "id/anteraja/maa/agent/view/ui/MaaPrinterScanActivity$processImageProxy$1$2"}, k = 3, mv = {1, 1, 15})
    static final class n implements com.google.android.gms.j.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Image f13765a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MaaPrinterScanActivity f13766b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.camera.a.ac f13767c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ com.google.mlkit.vision.barcode.b f13768d;

        n(Image image, MaaPrinterScanActivity maaPrinterScanActivity, androidx.camera.a.ac acVar, com.google.mlkit.vision.barcode.b bVar) {
            this.f13765a = image;
            this.f13766b = maaPrinterScanActivity;
            this.f13767c = acVar;
            this.f13768d = bVar;
        }

        @Override // com.google.android.gms.j.g
        public final void onFailure(Exception exc) {
            kotlin.jvm.internal.j.c(exc, "it");
            this.f13765a.close();
            this.f13767c.close();
            Log.e("ERRORTAG", "processImageProxy: ", exc);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0000\u001a\u00020\u000120\u0010\u0002\u001a,\u0012(\u0012&\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005 \u0006*\u0012\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u00070\u00040\u0003H\n¢\u0006\u0002\b\b¨\u0006\t"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lcom/google/android/gms/tasks/Task;", BuildConfig.FLAVOR, "Lcom/google/mlkit/vision/barcode/Barcode;", "kotlin.jvm.PlatformType", BuildConfig.FLAVOR, "onComplete", "id/anteraja/maa/agent/view/ui/MaaPrinterScanActivity$processImageProxy$1$3"}, k = 3, mv = {1, 1, 15})
    static final class o<TResult> implements com.google.android.gms.j.f<List<com.google.mlkit.vision.barcode.a>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Image f13769a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MaaPrinterScanActivity f13770b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.camera.a.ac f13771c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ com.google.mlkit.vision.barcode.b f13772d;

        o(Image image, MaaPrinterScanActivity maaPrinterScanActivity, androidx.camera.a.ac acVar, com.google.mlkit.vision.barcode.b bVar) {
            this.f13769a = image;
            this.f13770b = maaPrinterScanActivity;
            this.f13771c = acVar;
            this.f13772d = bVar;
        }

        @Override // com.google.android.gms.j.f
        public final void onComplete(com.google.android.gms.j.l<List<com.google.mlkit.vision.barcode.a>> lVar) {
            kotlin.jvm.internal.j.c(lVar, "it");
            this.f13769a.close();
            this.f13771c.close();
        }
    }

    @Override // androidx.activity.b, android.app.Activity
    public void onBackPressed() {
        MaaPrinterScanViewModel maaPrinterScanViewModel = this.e;
        if (maaPrinterScanViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        Boolean boolA = maaPrinterScanViewModel.e().a();
        if (boolA == null) {
            kotlin.jvm.internal.j.a();
        }
        kotlin.jvm.internal.j.a((Object) boolA, "viewModel.isProgressRunning.value!!");
        if (boolA.booleanValue()) {
            return;
        }
        super.onBackPressed();
        UiHelper.f16652a.a((Activity) this);
    }

    @Override // id.anteraja.printer.BluetoothPrinterActivity, androidx.appcompat.app.d, androidx.fragment.app.f, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.i.shutdown();
    }

    @Override // androidx.fragment.app.f, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (m() && !this.f) {
            n();
        } else {
            androidx.core.app.a.a(this, new String[]{"android.permission.CAMERA"}, 1011);
        }
        MaaPrinterScanViewModel maaPrinterScanViewModel = this.e;
        if (maaPrinterScanViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaPrinterScanViewModel.a(g());
    }

    @Override // id.anteraja.printer.BluetoothPrinterActivity, androidx.fragment.app.f, androidx.activity.b, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        kotlin.jvm.internal.j.c(permissions, "permissions");
        kotlin.jvm.internal.j.c(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 1011) {
            boolean z = true;
            if (!(grantResults.length == 0)) {
                int length = grantResults.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        z = false;
                        break;
                    } else {
                        if (grantResults[i2] == -1) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
                if (!z) {
                    return;
                }
            }
            finish();
        }
    }
}
