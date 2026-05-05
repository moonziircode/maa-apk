package id.anteraja.printer;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.Intent;
import android.os.Build;
import androidx.appcompat.app.d;
import com.karumi.dexter.BuildConfig;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;
import kotlin.text.n;

/* JADX INFO: renamed from: id.anteraja.a.b, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u0018\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\fH\u0002J\b\u0010\r\u001a\u00020\u0006H\u0002J\b\u0010\u000e\u001a\u00020\u0006H\u0004R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lid/anteraja/printer/BluetoothPrinterExecuteActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "bluetoothAdapter", "Landroid/bluetooth/BluetoothAdapter;", "createBluetoothBond", BuildConfig.FLAVOR, "address", BuildConfig.FLAVOR, "getPairedDevices", "Ljava/util/ArrayList;", "Landroid/bluetooth/BluetoothDevice;", "Lkotlin/collections/ArrayList;", "isDefaultPrinterBluetoothNoNeedPairing", "isDeviceNotLollipopOrNoNeedPairing", "Companion", "printer_release"}, k = 1, mv = {1, 1, 15})
public abstract class BluetoothPrinterExecuteActivity extends d {
    public static final a f = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BluetoothAdapter f11148a = BluetoothAdapter.getDefaultAdapter();

    /* JADX INFO: renamed from: id.anteraja.a.b$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lid/anteraja/printer/BluetoothPrinterExecuteActivity$Companion;", BuildConfig.FLAVOR, "()V", "REQUEST_ENABLE_BT_CODE", BuildConfig.FLAVOR, "printer_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    protected final boolean f() {
        if (Build.VERSION.SDK_INT > 22) {
            return true;
        }
        if (id.anteraja.printer.b.a.b().length() == 0) {
            return true;
        }
        return a();
    }

    private final boolean a() {
        BluetoothAdapter bluetoothAdapter = this.f11148a;
        if (bluetoothAdapter != null) {
            if (bluetoothAdapter.isEnabled()) {
                for (BluetoothDevice bluetoothDevice : b()) {
                    j.a((Object) bluetoothDevice, "device");
                    String address = bluetoothDevice.getAddress();
                    j.a((Object) address, "device.address");
                    Objects.requireNonNull(address, "null cannot be cast to non-null type kotlin.CharSequence");
                    String string = n.b((CharSequence) address).toString();
                    String strB = id.anteraja.printer.b.a.b();
                    Objects.requireNonNull(strB, "null cannot be cast to non-null type kotlin.CharSequence");
                    if (j.a((Object) string, (Object) n.b((CharSequence) strB).toString())) {
                        return true;
                    }
                }
                Objects.requireNonNull(id.anteraja.printer.b.a.b(), "null cannot be cast to non-null type kotlin.CharSequence");
                return !a(n.b((CharSequence) r0).toString());
            }
            startActivityForResult(new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"), 1010);
        }
        return true;
    }

    private final ArrayList<BluetoothDevice> b() {
        ArrayList<BluetoothDevice> arrayList = new ArrayList<>();
        BluetoothAdapter bluetoothAdapter = this.f11148a;
        Set<BluetoothDevice> bondedDevices = bluetoothAdapter != null ? bluetoothAdapter.getBondedDevices() : null;
        if (bondedDevices != null) {
            for (Object obj : bondedDevices) {
                BluetoothDevice bluetoothDevice = (BluetoothDevice) obj;
                j.a((Object) bluetoothDevice, "it");
                if (id.anteraja.printer.b.a.a(bluetoothDevice)) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    private final boolean a(String str) {
        BluetoothAdapter bluetoothAdapter = this.f11148a;
        BluetoothDevice remoteDevice = bluetoothAdapter != null ? bluetoothAdapter.getRemoteDevice(str) : null;
        if (remoteDevice != null) {
            return remoteDevice.createBond();
        }
        return false;
    }
}
