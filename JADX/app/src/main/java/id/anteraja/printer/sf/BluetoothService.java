package id.anteraja.printer.sf;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothSocket;
import android.content.Context;
import android.content.IntentFilter;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.SparseArray;
import android.widget.Toast;
import com.karumi.dexter.BuildConfig;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.s;
import kotlin.text.Regex;
import kotlin.text.n;

/* JADX INFO: renamed from: id.anteraja.a.a.c, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0010\u0018\u0000 P2\u00020\u0001:\u0002PQB\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\bJ\b\u0010$\u001a\u00020\u0006H\u0002J\u0006\u0010%\u001a\u00020\u0006J\b\u0010&\u001a\u00020\u0006H\u0002J\u0006\u0010'\u001a\u00020\u0006J\b\u0010(\u001a\u00020\"H\u0002J\u0006\u0010)\u001a\u00020\u0006J\u0006\u0010*\u001a\u00020\u0006J\u0010\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\bH\u0002J\u0017\u0010.\u001a\u0004\u0018\u00010,2\u0006\u0010#\u001a\u00020\bH\u0002¢\u0006\u0002\u0010/J(\u00100\u001a\u00020,2\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u00020,2\u0006\u00104\u001a\u00020,2\u0006\u00105\u001a\u00020,H\u0002J\b\u00106\u001a\u000202H\u0002J\u0006\u00107\u001a\u00020\u0006J\u000e\u00108\u001a\u00020\"2\u0006\u00109\u001a\u00020:J\u000e\u0010;\u001a\u00020\"2\u0006\u0010\u0019\u001a\u00020\u001bJ\u000e\u0010<\u001a\u00020\"2\u0006\u0010\u001c\u001a\u00020\u001dJ\u0006\u0010=\u001a\u00020\u0006J\u0018\u0010>\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\b2\u0006\u0010?\u001a\u00020\bJ\u0018\u0010@\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\b2\u0006\u0010A\u001a\u000202J\u0018\u0010@\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\b2\u0006\u0010A\u001a\u00020,J(\u0010@\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\b2\u000e\u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0B2\u0006\u0010C\u001a\u00020\u0006J\u0010\u0010D\u001a\u00020\u00062\u0006\u0010E\u001a\u00020\u0006H\u0002J\u000e\u0010F\u001a\u00020\"2\u0006\u0010\u0019\u001a\u00020\u001bJ\u000e\u0010G\u001a\u00020\"2\u0006\u0010\u001c\u001a\u00020\u001dJ\u0006\u0010H\u001a\u00020\"J\u000e\u0010I\u001a\u00020\"2\u0006\u00109\u001a\u00020:J\b\u0010J\u001a\u00020\u0006H\u0002J\u000e\u0010K\u001a\u00020\u00062\u0006\u0010L\u001a\u000202J\u0010\u0010M\u001a\u00020\u00062\u0006\u0010N\u001a\u000202H\u0002J\u0010\u0010M\u001a\u00020\u00062\u0006\u0010O\u001a\u00020,H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006R"}, d2 = {"Lid/anteraja/printer/sf/BluetoothService;", BuildConfig.FLAVOR, "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "adapterEnableState", BuildConfig.FLAVOR, "firmwareVersion", BuildConfig.FLAVOR, "mAdapter", "Landroid/bluetooth/BluetoothAdapter;", "kotlin.jvm.PlatformType", "mBluetoothDevice", "Landroid/bluetooth/BluetoothDevice;", "mConnentSocket", "mContext", "mInStream", "Ljava/io/InputStream;", "mIsPrinting", "mOutStream", "Ljava/io/OutputStream;", "mReceiver", "Landroid/content/BroadcastReceiver;", "mSocket", "Landroid/bluetooth/BluetoothSocket;", "onBluetoothServiceListener", "Landroid/util/SparseArray;", "Lid/anteraja/printer/sf/OnBluetoothServiceListener;", "onScanDeviceListener", "Lid/anteraja/printer/sf/OnScanDeviceListener;", "printerModel", "startTime", BuildConfig.FLAVOR, "createBond", BuildConfig.FLAVOR, "addr", "disableBluetooth", "doDiscovery", "enableBluetooth", "flush", "initmReceiver", "isEnable", "isPrinting", "open", BuildConfig.FLAVOR, "macAddr", "openResult", "(Ljava/lang/String;)Ljava/lang/Integer;", "read", "data", BuildConfig.FLAVOR, "offset", "len", "timeout", "readInputBytes", "realClose", "registerAutoPairedReceiver", "activity", "Landroid/app/Activity;", "removeOnBluetoothServiceListener", "removeOnScanDeviceListener", "reset", "sendBig5Data", "request", "sendData", "command", BuildConfig.FLAVOR, "isWantClose", "setEnable", "enable", "setOnBluetoothServiceListener", "setOnScanDeviceListener", "stopDiscovering", "unRegisterAutoPairedReceiver", "wakenPrinter", "write", "out", "writeToOutputStream", "buffer", "value", "Companion", "PrintTask", "printer_release"}, k = 1, mv = {1, 1, 15})
public final class BluetoothService {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f11123a = new a(null);
    private static final UUID o = UUID.fromString("00001101-0000-1000-8000-00805F9B34FB");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f11124b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private BluetoothSocket f11126d;
    private InputStream e;
    private OutputStream f;
    private boolean g;
    private boolean h;
    private boolean i;
    private BluetoothDevice j;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final BluetoothAdapter f11125c = BluetoothAdapter.getDefaultAdapter();
    private String k = BuildConfig.FLAVOR;
    private String l = BuildConfig.FLAVOR;
    private final SparseArray<OnBluetoothServiceListener> m = new SparseArray<>();
    private final SparseArray<Object> n = new SparseArray<>();

    /* JADX INFO: renamed from: id.anteraja.a.a.c$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lid/anteraja/printer/sf/BluetoothService$Companion;", BuildConfig.FLAVOR, "()V", "ELECTRONIC_WAYBILL", BuildConfig.FLAVOR, "INVOICES", "READ_FAILED", BuildConfig.FLAVOR, "RECEIPT", "SPP_UUID", "Ljava/util/UUID;", "kotlin.jvm.PlatformType", "TAG", "printer_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public BluetoothService(Context context) {
        this.f11124b = context;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getH() {
        return this.h;
    }

    private final boolean a(boolean z) {
        return z ? e() : f();
    }

    private final boolean e() {
        BluetoothAdapter bluetoothAdapter = this.f11125c;
        j.a((Object) bluetoothAdapter, "mAdapter");
        if (bluetoothAdapter.getState() == 12) {
            return true;
        }
        this.g = false;
        if (!this.f11125c.enable()) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        while (System.currentTimeMillis() - jCurrentTimeMillis < 3000) {
            if (this.g) {
                return true;
            }
        }
        return false;
    }

    private final boolean f() {
        BluetoothAdapter bluetoothAdapter = this.f11125c;
        j.a((Object) bluetoothAdapter, "mAdapter");
        if (bluetoothAdapter.getState() != 10) {
            this.g = true;
            if (!this.f11125c.disable()) {
                return false;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            while (System.currentTimeMillis() - jCurrentTimeMillis < 5000) {
                if (!this.g) {
                }
            }
            return false;
        }
        return true;
    }

    public final synchronized boolean b() {
        boolean z;
        z = false;
        if (this.f11126d != null) {
            OutputStream outputStream = this.f;
            if (outputStream != null) {
                if (outputStream == null) {
                    try {
                        j.a();
                    } catch (IOException e) {
                        d.a.a.a("printerLibrary").c("BluetoothService realClose error " + e.getMessage(), new Object[0]);
                        e.printStackTrace();
                    }
                }
                outputStream.flush();
                try {
                    OutputStream outputStream2 = this.f;
                    if (outputStream2 == null) {
                        j.a();
                    }
                    outputStream2.close();
                } catch (IOException e2) {
                    d.a.a.a("printerLibrary").c("BluetoothService realClose error " + e2.getMessage(), new Object[0]);
                    e2.printStackTrace();
                }
                this.f = (OutputStream) null;
            }
            InputStream inputStream = this.e;
            if (inputStream != null) {
                if (inputStream == null) {
                    try {
                        j.a();
                    } catch (IOException e3) {
                        d.a.a.a("printerLibrary").c("BluetoothService realClose error " + e3.getMessage(), new Object[0]);
                        e3.printStackTrace();
                    }
                }
                inputStream.reset();
                try {
                    InputStream inputStream2 = this.e;
                    if (inputStream2 == null) {
                        j.a();
                    }
                    inputStream2.close();
                } catch (IOException e4) {
                    d.a.a.a("printerLibrary").c("BluetoothService realClose error " + e4.getMessage(), new Object[0]);
                    e4.printStackTrace();
                }
                this.e = (InputStream) null;
            }
            try {
                BluetoothSocket bluetoothSocket = this.f11126d;
                if (bluetoothSocket == null) {
                    j.a();
                }
                bluetoothSocket.close();
            } catch (IOException e5) {
                d.a.a.a("printerLibrary").c("BluetoothService realClose error " + e5.getMessage(), new Object[0]);
                e5.printStackTrace();
            }
            this.f11126d = (BluetoothSocket) null;
            this.h = false;
            this.i = false;
            z = true;
        }
        return z;
    }

    public final synchronized boolean c() {
        boolean z;
        z = false;
        if (this.f11126d != null) {
            OutputStream outputStream = this.f;
            if (outputStream != null) {
                if (outputStream == null) {
                    try {
                        j.a();
                        outputStream.flush();
                    } catch (IOException e) {
                        d.a.a.a("printerLibrary").c("BluetoothService flush error " + e.getMessage(), new Object[0]);
                        e.printStackTrace();
                    }
                } else {
                    outputStream.flush();
                }
            }
            z = true;
        }
        return z;
    }

    private final boolean a(int i) {
        return b(new byte[]{(byte) i});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean b(byte[] bArr) {
        BluetoothSocket bluetoothSocket = this.f11126d;
        if (bluetoothSocket == null) {
            return false;
        }
        if (bluetoothSocket == null) {
            try {
                j.a();
            } catch (IOException e) {
                d.a.a.a("printerLibrary").c("BluetoothService writeToOutputStream error " + e.getMessage(), new Object[0]);
                e.printStackTrace();
                return false;
            }
        }
        bluetoothSocket.getOutputStream().write(bArr);
        BluetoothSocket bluetoothSocket2 = this.f11126d;
        if (bluetoothSocket2 == null) {
            j.a();
        }
        bluetoothSocket2.getOutputStream().flush();
        return true;
    }

    public final synchronized boolean a(byte[] bArr) {
        boolean z;
        OutputStream outputStream;
        j.c(bArr, "out");
        z = false;
        if (this.f11126d != null && (outputStream = this.f) != null) {
            if (outputStream == null) {
                try {
                    j.a();
                } catch (IOException e) {
                    d.a.a.a("printerLibrary").c("BluetoothService write error " + e.getMessage(), new Object[0]);
                    e.printStackTrace();
                }
            }
            outputStream.write(bArr, 0, bArr.length);
            d.a.a.a("BluetoothService").a("To write data into the outputStream", new Object[0]);
            z = true;
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final byte[] g() {
        byte[] bArr = new byte[4];
        try {
            bArr[2] = -1;
            int i = 0;
            while (i < 4) {
                InputStream inputStream = this.e;
                if (inputStream == null) {
                    j.a();
                }
                i += inputStream.read(bArr, i, 4 - i);
                d.a.a.a("BluetoothService").a(String.valueOf((int) bArr[0]) + " " + String.valueOf((int) bArr[1]) + " " + String.valueOf((int) bArr[2]) + " " + String.valueOf((int) bArr[3]), new Object[0]);
            }
            d.a.a.a("BluetoothService").a("read complete:" + ((int) bArr[0]) + " " + ((int) bArr[1]) + " " + ((int) bArr[2]) + " " + ((int) bArr[3]), new Object[0]);
        } catch (Exception e) {
            d.a.a.a("printerLibrary").c("BluetoothService readInputBytes error " + e.getMessage(), new Object[0]);
            e.printStackTrace();
        }
        return bArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean h() {
        BluetoothDevice bluetoothDevice = this.j;
        if (bluetoothDevice == null) {
            j.a();
        }
        boolean zA = n.a("SP1201", bluetoothDevice.getName(), true) ? a(32) : b(new byte[]{0, 0});
        try {
            Thread.sleep(300L);
        } catch (InterruptedException e) {
            d.a.a.a("printerLibrary").c("BluetoothService wakenPrinter error " + e.getMessage(), new Object[0]);
            e.printStackTrace();
            Thread.currentThread().interrupt();
        }
        return zA;
    }

    public final boolean d() {
        return b(new byte[]{27, 64});
    }

    private final synchronized int b(String str) {
        if (!this.i) {
            this.i = false;
            BluetoothDevice remoteDevice = this.f11125c.getRemoteDevice(str);
            this.j = remoteDevice;
            if (remoteDevice == null) {
                return 5;
            }
            if (remoteDevice == null) {
                try {
                    j.a();
                } catch (Exception e) {
                    d.a.a.a("printerLibrary").c("BluetoothService open error " + e.getMessage(), new Object[0]);
                    e.printStackTrace();
                    return 9;
                }
            }
            if (remoteDevice.getBondState() == 10) {
                a(str);
            }
            try {
                BluetoothDevice bluetoothDevice = this.j;
                if (bluetoothDevice == null) {
                    j.a();
                }
                this.f11126d = bluetoothDevice.createRfcommSocketToServiceRecord(o);
                d.a.a.a("BluetoothService").a("Create socket", new Object[0]);
                try {
                    BluetoothSocket bluetoothSocket = this.f11126d;
                    if (bluetoothSocket != null) {
                        bluetoothSocket.connect();
                    }
                    d.a.a.a("BluetoothService").a("Connect socket", new Object[0]);
                    try {
                        BluetoothSocket bluetoothSocket2 = this.f11126d;
                        this.f = bluetoothSocket2 != null ? bluetoothSocket2.getOutputStream() : null;
                        d.a.a.a("BluetoothService").a("Get outputStream", new Object[0]);
                        try {
                            d.a.a.a("BluetoothService").a("Get inputStream", new Object[0]);
                            BluetoothSocket bluetoothSocket3 = this.f11126d;
                            this.e = bluetoothSocket3 != null ? bluetoothSocket3.getInputStream() : null;
                            try {
                                Thread.sleep(100L);
                            } catch (InterruptedException e2) {
                                d.a.a.a("printerLibrary").c("BluetoothService open error " + e2.getMessage(), new Object[0]);
                                e2.printStackTrace();
                                Thread.currentThread().interrupt();
                            }
                            this.i = true;
                        } catch (IOException e3) {
                            d.a.a.a("printerLibrary").c("BluetoothService open error " + e3.getMessage(), new Object[0]);
                            e3.printStackTrace();
                            try {
                                BluetoothSocket bluetoothSocket4 = this.f11126d;
                                if (bluetoothSocket4 == null) {
                                    return 8;
                                }
                                bluetoothSocket4.close();
                                return 8;
                            } catch (IOException e4) {
                                d.a.a.a("printerLibrary").c("BluetoothService open error " + e4.getMessage(), new Object[0]);
                                e4.printStackTrace();
                                this.e = (InputStream) null;
                                this.f11126d = (BluetoothSocket) null;
                                return 8;
                            }
                        }
                    } catch (IOException e5) {
                        d.a.a.a("printerLibrary").c("BluetoothService open error " + e5.getMessage(), new Object[0]);
                        e5.printStackTrace();
                        try {
                            BluetoothSocket bluetoothSocket5 = this.f11126d;
                            if (bluetoothSocket5 == null) {
                                return 7;
                            }
                            bluetoothSocket5.close();
                            return 7;
                        } catch (IOException e6) {
                            this.f = (OutputStream) null;
                            this.f11126d = (BluetoothSocket) null;
                            d.a.a.a("printerLibrary").c("BluetoothService open error " + e6.getMessage(), new Object[0]);
                            e6.printStackTrace();
                            return 7;
                        }
                    }
                } catch (IOException e7) {
                    d.a.a.a("printerLibrary").c("BluetoothService open error " + e7.getMessage(), new Object[0]);
                    e7.printStackTrace();
                    try {
                        BluetoothSocket bluetoothSocket6 = this.f11126d;
                        if (bluetoothSocket6 != null) {
                            bluetoothSocket6.close();
                        }
                    } catch (IOException e8) {
                        this.f11126d = (BluetoothSocket) null;
                        d.a.a.a("printerLibrary").c("BluetoothService open error " + e8.getMessage(), new Object[0]);
                        e8.printStackTrace();
                    }
                    return 9;
                }
            } catch (Exception e9) {
                d.a.a.a("printerLibrary").c("BluetoothService open error " + e9.getMessage(), new Object[0]);
                e9.printStackTrace();
                this.f11126d = (BluetoothSocket) null;
                return 2;
            }
        }
        return 10;
    }

    public final void a(String str, List<String> list, boolean z) {
        j.c(list, "request");
        new b(str, z).execute(list);
    }

    /* JADX INFO: renamed from: id.anteraja.a.a.c$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"id/anteraja/printer/sf/BluetoothService$createBond$thread$1", "Ljava/lang/Thread;", "run", BuildConfig.FLAVOR, "printer_release"}, k = 1, mv = {1, 1, 15})
    public static final class c extends Thread {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f11133b;

        c(String str) {
            this.f11133b = str;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            BluetoothDevice remoteDevice = BluetoothService.this.f11125c.getRemoteDevice(this.f11133b);
            AutoPairedUtils autoPairedUtils = AutoPairedUtils.f11114a;
            j.a((Object) remoteDevice, "device");
            autoPairedUtils.a(remoteDevice);
            AutoPairedUtils.f11114a.a(remoteDevice, false);
            try {
                Thread.sleep(10L);
            } catch (InterruptedException e) {
                d.a.a.a("printerLibrary").c("BluetoothService createBond error " + e.getMessage(), new Object[0]);
                e.printStackTrace();
                Thread.currentThread().interrupt();
            }
        }
    }

    public final void a(String str) {
        if (BluetoothAdapter.checkBluetoothAddress(str)) {
            c cVar = new c(str);
            PairedBroadcastReceiver pairedBroadcastReceiver = new PairedBroadcastReceiver();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.bluetooth.device.action.PAIRING_REQUEST");
            Context context = this.f11124b;
            if (context == null) {
                j.a();
            }
            PairedBroadcastReceiver pairedBroadcastReceiver2 = pairedBroadcastReceiver;
            context.registerReceiver(pairedBroadcastReceiver2, intentFilter);
            cVar.start();
            Context context2 = this.f11124b;
            if (context2 == null) {
                j.a();
            }
            context2.registerReceiver(pairedBroadcastReceiver2, intentFilter);
            return;
        }
        d.a.a.a("BluetoothService").a("addr is invalid", new Object[0]);
        if (this.m.size() > 0) {
            int size = this.m.size();
            for (int i = 0; i < size; i++) {
                try {
                    OnBluetoothServiceListener onBluetoothServiceListener = this.m.get(this.m.keyAt(i));
                    if (onBluetoothServiceListener != null) {
                        onBluetoothServiceListener.a(5);
                    }
                } catch (Exception e) {
                    d.a.a.a("printerLibrary").c("BluetoothService createBond error " + e.getMessage(), new Object[0]);
                    e.printStackTrace();
                }
            }
        }
    }

    public final void a(OnBluetoothServiceListener onBluetoothServiceListener) {
        j.c(onBluetoothServiceListener, "onBluetoothServiceListener");
        this.m.put(onBluetoothServiceListener.hashCode(), onBluetoothServiceListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Integer c(String str) {
        if (!a(true)) {
            d.a.a.a("BluetoothService").a("Start the bluetooth function failure", new Object[0]);
            return 1;
        }
        int iB = b(str);
        if (iB == 10) {
            return null;
        }
        d.a.a.a("BluetoothService").a("Bluetooth serial port connection failure", new Object[0]);
        return Integer.valueOf(iB);
    }

    /* JADX INFO: renamed from: id.anteraja.a.a.c$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0007\b\u0082\u0004\u0018\u00002\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001:\u00011B\u0011\b\u0016\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006B\u0019\b\u0016\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ'\u0010\u0011\u001a\u0004\u0018\u00010\u00032\u0016\u0010\u0012\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00020\u0013\"\u0004\u0018\u00010\u0002H\u0014¢\u0006\u0002\u0010\u0014J\u001d\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u0005H\u0002¢\u0006\u0002\u0010\u0017J\b\u0010\u0018\u001a\u00020\u0005H\u0002J\b\u0010\u0019\u001a\u00020\u0005H\u0002J\u0017\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0003H\u0014¢\u0006\u0002\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0003H\u0014¢\u0006\u0002\u0010\u001dJ\b\u0010\u001f\u001a\u00020\u001bH\u0014J%\u0010 \u001a\u00020\u001b2\u0016\u0010!\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00030\u0013\"\u0004\u0018\u00010\u0003H\u0014¢\u0006\u0002\u0010\"J&\u0010#\u001a\u00020\u00032\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\bH\u0002J \u0010)\u001a\u00020\b2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u00032\u0006\u0010-\u001a\u00020\u0003H\u0002J\u0018\u0010.\u001a\u00020\b2\u0006\u0010/\u001a\u00020+2\u0006\u00100\u001a\u00020\u0003H\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lid/anteraja/printer/sf/BluetoothService$PrintTask;", "Landroid/os/AsyncTask;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "addr", BuildConfig.FLAVOR, "(Lid/anteraja/printer/sf/BluetoothService;Ljava/lang/String;)V", "isWantClose", BuildConfig.FLAVOR, "(Lid/anteraja/printer/sf/BluetoothService;Ljava/lang/String;Z)V", "deskHI", "getDeskHI", "()Ljava/lang/String;", "mConnTimeOutRunnable", "Ljava/lang/Runnable;", "mHandler", "Landroid/os/Handler;", "doInBackground", "params", BuildConfig.FLAVOR, "([Ljava/lang/Object;)Ljava/lang/Integer;", "getDeskFirmwareVersion", "deskMsg", "(Ljava/lang/String;)[Ljava/lang/String;", "getFirmwareVersion", "getPrinterModel", "onCancelled", BuildConfig.FLAVOR, "result", "(Ljava/lang/Integer;)V", "onPostExecute", "onPreExecute", "onProgressUpdate", "values", "([Ljava/lang/Integer;)V", "printListData", "tempParam", "Ljava/util/ArrayList;", "intervalMS", BuildConfig.FLAVOR, "isSP12", "readTimeOut", "bytes", BuildConfig.FLAVOR, "dateLin", "timeOut", "sppWrite", "data", "dataLen", "MyRunnableClass", "printer_release"}, k = 1, mv = {1, 1, 15})
    private final class b extends AsyncTask<Object, Integer, Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Handler f11128b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f11129c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f11130d;
        private Runnable e = new a();

        /* JADX INFO: renamed from: id.anteraja.a.a.c$b$a */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lid/anteraja/printer/sf/BluetoothService$PrintTask$MyRunnableClass;", "Ljava/lang/Runnable;", "(Lid/anteraja/printer/sf/BluetoothService$PrintTask;)V", "run", BuildConfig.FLAVOR, "printer_release"}, k = 1, mv = {1, 1, 15})
        public final class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (BluetoothService.this.i) {
                    return;
                }
                b.this.cancel(true);
            }
        }

        public b(String str, boolean z) {
            this.f11130d = true;
            this.f11129c = str;
            this.f11130d = z;
        }

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            super.onPreExecute();
            BluetoothService.this.h = true;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v55, types: [T, java.lang.Object, java.lang.String] */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer doInBackground(Object... objArr) {
            String name;
            int i;
            Looper mainLooper;
            j.c(objArr, "params");
            if (BluetoothUtils.f11134a.a()) {
                try {
                    Context context = BluetoothService.this.f11124b;
                    if (context != null && (mainLooper = context.getMainLooper()) != null) {
                        Handler handler = new Handler(mainLooper);
                        this.f11128b = handler;
                        handler.postDelayed(this.e, 4000L);
                    }
                } catch (Exception e) {
                    d.a.a.a("printerLibrary").c("BluetoothService doInBackground error " + e.getMessage(), new Object[0]);
                    e.printStackTrace();
                }
                Integer numC = (Integer) null;
                String str = this.f11129c;
                if (str != null) {
                    numC = BluetoothService.this.c(str);
                }
                Integer num = numC;
                try {
                    Handler handler2 = this.f11128b;
                    if (handler2 == null) {
                        j.a();
                    }
                    handler2.removeCallbacks(this.e);
                    this.f11128b = (Handler) null;
                } catch (Exception e2) {
                    d.a.a.a("printerLibrary").c("BluetoothService doInBackground error " + e2.getMessage(), new Object[0]);
                    e2.printStackTrace();
                }
                if (num != null) {
                    return num;
                }
                StringUtil stringUtil = StringUtil.f11145a;
                BluetoothDevice bluetoothDevice = BluetoothService.this.j;
                if (stringUtil.a(bluetoothDevice != null ? bluetoothDevice.getName() : null)) {
                    name = BuildConfig.FLAVOR;
                } else {
                    BluetoothDevice bluetoothDevice2 = BluetoothService.this.j;
                    name = bluetoothDevice2 != null ? bluetoothDevice2.getName() : null;
                }
                boolean zB = name != null ? n.b(name, "SP12", false, 2, (Object) null) : false;
                boolean zB2 = name != null ? n.b(name, "106SPBU", false, 2, (Object) null) : false;
                boolean zB3 = name != null ? n.b(name, "SNBC", false, 2, (Object) null) : false;
                try {
                    BluetoothService.this.h();
                } catch (InterruptedException e3) {
                    d.a.a.a("printerLibrary").c("BluetoothService doInBackground error " + e3.getMessage(), new Object[0]);
                    e3.printStackTrace();
                    Thread.currentThread().interrupt();
                }
                if (!BluetoothService.this.h()) {
                    return 9;
                }
                Thread.sleep((zB2 || zB3) ? 100L : 1000L);
                if (zB) {
                    if (BluetoothService.this.b(new byte[]{29, -103})) {
                        byte[] bArrG = BluetoothService.this.g();
                        try {
                            s.d dVar = new s.d();
                            ?? binaryString = Integer.toBinaryString(bArrG[2]);
                            j.a((Object) binaryString, "Integer.toBinaryString(\n…                        )");
                            dVar.f17401a = binaryString;
                            d.a.a.a("BluetoothService").a("binaryValue" + ((String) dVar.f17401a), new Object[0]);
                            int iA = BluetoothUtils.f11134a.a((String) dVar.f17401a, "110");
                            if (iA != -1) {
                                return Integer.valueOf(iA);
                            }
                        } catch (Exception e4) {
                            d.a.a.a("printerLibrary").c("BluetoothService doInBackground error " + e4.getMessage(), new Object[0]);
                            e4.printStackTrace();
                            return -1;
                        }
                    } else {
                        d.a.a.a("BluetoothService").a("write data to device exception...", new Object[0]);
                        return 9;
                    }
                }
                if (name != null && n.b(name, "SP20", false, 2, (Object) null)) {
                    BluetoothService.this.b(new byte[]{29, -104, 0});
                }
                try {
                    if (zB2 || zB3) {
                        String[] strArrA = a(a());
                        if (strArrA == null || strArrA.length < 2) {
                            BluetoothService.this.k = BuildConfig.FLAVOR;
                            BluetoothService bluetoothService = BluetoothService.this;
                            if (name == null) {
                                j.a();
                            }
                            bluetoothService.l = name;
                        } else {
                            BluetoothService.this.k = strArrA[1];
                            BluetoothService.this.l = strArrA[0];
                        }
                    } else if (zB) {
                        BluetoothService.this.k = BuildConfig.FLAVOR;
                        BluetoothService bluetoothService2 = BluetoothService.this;
                        if (name == null) {
                            j.a();
                        }
                        bluetoothService2.l = name;
                    } else {
                        BluetoothService.this.k = b();
                        BluetoothService.this.l = c();
                    }
                    d.a.a.a("TAG").a("打印机型号 printerModel：" + BluetoothService.this.l, new Object[0]);
                    d.a.a.a("TAG").a("固件版本号 firmwareVersion：" + BluetoothService.this.k, new Object[0]);
                } catch (Exception e5) {
                    d.a.a.a("printerLibrary").c("BluetoothService doInBackground error " + e5.getMessage(), new Object[0]);
                    e5.printStackTrace();
                }
                if (BluetoothService.this.d()) {
                    if (objArr[0] instanceof byte[]) {
                        BluetoothService bluetoothService3 = BluetoothService.this;
                        Object obj = objArr[0];
                        if (obj == null) {
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.ByteArray");
                        }
                        if (!bluetoothService3.a((byte[]) obj)) {
                            return 4;
                        }
                    } else if (objArr[0] instanceof ArrayList) {
                        Object obj2 = objArr[0];
                        if (obj2 == null) {
                            throw new TypeCastException("null cannot be cast to non-null type java.util.ArrayList<*>");
                        }
                        ArrayList<String> arrayList = (ArrayList) obj2;
                        if ((!arrayList.isEmpty()) && (arrayList.get(0) instanceof String)) {
                            BluetoothUtils bluetoothUtils = BluetoothUtils.f11134a;
                            if (name == null) {
                                name = "UNKNOWN";
                            }
                            long jA = bluetoothUtils.a(name);
                            if (arrayList != null) {
                                return Integer.valueOf(a(arrayList, jA, zB));
                            }
                            throw new TypeCastException("null cannot be cast to non-null type java.util.ArrayList<kotlin.String>");
                        }
                    }
                    i = 3;
                } else {
                    i = 9;
                }
                return Integer.valueOf(i);
            }
            d.a.a.a("BluetoothService").a("Does not support bluetooth operation", new Object[0]);
            return 0;
        }

        private final int a(ArrayList<String> arrayList, long j, boolean z) {
            int size = arrayList.size();
            byte[] bArr = new byte[0];
            for (int i = 0; i < size; i++) {
                long j2 = j / 2;
                publishProgress(1, Integer.valueOf(i), Integer.valueOf(size), Integer.valueOf(Integer.parseInt(String.valueOf(j2))));
                String str = arrayList.get(i);
                j.a((Object) str, "tempParam[x]");
                String str2 = str;
                if (!StringUtil.f11145a.a(str2)) {
                    try {
                        Charset charsetForName = Charset.forName("GBK");
                        j.b(charsetForName, "Charset.forName(charsetName)");
                        if (str2 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                        }
                        byte[] bytes = str2.getBytes(charsetForName);
                        j.b(bytes, "(this as java.lang.String).getBytes(charset)");
                        bArr = bytes;
                    } catch (UnsupportedEncodingException e) {
                        d.a.a.a("printerLibrary").c("BluetoothService printListData error " + e.getMessage(), new Object[0]);
                        e.printStackTrace();
                    }
                    if (!BluetoothService.this.a(bArr)) {
                        return 4;
                    }
                    try {
                        Thread.sleep(j / 2);
                    } catch (InterruptedException e2) {
                        d.a.a.a("printerLibrary").c("BluetoothService printListData error " + e2.getMessage(), new Object[0]);
                        e2.printStackTrace();
                        Thread.currentThread().interrupt();
                    }
                    publishProgress(0, Integer.valueOf(i), Integer.valueOf(size), Integer.valueOf(Integer.parseInt(String.valueOf(j2))));
                    if (j > 0) {
                        try {
                            Thread.sleep(j / 2);
                        } catch (InterruptedException e3) {
                            d.a.a.a("printerLibrary").c("BluetoothService printListData error " + e3.getMessage(), new Object[0]);
                            e3.printStackTrace();
                            Thread.currentThread().interrupt();
                        }
                    }
                }
            }
            if (!z) {
                return 3;
            }
            long j3 = ((long) size) * 1000;
            try {
                Thread.sleep(3000 < j3 ? j3 : 3000L);
                return 3;
            } catch (InterruptedException e4) {
                d.a.a.a("printerLibrary").c("BluetoothService printListData error " + e4.getMessage(), new Object[0]);
                e4.printStackTrace();
                Thread.currentThread().interrupt();
                return 3;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Integer num) {
            super.onPostExecute(num);
            BluetoothService.this.c();
            String strA = BuildConfig.FLAVOR;
            if (num != null) {
                int iIntValue = num.intValue();
                Context context = BluetoothService.this.f11124b;
                if (context != null) {
                    strA = BluetoothUtils.f11134a.a(iIntValue, context);
                }
            }
            if ((num == null || num.intValue() != 26) && ((num == null || num.intValue() != 3) && !StringUtil.f11145a.a(strA))) {
                Toast.makeText(BluetoothService.this.f11124b, strA, 0).show();
            }
            BluetoothService.this.h = false;
            if (BluetoothService.this.m.size() > 0) {
                int size = BluetoothService.this.m.size();
                for (int i = 0; i < size; i++) {
                    int iKeyAt = BluetoothService.this.m.keyAt(i);
                    if (num != null) {
                        try {
                            num.intValue();
                            Object obj = BluetoothService.this.m.get(iKeyAt);
                            if (obj == null) {
                                throw new TypeCastException("null cannot be cast to non-null type id.anteraja.printer.sf.OnBluetoothServiceListener");
                            }
                            ((OnBluetoothServiceListener) obj).a(num.intValue(), this.f11130d);
                        } catch (Exception e) {
                            d.a.a.a("printerLibrary").c("BluetoothService onPostExecute error " + e.getMessage(), new Object[0]);
                            e.printStackTrace();
                        }
                    }
                }
            }
        }

        private final String[] a(String str) {
            if (StringUtil.f11145a.a(str)) {
                return null;
            }
            Object[] array = new Regex(",").b(str, 0).toArray(new String[0]);
            Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
            String[] strArr = (String[]) array;
            if (strArr.length >= 2) {
                return strArr;
            }
            return null;
        }

        private final String a() {
            String str;
            Exception e;
            byte[] bArr = new byte[128];
            byte[] bArr2 = new byte[16];
            byte[] bArr3 = new byte[0];
            try {
                Charset charsetForName = Charset.forName("GBK");
                j.b(charsetForName, "Charset.forName(charsetName)");
                byte[] bytes = "~HI".getBytes(charsetForName);
                j.b(bytes, "(this as java.lang.String).getBytes(charset)");
                bArr3 = bytes;
            } catch (UnsupportedEncodingException e2) {
                d.a.a.a("printerLibrary").c("BluetoothService getDeskHI error " + e2.getMessage(), new Object[0]);
                e2.printStackTrace();
            }
            a(bArr3, bArr3.length);
            int i = 0;
            while (a(bArr2, 1, 500)) {
                bArr[i] = bArr2[0];
                i++;
                if (bArr2[0] != ((byte) 0)) {
                }
            }
            try {
                Charset charsetForName2 = Charset.forName("UTF-8");
                j.a((Object) charsetForName2, "Charset.forName(\"UTF-8\")");
                str = new String(bArr, 0, i, charsetForName2);
                try {
                    Log.d("TAG", "固件版本号：" + str);
                } catch (Exception e3) {
                    e = e3;
                    d.a.a.a("TAG").a("固件版本号获取失败", new Object[0]);
                    d.a.a.a("printerLibrary").c("BluetoothService getDeskHI error " + e.getMessage(), new Object[0]);
                    e.printStackTrace();
                }
            } catch (Exception e4) {
                str = BuildConfig.FLAVOR;
                e = e4;
            }
            return str;
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0058, code lost:
        
            r2 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0059, code lost:
        
            r6 = com.karumi.dexter.BuildConfig.FLAVOR;
            r1 = r2;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private final java.lang.String b() {
            /*
                r8 = this;
                java.lang.String r0 = "TAG"
                java.lang.String r1 = ""
                r2 = 128(0x80, float:1.8E-43)
                byte[] r2 = new byte[r2]
                r3 = 16
                byte[] r3 = new byte[r3]
                r4 = 3
                byte[] r5 = new byte[r4]
                r5 = {x008a: FILL_ARRAY_DATA , data: [29, 73, 65} // fill-array
                r8.a(r5, r4)
                r4 = 0
                r5 = 0
            L17:
                r6 = 500(0x1f4, float:7.0E-43)
                r7 = 1
                boolean r6 = r8.a(r3, r7, r6)
                if (r6 == 0) goto L26
                r6 = r3[r4]
                r2[r5] = r6
                int r5 = r5 + 1
            L26:
                r6 = r3[r4]
                byte r7 = (byte) r4
                if (r6 != r7) goto L17
                java.lang.String r3 = "UTF-8"
                java.nio.charset.Charset r3 = java.nio.charset.Charset.forName(r3)     // Catch: java.lang.Exception -> L58
                java.lang.String r6 = "Charset.forName(\"UTF-8\")"
                kotlin.jvm.internal.j.a(r3, r6)     // Catch: java.lang.Exception -> L58
                java.lang.String r6 = new java.lang.String     // Catch: java.lang.Exception -> L58
                r6.<init>(r2, r4, r5, r3)     // Catch: java.lang.Exception -> L58
                d.a.a$b r1 = d.a.a.a(r0)     // Catch: java.lang.Exception -> L56
                java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L56
                r2.<init>()     // Catch: java.lang.Exception -> L56
                java.lang.String r3 = "固件版本号："
                r2.append(r3)     // Catch: java.lang.Exception -> L56
                r2.append(r6)     // Catch: java.lang.Exception -> L56
                java.lang.String r2 = r2.toString()     // Catch: java.lang.Exception -> L56
                java.lang.Object[] r3 = new java.lang.Object[r4]     // Catch: java.lang.Exception -> L56
                r1.a(r2, r3)     // Catch: java.lang.Exception -> L56
                goto L89
            L56:
                r1 = move-exception
                goto L5b
            L58:
                r2 = move-exception
                r6 = r1
                r1 = r2
            L5b:
                d.a.a$b r0 = d.a.a.a(r0)
                java.lang.Object[] r2 = new java.lang.Object[r4]
                java.lang.String r3 = "固件版本号获取失败"
                r0.a(r3, r2)
                java.lang.String r0 = "printerLibrary"
                d.a.a$b r0 = d.a.a.a(r0)
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                java.lang.String r3 = "BluetoothService getFirmwareVersion error "
                r2.append(r3)
                java.lang.String r3 = r1.getMessage()
                r2.append(r3)
                java.lang.String r2 = r2.toString()
                java.lang.Object[] r3 = new java.lang.Object[r4]
                r0.c(r2, r3)
                r1.printStackTrace()
            L89:
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: id.anteraja.printer.sf.BluetoothService.b.b():java.lang.String");
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0058, code lost:
        
            r2 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0059, code lost:
        
            r6 = com.karumi.dexter.BuildConfig.FLAVOR;
            r1 = r2;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private final java.lang.String c() {
            /*
                r8 = this;
                java.lang.String r0 = "TAG"
                java.lang.String r1 = ""
                r2 = 128(0x80, float:1.8E-43)
                byte[] r2 = new byte[r2]
                r3 = 16
                byte[] r3 = new byte[r3]
                r4 = 3
                byte[] r5 = new byte[r4]
                r5 = {x008a: FILL_ARRAY_DATA , data: [29, 73, 67} // fill-array
                r8.a(r5, r4)
                r4 = 0
                r5 = 0
            L17:
                r6 = 500(0x1f4, float:7.0E-43)
                r7 = 1
                boolean r6 = r8.a(r3, r7, r6)
                if (r6 == 0) goto L26
                r6 = r3[r4]
                r2[r5] = r6
                int r5 = r5 + 1
            L26:
                r6 = r3[r4]
                byte r7 = (byte) r4
                if (r6 != r7) goto L17
                java.lang.String r3 = "UTF-8"
                java.nio.charset.Charset r3 = java.nio.charset.Charset.forName(r3)     // Catch: java.lang.Exception -> L58
                java.lang.String r6 = "Charset.forName(\"UTF-8\")"
                kotlin.jvm.internal.j.a(r3, r6)     // Catch: java.lang.Exception -> L58
                java.lang.String r6 = new java.lang.String     // Catch: java.lang.Exception -> L58
                r6.<init>(r2, r4, r5, r3)     // Catch: java.lang.Exception -> L58
                d.a.a$b r1 = d.a.a.a(r0)     // Catch: java.lang.Exception -> L56
                java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L56
                r2.<init>()     // Catch: java.lang.Exception -> L56
                java.lang.String r3 = "打印机型号："
                r2.append(r3)     // Catch: java.lang.Exception -> L56
                r2.append(r6)     // Catch: java.lang.Exception -> L56
                java.lang.String r2 = r2.toString()     // Catch: java.lang.Exception -> L56
                java.lang.Object[] r3 = new java.lang.Object[r4]     // Catch: java.lang.Exception -> L56
                r1.a(r2, r3)     // Catch: java.lang.Exception -> L56
                goto L89
            L56:
                r1 = move-exception
                goto L5b
            L58:
                r2 = move-exception
                r6 = r1
                r1 = r2
            L5b:
                d.a.a$b r0 = d.a.a.a(r0)
                java.lang.Object[] r2 = new java.lang.Object[r4]
                java.lang.String r3 = "打印机型号获取失败"
                r0.a(r3, r2)
                java.lang.String r0 = "printerLibrary"
                d.a.a$b r0 = d.a.a.a(r0)
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                java.lang.String r3 = "BluetoothService getPrinterModel error "
                r2.append(r3)
                java.lang.String r3 = r1.getMessage()
                r2.append(r3)
                java.lang.String r2 = r2.toString()
                java.lang.Object[] r3 = new java.lang.Object[r4]
                r0.c(r2, r3)
                r1.printStackTrace()
            L89:
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: id.anteraja.printer.sf.BluetoothService.b.c():java.lang.String");
        }

        private final boolean a(byte[] bArr, int i) {
            try {
                OutputStream outputStream = BluetoothService.this.f;
                if (outputStream != null) {
                    outputStream.write(bArr, 0, i);
                }
                int i2 = i / 5;
                if (i2 == 0) {
                    i2 = 1;
                }
                Thread.sleep(i2);
                return true;
            } catch (Exception e) {
                d.a.a.a("printerLibrary").c("BluetoothService SPPWrite error " + e.getMessage(), new Object[0]);
                e.printStackTrace();
                return false;
            }
        }

        private final boolean a(byte[] bArr, int i, int i2) {
            int i3 = i2 / 50;
            for (int i4 = 0; i4 < i3; i4++) {
                try {
                    InputStream inputStream = BluetoothService.this.e;
                    if ((inputStream != null ? inputStream.available() : 0) >= i) {
                        InputStream inputStream2 = BluetoothService.this.e;
                        if (inputStream2 == null) {
                            return true;
                        }
                        inputStream2.read(bArr, 0, i);
                        return true;
                    }
                    Thread.sleep(50L);
                } catch (Exception e) {
                    d.a.a.a("printerLibrary").c("BluetoothService readTimeOut error " + e.getMessage(), new Object[0]);
                    e.printStackTrace();
                }
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onProgressUpdate(Integer... numArr) {
            j.c(numArr, "values");
            if (numArr.length >= 3) {
                Integer num = numArr[0];
                int i = (num != null && num.intValue() == 1) ? 1 : 0;
                Integer num2 = numArr[1];
                Integer num3 = numArr[2];
                Integer num4 = numArr.length >= 4 ? numArr[3] : 0;
                if (BluetoothService.this.m.size() > 0) {
                    int size = BluetoothService.this.m.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        try {
                            Object obj = BluetoothService.this.m.get(BluetoothService.this.m.keyAt(i2));
                            if (obj == null) {
                                throw new TypeCastException("null cannot be cast to non-null type id.anteraja.printer.sf.OnBluetoothServiceListener");
                            }
                            ((OnBluetoothServiceListener) obj).a(i, num2 != null ? num2.intValue() : 0, num3 != null ? num3.intValue() : 0, num4 != null ? num4.intValue() : 0, BluetoothService.this.l, BluetoothService.this.k);
                        } catch (Exception e) {
                            d.a.a.a("printerLibrary").c("BluetoothService onProgressUpdate error " + e.getMessage(), new Object[0]);
                            e.printStackTrace();
                        }
                    }
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onCancelled(Integer num) {
            BluetoothService.this.h = false;
            if (BluetoothService.this.m.size() > 0) {
                int size = BluetoothService.this.m.size();
                for (int i = 0; i < size; i++) {
                    try {
                        Object obj = BluetoothService.this.m.get(BluetoothService.this.m.keyAt(i));
                        if (obj == null) {
                            throw new TypeCastException("null cannot be cast to non-null type id.anteraja.printer.sf.OnBluetoothServiceListener");
                        }
                        ((OnBluetoothServiceListener) obj).a(6, this.f11130d);
                    } catch (Exception e) {
                        d.a.a.a("printerLibrary").c("BluetoothService onCancelled error " + e.getMessage(), new Object[0]);
                        e.printStackTrace();
                    }
                }
            }
        }
    }
}
