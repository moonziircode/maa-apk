package id.anteraja.printer.sf;

import android.bluetooth.BluetoothDevice;
import com.karumi.dexter.BuildConfig;
import d.a.a;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.j;
import kotlin.text.Charsets;

/* JADX INFO: renamed from: id.anteraja.a.a.a, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0018\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000fJ\u0016\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0004J\u0016\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\u0013"}, d2 = {"Lid/anteraja/printer/sf/AutoPairedUtils;", BuildConfig.FLAVOR, "()V", "autoPaire", BuildConfig.FLAVOR, "device", "Landroid/bluetooth/BluetoothDevice;", "psw", BuildConfig.FLAVOR, "cancelPairingUserInput", "createBond", "createRfcommSocket", "Landroid/bluetooth/BluetoothSocket;", "bluetoothDevice", "channel", BuildConfig.FLAVOR, "setPairingConfirmation", "confirm", "setPin", "printer_release"}, k = 1, mv = {1, 1, 15})
public final class AutoPairedUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AutoPairedUtils f11114a = new AutoPairedUtils();

    private AutoPairedUtils() {
    }

    public final boolean a(BluetoothDevice bluetoothDevice, String str) {
        j.c(bluetoothDevice, "device");
        j.c(str, "psw");
        try {
            Method declaredMethod = bluetoothDevice.getClass().getDeclaredMethod("setPin", byte[].class);
            j.a((Object) declaredMethod, "device.javaClass.getDecl…\", ByteArray::class.java)");
            byte[] bytes = str.getBytes(Charsets.f17438a);
            j.b(bytes, "(this as java.lang.String).getBytes(charset)");
            Object objInvoke = declaredMethod.invoke(bluetoothDevice, bytes);
            if (objInvoke != null) {
                return ((Boolean) objInvoke).booleanValue();
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
        } catch (Exception e) {
            a.a("printerLibrary").c("AutoPairedUtils setPin error " + e.getMessage(), new Object[0]);
            e.printStackTrace();
            return false;
        }
    }

    public final boolean a(BluetoothDevice bluetoothDevice) {
        j.c(bluetoothDevice, "device");
        try {
            Method method = bluetoothDevice.getClass().getMethod("createBond", new Class[0]);
            j.a((Object) method, "device.javaClass.getMethod(\"createBond\")");
            Object objInvoke = method.invoke(bluetoothDevice, new Object[0]);
            if (objInvoke != null) {
                return ((Boolean) objInvoke).booleanValue();
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
        } catch (Exception e) {
            a.a("printerLibrary").c("AutoPairedUtils createBond error " + e.getMessage(), new Object[0]);
            e.printStackTrace();
            return false;
        }
    }

    public final boolean a(BluetoothDevice bluetoothDevice, boolean z) {
        j.c(bluetoothDevice, "device");
        try {
            Method method = bluetoothDevice.getClass().getMethod("setPairingConfirmation", Boolean.TYPE);
            j.a((Object) method, "device.javaClass.getMeth…, java.lang.Boolean.TYPE)");
            Object objInvoke = method.invoke(bluetoothDevice, Boolean.valueOf(z));
            if (objInvoke != null) {
                return ((Boolean) objInvoke).booleanValue();
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
        } catch (Exception e) {
            a.a("printerLibrary").c("AutoPairedUtils setPairingConfirmation error " + e.getMessage(), new Object[0]);
            e.printStackTrace();
            return false;
        }
    }
}
