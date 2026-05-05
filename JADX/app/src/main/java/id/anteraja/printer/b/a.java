package id.anteraja.printer.b;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothClass;
import android.bluetooth.BluetoothDevice;
import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.j;
import kotlin.text.n;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0006\u0010\u0002\u001a\u00020\u0001\u001a\u0006\u0010\u0003\u001a\u00020\u0001\u001a\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007\u001a\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\t2\u0006\u0010\n\u001a\u00020\u0001\u001a\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u0001\u001a\u0016\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u0001\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"DEFAULT_PRINTER_PREF_KEY", BuildConfig.FLAVOR, "getDefaultPrinterPref", "getMacDefaultPrinterPref", "isPrinterType", BuildConfig.FLAVOR, "device", "Landroid/bluetooth/BluetoothDevice;", "isValidBluetoothAddress", "Lkotlin/Pair;", "address", "setDefaultPrinterPref", BuildConfig.FLAVOR, "name", "setDefaultPrinterPrefV2", "printer_release"}, k = 2, mv = {1, 1, 15})
public final class a {
    public static final boolean a(BluetoothDevice bluetoothDevice) {
        j.c(bluetoothDevice, "device");
        BluetoothClass bluetoothClass = bluetoothDevice.getBluetoothClass();
        if (bluetoothClass == null) {
            return false;
        }
        int deviceClass = bluetoothClass.getDeviceClass();
        return deviceClass / 256 == 6 && deviceClass % 256 == 128;
    }

    public static final Pair<Boolean, String> a(String str) {
        j.c(str, "address");
        if (str.length() == 12) {
            str = kotlin.collections.j.a(n.c((CharSequence) str, 2), ":", null, null, 0, null, null, 62, null);
        }
        return new Pair<>(Boolean.valueOf(BluetoothAdapter.checkBluetoothAddress(str)), str);
    }

    public static final void a(String str, String str2) {
        j.c(str, "name");
        j.c(str2, "address");
        com.d.a.a.a.b("defaultPrinter", str + ',' + str2);
    }

    public static final void b(String str, String str2) {
        j.c(str, "name");
        j.c(str2, "address");
        if (n.a((CharSequence) str) && n.a((CharSequence) str2)) {
            com.d.a.a.a.b("defaultPrinter", BuildConfig.FLAVOR);
            return;
        }
        com.d.a.a.a.b("defaultPrinter", str + ',' + str2);
    }

    public static final String a() {
        String strA = com.d.a.a.a.a("defaultPrinter", BuildConfig.FLAVOR);
        j.a((Object) strA, "Prefs.getString(DEFAULT_PRINTER_PREF_KEY, \"\")");
        return strA;
    }

    public static final String b() {
        String strA = a();
        return strA.length() > 0 ? (String) n.a((CharSequence) strA, new char[]{','}, false, 0, 6, (Object) null).get(1) : BuildConfig.FLAVOR;
    }
}
