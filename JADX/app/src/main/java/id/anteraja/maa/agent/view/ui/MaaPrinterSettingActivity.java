package id.anteraja.maa.agent.view.ui;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.ct;
import id.anteraja.maa.agent.view.adapter.MaaDiscoveredBtAdapter;
import id.anteraja.maa.agent.view.adapter.MaaPairedBtAdapter;
import id.anteraja.maa.agent.viewmodel.MaaPrinterSettingViewModel;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.utils.Button;
import id.anteraja.maa.common.utils.CustomDialogListener;
import id.anteraja.printer.BluetoothPrinterActivity;
import id.anteraja.printer.MaaBluetoothService;
import id.anteraja.printer.MaaPrinterDevice;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.TypeCastException;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000o\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0003\n\u000f\u001c\u0018\u0000 32\u00020\u0001:\u00013B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010 \u001a\u00020!H\u0002J\b\u0010\"\u001a\u00020!H\u0002J\b\u0010#\u001a\u00020!H\u0002J\b\u0010$\u001a\u00020!H\u0002J\"\u0010%\u001a\u00020!2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020'2\b\u0010)\u001a\u0004\u0018\u00010*H\u0014J\b\u0010+\u001a\u00020!H\u0016J\u0012\u0010,\u001a\u00020!2\b\u0010-\u001a\u0004\u0018\u00010.H\u0014J\b\u0010/\u001a\u00020!H\u0014J\u0010\u00100\u001a\u0002012\u0006\u00102\u001a\u000201H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00128TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00168TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001dR\u000e\u0010\u001e\u001a\u00020\u001fX\u0082.¢\u0006\u0002\n\u0000¨\u00064"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaPrinterSettingActivity;", "Lid/anteraja/printer/BluetoothPrinterActivity;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityMaaPrinterSettingBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityMaaPrinterSettingBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/ActivityMaaPrinterSettingBinding;)V", "customDialogListener", "id/anteraja/maa/agent/view/ui/MaaPrinterSettingActivity$customDialogListener$1", "Lid/anteraja/maa/agent/view/ui/MaaPrinterSettingActivity$customDialogListener$1;", "discoveredBtAdapter", "Lid/anteraja/maa/agent/view/adapter/MaaDiscoveredBtAdapter;", "discoveredBtListener", "id/anteraja/maa/agent/view/ui/MaaPrinterSettingActivity$discoveredBtListener$1", "Lid/anteraja/maa/agent/view/ui/MaaPrinterSettingActivity$discoveredBtListener$1;", "onDiscoveryBluetoothListener", "Lid/anteraja/printer/MaaBluetoothService$OnDiscoveryBluetoothListener;", "getOnDiscoveryBluetoothListener", "()Lid/anteraja/printer/MaaBluetoothService$OnDiscoveryBluetoothListener;", "onPairDeviceListener", "Lid/anteraja/printer/MaaBluetoothService$OnPairDeviceListener;", "getOnPairDeviceListener", "()Lid/anteraja/printer/MaaBluetoothService$OnPairDeviceListener;", "pairedBtAdapter", "Lid/anteraja/maa/agent/view/adapter/MaaPairedBtAdapter;", "pairedBtListener", "id/anteraja/maa/agent/view/ui/MaaPrinterSettingActivity$pairedBtListener$1", "Lid/anteraja/maa/agent/view/ui/MaaPrinterSettingActivity$pairedBtListener$1;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaPrinterSettingViewModel;", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "createBondDialog", "initView", "onActivityResult", "requestCode", BuildConfig.FLAVOR, "resultCode", "data", "Landroid/content/Intent;", "onBackPressed", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "reInitBluetooth", BuildConfig.FLAVOR, "bluetoothEnabled", "Companion", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaPrinterSettingActivity extends BluetoothPrinterActivity {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f13775b = new a(null);
    private static MaaPrinterDevice j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ct f13776a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MaaPairedBtAdapter f13777c;
    private MaaDiscoveredBtAdapter e;
    private MaaPrinterSettingViewModel f;
    private final o g = new o();
    private final l h = new l();
    private final k i = new k();

    public static final /* synthetic */ MaaPrinterSettingViewModel a(MaaPrinterSettingActivity maaPrinterSettingActivity) {
        MaaPrinterSettingViewModel maaPrinterSettingViewModel = maaPrinterSettingActivity.f;
        if (maaPrinterSettingViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaPrinterSettingViewModel;
    }

    public static final /* synthetic */ MaaDiscoveredBtAdapter e(MaaPrinterSettingActivity maaPrinterSettingActivity) {
        MaaDiscoveredBtAdapter maaDiscoveredBtAdapter = maaPrinterSettingActivity.e;
        if (maaDiscoveredBtAdapter == null) {
            kotlin.jvm.internal.j.b("discoveredBtAdapter");
        }
        return maaDiscoveredBtAdapter;
    }

    public static final /* synthetic */ MaaPairedBtAdapter f(MaaPrinterSettingActivity maaPrinterSettingActivity) {
        MaaPairedBtAdapter maaPairedBtAdapter = maaPrinterSettingActivity.f13777c;
        if (maaPairedBtAdapter == null) {
            kotlin.jvm.internal.j.b("pairedBtAdapter");
        }
        return maaPairedBtAdapter;
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaPrinterSettingActivity$Companion;", BuildConfig.FLAVOR, "()V", "selectedDevice", "Lid/anteraja/printer/MaaPrinterDevice;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaPrinterSettingActivity$onDiscoveryBluetoothListener$1", "Lid/anteraja/printer/MaaBluetoothService$OnDiscoveryBluetoothListener;", "onActionDiscoveryFinished", BuildConfig.FLAVOR, "onActionFound", "device", "Landroid/bluetooth/BluetoothDevice;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class m implements MaaBluetoothService.a {
        m() {
        }

        @Override // id.anteraja.printer.MaaBluetoothService.a
        public void a(BluetoothDevice bluetoothDevice) {
            kotlin.jvm.internal.j.c(bluetoothDevice, "device");
            if (bluetoothDevice.getBondState() != 12) {
                String address = bluetoothDevice.getAddress();
                if (MaaPrinterSettingActivity.a(MaaPrinterSettingActivity.this).c().a() == null) {
                    kotlin.jvm.internal.j.a();
                }
                if (!kotlin.jvm.internal.j.a((Object) address, (Object) r1.getAddress())) {
                    d.a.a.a(">>>Device Added:").a("deviceName: " + bluetoothDevice.getName() + " deviceAddr: " + bluetoothDevice.getAddress(), new Object[0]);
                    androidx.lifecycle.w<MaaPrinterDevice> wVarF = MaaPrinterSettingActivity.a(MaaPrinterSettingActivity.this).f();
                    String name = bluetoothDevice.getName();
                    kotlin.jvm.internal.j.a((Object) name, "device.name");
                    String address2 = bluetoothDevice.getAddress();
                    kotlin.jvm.internal.j.a((Object) address2, "device.address");
                    wVarF.b(new MaaPrinterDevice(name, address2));
                }
            }
        }

        @Override // id.anteraja.printer.MaaBluetoothService.a
        public void a() {
            MaaPrinterSettingActivity.a(MaaPrinterSettingActivity.this).i().b(0);
            MaaPrinterSettingActivity.a(MaaPrinterSettingActivity.this).j().b(8);
        }
    }

    @Override // id.anteraja.printer.BluetoothPrinterActivity
    protected MaaBluetoothService.a c() {
        return new m();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaPrinterSettingActivity$onPairDeviceListener$1", "Lid/anteraja/printer/MaaBluetoothService$OnPairDeviceListener;", "onActionPairingSuccess", BuildConfig.FLAVOR, "status", BuildConfig.FLAVOR, "device", "Landroid/bluetooth/BluetoothDevice;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class n implements MaaBluetoothService.b {
        n() {
        }

        @Override // id.anteraja.printer.MaaBluetoothService.b
        public void a(boolean z, BluetoothDevice bluetoothDevice) {
            kotlin.jvm.internal.j.c(bluetoothDevice, "device");
            if (z) {
                MaaPrinterSettingActivity.a(MaaPrinterSettingActivity.this).h().b(bluetoothDevice.getAddress());
                String name = bluetoothDevice.getName();
                kotlin.jvm.internal.j.a((Object) name, "device.name");
                String address = bluetoothDevice.getAddress();
                kotlin.jvm.internal.j.a((Object) address, "device.address");
                id.anteraja.printer.b.a.a(name, address);
                MaaPrinterSettingActivity.a(MaaPrinterSettingActivity.this).k().b(CommonLib.f16471b.a().getString(b.l.bJ));
                MaaPrinterSettingActivity.a(MaaPrinterSettingActivity.this).n();
                MaaPrinterSettingActivity maaPrinterSettingActivity = MaaPrinterSettingActivity.this;
                maaPrinterSettingActivity.a(maaPrinterSettingActivity.g());
            } else {
                MaaPrinterSettingActivity.a(MaaPrinterSettingActivity.this).k().b(CommonLib.f16471b.a().getString(b.l.bI));
            }
            MaaPrinterSettingActivity.a(MaaPrinterSettingActivity.this).g().b(false);
        }
    }

    @Override // id.anteraja.printer.BluetoothPrinterActivity
    protected MaaBluetoothService.b d() {
        return new n();
    }

    @Override // id.anteraja.printer.BluetoothPrinterActivity, androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        androidx.lifecycle.ae aeVarA = new androidx.lifecycle.ah(this).a(MaaPrinterSettingViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(this).…ingViewModel::class.java)");
        this.f = (MaaPrinterSettingViewModel) aeVarA;
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(this, b.g.ad);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte…vity_maa_printer_setting)");
        ct ctVar = (ct) viewDataBindingA;
        this.f13776a = ctVar;
        if (ctVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        MaaPrinterSettingViewModel maaPrinterSettingViewModel = this.f;
        if (maaPrinterSettingViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        ctVar.a(maaPrinterSettingViewModel);
        ct ctVar2 = this.f13776a;
        if (ctVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        ctVar2.a((androidx.lifecycle.p) this);
        b();
        e();
        k();
    }

    private final void b() {
        f();
        this.f13777c = new MaaPairedBtAdapter(this.g);
        ct ctVar = this.f13776a;
        if (ctVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        RecyclerView recyclerView = ctVar.j;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        Context context = recyclerView.getContext();
        RecyclerView.i layoutManager = recyclerView.getLayoutManager();
        if (layoutManager != null) {
            recyclerView.a(new androidx.recyclerview.widget.d(context, ((LinearLayoutManager) layoutManager).h()));
            MaaPairedBtAdapter maaPairedBtAdapter = this.f13777c;
            if (maaPairedBtAdapter == null) {
                kotlin.jvm.internal.j.b("pairedBtAdapter");
            }
            recyclerView.setAdapter(maaPairedBtAdapter);
            this.e = new MaaDiscoveredBtAdapter(this.h);
            ct ctVar2 = this.f13776a;
            if (ctVar2 == null) {
                kotlin.jvm.internal.j.b("binding");
            }
            RecyclerView recyclerView2 = ctVar2.i;
            recyclerView2.setLayoutManager(new LinearLayoutManager(recyclerView2.getContext()));
            Context context2 = recyclerView2.getContext();
            RecyclerView.i layoutManager2 = recyclerView2.getLayoutManager();
            if (layoutManager2 != null) {
                recyclerView2.a(new androidx.recyclerview.widget.d(context2, ((LinearLayoutManager) layoutManager2).h()));
                MaaDiscoveredBtAdapter maaDiscoveredBtAdapter = this.e;
                if (maaDiscoveredBtAdapter == null) {
                    kotlin.jvm.internal.j.b("discoveredBtAdapter");
                }
                recyclerView2.setAdapter(maaDiscoveredBtAdapter);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        }
        throw new TypeCastException("null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaPrinterSettingActivity.this.onBackPressed();
        }
    }

    private final void e() {
        ct ctVar = this.f13776a;
        if (ctVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        ctVar.f11314c.setOnClickListener(new b());
        ct ctVar2 = this.f13776a;
        if (ctVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        ctVar2.n.setOnClickListener(new c());
        ct ctVar3 = this.f13776a;
        if (ctVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        ctVar3.g.setOnClickListener(new d());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Boolean boolA = MaaPrinterSettingActivity.a(MaaPrinterSettingActivity.this).g().a();
            if (boolA == null) {
                kotlin.jvm.internal.j.a();
            }
            kotlin.jvm.internal.j.a((Object) boolA, "viewModel.isProgressRunning.value!!");
            if (boolA.booleanValue()) {
                return;
            }
            MaaPrinterSettingActivity.a(MaaPrinterSettingActivity.this).l().b(Boolean.valueOf(MaaPrinterSettingActivity.this.g()));
            if (MaaPrinterSettingActivity.this.g()) {
                MaaPrinterSettingActivity.a(MaaPrinterSettingActivity.this).i().b(8);
                MaaPrinterSettingActivity.a(MaaPrinterSettingActivity.this).j().b(0);
                MaaPrinterSettingActivity.a(MaaPrinterSettingActivity.this).m().b(true);
                MaaPrinterSettingActivity.this.j();
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Boolean boolA = MaaPrinterSettingActivity.a(MaaPrinterSettingActivity.this).g().a();
            if (boolA == null) {
                kotlin.jvm.internal.j.a();
            }
            kotlin.jvm.internal.j.a((Object) boolA, "viewModel.isProgressRunning.value!!");
            if (boolA.booleanValue()) {
                return;
            }
            MaaPrinterSettingActivity.this.i();
            MaaPrinterSettingActivity.this.startActivity(id.anteraja.maa.common.utils.w.b(MaaPrinterSettingActivity.this, MaaPrinterScanActivity.class));
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements androidx.lifecycle.x<Boolean> {
        e() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            if (bool.booleanValue()) {
                return;
            }
            MaaPrinterSettingActivity.this.startActivityForResult(new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"), 1010);
        }
    }

    private final void k() {
        MaaPrinterSettingViewModel maaPrinterSettingViewModel = this.f;
        if (maaPrinterSettingViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        MaaPrinterSettingActivity maaPrinterSettingActivity = this;
        maaPrinterSettingViewModel.l().a(maaPrinterSettingActivity, new e());
        MaaPrinterSettingViewModel maaPrinterSettingViewModel2 = this.f;
        if (maaPrinterSettingViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaPrinterSettingViewModel2.f().a(maaPrinterSettingActivity, new f());
        MaaPrinterSettingViewModel maaPrinterSettingViewModel3 = this.f;
        if (maaPrinterSettingViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaPrinterSettingViewModel3.m().a(maaPrinterSettingActivity, new g());
        MaaPrinterSettingViewModel maaPrinterSettingViewModel4 = this.f;
        if (maaPrinterSettingViewModel4 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaPrinterSettingViewModel4.h().a(maaPrinterSettingActivity, new h());
        MaaPrinterSettingViewModel maaPrinterSettingViewModel5 = this.f;
        if (maaPrinterSettingViewModel5 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaPrinterSettingViewModel5.k().a(maaPrinterSettingActivity, new i());
        MaaPrinterSettingViewModel maaPrinterSettingViewModel6 = this.f;
        if (maaPrinterSettingViewModel6 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaPrinterSettingViewModel6.b().a(maaPrinterSettingActivity, new j());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/printer/MaaPrinterDevice;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements androidx.lifecycle.x<MaaPrinterDevice> {
        f() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(MaaPrinterDevice maaPrinterDevice) {
            if (maaPrinterDevice.getAddress().length() > 0) {
                MaaDiscoveredBtAdapter maaDiscoveredBtAdapterE = MaaPrinterSettingActivity.e(MaaPrinterSettingActivity.this);
                kotlin.jvm.internal.j.a((Object) maaPrinterDevice, "it");
                maaDiscoveredBtAdapterE.a(maaPrinterDevice);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements androidx.lifecycle.x<Boolean> {
        g() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                MaaPrinterSettingActivity.e(MaaPrinterSettingActivity.this).a();
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class h<T> implements androidx.lifecycle.x<String> {
        h() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            kotlin.jvm.internal.j.a((Object) str, "it");
            if (str.length() > 0) {
                MaaPrinterSettingActivity.e(MaaPrinterSettingActivity.this).a(str);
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
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            Toast.makeText(MaaPrinterSettingActivity.this, str2, 1).show();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u000120\u0010\u0002\u001a,\u0012\u0004\u0012\u00020\u0004 \u0006*\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00050\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/util/ArrayList;", "Lid/anteraja/printer/MaaPrinterDevice;", "Lkotlin/collections/ArrayList;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class j<T> implements androidx.lifecycle.x<ArrayList<MaaPrinterDevice>> {
        j() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(ArrayList<MaaPrinterDevice> arrayList) {
            MaaPairedBtAdapter maaPairedBtAdapterF = MaaPrinterSettingActivity.f(MaaPrinterSettingActivity.this);
            kotlin.jvm.internal.j.a((Object) arrayList, "it");
            maaPairedBtAdapterF.a(arrayList);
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

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaPrinterSettingActivity$pairedBtListener$1", "Lid/anteraja/maa/agent/view/adapter/MaaPairedBtAdapter$PairedBtListener;", "onClickedListener", BuildConfig.FLAVOR, "device", "Lid/anteraja/printer/MaaPrinterDevice;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class o implements MaaPairedBtAdapter.b {
        o() {
        }

        @Override // id.anteraja.maa.agent.view.adapter.MaaPairedBtAdapter.b
        public void a(MaaPrinterDevice maaPrinterDevice) {
            kotlin.jvm.internal.j.c(maaPrinterDevice, "device");
            Boolean boolA = MaaPrinterSettingActivity.a(MaaPrinterSettingActivity.this).g().a();
            if (boolA == null) {
                kotlin.jvm.internal.j.a();
            }
            kotlin.jvm.internal.j.a((Object) boolA, "viewModel.isProgressRunning.value!!");
            if (boolA.booleanValue()) {
                return;
            }
            MaaPrinterSettingActivity.this.a(maaPrinterDevice, new a());
        }

        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaPrinterSettingActivity$pairedBtListener$1$onClickedListener$1", "Lid/anteraja/printer/BluetoothPrinterActivity$OnSelectFromPairedListener;", "onSelectedFromPaired", BuildConfig.FLAVOR, "device", "Lid/anteraja/printer/MaaPrinterDevice;", "agent_release"}, k = 1, mv = {1, 1, 15})
        public static final class a implements BluetoothPrinterActivity.b {
            a() {
            }

            @Override // id.anteraja.printer.BluetoothPrinterActivity.b
            public void a(MaaPrinterDevice maaPrinterDevice) {
                kotlin.jvm.internal.j.c(maaPrinterDevice, "device");
                MaaPrinterSettingActivity.a(MaaPrinterSettingActivity.this).n();
                MaaPrinterSettingActivity.a(MaaPrinterSettingActivity.this).a(MaaPrinterSettingActivity.this.g());
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaPrinterSettingActivity$discoveredBtListener$1", "Lid/anteraja/maa/agent/view/adapter/MaaDiscoveredBtAdapter$DiscoveredBtListener;", "onClickedListener", BuildConfig.FLAVOR, "device", "Lid/anteraja/printer/MaaPrinterDevice;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class l implements MaaDiscoveredBtAdapter.a {
        l() {
        }

        @Override // id.anteraja.maa.agent.view.adapter.MaaDiscoveredBtAdapter.a
        public void a(MaaPrinterDevice maaPrinterDevice) {
            kotlin.jvm.internal.j.c(maaPrinterDevice, "device");
            Boolean boolA = MaaPrinterSettingActivity.a(MaaPrinterSettingActivity.this).g().a();
            if (boolA == null) {
                kotlin.jvm.internal.j.a();
            }
            kotlin.jvm.internal.j.a((Object) boolA, "viewModel.isProgressRunning.value!!");
            if (boolA.booleanValue()) {
                return;
            }
            MaaPrinterSettingActivity.j = maaPrinterDevice;
            MaaPrinterSettingActivity.this.l();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l() {
        MaaPrinterSettingActivity maaPrinterSettingActivity = this;
        Integer numValueOf = Integer.valueOf(b.e.E);
        int i2 = b.l.aX;
        Object[] objArr = new Object[1];
        MaaPrinterDevice maaPrinterDevice = j;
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
        id.anteraja.maa.common.utils.m.b(maaPrinterSettingActivity, true, numValueOf, string, string2, string3, false, this.i);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaPrinterSettingActivity$customDialogListener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class k implements CustomDialogListener {
        k() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (button == Button.YES) {
                MaaPrinterSettingActivity.a(MaaPrinterSettingActivity.this).g().b(true);
                MaaPrinterSettingActivity.a(MaaPrinterSettingActivity.this).l().b(Boolean.valueOf(MaaPrinterSettingActivity.this.g()));
                Boolean boolA = MaaPrinterSettingActivity.a(MaaPrinterSettingActivity.this).l().a();
                if (boolA == null) {
                    kotlin.jvm.internal.j.a();
                }
                if (!boolA.booleanValue()) {
                    MaaPrinterSettingActivity.a(MaaPrinterSettingActivity.this).g().b(false);
                    return;
                }
                MaaPrinterSettingActivity maaPrinterSettingActivity = MaaPrinterSettingActivity.this;
                MaaPrinterDevice maaPrinterDevice = MaaPrinterSettingActivity.j;
                if (maaPrinterDevice == null) {
                    kotlin.jvm.internal.j.a();
                }
                if (maaPrinterSettingActivity.b(maaPrinterDevice)) {
                    MaaPrinterSettingActivity.a(MaaPrinterSettingActivity.this).g().b(false);
                    CommonLib.f16471b.a().getString(b.l.bv);
                    return;
                }
                MaaPrinterSettingActivity maaPrinterSettingActivity2 = MaaPrinterSettingActivity.this;
                MaaPrinterDevice maaPrinterDevice2 = MaaPrinterSettingActivity.j;
                if (maaPrinterDevice2 == null) {
                    kotlin.jvm.internal.j.a();
                }
                maaPrinterSettingActivity2.c(maaPrinterDevice2);
            }
        }
    }

    @Override // androidx.activity.b, android.app.Activity
    public void onBackPressed() {
        MaaPrinterSettingViewModel maaPrinterSettingViewModel = this.f;
        if (maaPrinterSettingViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        Boolean boolA = maaPrinterSettingViewModel.g().a();
        if (boolA == null) {
            kotlin.jvm.internal.j.a();
        }
        kotlin.jvm.internal.j.a((Object) boolA, "viewModel.isProgressRunning.value!!");
        if (boolA.booleanValue()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // androidx.fragment.app.f, android.app.Activity
    protected void onResume() {
        super.onResume();
        h();
        MaaPrinterSettingViewModel maaPrinterSettingViewModel = this.f;
        if (maaPrinterSettingViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaPrinterSettingViewModel.m().b(true);
        MaaPrinterSettingViewModel maaPrinterSettingViewModel2 = this.f;
        if (maaPrinterSettingViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaPrinterSettingViewModel2.n();
        a(g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean a(boolean z) {
        if (z) {
            MaaPrinterSettingViewModel maaPrinterSettingViewModel = this.f;
            if (maaPrinterSettingViewModel == null) {
                kotlin.jvm.internal.j.b("viewModel");
            }
            maaPrinterSettingViewModel.b().b(new ArrayList<>());
            MaaPrinterSettingViewModel maaPrinterSettingViewModel2 = this.f;
            if (maaPrinterSettingViewModel2 == null) {
                kotlin.jvm.internal.j.b("viewModel");
            }
            androidx.lifecycle.w<ArrayList<MaaPrinterDevice>> wVarB = maaPrinterSettingViewModel2.b();
            MaaPrinterSettingViewModel maaPrinterSettingViewModel3 = this.f;
            if (maaPrinterSettingViewModel3 == null) {
                kotlin.jvm.internal.j.b("viewModel");
            }
            MaaPrinterDevice maaPrinterDeviceA = maaPrinterSettingViewModel3.c().a();
            if (maaPrinterDeviceA == null) {
                kotlin.jvm.internal.j.a();
            }
            kotlin.jvm.internal.j.a((Object) maaPrinterDeviceA, "viewModel.mDefaultPrinter.value!!");
            wVarB.b(d(maaPrinterDeviceA));
        }
        MaaPrinterSettingViewModel maaPrinterSettingViewModel4 = this.f;
        if (maaPrinterSettingViewModel4 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaPrinterSettingViewModel4.a(z);
    }
}
