package id.anteraja.maa.agent.view.ui;

import android.app.Activity;
import android.bluetooth.BluetoothAdapter;
import android.content.Intent;
import android.media.Image;
import android.os.Bundle;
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
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.model.LabelResponse;
import id.anteraja.maa.agent.model.MaaTask;
import id.anteraja.maa.agent.viewmodel.MaaDropoffScanViewModel;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.model.DataQrCode;
import id.anteraja.maa.common.utils.Button;
import id.anteraja.maa.common.utils.CustomDialogListener;
import id.anteraja.maa.common.utils.CustomReprintDialogListener;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.printer.BluetoothPrinterExecuteActivity;
import id.anteraja.printer.MaaPrintState;
import id.anteraja.printer.OnPrintingListener;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.util.List;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0097\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0003\u001a\u001d \u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u00100\u001a\u0002012\u0006\u00102\u001a\u00020\u0012H\u0003J\u0006\u00103\u001a\u000201J\u0006\u00104\u001a\u000201J\b\u00105\u001a\u000201H\u0002J\b\u00106\u001a\u000207H\u0002J\u0010\u00108\u001a\u0002012\u0006\u00109\u001a\u00020:H\u0016J\u0012\u0010;\u001a\u0002012\b\u0010<\u001a\u0004\u0018\u00010=H\u0014J\b\u0010>\u001a\u000201H\u0014J-\u0010?\u001a\u0002012\u0006\u0010@\u001a\u00020)2\u000e\u0010A\u001a\n\u0012\u0006\b\u0001\u0012\u00020#0B2\u0006\u0010C\u001a\u00020DH\u0016¢\u0006\u0002\u0010EJ\b\u0010F\u001a\u000201H\u0014J\u0018\u0010G\u001a\u0002012\u0006\u0010H\u001a\u00020I2\u0006\u0010J\u001a\u00020KH\u0003J\b\u0010L\u001a\u000201H\u0002J\b\u0010M\u001a\u000201H\u0002R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0019\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\u00020\u0014X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0010\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001bR\u0010\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001eR\u0010\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0004\n\u0002\u0010!R\u001c\u0010\"\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001b\u0010(\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b*\u0010+R\u000e\u0010.\u001a\u00020/X\u0082.¢\u0006\u0002\n\u0000¨\u0006N"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaDropoffScanActivity;", "Lid/anteraja/printer/BluetoothPrinterExecuteActivity;", "Lid/anteraja/printer/OnPrintingListener;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityMaaDropoffScanBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityMaaDropoffScanBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/ActivityMaaDropoffScanBinding;)V", "bluetoothAdapter", "Landroid/bluetooth/BluetoothAdapter;", "kotlin.jvm.PlatformType", "getBluetoothAdapter", "()Landroid/bluetooth/BluetoothAdapter;", "camera", "Landroidx/camera/core/Camera;", "cameraProvider", "Landroidx/camera/lifecycle/ProcessCameraProvider;", "dialog", "Landroidx/appcompat/app/AlertDialog;", "getDialog", "()Landroidx/appcompat/app/AlertDialog;", "setDialog", "(Landroidx/appcompat/app/AlertDialog;)V", "dialogListener", "id/anteraja/maa/agent/view/ui/MaaDropoffScanActivity$dialogListener$1", "Lid/anteraja/maa/agent/view/ui/MaaDropoffScanActivity$dialogListener$1;", "dialogReprintListener", "id/anteraja/maa/agent/view/ui/MaaDropoffScanActivity$dialogReprintListener$1", "Lid/anteraja/maa/agent/view/ui/MaaDropoffScanActivity$dialogReprintListener$1;", "listener", "id/anteraja/maa/agent/view/ui/MaaDropoffScanActivity$listener$1", "Lid/anteraja/maa/agent/view/ui/MaaDropoffScanActivity$listener$1;", "scanResult", BuildConfig.FLAVOR, "getScanResult", "()Ljava/lang/String;", "setScanResult", "(Ljava/lang/String;)V", "screenAspectRatio", BuildConfig.FLAVOR, "getScreenAspectRatio", "()I", "screenAspectRatio$delegate", "Lkotlin/Lazy;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaDropoffScanViewModel;", "bindPreview", BuildConfig.FLAVOR, "camProvider", "bindViewEvent", "bindViewModel", "initCamera", "isCameraPermissionGranted", BuildConfig.FLAVOR, "isPrinting", "state", "Lid/anteraja/printer/MaaPrintState;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onPause", "onRequestPermissionsResult", "requestCode", "permissions", BuildConfig.FLAVOR, "grantResults", BuildConfig.FLAVOR, "(I[Ljava/lang/String;[I)V", "onResume", "processImageProxy", "barcodeScanner", "Lcom/google/mlkit/vision/barcode/BarcodeScanner;", "imageProxy", "Landroidx/camera/core/ImageProxy;", "startCamera", "unknownQrCode", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaDropoffScanActivity extends BluetoothPrinterExecuteActivity implements OnPrintingListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f13544a = {kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(MaaDropoffScanActivity.class), "screenAspectRatio", "getScreenAspectRatio()I"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public id.anteraja.maa.agent.b.be f13545b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.appcompat.app.c f13546c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MaaDropoffScanViewModel f13547d;
    private androidx.camera.a.g g;
    private androidx.camera.lifecycle.b h;
    private final BluetoothAdapter e = BluetoothAdapter.getDefaultAdapter();
    private final Lazy i = kotlin.i.a(new m());
    private final i j = new i();
    private final g k = new g();
    private final h l = new h();

    private final int g() {
        Lazy lazy = this.i;
        KProperty kProperty = f13544a[0];
        return ((Number) lazy.b()).intValue();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "invoke"}, k = 3, mv = {1, 1, 15})
    static final class m extends Lambda implements Function0<Integer> {
        m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* synthetic */ Integer a() {
            return Integer.valueOf(b());
        }

        public final int b() {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            PreviewView previewView = MaaDropoffScanActivity.this.a().g;
            kotlin.jvm.internal.j.a((Object) previewView, "binding.previewView");
            previewView.getDisplay().getRealMetrics(displayMetrics);
            return id.anteraja.maa.common.utils.b.a.a(displayMetrics);
        }
    }

    public static final /* synthetic */ MaaDropoffScanViewModel e(MaaDropoffScanActivity maaDropoffScanActivity) {
        MaaDropoffScanViewModel maaDropoffScanViewModel = maaDropoffScanActivity.f13547d;
        if (maaDropoffScanViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaDropoffScanViewModel;
    }

    public static final /* synthetic */ androidx.camera.lifecycle.b g(MaaDropoffScanActivity maaDropoffScanActivity) {
        androidx.camera.lifecycle.b bVar = maaDropoffScanActivity.h;
        if (bVar == null) {
            kotlin.jvm.internal.j.b("cameraProvider");
        }
        return bVar;
    }

    public final id.anteraja.maa.agent.b.be a() {
        id.anteraja.maa.agent.b.be beVar = this.f13545b;
        if (beVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return beVar;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final BluetoothAdapter getE() {
        return this.e;
    }

    public final androidx.appcompat.app.c c() {
        androidx.appcompat.app.c cVar = this.f13546c;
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
        androidx.appcompat.app.c cVar = this.f13546c;
        if (cVar == null) {
            kotlin.jvm.internal.j.b("dialog");
        }
        cVar.dismiss();
        if (maaPrintState == MaaPrintState.FAILED) {
            id.anteraja.maa.common.utils.m.b(this, false, (32 & 4) != 0 ? (Integer) null : 0, "Print Gagal", (32 & 16) != 0 ? "Yes" : "Scan Sekarang", (32 & 32) != 0 ? "No" : null, (32 & 64) != 0, this.k);
        } else {
            id.anteraja.maa.common.utils.m.b(this, false, (32 & 4) != 0 ? (Integer) null : 0, "Print AWB Berhasil", (32 & 16) != 0 ? "Yes" : "Scan Sekarang", (32 & 32) != 0 ? "No" : null, (32 & 64) != 0, this.k);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        Toast.makeText(this, "QR Code tidak dikenali", 0).show();
        j();
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) throws InterruptedException {
        super.onCreate(savedInstanceState);
        MaaDropoffScanActivity maaDropoffScanActivity = this;
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(maaDropoffScanActivity, b.g.H);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte…ctivity_maa_dropoff_scan)");
        this.f13545b = (id.anteraja.maa.agent.b.be) viewDataBindingA;
        androidx.lifecycle.ae aeVarA = new androidx.lifecycle.ah(this).a(MaaDropoffScanViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(this).…canViewModel::class.java)");
        MaaDropoffScanViewModel maaDropoffScanViewModel = (MaaDropoffScanViewModel) aeVarA;
        this.f13547d = maaDropoffScanViewModel;
        if (maaDropoffScanViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        Serializable serializableExtra = getIntent().getSerializableExtra("label");
        if (serializableExtra == null) {
            kotlin.jvm.internal.j.a();
        }
        if (serializableExtra == null) {
            throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.agent.model.LabelResponse");
        }
        maaDropoffScanViewModel.a((LabelResponse) serializableExtra);
        MaaDropoffScanViewModel maaDropoffScanViewModel2 = this.f13547d;
        if (maaDropoffScanViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        Serializable serializableExtra2 = getIntent().getSerializableExtra("task");
        if (serializableExtra2 == null) {
            kotlin.jvm.internal.j.a();
        }
        if (serializableExtra2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.agent.model.MaaTask");
        }
        maaDropoffScanViewModel2.a((MaaTask) serializableExtra2);
        this.f13546c = UiHelper.f16652a.b(maaDropoffScanActivity, "Mohon Tunggu,", "Sedang Proses Printing");
        Thread.sleep(100L);
        d();
        e();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaDropoffScanActivity.this.onBackPressed();
        }
    }

    public final void d() {
        id.anteraja.maa.agent.b.be beVar = this.f13545b;
        if (beVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        beVar.f11262c.setOnClickListener(new b());
        id.anteraja.maa.agent.b.be beVar2 = this.f13545b;
        if (beVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        beVar2.f11263d.setOnClickListener(new c());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BluetoothAdapter e = MaaDropoffScanActivity.this.getE();
            kotlin.jvm.internal.j.a((Object) e, "bluetoothAdapter");
            if (e.isEnabled()) {
                if (MaaDropoffScanActivity.this.f()) {
                    MaaDropoffScanActivity maaDropoffScanActivity = MaaDropoffScanActivity.this;
                    String string = CommonLib.f16471b.a().getString(b.l.ay);
                    kotlin.jvm.internal.j.a((Object) string, "CommonLib.mContext.getSt…ing.maa_label_cetak_lagi)");
                    String string2 = CommonLib.f16471b.a().getString(b.l.az);
                    kotlin.jvm.internal.j.a((Object) string2, "CommonLib.mContext.getSt…maa_label_cetak_sekarang)");
                    id.anteraja.maa.common.utils.m.a((Activity) maaDropoffScanActivity, true, string, string2, (CustomReprintDialogListener) MaaDropoffScanActivity.this.l);
                    return;
                }
                return;
            }
            MaaDropoffScanActivity.this.startActivityForResult(new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"), 1010);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements androidx.lifecycle.x<Boolean> {
        d() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                MaaDropoffScanActivity.this.setResult(-1);
                MaaDropoffScanActivity.this.finish();
            }
        }
    }

    public final void e() {
        MaaDropoffScanViewModel maaDropoffScanViewModel = this.f13547d;
        if (maaDropoffScanViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        MaaDropoffScanActivity maaDropoffScanActivity = this;
        maaDropoffScanViewModel.b().a(maaDropoffScanActivity, new d());
        MaaDropoffScanViewModel maaDropoffScanViewModel2 = this.f13547d;
        if (maaDropoffScanViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaDropoffScanViewModel2.c().a(maaDropoffScanActivity, new e());
        MaaDropoffScanViewModel maaDropoffScanViewModel3 = this.f13547d;
        if (maaDropoffScanViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaDropoffScanViewModel3.e().a(maaDropoffScanActivity, new f());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements androidx.lifecycle.x<String> {
        e() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            MaaDropoffScanActivity.this.c().dismiss();
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            MaaDropoffScanActivity maaDropoffScanActivity = MaaDropoffScanActivity.this;
            Integer numValueOf = Integer.valueOf(b.e.J);
            String string = MaaDropoffScanActivity.this.getString(b.l.B);
            kotlin.jvm.internal.j.a((Object) string, "getString(R.string.maa_btn_rescan)");
            id.anteraja.maa.common.utils.m.b(maaDropoffScanActivity, false, (32 & 4) != 0 ? (Integer) null : numValueOf, str2, (32 & 16) != 0 ? "Yes" : string, (32 & 32) != 0 ? "No" : null, (32 & 64) != 0, MaaDropoffScanActivity.this.j);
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
            UiHelper uiHelper = UiHelper.f16652a;
            View viewD = MaaDropoffScanActivity.this.a().d();
            kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
            uiHelper.a(viewD, str);
            MaaDropoffScanActivity.this.j();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaDropoffScanActivity$listener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class i implements CustomDialogListener {
        i() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (button == Button.YES) {
                MaaDropoffScanActivity.this.j();
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaDropoffScanActivity$dialogListener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class g implements CustomDialogListener {
        g() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (button == Button.YES) {
                MaaDropoffScanActivity.this.j();
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¨\u0006\u0007"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaDropoffScanActivity$dialogReprintListener$1", "Lid/anteraja/maa/common/utils/CustomReprintDialogListener;", "onButtonReprintClicked", BuildConfig.FLAVOR, "isAwbChecked", BuildConfig.FLAVOR, "isResihecked", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class h implements CustomReprintDialogListener {
        h() {
        }

        @Override // id.anteraja.maa.common.utils.CustomReprintDialogListener
        public void a(boolean z, boolean z2) throws UnsupportedEncodingException {
            MaaDropoffScanActivity.e(MaaDropoffScanActivity.this).a(z, z2);
            if (MaaDropoffScanActivity.this.c().isShowing()) {
                return;
            }
            MaaDropoffScanActivity.this.c().show();
        }
    }

    @Override // androidx.fragment.app.f, androidx.activity.b, android.app.Activity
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

    private final boolean i() {
        return androidx.core.content.a.b(getBaseContext(), "android.permission.CAMERA") == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        MaaDropoffScanActivity maaDropoffScanActivity = this;
        com.google.a.a.a.a<androidx.camera.lifecycle.b> aVarA = androidx.camera.lifecycle.b.a(maaDropoffScanActivity);
        kotlin.jvm.internal.j.a((Object) aVarA, "ProcessCameraProvider.getInstance(this)");
        aVarA.a(new n(aVarA), androidx.core.content.a.d(maaDropoffScanActivity));
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "run"}, k = 3, mv = {1, 1, 15})
    static final class n implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.a.a.a.a f13571b;

        n(com.google.a.a.a.a aVar) {
            this.f13571b = aVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            try {
                androidx.camera.lifecycle.b bVar = (androidx.camera.lifecycle.b) this.f13571b.get();
                MaaDropoffScanActivity maaDropoffScanActivity = MaaDropoffScanActivity.this;
                kotlin.jvm.internal.j.a((Object) bVar, "cameraProvider");
                maaDropoffScanActivity.a(bVar);
            } catch (RuntimeException unused) {
                UiHelper uiHelper = UiHelper.f16652a;
                View viewD = MaaDropoffScanActivity.this.a().d();
                kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
                uiHelper.a(viewD, "Scanner tidak didukung, mohon input manual");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(androidx.camera.lifecycle.b bVar) {
        this.h = bVar;
        am.a aVar = new am.a();
        id.anteraja.maa.agent.b.be beVar = this.f13545b;
        if (beVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        PreviewView previewView = beVar.g;
        kotlin.jvm.internal.j.a((Object) previewView, "binding.previewView");
        Display display = previewView.getDisplay();
        kotlin.jvm.internal.j.a((Object) display, "binding.previewView.display");
        androidx.camera.a.am amVarC = aVar.d(display.getRotation()).a(g()).c();
        id.anteraja.maa.agent.b.be beVar2 = this.f13545b;
        if (beVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        PreviewView previewView2 = beVar2.g;
        kotlin.jvm.internal.j.a((Object) previewView2, "binding.previewView");
        amVarC.a(previewView2.getSurfaceProvider());
        kotlin.jvm.internal.j.a((Object) amVarC, "Preview.Builder()\n      …ceProvider)\n            }");
        com.google.mlkit.vision.barcode.b bVarA = com.google.mlkit.vision.barcode.d.a();
        kotlin.jvm.internal.j.a((Object) bVarA, "BarcodeScanning.getClient()");
        v.c cVar = new v.c();
        id.anteraja.maa.agent.b.be beVar3 = this.f13545b;
        if (beVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        PreviewView previewView3 = beVar3.g;
        kotlin.jvm.internal.j.a((Object) previewView3, "binding.previewView");
        Display display2 = previewView3.getDisplay();
        kotlin.jvm.internal.j.a((Object) display2, "binding.previewView.display");
        androidx.camera.a.v vVarC = cVar.d(display2.getRotation()).a(g()).c();
        vVarC.a(androidx.core.content.a.d(this), new a(bVarA));
        kotlin.jvm.internal.j.a((Object) vVarC, "ImageAnalysis.Builder()\n…         })\n            }");
        androidx.camera.a.aw awVarA = new aw.a().a(amVarC).a(vVarC).a();
        kotlin.jvm.internal.j.a((Object) awVarA, "UseCaseGroup.Builder().a…UseCase\n        ).build()");
        androidx.camera.lifecycle.b bVar2 = this.h;
        if (bVar2 == null) {
            kotlin.jvm.internal.j.b("cameraProvider");
        }
        androidx.camera.a.g gVarA = bVar2.a(this, new m.a().a(1).a(), awVarA);
        kotlin.jvm.internal.j.a((Object) gVarA, "cameraProvider.bindToLif…   useCaseGroup\n        )");
        this.g = gVarA;
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "imageProxy", "Landroidx/camera/core/ImageProxy;", "analyze", "id/anteraja/maa/agent/view/ui/MaaDropoffScanActivity$bindPreview$analysisUseCase$1$1"}, k = 3, mv = {1, 1, 15})
    static final class a implements v.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.mlkit.vision.barcode.b f13549b;

        a(com.google.mlkit.vision.barcode.b bVar) {
            this.f13549b = bVar;
        }

        @Override // androidx.camera.a.v.a
        public final void analyze(androidx.camera.a.ac acVar) {
            kotlin.jvm.internal.j.c(acVar, "imageProxy");
            MaaDropoffScanActivity.this.a(this.f13549b, acVar);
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
            bVar.a(aVarA).a(new j(acVar, bVar)).a(new k(imageG, this, acVar, bVar)).a(new l(imageG, this, acVar, bVar));
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00060\u0003H\n¢\u0006\u0002\b\u0007¨\u0006\b"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "barcodeList", BuildConfig.FLAVOR, "Lcom/google/mlkit/vision/barcode/Barcode;", "kotlin.jvm.PlatformType", BuildConfig.FLAVOR, "onSuccess", "id/anteraja/maa/agent/view/ui/MaaDropoffScanActivity$processImageProxy$1$1"}, k = 3, mv = {1, 1, 15})
    static final class j<TResult> implements com.google.android.gms.j.h<List<com.google.mlkit.vision.barcode.a>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.camera.a.ac f13559b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.google.mlkit.vision.barcode.b f13560c;

        j(androidx.camera.a.ac acVar, com.google.mlkit.vision.barcode.b bVar) {
            this.f13559b = acVar;
            this.f13560c = bVar;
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
            com.google.mlkit.vision.barcode.a aVar2 = list.get(0);
            kotlin.jvm.internal.j.a((Object) aVar2, "barcodeList[0]");
            int iB = aVar2.b();
            com.google.mlkit.vision.barcode.a aVar3 = list.get(0);
            kotlin.jvm.internal.j.a((Object) aVar3, "barcodeList[0]");
            String strA2 = aVar3.a();
            kotlin.jvm.internal.j.a((Object) strA2, "barcodeList[0].rawValue");
            Objects.requireNonNull(strA2, "null cannot be cast to non-null type kotlin.CharSequence");
            String string = kotlin.text.n.b((CharSequence) strA2).toString();
            if (iB == 1 || iB == 2) {
                if (string != null) {
                    MaaDropoffScanActivity.e(MaaDropoffScanActivity.this).c(string);
                }
            } else if (iB == 256) {
                try {
                    DataQrCode dataQrCode = (DataQrCode) new com.google.gson.f().a((String) kotlin.text.n.a((CharSequence) string, new char[]{'='}, false, 0, 6, (Object) null).get(1), DataQrCode.class);
                    MaaDropoffScanViewModel maaDropoffScanViewModelE = MaaDropoffScanActivity.e(MaaDropoffScanActivity.this);
                    String k5 = dataQrCode.getK5();
                    if (k5 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
                    }
                    maaDropoffScanViewModelE.c(kotlin.text.n.b((CharSequence) k5).toString());
                } catch (Exception unused) {
                    MaaDropoffScanActivity.this.h();
                }
            }
            MaaDropoffScanActivity.g(MaaDropoffScanActivity.this).a();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/lang/Exception;", "onFailure", "id/anteraja/maa/agent/view/ui/MaaDropoffScanActivity$processImageProxy$1$2"}, k = 3, mv = {1, 1, 15})
    static final class k implements com.google.android.gms.j.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Image f13561a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MaaDropoffScanActivity f13562b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.camera.a.ac f13563c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ com.google.mlkit.vision.barcode.b f13564d;

        k(Image image, MaaDropoffScanActivity maaDropoffScanActivity, androidx.camera.a.ac acVar, com.google.mlkit.vision.barcode.b bVar) {
            this.f13561a = image;
            this.f13562b = maaDropoffScanActivity;
            this.f13563c = acVar;
            this.f13564d = bVar;
        }

        @Override // com.google.android.gms.j.g
        public final void onFailure(Exception exc) {
            kotlin.jvm.internal.j.c(exc, "it");
            this.f13561a.close();
            this.f13563c.close();
            Log.e("ERRORTAG", "processImageProxy: ", exc);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0000\u001a\u00020\u000120\u0010\u0002\u001a,\u0012(\u0012&\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005 \u0006*\u0012\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u00070\u00040\u0003H\n¢\u0006\u0002\b\b¨\u0006\t"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lcom/google/android/gms/tasks/Task;", BuildConfig.FLAVOR, "Lcom/google/mlkit/vision/barcode/Barcode;", "kotlin.jvm.PlatformType", BuildConfig.FLAVOR, "onComplete", "id/anteraja/maa/agent/view/ui/MaaDropoffScanActivity$processImageProxy$1$3"}, k = 3, mv = {1, 1, 15})
    static final class l<TResult> implements com.google.android.gms.j.f<List<com.google.mlkit.vision.barcode.a>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Image f13565a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MaaDropoffScanActivity f13566b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.camera.a.ac f13567c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ com.google.mlkit.vision.barcode.b f13568d;

        l(Image image, MaaDropoffScanActivity maaDropoffScanActivity, androidx.camera.a.ac acVar, com.google.mlkit.vision.barcode.b bVar) {
            this.f13565a = image;
            this.f13566b = maaDropoffScanActivity;
            this.f13567c = acVar;
            this.f13568d = bVar;
        }

        @Override // com.google.android.gms.j.f
        public final void onComplete(com.google.android.gms.j.l<List<com.google.mlkit.vision.barcode.a>> lVar) {
            kotlin.jvm.internal.j.c(lVar, "it");
            this.f13565a.close();
            this.f13567c.close();
        }
    }

    @Override // androidx.fragment.app.f, android.app.Activity
    protected void onResume() {
        super.onResume();
        MaaDropoffScanViewModel maaDropoffScanViewModel = this.f13547d;
        if (maaDropoffScanViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaDropoffScanViewModel.a((OnPrintingListener) this);
        if (i()) {
            j();
        } else {
            androidx.core.app.a.a(this, new String[]{"android.permission.CAMERA"}, 1011);
        }
    }

    @Override // androidx.fragment.app.f, android.app.Activity
    protected void onPause() {
        super.onPause();
        MaaDropoffScanViewModel maaDropoffScanViewModel = this.f13547d;
        if (maaDropoffScanViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaDropoffScanViewModel.h();
    }
}
