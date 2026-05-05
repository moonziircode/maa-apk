package id.anteraja.printer.sf;

import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;
import kotlin.text.n;

/* JADX INFO: renamed from: id.anteraja.a.a.f, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u001a\u0010\t\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002¨\u0006\u000f"}, d2 = {"Lid/anteraja/printer/sf/PairedBroadcastReceiver;", "Landroid/content/BroadcastReceiver;", "()V", "onReceive", BuildConfig.FLAVOR, "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "setPin", "device", "Landroid/bluetooth/BluetoothDevice;", "psw", BuildConfig.FLAVOR, "Companion", "printer_release"}, k = 1, mv = {1, 1, 15})
public final class PairedBroadcastReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f11138a = new a(null);

    /* JADX INFO: renamed from: id.anteraja.a.a.f$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lid/anteraja/printer/sf/PairedBroadcastReceiver$Companion;", BuildConfig.FLAVOR, "()V", "PIN_VALUE_0000", BuildConfig.FLAVOR, "PIN_VALUE_1234", "TAG", "printer_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        j.c(intent, "intent");
        if (j.a((Object) intent.getAction(), (Object) "android.bluetooth.device.action.PAIRING_REQUEST")) {
            BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
            StringUtil stringUtil = StringUtil.f11145a;
            if (bluetoothDevice == null) {
                j.a();
            }
            String name = stringUtil.a(bluetoothDevice.getName()) ? BuildConfig.FLAVOR : bluetoothDevice.getName();
            d.a.a.a("Paired_br").a("PairedBR :  " + name, new Object[0]);
            j.a((Object) name, "deviceName");
            if (!n.b(name, "106SPBU", false, 2, (Object) null) && !n.b(name, "SNBC", false, 2, (Object) null) && !n.b(name, "HD100", false, 2, (Object) null)) {
                if (!n.b(name, "SP20", false, 2, (Object) null) && !n.b(name, "SP12", false, 2, (Object) null)) {
                    if (AutoPairedUtils.f11114a.a(bluetoothDevice, "0000")) {
                        return;
                    }
                    a(bluetoothDevice, "1234");
                    return;
                }
                a(bluetoothDevice, "0000");
                return;
            }
            a(bluetoothDevice, "1234");
        }
    }

    private final void a(BluetoothDevice bluetoothDevice, String str) {
        if (bluetoothDevice != null) {
            AutoPairedUtils.f11114a.a(bluetoothDevice, str);
        }
    }
}
