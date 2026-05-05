package id.anteraja.printer;

import android.app.Activity;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import com.karumi.dexter.BuildConfig;
import d.a.a;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.a.c, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0002&'B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0013\u001a\u00020\u0012J\u000e\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0016J\u0016\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\n0\u0018j\b\u0012\u0004\u0012\u00020\n`\u0019J\b\u0010\u001a\u001a\u00020\u0012H\u0002J\u000e\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u001eJ\u0006\u0010\u001f\u001a\u00020\u0012J\u0006\u0010 \u001a\u00020\u0012J\u000e\u0010!\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\u000eJ\u000e\u0010#\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\u0010J\u0006\u0010$\u001a\u00020\u0012J\u000e\u0010%\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u001eR\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\bR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lid/anteraja/printer/MaaBluetoothService;", BuildConfig.FLAVOR, "()V", "bluetoothAdapter", "Landroid/bluetooth/BluetoothAdapter;", "kotlin.jvm.PlatformType", "isEnabled", BuildConfig.FLAVOR, "()Z", "mBluetoothDevice", "Landroid/bluetooth/BluetoothDevice;", "mReceiver", "Landroid/content/BroadcastReceiver;", "onDiscoveryBluetoothListener", "Lid/anteraja/printer/MaaBluetoothService$OnDiscoveryBluetoothListener;", "onPairDeviceListener", "Lid/anteraja/printer/MaaBluetoothService$OnPairDeviceListener;", "cancelDiscovery", BuildConfig.FLAVOR, "cancelPairing", "createBond", "device", "Lid/anteraja/printer/MaaPrinterDevice;", "getPairedDevices", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "initReceiver", "isBondend", "registerReceiver", "activity", "Landroid/app/Activity;", "removeOnDiscoveryBluetoothListener", "removeOnPairDeviceListener", "setOnDiscoveryBluetoothListener", "listener", "setOnPairDeviceListener", "startDiscovery", "unRegisterReceiver", "OnDiscoveryBluetoothListener", "OnPairDeviceListener", "printer_release"}, k = 1, mv = {1, 1, 15})
public final class MaaBluetoothService {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BluetoothAdapter f11149a = BluetoothAdapter.getDefaultAdapter();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BroadcastReceiver f11150b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f11151c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f11152d;
    private BluetoothDevice e;

    /* JADX INFO: renamed from: id.anteraja.a.c$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007"}, d2 = {"Lid/anteraja/printer/MaaBluetoothService$OnDiscoveryBluetoothListener;", BuildConfig.FLAVOR, "onActionDiscoveryFinished", BuildConfig.FLAVOR, "onActionFound", "device", "Landroid/bluetooth/BluetoothDevice;", "printer_release"}, k = 1, mv = {1, 1, 15})
    public interface a {
        void a();

        void a(BluetoothDevice bluetoothDevice);
    }

    /* JADX INFO: renamed from: id.anteraja.a.c$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lid/anteraja/printer/MaaBluetoothService$OnPairDeviceListener;", BuildConfig.FLAVOR, "onActionPairingSuccess", BuildConfig.FLAVOR, "status", BuildConfig.FLAVOR, "device", "Landroid/bluetooth/BluetoothDevice;", "printer_release"}, k = 1, mv = {1, 1, 15})
    public interface b {
        void a(boolean z, BluetoothDevice bluetoothDevice);
    }

    public final boolean a() {
        BluetoothAdapter bluetoothAdapter = this.f11149a;
        if (bluetoothAdapter == null) {
            return false;
        }
        j.a((Object) bluetoothAdapter, "bluetoothAdapter");
        return bluetoothAdapter.isEnabled();
    }

    public final void a(a aVar) {
        j.c(aVar, "listener");
        if (this.f11151c == null) {
            this.f11151c = aVar;
        }
    }

    public final void a(b bVar) {
        j.c(bVar, "listener");
        if (this.f11152d == null) {
            this.f11152d = bVar;
        }
    }

    public final void b() {
        this.f11152d = (b) null;
    }

    public final ArrayList<BluetoothDevice> c() {
        ArrayList<BluetoothDevice> arrayList = new ArrayList<>();
        BluetoothAdapter bluetoothAdapter = this.f11149a;
        j.a((Object) bluetoothAdapter, "bluetoothAdapter");
        Set<BluetoothDevice> bondedDevices = bluetoothAdapter.getBondedDevices();
        j.a((Object) bondedDevices, "boundedDevices");
        for (Object obj : bondedDevices) {
            BluetoothDevice bluetoothDevice = (BluetoothDevice) obj;
            j.a((Object) bluetoothDevice, "it");
            if (id.anteraja.printer.b.a.a(bluetoothDevice)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final void a(Activity activity) {
        j.c(activity, "activity");
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.device.action.BOND_STATE_CHANGED");
        intentFilter.addAction("android.bluetooth.device.action.FOUND");
        intentFilter.addAction("android.bluetooth.adapter.action.DISCOVERY_FINISHED");
        if (this.f11150b == null) {
            g();
        }
        activity.registerReceiver(this.f11150b, intentFilter);
    }

    public final void b(Activity activity) {
        j.c(activity, "activity");
        try {
            BroadcastReceiver broadcastReceiver = this.f11150b;
            if (broadcastReceiver != null) {
                activity.unregisterReceiver(broadcastReceiver);
                this.f11150b = (BroadcastReceiver) null;
            }
        } catch (Exception e) {
            d.a.a.a(">>>unRegisterReceiver:").c(String.valueOf(e.getMessage()), new Object[0]);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.a.c$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"id/anteraja/printer/MaaBluetoothService$initReceiver$1", "Landroid/content/BroadcastReceiver;", "onReceive", BuildConfig.FLAVOR, "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "printer_release"}, k = 1, mv = {1, 1, 15})
    public static final class d extends BroadcastReceiver {
        d() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            a aVar;
            j.c(context, "context");
            j.c(intent, "intent");
            String action = intent.getAction();
            if (action == null) {
                return;
            }
            int iHashCode = action.hashCode();
            if (iHashCode == -1780914469) {
                if (!action.equals("android.bluetooth.adapter.action.DISCOVERY_FINISHED") || (aVar = MaaBluetoothService.this.f11151c) == null) {
                    return;
                }
                aVar.a();
                return;
            }
            if (iHashCode == 1167529923) {
                if (action.equals("android.bluetooth.device.action.FOUND")) {
                    BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                    if (bluetoothDevice == null) {
                        j.a();
                    }
                    if (id.anteraja.printer.b.a.a(bluetoothDevice)) {
                        d.a.a.a(">>>Discovered BT:").a("deviceName: " + bluetoothDevice.getName() + " deviceAddr: " + bluetoothDevice.getAddress(), new Object[0]);
                        a aVar2 = MaaBluetoothService.this.f11151c;
                        if (aVar2 != null) {
                            aVar2.a(bluetoothDevice);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (iHashCode == 2116862345 && action.equals("android.bluetooth.device.action.BOND_STATE_CHANGED")) {
                BluetoothDevice bluetoothDevice2 = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                int intExtra = intent.getIntExtra("android.bluetooth.device.extra.PREVIOUS_BOND_STATE", -1);
                a.b bVarA = d.a.a.a(">>>stateChange:");
                StringBuilder sb = new StringBuilder();
                sb.append(bluetoothDevice2 != null ? bluetoothDevice2.getName() : null);
                sb.append(' ');
                sb.append(bluetoothDevice2 != null ? bluetoothDevice2.getAddress() : null);
                bVarA.a(sb.toString(), new Object[0]);
                if (bluetoothDevice2 != null && bluetoothDevice2.getBondState() == 12) {
                    d.a.a.a(">>>Pairing:").a("paring succeed", new Object[0]);
                    b bVar = MaaBluetoothService.this.f11152d;
                    if (bVar != null) {
                        bVar.a(true, bluetoothDevice2);
                        return;
                    }
                    return;
                }
                if (bluetoothDevice2 != null && bluetoothDevice2.getBondState() == 10 && intExtra == 11) {
                    d.a.a.a(">>>Pairing:").a("paring failed", new Object[0]);
                    b bVar2 = MaaBluetoothService.this.f11152d;
                    if (bVar2 != null) {
                        bVar2.a(false, bluetoothDevice2);
                    }
                }
            }
        }
    }

    private final void g() {
        this.f11150b = new d();
    }

    public final void d() {
        BluetoothAdapter bluetoothAdapter = this.f11149a;
        j.a((Object) bluetoothAdapter, "bluetoothAdapter");
        if (bluetoothAdapter.isDiscovering()) {
            this.f11149a.cancelDiscovery();
        }
        this.f11149a.startDiscovery();
    }

    public final void e() {
        BluetoothAdapter bluetoothAdapter = this.f11149a;
        if (bluetoothAdapter != null) {
            bluetoothAdapter.cancelDiscovery();
        }
    }

    public final boolean a(MaaPrinterDevice maaPrinterDevice) {
        j.c(maaPrinterDevice, "device");
        this.f11149a.cancelDiscovery();
        BluetoothDevice remoteDevice = this.f11149a.getRemoteDevice(maaPrinterDevice.getAddress());
        j.a((Object) remoteDevice, "bluetoothDevice");
        return remoteDevice.getBondState() == 12;
    }

    public final void b(MaaPrinterDevice maaPrinterDevice) {
        j.c(maaPrinterDevice, "device");
        this.f11149a.cancelDiscovery();
        BluetoothDevice remoteDevice = this.f11149a.getRemoteDevice(maaPrinterDevice.getAddress());
        if (remoteDevice == null) {
            d.a.a.a(">>>Remote device:").a("remote device is null", new Object[0]);
        } else {
            new c(remoteDevice).start();
        }
    }

    /* JADX INFO: renamed from: id.anteraja.a.c$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"id/anteraja/printer/MaaBluetoothService$createBond$thread$1", "Ljava/lang/Thread;", "run", BuildConfig.FLAVOR, "printer_release"}, k = 1, mv = {1, 1, 15})
    public static final class c extends Thread {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ BluetoothDevice f11154b;

        c(BluetoothDevice bluetoothDevice) {
            this.f11154b = bluetoothDevice;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            if (MaaBluetoothService.this.e != null) {
                BluetoothDevice bluetoothDevice = MaaBluetoothService.this.e;
                if (bluetoothDevice == null) {
                    j.a();
                }
                if (bluetoothDevice.getBondState() == 11) {
                    try {
                        BluetoothDevice bluetoothDevice2 = MaaBluetoothService.this.e;
                        if (bluetoothDevice2 == null) {
                            j.a();
                        }
                        Method method = bluetoothDevice2.getClass().getMethod("cancelBondProcess", new Class[0]);
                        j.a((Object) method, "mBluetoothDevice!!.javaC…thod(\"cancelBondProcess\")");
                        method.invoke(MaaBluetoothService.this.e, new Object[0]);
                        d.a.a.a(">>>Cancel bond:").a("Success", new Object[0]);
                    } catch (Exception e) {
                        d.a.a.a(">>>Cancel bond:").c(String.valueOf(e.getMessage()), new Object[0]);
                    }
                }
            }
            MaaBluetoothService.this.e = this.f11154b;
            if (Build.VERSION.SDK_INT >= 19) {
                this.f11154b.createBond();
            } else {
                try {
                    Method method2 = this.f11154b.getClass().getMethod("createBond", new Class[0]);
                    j.a((Object) method2, "bluetoothDevice.javaClass.getMethod(\"createBond\")");
                    method2.invoke(this.f11154b, new Object[0]);
                } catch (Exception e2) {
                    d.a.a.a(">>>Create bond:").c(String.valueOf(e2.getMessage()), new Object[0]);
                }
            }
            try {
                Thread.sleep(10L);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public final void f() {
        BluetoothDevice bluetoothDevice = this.e;
        if (bluetoothDevice != null) {
            if (bluetoothDevice == null) {
                j.a();
            }
            if (bluetoothDevice.getBondState() == 11) {
                try {
                    BluetoothDevice bluetoothDevice2 = this.e;
                    if (bluetoothDevice2 == null) {
                        j.a();
                    }
                    Method method = bluetoothDevice2.getClass().getMethod("cancelBondProcess", new Class[0]);
                    j.a((Object) method, "mBluetoothDevice!!.javaC…thod(\"cancelBondProcess\")");
                    method.invoke(this.e, new Object[0]);
                    d.a.a.a(">>>Cancel bond:").a("Success", new Object[0]);
                } catch (Exception e) {
                    d.a.a.a(">>>Cancel bond:").c(String.valueOf(e.getMessage()), new Object[0]);
                }
            }
        }
    }
}
