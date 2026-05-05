package id.anteraja.printer.sf;

import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import com.karumi.dexter.BuildConfig;
import d.a.a;
import id.anteraja.printer.i;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.text.n;

/* JADX INFO: renamed from: id.anteraja.a.a.d, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u0018\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\u0004J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\bJ\u0010\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004H\u0002J\u001a\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004H\u0002J\u0006\u0010\u0012\u001a\u00020\u0004J\u0018\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0004J\u0016\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0004J\u0006\u0010\u001c\u001a\u00020\u0006J\u000e\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0010\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\bH\u0002J\u0018\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#2\u0006\u0010$\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lid/anteraja/printer/sf/BluetoothUtils;", BuildConfig.FLAVOR, "()V", "TAG", BuildConfig.FLAVOR, "deviceIsPrinter", BuildConfig.FLAVOR, "device", "Landroid/bluetooth/BluetoothDevice;", "filterState", BuildConfig.FLAVOR, "binaryValue", "type", "getCodType", "Lid/anteraja/printer/sf/BluetoothDeviceType;", "getDeviceName", "macAddr", "defaultDeviceName", "getPrinterSeries", "printerAddr", "printer", "getSpPrinterTips", "spStateCode", "context", "Landroid/content/Context;", "getTwiceIntervalMS", BuildConfig.FLAVOR, "deviceName", "isSupportBluetooth", "isValidDevice", "matches", "bluetoothDevice", "setScanMode", BuildConfig.FLAVOR, "adapter", "Landroid/bluetooth/BluetoothAdapter;", "scanMode", "printer_release"}, k = 1, mv = {1, 1, 15})
public final class BluetoothUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final BluetoothUtils f11134a = new BluetoothUtils();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f11135b;

    static {
        String simpleName = BluetoothUtils.class.getSimpleName();
        j.a((Object) simpleName, "BluetoothUtils::class.java.simpleName");
        f11135b = simpleName;
    }

    private BluetoothUtils() {
    }

    public final boolean a() {
        return BluetoothAdapter.getDefaultAdapter() != null;
    }

    public final int a(String str, String str2) {
        j.c(str2, "type");
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.reverse();
        while (sb.length() < 8) {
            sb.append("0");
        }
        String string = sb.toString();
        j.a((Object) string, "sb.toString()");
        Objects.requireNonNull(string, "null cannot be cast to non-null type java.lang.String");
        char[] charArray = string.toCharArray();
        j.b(charArray, "(this as java.lang.String).toCharArray()");
        a.a(f11135b).a("buf0:" + charArray[0] + " buf1:" + charArray[1] + " buf2:" + charArray[2] + " buf3:" + charArray[3], new Object[0]);
        if (charArray[0] == '1') {
            return 22;
        }
        if (charArray[1] == '1') {
            return 23;
        }
        if (charArray[2] == '1') {
            return 24;
        }
        if (charArray[3] == '1') {
            return 21;
        }
        if (charArray[4] == '1') {
            return 25;
        }
        String string2 = sb.toString();
        j.a((Object) string2, "sb.toString()");
        Objects.requireNonNull(string2, "null cannot be cast to non-null type java.lang.String");
        String strSubstring = string2.substring(5);
        j.b(strSubstring, "(this as java.lang.String).substring(startIndex)");
        return j.a((Object) strSubstring, (Object) str2) ^ true ? 26 : -1;
    }

    public final long a(String str) {
        j.c(str, "deviceName");
        if (!StringUtil.f11145a.a(str)) {
            if (n.b(str, "SP12", false, 2, (Object) null)) {
                return 7000L;
            }
            if (n.b(str, "SNBC", false, 2, (Object) null) || n.b(str, "106SPBU", false, 2, (Object) null)) {
                return 700L;
            }
            if (n.b(str, "_BTP", false, 2, (Object) null) || n.b(str, "BTP", false, 2, (Object) null) || n.b(str, "3R20", false, 2, (Object) null) || n.b(str, "RPP", false, 2, (Object) null)) {
                return 50L;
            }
        }
        return 4000L;
    }

    public final String a(int i, Context context) {
        j.c(context, "context");
        switch (i) {
            case -1:
                String string = context.getString(i.a.p);
                j.a((Object) string, "context.getString(R.string.unknown_exception)");
                return string;
            case 0:
                String string2 = context.getString(i.a.e);
                j.a((Object) string2, "context.getString(R.string.ble_not_operation)");
                return string2;
            case 1:
                String string3 = context.getString(i.a.f11171b);
                j.a((Object) string3, "context.getString(R.string.ble_activation_failed)");
                return string3;
            case 2:
                String string4 = context.getString(i.a.f);
                j.a((Object) string4, "context.getString(R.string.ble_open_failed)");
                return string4;
            case 3:
                String string5 = context.getString(i.a.i);
                j.a((Object) string5, "context.getString(R.string.print_complete)");
                return string5;
            case 4:
                String string6 = context.getString(i.a.i);
                j.a((Object) string6, "context.getString(R.string.print_complete)");
                return string6;
            case 5:
                String string7 = context.getString(i.a.f11173d);
                j.a((Object) string7, "context.getString(R.string.ble_invalid_address)");
                return string7;
            case 6:
                String string8 = context.getString(i.a.f11172c);
                j.a((Object) string8, "context.getString(R.string.ble_connection_failed)");
                return string8;
            case 7:
                String string9 = context.getString(i.a.h);
                j.a((Object) string9, "context.getString(R.string.ble_write_exception)");
                return string9;
            case 8:
                String string10 = context.getString(i.a.g);
                j.a((Object) string10, "context.getString(R.string.ble_read_exception)");
                return string10;
            case 9:
                String string11 = context.getString(i.a.o);
                j.a((Object) string11, "context.getString(R.stri….tip_reconnect_bluetooth)");
                return string11;
            default:
                switch (i) {
                    case 21:
                        String string12 = context.getString(i.a.n);
                        j.a((Object) string12, "context.getString(R.string.tip_low_battery_title)");
                        return string12;
                    case 22:
                        String string13 = context.getString(i.a.k);
                        j.a((Object) string13, "context.getString(R.string.print_lacking_paper)");
                        return string13;
                    case 23:
                        String string14 = context.getString(i.a.l);
                        j.a((Object) string14, "context.getString(R.string.print_paper_open)");
                        return string14;
                    case 24:
                        String string15 = context.getString(i.a.j);
                        j.a((Object) string15, "context.getString(R.string.print_core_overheat)");
                        return string15;
                    case 25:
                        String string16 = context.getString(i.a.f11170a);
                        j.a((Object) string16, "context.getString(R.string.already_in_print)");
                        return string16;
                    case 26:
                        String string17 = context.getString(i.a.m);
                        j.a((Object) string17, "context.getString(R.string.switch_paper)");
                        return string17;
                    default:
                        return BuildConfig.FLAVOR;
                }
        }
    }
}
