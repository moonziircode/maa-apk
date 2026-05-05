package id.anteraja.printer;

import android.bluetooth.BluetoothDevice;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.d;
import com.karumi.dexter.BuildConfig;
import id.anteraja.printer.MaaBluetoothService;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.a.a, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000 82\u00020\u0001:\u000289B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\r\u001a\u00020\u000eH\u0002J\b\u0010\u000f\u001a\u00020\u000eH\u0002J\u0010\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0012H\u0004J \u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u00120\u0014j\b\u0012\u0004\u0012\u00020\u0012`\u00152\u0006\u0010\u0016\u001a\u00020\u0012H\u0004J \u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u00120\u0014j\b\u0012\u0004\u0012\u00020\u0012`\u00152\u0006\u0010\u0016\u001a\u00020\u0012H\u0004J\b\u0010\u0018\u001a\u00020\u000eH\u0004J\b\u0010\u0019\u001a\u00020\u000eH\u0002J\b\u0010\u001a\u001a\u00020\u001bH\u0004J\u0010\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0011\u001a\u00020\u0012H\u0004J\"\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0014J\u0012\u0010#\u001a\u00020\u000e2\b\u0010$\u001a\u0004\u0018\u00010%H\u0014J\b\u0010&\u001a\u00020\u000eH\u0014J\b\u0010'\u001a\u00020\u000eH\u0014J-\u0010(\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001f2\u000e\u0010)\u001a\n\u0012\u0006\b\u0001\u0012\u00020+0*2\u0006\u0010,\u001a\u00020-H\u0016¢\u0006\u0002\u0010.J\b\u0010/\u001a\u00020\u000eH\u0002J\b\u00100\u001a\u00020\u000eH\u0002J\b\u00101\u001a\u00020\u000eH\u0004J\u0018\u00102\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u00103\u001a\u000204H\u0004J\b\u00105\u001a\u00020\u000eH\u0004J\b\u00106\u001a\u00020\u000eH\u0004J\b\u00107\u001a\u00020\u000eH\u0004R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0005\u001a\u00020\u0006X¤\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0012\u0010\t\u001a\u00020\nX¤\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006:"}, d2 = {"Lid/anteraja/printer/BluetoothPrinterActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "bluetoothService", "Lid/anteraja/printer/MaaBluetoothService;", "onDiscoveryBluetoothListener", "Lid/anteraja/printer/MaaBluetoothService$OnDiscoveryBluetoothListener;", "getOnDiscoveryBluetoothListener", "()Lid/anteraja/printer/MaaBluetoothService$OnDiscoveryBluetoothListener;", "onPairDeviceListener", "Lid/anteraja/printer/MaaBluetoothService$OnPairDeviceListener;", "getOnPairDeviceListener", "()Lid/anteraja/printer/MaaBluetoothService$OnPairDeviceListener;", "cancelDiscovery", BuildConfig.FLAVOR, "cancelPairing", "createBond", "device", "Lid/anteraja/printer/MaaPrinterDevice;", "getPairedDevices", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "defaultPrinter", "getPairedDevicesNoFilter", "init", "initPermission", "isBluetoothEnabled", BuildConfig.FLAVOR, "isBonded", "onActivityResult", "requestCode", BuildConfig.FLAVOR, "resultCode", "data", "Landroid/content/Intent;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onPause", "onRequestPermissionsResult", "permissions", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "grantResults", BuildConfig.FLAVOR, "(I[Ljava/lang/String;[I)V", "registerReceiver", "removeOnDiscoveryBluetoothListener", "removeOnPairDeviceListener", "selectFromPaired", "onSelectFromPairedListener", "Lid/anteraja/printer/BluetoothPrinterActivity$OnSelectFromPairedListener;", "setOnDiscoveryBluetoothListener", "setOnPairDeviceListener", "startDiscovery", "Companion", "OnSelectFromPairedListener", "printer_release"}, k = 1, mv = {1, 1, 15})
public abstract class BluetoothPrinterActivity extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MaaBluetoothService f11113a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f11112d = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f11111b = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"};

    /* JADX INFO: renamed from: id.anteraja.a.a$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lid/anteraja/printer/BluetoothPrinterActivity$OnSelectFromPairedListener;", BuildConfig.FLAVOR, "onSelectedFromPaired", BuildConfig.FLAVOR, "device", "Lid/anteraja/printer/MaaPrinterDevice;", "printer_release"}, k = 1, mv = {1, 1, 15})
    public interface b {
        void a(MaaPrinterDevice maaPrinterDevice);
    }

    protected abstract MaaBluetoothService.a c();

    protected abstract MaaBluetoothService.b d();

    /* JADX INFO: renamed from: id.anteraja.a.a$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0019\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lid/anteraja/printer/BluetoothPrinterActivity$Companion;", BuildConfig.FLAVOR, "()V", "REQUEST_ENABLE_BT_CODE", BuildConfig.FLAVOR, "REQUEST_LOCATION_CODE", "permissions", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "getPermissions", "()[Ljava/lang/String;", "[Ljava/lang/String;", "printer_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        b();
    }

    protected final void f() {
        MaaBluetoothService maaBluetoothService = new MaaBluetoothService();
        maaBluetoothService.a(c());
        maaBluetoothService.a(d());
        this.f11113a = maaBluetoothService;
        a();
    }

    private final void a() {
        MaaBluetoothService maaBluetoothService = this.f11113a;
        if (maaBluetoothService != null) {
            maaBluetoothService.a(this);
        }
    }

    protected final boolean b(MaaPrinterDevice maaPrinterDevice) {
        j.c(maaPrinterDevice, "device");
        MaaBluetoothService maaBluetoothService = this.f11113a;
        if (maaBluetoothService != null) {
            return maaBluetoothService.a(maaPrinterDevice);
        }
        return false;
    }

    private final void b() {
        d.a.a.a("printerBluetooth").a("Check Location Permission", new Object[0]);
        ArrayList arrayList = new ArrayList();
        for (String str : f11111b) {
            if (androidx.core.content.a.b(this, str) != 0) {
                arrayList.add(str);
            }
            ArrayList arrayList2 = arrayList;
            if (!arrayList2.isEmpty()) {
                Object[] array = arrayList2.toArray(new String[0]);
                Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
                androidx.core.app.a.a(this, (String[]) array, 1004);
            }
        }
    }

    protected final boolean g() {
        MaaBluetoothService maaBluetoothService = this.f11113a;
        if (maaBluetoothService != null) {
            return maaBluetoothService.a();
        }
        return false;
    }

    protected final void c(MaaPrinterDevice maaPrinterDevice) {
        j.c(maaPrinterDevice, "device");
        MaaBluetoothService maaBluetoothService = this.f11113a;
        if (maaBluetoothService != null) {
            maaBluetoothService.b(maaPrinterDevice);
        }
    }

    protected final void h() {
        MaaBluetoothService maaBluetoothService = this.f11113a;
        if (maaBluetoothService != null) {
            maaBluetoothService.a(d());
        }
    }

    protected final void i() {
        MaaBluetoothService maaBluetoothService = this.f11113a;
        if (maaBluetoothService != null) {
            maaBluetoothService.b();
        }
    }

    protected final void j() {
        MaaBluetoothService maaBluetoothService = this.f11113a;
        if (maaBluetoothService != null) {
            maaBluetoothService.d();
        }
    }

    private final void e() {
        MaaBluetoothService maaBluetoothService = this.f11113a;
        if (maaBluetoothService != null) {
            maaBluetoothService.e();
        }
    }

    private final void k() {
        MaaBluetoothService maaBluetoothService = this.f11113a;
        if (maaBluetoothService != null) {
            maaBluetoothService.f();
        }
    }

    protected final ArrayList<MaaPrinterDevice> d(MaaPrinterDevice maaPrinterDevice) {
        j.c(maaPrinterDevice, "defaultPrinter");
        MaaBluetoothService maaBluetoothService = this.f11113a;
        ArrayList<BluetoothDevice> arrayListC = maaBluetoothService != null ? maaBluetoothService.c() : null;
        ArrayList<MaaPrinterDevice> arrayList = new ArrayList<>();
        if (arrayListC != null) {
            for (BluetoothDevice bluetoothDevice : arrayListC) {
                j.a((Object) bluetoothDevice, "device");
                if (!j.a((Object) bluetoothDevice.getAddress(), (Object) maaPrinterDevice.getAddress())) {
                    String name = bluetoothDevice.getName();
                    j.a((Object) name, "device.name");
                    String address = bluetoothDevice.getAddress();
                    j.a((Object) address, "device.address");
                    arrayList.add(new MaaPrinterDevice(name, address));
                }
            }
        }
        return arrayList;
    }

    protected final ArrayList<MaaPrinterDevice> e(MaaPrinterDevice maaPrinterDevice) {
        j.c(maaPrinterDevice, "defaultPrinter");
        MaaBluetoothService maaBluetoothService = this.f11113a;
        ArrayList<BluetoothDevice> arrayListC = maaBluetoothService != null ? maaBluetoothService.c() : null;
        ArrayList<MaaPrinterDevice> arrayList = new ArrayList<>();
        if (arrayListC != null) {
            for (BluetoothDevice bluetoothDevice : arrayListC) {
                j.a((Object) bluetoothDevice, "device");
                String name = bluetoothDevice.getName();
                j.a((Object) name, "device.name");
                String address = bluetoothDevice.getAddress();
                j.a((Object) address, "device.address");
                arrayList.add(new MaaPrinterDevice(name, address));
            }
        }
        return arrayList;
    }

    protected final void a(MaaPrinterDevice maaPrinterDevice, b bVar) {
        j.c(maaPrinterDevice, "device");
        j.c(bVar, "onSelectFromPairedListener");
        id.anteraja.printer.b.a.a(maaPrinterDevice.getName(), maaPrinterDevice.getAddress());
        e();
        bVar.a(maaPrinterDevice);
    }

    @Override // androidx.fragment.app.f, android.app.Activity
    protected void onPause() {
        super.onPause();
        e();
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        e();
        k();
        MaaBluetoothService maaBluetoothService = this.f11113a;
        if (maaBluetoothService != null) {
            maaBluetoothService.b(this);
        }
    }

    @Override // androidx.fragment.app.f, androidx.activity.b, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        j.c(permissions, "permissions");
        j.c(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 1004) {
            boolean z = true;
            if (!(grantResults.length == 0)) {
                int length = grantResults.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        z = false;
                        break;
                    } else {
                        if (grantResults[i] == -1) {
                            break;
                        } else {
                            i++;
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

    @Override // androidx.fragment.app.f, androidx.activity.b, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode != 1010) {
            return;
        }
        if (resultCode == -1) {
            if (g()) {
                return;
            }
            finish();
            return;
        }
        finish();
    }
}
