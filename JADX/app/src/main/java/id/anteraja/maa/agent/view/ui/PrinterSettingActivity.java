package id.anteraja.maa.agent.view.ui;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.Toast;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ah;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.ey;
import id.anteraja.maa.agent.view.adapter.DiscoveredBtAdapter;
import id.anteraja.maa.agent.view.adapter.PairedBtAdapter;
import id.anteraja.maa.agent.viewmodel.MaaPrinterSettingViewModel;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.utils.Button;
import id.anteraja.maa.common.utils.CustomDialogListener;
import id.anteraja.maa.common.utils.WrapContentLinearLayoutManager;
import id.anteraja.maa.common.utils.ui.FontTextView;
import id.anteraja.printer.BluetoothPrinterActivity;
import id.anteraja.printer.MaaBluetoothService;
import id.anteraja.printer.MaaPrinterDevice;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0085\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0003\n\u000f\u001c\u0018\u0000 =2\u00020\u0001:\u0001=B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010#\u001a\u00020$H\u0002J\b\u0010%\u001a\u00020$H\u0002J\u0006\u0010&\u001a\u00020$J\b\u0010'\u001a\u00020$H\u0002J\b\u0010(\u001a\u00020$H\u0002J\"\u0010)\u001a\u00020$2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020+2\b\u0010-\u001a\u0004\u0018\u00010.H\u0014J\u0012\u0010/\u001a\u00020$2\b\u00100\u001a\u0004\u0018\u000101H\u0014J\b\u00102\u001a\u00020$H\u0014J\u0006\u00103\u001a\u00020$J\u0010\u00104\u001a\u0002052\u0006\u00106\u001a\u000205H\u0002J\"\u00107\u001a\u00020$*\u0002082\b\b\u0002\u00109\u001a\u00020:2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020$0<R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00128TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00168TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001dR\u001b\u0010\u001e\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\b\u001a\u0004\b \u0010!¨\u0006>"}, d2 = {"Lid/anteraja/maa/agent/view/ui/PrinterSettingActivity;", "Lid/anteraja/printer/BluetoothPrinterActivity;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityPrinterSettingBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityPrinterSettingBinding;", "binding$delegate", "Lkotlin/Lazy;", "customDialogListener", "id/anteraja/maa/agent/view/ui/PrinterSettingActivity$customDialogListener$1", "Lid/anteraja/maa/agent/view/ui/PrinterSettingActivity$customDialogListener$1;", "discoveredBtAdapter", "Lid/anteraja/maa/agent/view/adapter/DiscoveredBtAdapter;", "discoveredBtListener", "id/anteraja/maa/agent/view/ui/PrinterSettingActivity$discoveredBtListener$1", "Lid/anteraja/maa/agent/view/ui/PrinterSettingActivity$discoveredBtListener$1;", "onDiscoveryBluetoothListener", "Lid/anteraja/printer/MaaBluetoothService$OnDiscoveryBluetoothListener;", "getOnDiscoveryBluetoothListener", "()Lid/anteraja/printer/MaaBluetoothService$OnDiscoveryBluetoothListener;", "onPairDeviceListener", "Lid/anteraja/printer/MaaBluetoothService$OnPairDeviceListener;", "getOnPairDeviceListener", "()Lid/anteraja/printer/MaaBluetoothService$OnPairDeviceListener;", "pairedBtAdapter", "Lid/anteraja/maa/agent/view/adapter/PairedBtAdapter;", "pairedBtListener", "id/anteraja/maa/agent/view/ui/PrinterSettingActivity$pairedBtListener$1", "Lid/anteraja/maa/agent/view/ui/PrinterSettingActivity$pairedBtListener$1;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaPrinterSettingViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/MaaPrinterSettingViewModel;", "viewModel$delegate", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "callDiscovery", "createBondDialog", "initView", "onActivityResult", "requestCode", BuildConfig.FLAVOR, "resultCode", "data", "Landroid/content/Intent;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "pinDefaultPrinter", "reInitBluetooth", BuildConfig.FLAVOR, "bluetoothEnabled", "blockingClickListener", "Landroid/view/View;", "debounceTime", BuildConfig.FLAVOR, "action", "Lkotlin/Function0;", "Companion", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class PrinterSettingActivity extends BluetoothPrinterActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f14099a = {kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(PrinterSettingActivity.class), "binding", "getBinding()Lid/anteraja/maa/agent/databinding/ActivityPrinterSettingBinding;")), kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(PrinterSettingActivity.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/MaaPrinterSettingViewModel;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f14100b = new c(null);
    private static MaaPrinterDevice k;
    private PairedBtAdapter f;
    private DiscoveredBtAdapter g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f14101c = kotlin.i.a(new n());
    private final Lazy e = new ViewModelLazy(kotlin.jvm.internal.t.b(MaaPrinterSettingViewModel.class), new b(this), new a(this));
    private final t h = new t();
    private final q i = new q();
    private final p j = new p();

    /* JADX INFO: Access modifiers changed from: private */
    public final ey k() {
        Lazy lazy = this.f14101c;
        KProperty kProperty = f14099a[0];
        return (ey) lazy.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MaaPrinterSettingViewModel l() {
        Lazy lazy = this.e;
        KProperty kProperty = f14099a[1];
        return (MaaPrinterSettingViewModel) lazy.b();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "invoke"}, k = 3, mv = {1, 1, 15})
    static final class e extends Lambda implements Function0<kotlin.v> {
        e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* synthetic */ kotlin.v a() {
            b();
            return kotlin.v.f17480a;
        }

        public final void b() {
            Boolean boolA = PrinterSettingActivity.this.l().g().a();
            if (boolA == null) {
                kotlin.jvm.internal.j.a();
            }
            kotlin.jvm.internal.j.a((Object) boolA, "viewModel.isProgressRunning.value!!");
            if (boolA.booleanValue()) {
                return;
            }
            PrinterSettingActivity.this.l().l().b(Boolean.valueOf(PrinterSettingActivity.this.g()));
            if (PrinterSettingActivity.this.g()) {
                RecyclerView recyclerView = PrinterSettingActivity.this.k().h;
                kotlin.jvm.internal.j.a((Object) recyclerView, "binding.rvDiscoveredDevices");
                recyclerView.setVisibility(4);
                FontTextView fontTextView = PrinterSettingActivity.this.k().n;
                kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvDiscovery");
                fontTextView.setVisibility(8);
                ProgressBar progressBar = PrinterSettingActivity.this.k().g;
                kotlin.jvm.internal.j.a((Object) progressBar, "binding.loadingBar");
                progressBar.setVisibility(0);
                FontTextView fontTextView2 = PrinterSettingActivity.this.k().o;
                kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.tvNoDeviceFound");
                fontTextView2.setText("Mencari...");
                PrinterSettingActivity.this.l().m().b(true);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/agent/databinding/ActivityPrinterSettingBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class n extends Lambda implements Function0<ey> {
        n() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ey a() {
            return ey.a(PrinterSettingActivity.this.getLayoutInflater());
        }
    }

    public PrinterSettingActivity() {
    }

    public static final /* synthetic */ DiscoveredBtAdapter e(PrinterSettingActivity printerSettingActivity) {
        DiscoveredBtAdapter discoveredBtAdapter = printerSettingActivity.g;
        if (discoveredBtAdapter == null) {
            kotlin.jvm.internal.j.b("discoveredBtAdapter");
        }
        return discoveredBtAdapter;
    }

    public static final /* synthetic */ PairedBtAdapter g(PrinterSettingActivity printerSettingActivity) {
        PairedBtAdapter pairedBtAdapter = printerSettingActivity.f;
        if (pairedBtAdapter == null) {
            kotlin.jvm.internal.j.b("pairedBtAdapter");
        }
        return pairedBtAdapter;
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/ui/PrinterSettingActivity$Companion;", BuildConfig.FLAVOR, "()V", "selectedDevice", "Lid/anteraja/printer/MaaPrinterDevice;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class c {
        private c() {
        }

        public /* synthetic */ c(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"id/anteraja/maa/agent/view/ui/PrinterSettingActivity$onDiscoveryBluetoothListener$1", "Lid/anteraja/printer/MaaBluetoothService$OnDiscoveryBluetoothListener;", "onActionDiscoveryFinished", BuildConfig.FLAVOR, "onActionFound", "device", "Landroid/bluetooth/BluetoothDevice;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class r implements MaaBluetoothService.a {
        r() {
        }

        @Override // id.anteraja.printer.MaaBluetoothService.a
        public void a(BluetoothDevice bluetoothDevice) {
            kotlin.jvm.internal.j.c(bluetoothDevice, "device");
            if (bluetoothDevice.getBondState() != 12) {
                String address = bluetoothDevice.getAddress();
                MaaPrinterDevice maaPrinterDeviceA = PrinterSettingActivity.this.l().c().a();
                if (kotlin.jvm.internal.j.a((Object) address, (Object) (maaPrinterDeviceA != null ? maaPrinterDeviceA.getAddress() : null))) {
                    id.anteraja.printer.b.a.a(BuildConfig.FLAVOR, BuildConfig.FLAVOR);
                    PrinterSettingActivity.this.l().n();
                }
                d.a.a.a(">>>Device Added:").a("deviceName: " + bluetoothDevice.getName() + " deviceAddr: " + bluetoothDevice.getAddress(), new Object[0]);
                RecyclerView recyclerView = PrinterSettingActivity.this.k().h;
                kotlin.jvm.internal.j.a((Object) recyclerView, "binding.rvDiscoveredDevices");
                recyclerView.setVisibility(0);
                androidx.lifecycle.w<MaaPrinterDevice> wVarF = PrinterSettingActivity.this.l().f();
                String name = bluetoothDevice.getName();
                kotlin.jvm.internal.j.a((Object) name, "device.name");
                String address2 = bluetoothDevice.getAddress();
                kotlin.jvm.internal.j.a((Object) address2, "device.address");
                wVarF.b(new MaaPrinterDevice(name, address2));
            }
        }

        @Override // id.anteraja.printer.MaaBluetoothService.a
        public void a() {
            RecyclerView recyclerView = PrinterSettingActivity.this.k().h;
            kotlin.jvm.internal.j.a((Object) recyclerView, "binding.rvDiscoveredDevices");
            recyclerView.setVisibility(0);
            FontTextView fontTextView = PrinterSettingActivity.this.k().n;
            kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvDiscovery");
            fontTextView.setVisibility(0);
            ProgressBar progressBar = PrinterSettingActivity.this.k().g;
            kotlin.jvm.internal.j.a((Object) progressBar, "binding.loadingBar");
            progressBar.setVisibility(8);
            FontTextView fontTextView2 = PrinterSettingActivity.this.k().o;
            kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.tvNoDeviceFound");
            fontTextView2.setText("Tidak ada printer yang terdeteksi");
        }
    }

    @Override // id.anteraja.printer.BluetoothPrinterActivity
    protected MaaBluetoothService.a c() {
        return new r();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/activity/ActivityViewModelLazyKt$viewModels$factoryPromise$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<ah.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.activity.b f14102a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.activity.b bVar) {
            super(0);
            this.f14102a = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ah.b a() {
            ah.b defaultViewModelProviderFactory = this.f14102a.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.j.a((Object) defaultViewModelProviderFactory, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/activity/ActivityViewModelLazyKt$viewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<androidx.lifecycle.ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.activity.b f14103a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(androidx.activity.b bVar) {
            super(0);
            this.f14103a = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final androidx.lifecycle.ai a() {
            androidx.lifecycle.ai viewModelStore = this.f14103a.getViewModelStore();
            kotlin.jvm.internal.j.a((Object) viewModelStore, "viewModelStore");
            return viewModelStore;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"id/anteraja/maa/agent/view/ui/PrinterSettingActivity$onPairDeviceListener$1", "Lid/anteraja/printer/MaaBluetoothService$OnPairDeviceListener;", "onActionPairingSuccess", BuildConfig.FLAVOR, "status", BuildConfig.FLAVOR, "device", "Landroid/bluetooth/BluetoothDevice;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class s implements MaaBluetoothService.b {
        s() {
        }

        @Override // id.anteraja.printer.MaaBluetoothService.b
        public void a(boolean z, BluetoothDevice bluetoothDevice) {
            kotlin.jvm.internal.j.c(bluetoothDevice, "device");
            if (z) {
                PrinterSettingActivity.this.l().h().b(bluetoothDevice.getAddress());
                String name = bluetoothDevice.getName();
                kotlin.jvm.internal.j.a((Object) name, "device.name");
                String address = bluetoothDevice.getAddress();
                kotlin.jvm.internal.j.a((Object) address, "device.address");
                id.anteraja.printer.b.a.b(name, address);
                PrinterSettingActivity.this.l().k().b(CommonLib.f16471b.a().getString(b.l.bJ));
                PrinterSettingActivity.this.l().n();
                PrinterSettingActivity printerSettingActivity = PrinterSettingActivity.this;
                printerSettingActivity.a(printerSettingActivity.g());
            } else {
                PrinterSettingActivity.this.l().k().b(CommonLib.f16471b.a().getString(b.l.bI));
            }
            PrinterSettingActivity.this.l().g().b(false);
        }
    }

    @Override // id.anteraja.printer.BluetoothPrinterActivity
    protected MaaBluetoothService.b d() {
        return new s();
    }

    @Override // id.anteraja.printer.BluetoothPrinterActivity, androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ey eyVarK = k();
        kotlin.jvm.internal.j.a((Object) eyVarK, "binding");
        setContentView(eyVarK.d());
        m();
        n();
        o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean a(boolean z) {
        if (z) {
            l().b().b(new ArrayList<>());
            androidx.lifecycle.w<ArrayList<MaaPrinterDevice>> wVarB = l().b();
            MaaPrinterDevice maaPrinterDeviceA = l().c().a();
            if (maaPrinterDeviceA == null) {
                kotlin.jvm.internal.j.a();
            }
            kotlin.jvm.internal.j.a((Object) maaPrinterDeviceA, "viewModel.mDefaultPrinter.value!!");
            wVarB.b(e(maaPrinterDeviceA));
        }
        return l().a(z);
    }

    private final void m() {
        f();
        this.f = new PairedBtAdapter(this.h);
        RecyclerView recyclerView = k().i;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        Context context = recyclerView.getContext();
        RecyclerView.i layoutManager = recyclerView.getLayoutManager();
        if (layoutManager != null) {
            recyclerView.a(new androidx.recyclerview.widget.d(context, ((LinearLayoutManager) layoutManager).h()));
            PairedBtAdapter pairedBtAdapter = this.f;
            if (pairedBtAdapter == null) {
                kotlin.jvm.internal.j.b("pairedBtAdapter");
            }
            recyclerView.setAdapter(pairedBtAdapter);
            this.g = new DiscoveredBtAdapter(this.i);
            RecyclerView recyclerView2 = k().h;
            Context context2 = recyclerView2.getContext();
            kotlin.jvm.internal.j.a((Object) context2, "context");
            recyclerView2.setLayoutManager(new WrapContentLinearLayoutManager(context2));
            Context context3 = recyclerView2.getContext();
            RecyclerView.i layoutManager2 = recyclerView2.getLayoutManager();
            if (layoutManager2 != null) {
                recyclerView2.a(new androidx.recyclerview.widget.d(context3, ((LinearLayoutManager) layoutManager2).h()));
                DiscoveredBtAdapter discoveredBtAdapter = this.g;
                if (discoveredBtAdapter == null) {
                    kotlin.jvm.internal.j.b("discoveredBtAdapter");
                }
                recyclerView2.setAdapter(discoveredBtAdapter);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        }
        throw new TypeCastException("null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PrinterSettingActivity.this.onBackPressed();
        }
    }

    private final void n() {
        k().f11397c.setOnClickListener(new d());
        FontTextView fontTextView = k().n;
        kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvDiscovery");
        a(this, fontTextView, 0L, new e(), 1, null);
        k().f.setOnClickListener(new f());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Boolean boolA = PrinterSettingActivity.this.l().g().a();
            if (boolA == null) {
                kotlin.jvm.internal.j.a();
            }
            kotlin.jvm.internal.j.a((Object) boolA, "viewModel.isProgressRunning.value!!");
            if (boolA.booleanValue()) {
                return;
            }
            PrinterSettingActivity.this.i();
            PrinterSettingActivity.this.startActivity(id.anteraja.maa.common.utils.w.b(PrinterSettingActivity.this, PrinterScanActivity.class));
        }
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
            PrinterSettingActivity.this.startActivityForResult(new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"), 1010);
        }
    }

    private final void o() {
        PrinterSettingActivity printerSettingActivity = this;
        l().l().a(printerSettingActivity, new g());
        l().f().a(printerSettingActivity, new h());
        l().m().a(printerSettingActivity, new i());
        l().h().a(printerSettingActivity, new j());
        l().k().a(printerSettingActivity, new k());
        l().b().a(printerSettingActivity, new l());
        l().c().a(printerSettingActivity, new m());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/printer/MaaPrinterDevice;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class h<T> implements androidx.lifecycle.x<MaaPrinterDevice> {
        h() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(MaaPrinterDevice maaPrinterDevice) {
            if (maaPrinterDevice.getAddress().length() > 0) {
                DiscoveredBtAdapter discoveredBtAdapterE = PrinterSettingActivity.e(PrinterSettingActivity.this);
                kotlin.jvm.internal.j.a((Object) maaPrinterDevice, "it");
                discoveredBtAdapterE.a(maaPrinterDevice);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class i<T> implements androidx.lifecycle.x<Boolean> {
        i() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                PrinterSettingActivity.e(PrinterSettingActivity.this).a();
                PrinterSettingActivity.this.j();
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class j<T> implements androidx.lifecycle.x<String> {
        j() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            kotlin.jvm.internal.j.a((Object) str, "it");
            if (str.length() > 0) {
                PrinterSettingActivity.e(PrinterSettingActivity.this).a(str);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class k<T> implements androidx.lifecycle.x<String> {
        k() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            Toast.makeText(PrinterSettingActivity.this, str2, 1).show();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u000120\u0010\u0002\u001a,\u0012\u0004\u0012\u00020\u0004 \u0006*\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00050\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/util/ArrayList;", "Lid/anteraja/printer/MaaPrinterDevice;", "Lkotlin/collections/ArrayList;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class l<T> implements androidx.lifecycle.x<ArrayList<MaaPrinterDevice>> {
        l() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(ArrayList<MaaPrinterDevice> arrayList) {
            PairedBtAdapter pairedBtAdapterG = PrinterSettingActivity.g(PrinterSettingActivity.this);
            kotlin.jvm.internal.j.a((Object) arrayList, "it");
            pairedBtAdapterG.a(arrayList);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/printer/MaaPrinterDevice;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class m<T> implements androidx.lifecycle.x<MaaPrinterDevice> {
        m() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(MaaPrinterDevice maaPrinterDevice) {
            ArrayList<MaaPrinterDevice> arrayListA = PrinterSettingActivity.this.l().b().a();
            if (arrayListA == null || arrayListA.isEmpty()) {
                return;
            }
            PrinterSettingActivity.g(PrinterSettingActivity.this).a(maaPrinterDevice.getAddress());
            PrinterSettingActivity.this.l().o();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/PrinterSettingActivity$pairedBtListener$1", "Lid/anteraja/maa/agent/view/adapter/PairedBtAdapter$PairedBtListener;", "onClickedListener", BuildConfig.FLAVOR, "device", "Lid/anteraja/printer/MaaPrinterDevice;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class t implements PairedBtAdapter.b {
        t() {
        }

        @Override // id.anteraja.maa.agent.view.adapter.PairedBtAdapter.b
        public void a(MaaPrinterDevice maaPrinterDevice) {
            kotlin.jvm.internal.j.c(maaPrinterDevice, "device");
            Boolean boolA = PrinterSettingActivity.this.l().g().a();
            if (boolA == null) {
                kotlin.jvm.internal.j.a();
            }
            kotlin.jvm.internal.j.a((Object) boolA, "viewModel.isProgressRunning.value!!");
            if (boolA.booleanValue()) {
                return;
            }
            String address = maaPrinterDevice.getAddress();
            if (!kotlin.jvm.internal.j.a((Object) address, (Object) (PrinterSettingActivity.this.l().c().a() != null ? r1.getAddress() : null))) {
                PrinterSettingActivity.this.a(maaPrinterDevice, new a());
                return;
            }
            String address2 = maaPrinterDevice.getAddress();
            MaaPrinterDevice maaPrinterDeviceA = PrinterSettingActivity.this.l().c().a();
            if (kotlin.jvm.internal.j.a((Object) address2, (Object) (maaPrinterDeviceA != null ? maaPrinterDeviceA.getAddress() : null))) {
                PrinterSettingActivity.this.a(new MaaPrinterDevice(null, null, 3, null), new b());
            }
        }

        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/PrinterSettingActivity$pairedBtListener$1$onClickedListener$1", "Lid/anteraja/printer/BluetoothPrinterActivity$OnSelectFromPairedListener;", "onSelectedFromPaired", BuildConfig.FLAVOR, "device", "Lid/anteraja/printer/MaaPrinterDevice;", "agent_release"}, k = 1, mv = {1, 1, 15})
        public static final class a implements BluetoothPrinterActivity.b {
            a() {
            }

            @Override // id.anteraja.printer.BluetoothPrinterActivity.b
            public void a(MaaPrinterDevice maaPrinterDevice) {
                kotlin.jvm.internal.j.c(maaPrinterDevice, "device");
                PrinterSettingActivity.this.l().n();
                PrinterSettingActivity.this.l().a(PrinterSettingActivity.this.g());
            }
        }

        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/PrinterSettingActivity$pairedBtListener$1$onClickedListener$2", "Lid/anteraja/printer/BluetoothPrinterActivity$OnSelectFromPairedListener;", "onSelectedFromPaired", BuildConfig.FLAVOR, "device", "Lid/anteraja/printer/MaaPrinterDevice;", "agent_release"}, k = 1, mv = {1, 1, 15})
        public static final class b implements BluetoothPrinterActivity.b {
            b() {
            }

            @Override // id.anteraja.printer.BluetoothPrinterActivity.b
            public void a(MaaPrinterDevice maaPrinterDevice) {
                kotlin.jvm.internal.j.c(maaPrinterDevice, "device");
                PrinterSettingActivity.this.l().n();
                PrinterSettingActivity.this.l().a(PrinterSettingActivity.this.g());
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/PrinterSettingActivity$discoveredBtListener$1", "Lid/anteraja/maa/agent/view/adapter/DiscoveredBtAdapter$DiscoveredBtListener;", "onClickedListener", BuildConfig.FLAVOR, "device", "Lid/anteraja/printer/MaaPrinterDevice;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class q implements DiscoveredBtAdapter.b {
        q() {
        }

        @Override // id.anteraja.maa.agent.view.adapter.DiscoveredBtAdapter.b
        public void a(MaaPrinterDevice maaPrinterDevice) {
            kotlin.jvm.internal.j.c(maaPrinterDevice, "device");
            Boolean boolA = PrinterSettingActivity.this.l().g().a();
            if (boolA == null) {
                kotlin.jvm.internal.j.a();
            }
            kotlin.jvm.internal.j.a((Object) boolA, "viewModel.isProgressRunning.value!!");
            if (boolA.booleanValue()) {
                return;
            }
            PrinterSettingActivity.k = maaPrinterDevice;
            PrinterSettingActivity.this.p();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p() {
        PrinterSettingActivity printerSettingActivity = this;
        Integer numValueOf = Integer.valueOf(b.e.E);
        int i2 = b.l.aX;
        Object[] objArr = new Object[1];
        MaaPrinterDevice maaPrinterDevice = k;
        if (maaPrinterDevice == null) {
            kotlin.jvm.internal.j.a();
        }
        objArr[0] = maaPrinterDevice.getAddress();
        String string = getString(i2, objArr);
        kotlin.jvm.internal.j.a((Object) string, "getString(R.string.maa_l…selectedDevice!!.address)");
        String string2 = getString(b.l.C);
        kotlin.jvm.internal.j.a((Object) string2, "getString(R.string.maa_btn_yes)");
        String string3 = getString(b.l.z);
        kotlin.jvm.internal.j.a((Object) string3, "getString(R.string.maa_btn_no)");
        id.anteraja.maa.common.utils.m.b(printerSettingActivity, true, numValueOf, string, string2, string3, false, this.j);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/PrinterSettingActivity$customDialogListener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class p implements CustomDialogListener {
        p() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (button == Button.YES) {
                PrinterSettingActivity.this.l().g().b(true);
                PrinterSettingActivity.this.l().l().b(Boolean.valueOf(PrinterSettingActivity.this.g()));
                Boolean boolA = PrinterSettingActivity.this.l().l().a();
                if (boolA == null) {
                    kotlin.jvm.internal.j.a();
                }
                if (!boolA.booleanValue()) {
                    PrinterSettingActivity.this.l().g().b(false);
                    return;
                }
                PrinterSettingActivity printerSettingActivity = PrinterSettingActivity.this;
                MaaPrinterDevice maaPrinterDevice = PrinterSettingActivity.k;
                if (maaPrinterDevice == null) {
                    kotlin.jvm.internal.j.a();
                }
                if (printerSettingActivity.b(maaPrinterDevice)) {
                    PrinterSettingActivity.this.l().g().b(false);
                    CommonLib.f16471b.a().getString(b.l.bv);
                    return;
                }
                PrinterSettingActivity printerSettingActivity2 = PrinterSettingActivity.this;
                MaaPrinterDevice maaPrinterDevice2 = PrinterSettingActivity.k;
                if (maaPrinterDevice2 == null) {
                    kotlin.jvm.internal.j.a();
                }
                printerSettingActivity2.c(maaPrinterDevice2);
            }
        }
    }

    @Override // id.anteraja.printer.BluetoothPrinterActivity, androidx.fragment.app.f, androidx.activity.b, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode != 1010) {
            return;
        }
        if (resultCode == -1) {
            if (a(g())) {
                return;
            }
            finish();
            return;
        }
        finish();
    }

    public final void a() {
        MaaPrinterDevice maaPrinterDeviceA = l().c().a();
        String address = maaPrinterDeviceA != null ? maaPrinterDeviceA.getAddress() : null;
        if ((address == null || kotlin.text.n.a((CharSequence) address)) || l().b().a() == null) {
            return;
        }
        PairedBtAdapter pairedBtAdapter = this.f;
        if (pairedBtAdapter == null) {
            kotlin.jvm.internal.j.b("pairedBtAdapter");
        }
        MaaPrinterDevice maaPrinterDeviceA2 = l().c().a();
        if (maaPrinterDeviceA2 == null) {
            kotlin.jvm.internal.j.a();
        }
        pairedBtAdapter.a(maaPrinterDeviceA2.getAddress());
        l().o();
    }

    public final void b() {
        FontTextView fontTextView = k().n;
        kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvDiscovery");
        fontTextView.setVisibility(8);
        ProgressBar progressBar = k().g;
        kotlin.jvm.internal.j.a((Object) progressBar, "binding.loadingBar");
        progressBar.setVisibility(0);
        FontTextView fontTextView2 = k().o;
        kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.tvNoDeviceFound");
        fontTextView2.setText("Mencari...");
        j();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"id/anteraja/maa/agent/view/ui/PrinterSettingActivity$blockingClickListener$1", "Landroid/view/View$OnClickListener;", "lastClickTime", BuildConfig.FLAVOR, "onClick", BuildConfig.FLAVOR, "v", "Landroid/view/View;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class o implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f14115a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function0 f14116b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f14117c;

        o(long j, Function0 function0) {
            this.f14115a = j;
            this.f14116b = function0;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            kotlin.jvm.internal.j.c(v, "v");
            if (SystemClock.elapsedRealtime() - this.f14117c < this.f14115a) {
                return;
            }
            this.f14116b.a();
            this.f14117c = SystemClock.elapsedRealtime();
        }
    }

    public static /* synthetic */ void a(PrinterSettingActivity printerSettingActivity, View view, long j2, Function0 function0, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = 1200;
        }
        printerSettingActivity.a(view, j2, (Function0<kotlin.v>) function0);
    }

    public final void a(View view, long j2, Function0<kotlin.v> function0) {
        kotlin.jvm.internal.j.c(view, "$this$blockingClickListener");
        kotlin.jvm.internal.j.c(function0, "action");
        view.setOnClickListener(new o(j2, function0));
    }

    @Override // androidx.fragment.app.f, android.app.Activity
    protected void onResume() {
        super.onResume();
        h();
        b();
        l().n();
        a(g());
        a();
    }
}
