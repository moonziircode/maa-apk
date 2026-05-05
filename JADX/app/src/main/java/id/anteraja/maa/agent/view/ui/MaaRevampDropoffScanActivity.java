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
import id.anteraja.maa.agent.b.df;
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
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.b.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u009b\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0003\u001c\u001f\"\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u0014H\u0003J\u0006\u0010/\u001a\u00020-J\u0006\u00100\u001a\u00020-J\b\u00101\u001a\u00020-H\u0002J\b\u00102\u001a\u000203H\u0002J\u0010\u00104\u001a\u00020-2\u0006\u00105\u001a\u000206H\u0016J\u0012\u00107\u001a\u00020-2\b\u00108\u001a\u0004\u0018\u000109H\u0014J\b\u0010:\u001a\u00020-H\u0014J\b\u0010;\u001a\u00020-H\u0014J-\u0010<\u001a\u00020-2\u0006\u0010=\u001a\u00020>2\u000e\u0010?\u001a\n\u0012\u0006\b\u0001\u0012\u00020%0@2\u0006\u0010A\u001a\u00020BH\u0016¢\u0006\u0002\u0010CJ\b\u0010D\u001a\u00020-H\u0014J\u0018\u0010E\u001a\u00020-2\u0006\u0010F\u001a\u00020G2\u0006\u0010H\u001a\u00020IH\u0003J\b\u0010J\u001a\u00020-H\u0002J\b\u0010K\u001a\u00020-H\u0002R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0019\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n \f*\u0004\u0018\u00010\u00120\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0010\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001dR\u0010\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010 R\u0010\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0004\n\u0002\u0010#R\u001c\u0010$\u001a\u0004\u0018\u00010%X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u000e\u0010*\u001a\u00020+X\u0082.¢\u0006\u0002\n\u0000¨\u0006L"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaRevampDropoffScanActivity;", "Lid/anteraja/printer/BluetoothPrinterExecuteActivity;", "Lid/anteraja/printer/OnPrintingListener;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityMaaRevampDropoffScanBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityMaaRevampDropoffScanBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/ActivityMaaRevampDropoffScanBinding;)V", "bluetoothAdapter", "Landroid/bluetooth/BluetoothAdapter;", "kotlin.jvm.PlatformType", "getBluetoothAdapter", "()Landroid/bluetooth/BluetoothAdapter;", "camera", "Landroidx/camera/core/Camera;", "cameraExecutor", "Ljava/util/concurrent/ExecutorService;", "cameraProvider", "Landroidx/camera/lifecycle/ProcessCameraProvider;", "dialog", "Landroidx/appcompat/app/AlertDialog;", "getDialog", "()Landroidx/appcompat/app/AlertDialog;", "setDialog", "(Landroidx/appcompat/app/AlertDialog;)V", "dialogListener", "id/anteraja/maa/agent/view/ui/MaaRevampDropoffScanActivity$dialogListener$1", "Lid/anteraja/maa/agent/view/ui/MaaRevampDropoffScanActivity$dialogListener$1;", "dialogReprintListener", "id/anteraja/maa/agent/view/ui/MaaRevampDropoffScanActivity$dialogReprintListener$1", "Lid/anteraja/maa/agent/view/ui/MaaRevampDropoffScanActivity$dialogReprintListener$1;", "listener", "id/anteraja/maa/agent/view/ui/MaaRevampDropoffScanActivity$listener$1", "Lid/anteraja/maa/agent/view/ui/MaaRevampDropoffScanActivity$listener$1;", "scanResult", BuildConfig.FLAVOR, "getScanResult", "()Ljava/lang/String;", "setScanResult", "(Ljava/lang/String;)V", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaDropoffScanViewModel;", "bindPreview", BuildConfig.FLAVOR, "camProvider", "bindViewEvent", "bindViewModel", "initCamera", "isCameraPermissionGranted", BuildConfig.FLAVOR, "isPrinting", "state", "Lid/anteraja/printer/MaaPrintState;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onPause", "onRequestPermissionsResult", "requestCode", BuildConfig.FLAVOR, "permissions", BuildConfig.FLAVOR, "grantResults", BuildConfig.FLAVOR, "(I[Ljava/lang/String;[I)V", "onResume", "processImageProxy", "barcodeScanner", "Lcom/google/mlkit/vision/barcode/BarcodeScanner;", "imageProxy", "Landroidx/camera/core/ImageProxy;", "startCamera", "unknownQrCode", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaRevampDropoffScanActivity extends BluetoothPrinterExecuteActivity implements OnPrintingListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public df f13855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.appcompat.app.c f13856b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MaaDropoffScanViewModel f13857c;
    private androidx.camera.a.g e;
    private androidx.camera.lifecycle.b g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final BluetoothAdapter f13858d = BluetoothAdapter.getDefaultAdapter();
    private final ExecutorService h = Executors.newSingleThreadExecutor();
    private final j i = new j();
    private final h j = new h();
    private final i k = new i();

    public static final /* synthetic */ MaaDropoffScanViewModel c(MaaRevampDropoffScanActivity maaRevampDropoffScanActivity) {
        MaaDropoffScanViewModel maaDropoffScanViewModel = maaRevampDropoffScanActivity.f13857c;
        if (maaDropoffScanViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaDropoffScanViewModel;
    }

    public static final /* synthetic */ androidx.camera.lifecycle.b g(MaaRevampDropoffScanActivity maaRevampDropoffScanActivity) {
        androidx.camera.lifecycle.b bVar = maaRevampDropoffScanActivity.g;
        if (bVar == null) {
            kotlin.jvm.internal.j.b("cameraProvider");
        }
        return bVar;
    }

    public final df a() {
        df dfVar = this.f13855a;
        if (dfVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return dfVar;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final BluetoothAdapter getF13858d() {
        return this.f13858d;
    }

    public final androidx.appcompat.app.c c() {
        androidx.appcompat.app.c cVar = this.f13856b;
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
        d.a.a.a(">> PRINTING").a("Print state FALSE", new Object[0]);
        androidx.appcompat.app.c cVar = this.f13856b;
        if (cVar == null) {
            kotlin.jvm.internal.j.b("dialog");
        }
        cVar.dismiss();
        if (maaPrintState == MaaPrintState.FAILED) {
            id.anteraja.maa.common.utils.m.b(this, false, (32 & 4) != 0 ? (Integer) null : 0, "Print Gagal", (32 & 16) != 0 ? "Yes" : "Scan Sekarang", (32 & 32) != 0 ? "No" : null, (32 & 64) != 0, this.j);
        } else {
            id.anteraja.maa.common.utils.m.b(this, false, (32 & 4) != 0 ? (Integer) null : 0, "Print AWB Berhasil", (32 & 16) != 0 ? "Yes" : "Scan Sekarang", (32 & 32) != 0 ? "No" : null, (32 & 64) != 0, this.j);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g() {
        Toast.makeText(this, "QR Code tidak dikenali", 0).show();
        i();
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) throws InterruptedException {
        super.onCreate(savedInstanceState);
        MaaRevampDropoffScanActivity maaRevampDropoffScanActivity = this;
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(maaRevampDropoffScanActivity, b.g.aj);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte…_maa_revamp_dropoff_scan)");
        this.f13855a = (df) viewDataBindingA;
        androidx.lifecycle.ae aeVarA = new androidx.lifecycle.ah(this).a(MaaDropoffScanViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(this).…canViewModel::class.java)");
        this.f13857c = (MaaDropoffScanViewModel) aeVarA;
        df dfVar = this.f13855a;
        if (dfVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        MaaDropoffScanViewModel maaDropoffScanViewModel = this.f13857c;
        if (maaDropoffScanViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        dfVar.a(maaDropoffScanViewModel);
        df dfVar2 = this.f13855a;
        if (dfVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        dfVar2.a((androidx.lifecycle.p) this);
        MaaDropoffScanViewModel maaDropoffScanViewModel2 = this.f13857c;
        if (maaDropoffScanViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        Serializable serializableExtra = getIntent().getSerializableExtra("label");
        if (serializableExtra == null) {
            kotlin.jvm.internal.j.a();
        }
        if (serializableExtra == null) {
            throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.agent.model.LabelResponse");
        }
        maaDropoffScanViewModel2.a((LabelResponse) serializableExtra);
        MaaDropoffScanViewModel maaDropoffScanViewModel3 = this.f13857c;
        if (maaDropoffScanViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        Serializable serializableExtra2 = getIntent().getSerializableExtra("task");
        if (serializableExtra2 == null) {
            kotlin.jvm.internal.j.a();
        }
        if (serializableExtra2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.agent.model.MaaTask");
        }
        maaDropoffScanViewModel3.a((MaaTask) serializableExtra2);
        Serializable serializableExtra3 = getIntent().getSerializableExtra("label");
        if (serializableExtra3 == null) {
            kotlin.jvm.internal.j.a();
        }
        if (serializableExtra3 == null) {
            throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.agent.model.MaaGetLabelResponse");
        }
        this.f13856b = UiHelper.f16652a.b(maaRevampDropoffScanActivity, "Mohon Tunggu,", "Sedang Proses Printing");
        d();
        e();
        Thread.sleep(100L);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaRevampDropoffScanActivity.this.onBackPressed();
        }
    }

    public final void d() {
        df dfVar = this.f13855a;
        if (dfVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        dfVar.f11331c.setOnClickListener(new b());
        df dfVar2 = this.f13855a;
        if (dfVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        dfVar2.f11332d.setOnClickListener(new c());
        df dfVar3 = this.f13855a;
        if (dfVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        dfVar3.e.setOnClickListener(new d());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BluetoothAdapter f13858d = MaaRevampDropoffScanActivity.this.getF13858d();
            kotlin.jvm.internal.j.a((Object) f13858d, "bluetoothAdapter");
            if (f13858d.isEnabled()) {
                if (MaaRevampDropoffScanActivity.this.f()) {
                    MaaRevampDropoffScanActivity maaRevampDropoffScanActivity = MaaRevampDropoffScanActivity.this;
                    String string = CommonLib.f16471b.a().getString(b.l.ay);
                    kotlin.jvm.internal.j.a((Object) string, "CommonLib.mContext.getSt…ing.maa_label_cetak_lagi)");
                    String string2 = CommonLib.f16471b.a().getString(b.l.az);
                    kotlin.jvm.internal.j.a((Object) string2, "CommonLib.mContext.getSt…maa_label_cetak_sekarang)");
                    id.anteraja.maa.common.utils.m.a((Activity) maaRevampDropoffScanActivity, true, string, string2, (CustomReprintDialogListener) MaaRevampDropoffScanActivity.this.k);
                    return;
                }
                return;
            }
            MaaRevampDropoffScanActivity.this.startActivityForResult(new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"), 1010);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            String strA = MaaRevampDropoffScanActivity.c(MaaRevampDropoffScanActivity.this).f().a();
            if (!(strA == null || strA.length() == 0)) {
                MaaDropoffScanViewModel maaDropoffScanViewModelC = MaaRevampDropoffScanActivity.c(MaaRevampDropoffScanActivity.this);
                String strA2 = MaaRevampDropoffScanActivity.c(MaaRevampDropoffScanActivity.this).f().a();
                if (strA2 == null) {
                    strA2 = BuildConfig.FLAVOR;
                }
                maaDropoffScanViewModelC.c(strA2);
                return;
            }
            MaaRevampDropoffScanActivity.c(MaaRevampDropoffScanActivity.this).g().b("Nomor harus diisi");
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements androidx.lifecycle.x<Boolean> {
        e() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                MaaRevampDropoffScanActivity.this.setResult(-1);
                MaaRevampDropoffScanActivity.this.finish();
            }
        }
    }

    public final void e() {
        MaaDropoffScanViewModel maaDropoffScanViewModel = this.f13857c;
        if (maaDropoffScanViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        MaaRevampDropoffScanActivity maaRevampDropoffScanActivity = this;
        maaDropoffScanViewModel.b().a(maaRevampDropoffScanActivity, new e());
        MaaDropoffScanViewModel maaDropoffScanViewModel2 = this.f13857c;
        if (maaDropoffScanViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaDropoffScanViewModel2.c().a(maaRevampDropoffScanActivity, new f());
        MaaDropoffScanViewModel maaDropoffScanViewModel3 = this.f13857c;
        if (maaDropoffScanViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaDropoffScanViewModel3.e().a(maaRevampDropoffScanActivity, new g());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements androidx.lifecycle.x<String> {
        f() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            MaaRevampDropoffScanActivity.this.c().dismiss();
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            MaaRevampDropoffScanActivity maaRevampDropoffScanActivity = MaaRevampDropoffScanActivity.this;
            Integer numValueOf = Integer.valueOf(b.e.J);
            String string = MaaRevampDropoffScanActivity.this.getString(b.l.B);
            kotlin.jvm.internal.j.a((Object) string, "getString(R.string.maa_btn_rescan)");
            id.anteraja.maa.common.utils.m.b(maaRevampDropoffScanActivity, false, (32 & 4) != 0 ? (Integer) null : numValueOf, str2, (32 & 16) != 0 ? "Yes" : string, (32 & 32) != 0 ? "No" : null, (32 & 64) != 0, MaaRevampDropoffScanActivity.this.i);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "error", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements androidx.lifecycle.x<String> {
        g() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            UiHelper uiHelper = UiHelper.f16652a;
            View viewD = MaaRevampDropoffScanActivity.this.a().d();
            kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
            uiHelper.a(viewD, str);
            MaaRevampDropoffScanActivity.this.i();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaRevampDropoffScanActivity$listener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class j implements CustomDialogListener {
        j() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            Button button2 = Button.YES;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaRevampDropoffScanActivity$dialogListener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class h implements CustomDialogListener {
        h() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (button == Button.YES) {
                MaaRevampDropoffScanActivity.g(MaaRevampDropoffScanActivity.this).a();
                MaaRevampDropoffScanActivity.this.i();
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¨\u0006\u0007"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaRevampDropoffScanActivity$dialogReprintListener$1", "Lid/anteraja/maa/common/utils/CustomReprintDialogListener;", "onButtonReprintClicked", BuildConfig.FLAVOR, "isAwbChecked", BuildConfig.FLAVOR, "isResihecked", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class i implements CustomReprintDialogListener {
        i() {
        }

        @Override // id.anteraja.maa.common.utils.CustomReprintDialogListener
        public void a(boolean z, boolean z2) throws UnsupportedEncodingException {
            MaaRevampDropoffScanActivity.c(MaaRevampDropoffScanActivity.this).a(z, z2);
            if (MaaRevampDropoffScanActivity.this.c().isShowing()) {
                return;
            }
            MaaRevampDropoffScanActivity.this.c().show();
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

    private final boolean h() {
        return androidx.core.content.a.b(getBaseContext(), "android.permission.CAMERA") == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        MaaRevampDropoffScanActivity maaRevampDropoffScanActivity = this;
        com.google.a.a.a.a<androidx.camera.lifecycle.b> aVarA = androidx.camera.lifecycle.b.a(maaRevampDropoffScanActivity);
        kotlin.jvm.internal.j.a((Object) aVarA, "ProcessCameraProvider.getInstance(this)");
        aVarA.a(new n(aVarA), androidx.core.content.a.d(maaRevampDropoffScanActivity));
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "run"}, k = 3, mv = {1, 1, 15})
    static final class n implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.a.a.a.a f13885b;

        n(com.google.a.a.a.a aVar) {
            this.f13885b = aVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            try {
                androidx.camera.lifecycle.b bVar = (androidx.camera.lifecycle.b) this.f13885b.get();
                MaaRevampDropoffScanActivity maaRevampDropoffScanActivity = MaaRevampDropoffScanActivity.this;
                kotlin.jvm.internal.j.a((Object) bVar, "cameraProvider");
                maaRevampDropoffScanActivity.a(bVar);
            } catch (RuntimeException unused) {
                UiHelper uiHelper = UiHelper.f16652a;
                View viewD = MaaRevampDropoffScanActivity.this.a().d();
                kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
                uiHelper.a(viewD, "Scanner tidak didukung, mohon input manual");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(androidx.camera.lifecycle.b bVar) {
        this.g = bVar;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        df dfVar = this.f13855a;
        if (dfVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        PreviewView previewView = dfVar.k;
        kotlin.jvm.internal.j.a((Object) previewView, "binding.previewView");
        previewView.getDisplay().getRealMetrics(displayMetrics);
        int iA = id.anteraja.maa.common.utils.b.a.a(displayMetrics);
        am.a aVar = new am.a();
        df dfVar2 = this.f13855a;
        if (dfVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        PreviewView previewView2 = dfVar2.k;
        kotlin.jvm.internal.j.a((Object) previewView2, "binding.previewView");
        Display display = previewView2.getDisplay();
        kotlin.jvm.internal.j.a((Object) display, "binding.previewView.display");
        androidx.camera.a.am amVarC = aVar.d(display.getRotation()).a(iA).c();
        df dfVar3 = this.f13855a;
        if (dfVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        PreviewView previewView3 = dfVar3.k;
        kotlin.jvm.internal.j.a((Object) previewView3, "binding.previewView");
        amVarC.a(previewView3.getSurfaceProvider());
        kotlin.jvm.internal.j.a((Object) amVarC, "Preview.Builder()\n      …ceProvider)\n            }");
        com.google.mlkit.vision.barcode.b bVarA = com.google.mlkit.vision.barcode.d.a();
        kotlin.jvm.internal.j.a((Object) bVarA, "BarcodeScanning.getClient()");
        v.c cVar = new v.c();
        df dfVar4 = this.f13855a;
        if (dfVar4 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        PreviewView previewView4 = dfVar4.k;
        kotlin.jvm.internal.j.a((Object) previewView4, "binding.previewView");
        Display display2 = previewView4.getDisplay();
        kotlin.jvm.internal.j.a((Object) display2, "binding.previewView.display");
        androidx.camera.a.v vVarC = cVar.d(display2.getRotation()).a(iA).c();
        vVarC.a(this.h, new a(bVarA));
        kotlin.jvm.internal.j.a((Object) vVarC, "ImageAnalysis.Builder()\n…         })\n            }");
        androidx.camera.a.aw awVarA = new aw.a().a(amVarC).a(vVarC).a();
        kotlin.jvm.internal.j.a((Object) awVarA, "UseCaseGroup.Builder().a…UseCase\n        ).build()");
        try {
            androidx.camera.lifecycle.b bVar2 = this.g;
            if (bVar2 == null) {
                kotlin.jvm.internal.j.b("cameraProvider");
            }
            bVar2.a();
            androidx.camera.lifecycle.b bVar3 = this.g;
            if (bVar3 == null) {
                kotlin.jvm.internal.j.b("cameraProvider");
            }
            androidx.camera.a.g gVarA = bVar3.a(this, new m.a().a(1).a(), awVarA);
            kotlin.jvm.internal.j.a((Object) gVarA, "cameraProvider.bindToLif…seCaseGroup\n            )");
            this.e = gVarA;
        } catch (Exception unused) {
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "imageProxy", "Landroidx/camera/core/ImageProxy;", "analyze", "id/anteraja/maa/agent/view/ui/MaaRevampDropoffScanActivity$bindPreview$analysisUseCase$1$1"}, k = 3, mv = {1, 1, 15})
    static final class a implements v.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.mlkit.vision.barcode.b f13860b;

        a(com.google.mlkit.vision.barcode.b bVar) {
            this.f13860b = bVar;
        }

        @Override // androidx.camera.a.v.a
        public final void analyze(androidx.camera.a.ac acVar) {
            kotlin.jvm.internal.j.c(acVar, "imageProxy");
            MaaRevampDropoffScanActivity.this.a(this.f13860b, acVar);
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
            bVar.a(aVarA).a(new k(acVar, bVar)).a(new l(imageG, this, acVar, bVar)).a(new m(imageG, this, acVar, bVar));
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00060\u0003H\n¢\u0006\u0002\b\u0007¨\u0006\b"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "barcodeList", BuildConfig.FLAVOR, "Lcom/google/mlkit/vision/barcode/Barcode;", "kotlin.jvm.PlatformType", BuildConfig.FLAVOR, "onSuccess", "id/anteraja/maa/agent/view/ui/MaaRevampDropoffScanActivity$processImageProxy$1$1"}, k = 3, mv = {1, 1, 15})
    static final class k<TResult> implements com.google.android.gms.j.h<List<com.google.mlkit.vision.barcode.a>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.camera.a.ac f13870b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.google.mlkit.vision.barcode.b f13871c;

        k(androidx.camera.a.ac acVar, com.google.mlkit.vision.barcode.b bVar) {
            this.f13870b = acVar;
            this.f13871c = bVar;
        }

        @Override // com.google.android.gms.j.h
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onSuccess(List<com.google.mlkit.vision.barcode.a> list) {
            List<com.google.mlkit.vision.barcode.a> list2 = list;
            boolean z = true;
            if (list2 == null || list2.isEmpty()) {
                return;
            }
            com.google.mlkit.vision.barcode.a aVar = list.get(0);
            kotlin.jvm.internal.j.a((Object) aVar, "barcodeList[0]");
            String strA = aVar.a();
            if (strA == null || strA.length() == 0) {
                return;
            }
            try {
                com.google.mlkit.vision.barcode.a aVar2 = list.get(0);
                kotlin.jvm.internal.j.a((Object) aVar2, "barcodeList[0]");
                int iB = aVar2.b();
                com.google.mlkit.vision.barcode.a aVar3 = list.get(0);
                kotlin.jvm.internal.j.a((Object) aVar3, "barcodeList[0]");
                String strA2 = aVar3.a();
                kotlin.jvm.internal.j.a((Object) strA2, "barcodeList[0].rawValue");
                if (strA2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
                }
                String string = kotlin.text.n.b((CharSequence) strA2).toString();
                if (iB != 1 && iB != 2) {
                    if (iB == 256) {
                        try {
                            String k5 = ((DataQrCode) new com.google.gson.f().a((String) kotlin.text.n.a((CharSequence) string, new char[]{'='}, false, 0, 6, (Object) null).get(1), DataQrCode.class)).getK5();
                            if (k5 == null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
                            }
                            string = kotlin.text.n.b((CharSequence) k5).toString();
                        } catch (Exception unused) {
                            MaaRevampDropoffScanActivity.this.g();
                            string = BuildConfig.FLAVOR;
                        }
                    }
                    string = BuildConfig.FLAVOR;
                } else if (string == null) {
                    string = BuildConfig.FLAVOR;
                }
                MaaRevampDropoffScanActivity.g(MaaRevampDropoffScanActivity.this).a();
                if (string.length() <= 0) {
                    z = false;
                }
                if (z) {
                    MaaRevampDropoffScanActivity.c(MaaRevampDropoffScanActivity.this).a(string);
                    kotlinx.coroutines.f.a(kotlinx.coroutines.aj.a(Dispatchers.b()), null, null, new AnonymousClass1(null), 3, null);
                }
            } catch (Exception e) {
                e.printStackTrace();
                MaaRevampDropoffScanActivity.c(MaaRevampDropoffScanActivity.this).c();
            }
        }

        /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.MaaRevampDropoffScanActivity$k$1, reason: invalid class name */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "id/anteraja/maa/agent/view/ui/MaaRevampDropoffScanActivity$processImageProxy$1$1$2"}, k = 3, mv = {1, 1, 15})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super kotlin.v>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f13872a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f13873b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private CoroutineScope f13875d;

            AnonymousClass1(Continuation continuation) {
                super(2, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object a(CoroutineScope coroutineScope, Continuation<? super kotlin.v> continuation) {
                return ((AnonymousClass1) a((Object) coroutineScope, (Continuation<?>) continuation)).a(kotlin.v.f17480a);
            }

            @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
            public final Continuation<kotlin.v> a(Object obj, Continuation<?> continuation) {
                kotlin.jvm.internal.j.c(continuation, "completion");
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
                anonymousClass1.f13875d = (CoroutineScope) obj;
                return anonymousClass1;
            }

            @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
            public final Object a(Object obj) {
                Object objA = kotlin.coroutines.intrinsics.b.a();
                int i = this.f13873b;
                if (i == 0) {
                    kotlin.p.a(obj);
                    this.f13872a = this.f13875d;
                    this.f13873b = 1;
                    if (kotlinx.coroutines.at.a(1000L, this) == objA) {
                        return objA;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.p.a(obj);
                }
                MaaRevampDropoffScanActivity.this.i();
                return kotlin.v.f17480a;
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/lang/Exception;", "onFailure", "id/anteraja/maa/agent/view/ui/MaaRevampDropoffScanActivity$processImageProxy$1$2"}, k = 3, mv = {1, 1, 15})
    static final class l implements com.google.android.gms.j.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Image f13876a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MaaRevampDropoffScanActivity f13877b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.camera.a.ac f13878c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ com.google.mlkit.vision.barcode.b f13879d;

        l(Image image, MaaRevampDropoffScanActivity maaRevampDropoffScanActivity, androidx.camera.a.ac acVar, com.google.mlkit.vision.barcode.b bVar) {
            this.f13876a = image;
            this.f13877b = maaRevampDropoffScanActivity;
            this.f13878c = acVar;
            this.f13879d = bVar;
        }

        @Override // com.google.android.gms.j.g
        public final void onFailure(Exception exc) {
            kotlin.jvm.internal.j.c(exc, "it");
            this.f13876a.close();
            this.f13878c.close();
            d.a.a.a("ERRORTAG").c("processImageProxy: " + exc, new Object[0]);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0000\u001a\u00020\u000120\u0010\u0002\u001a,\u0012(\u0012&\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005 \u0006*\u0012\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u00070\u00040\u0003H\n¢\u0006\u0002\b\b¨\u0006\t"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lcom/google/android/gms/tasks/Task;", BuildConfig.FLAVOR, "Lcom/google/mlkit/vision/barcode/Barcode;", "kotlin.jvm.PlatformType", BuildConfig.FLAVOR, "onComplete", "id/anteraja/maa/agent/view/ui/MaaRevampDropoffScanActivity$processImageProxy$1$3"}, k = 3, mv = {1, 1, 15})
    static final class m<TResult> implements com.google.android.gms.j.f<List<com.google.mlkit.vision.barcode.a>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Image f13880a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MaaRevampDropoffScanActivity f13881b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.camera.a.ac f13882c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ com.google.mlkit.vision.barcode.b f13883d;

        m(Image image, MaaRevampDropoffScanActivity maaRevampDropoffScanActivity, androidx.camera.a.ac acVar, com.google.mlkit.vision.barcode.b bVar) {
            this.f13880a = image;
            this.f13881b = maaRevampDropoffScanActivity;
            this.f13882c = acVar;
            this.f13883d = bVar;
        }

        @Override // com.google.android.gms.j.f
        public final void onComplete(com.google.android.gms.j.l<List<com.google.mlkit.vision.barcode.a>> lVar) {
            kotlin.jvm.internal.j.c(lVar, "it");
            this.f13880a.close();
            this.f13882c.close();
        }
    }

    @Override // androidx.fragment.app.f, android.app.Activity
    protected void onResume() {
        super.onResume();
        MaaDropoffScanViewModel maaDropoffScanViewModel = this.f13857c;
        if (maaDropoffScanViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaDropoffScanViewModel.a((OnPrintingListener) this);
        if (h()) {
            i();
        } else {
            androidx.core.app.a.a(this, new String[]{"android.permission.CAMERA"}, 1011);
        }
    }

    @Override // androidx.fragment.app.f, android.app.Activity
    protected void onPause() {
        super.onPause();
        MaaDropoffScanViewModel maaDropoffScanViewModel = this.f13857c;
        if (maaDropoffScanViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaDropoffScanViewModel.h();
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.h.shutdown();
    }
}
