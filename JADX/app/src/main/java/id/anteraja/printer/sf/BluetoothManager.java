package id.anteraja.printer.sf;

import android.content.Context;
import com.karumi.dexter.BuildConfig;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.t;
import kotlin.reflect.KDeclarationContainer;

/* JADX INFO: renamed from: id.anteraja.a.a.b, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0007\u0018\u0000 -2\u00020\u0001:\u0001-B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\n\u001a\u00020\u000bJ\u0010\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ\u0006\u0010\u000f\u001a\u00020\u0010J\b\u0010\u0011\u001a\u0004\u0018\u00010\u000eJ\b\u0010\u0012\u001a\u0004\u0018\u00010\u000eJ\u0006\u0010\u0013\u001a\u00020\u000eJ\u001a\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u000eJ\u000e\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0018J\u0006\u0010\u0019\u001a\u00020\u000bJ\u0006\u0010\u001a\u001a\u00020\u0010J\u0006\u0010\u001b\u001a\u00020\u0010J\u000e\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001eJ\u0010\u0010\u001f\u001a\u00020\u000b2\b\u0010 \u001a\u0004\u0018\u00010!J\u0010\u0010\"\u001a\u00020\u000b2\b\u0010#\u001a\u0004\u0018\u00010$J*\u0010%\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0010\u0010&\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010'2\u0006\u0010(\u001a\u00020\u0010J\u0010\u0010)\u001a\u00020\u000b2\b\u0010 \u001a\u0004\u0018\u00010!J\u0010\u0010*\u001a\u00020\u000b2\b\u0010#\u001a\u0004\u0018\u00010$J\u0006\u0010+\u001a\u00020\u000bJ\u0010\u0010,\u001a\u00020\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lid/anteraja/printer/sf/BluetoothManager;", BuildConfig.FLAVOR, "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "mBluetoothService", "Lid/anteraja/printer/sf/BluetoothService;", "mContext", "closeSocketConnent", BuildConfig.FLAVOR, "createBond", "addr", BuildConfig.FLAVOR, "doDiscovery", BuildConfig.FLAVOR, "getDefaultPrinterAddr", "getDefaultPrinterName", "getPrinterSeries", "printerAddr", "printerName", "getSpPrinterTips", "stateCode", BuildConfig.FLAVOR, "init", "isEnable", "isPrinting", "registerAutoPairedReceiver", "activity", "Landroid/app/Activity;", "removeOnBluetoothServiceListener", "onBluetoothServiceListener", "Lid/anteraja/printer/sf/OnBluetoothServiceListener;", "removeOnScanDeviceListener", "onScanDeviceListener", "Lid/anteraja/printer/sf/OnScanDeviceListener;", "sendData", "request", BuildConfig.FLAVOR, "isWantClose", "setOnBluetoothServiceListener", "setOnScanDeviceListener", "stopDiscovering", "unRegisterAutoPairedReceiver", "Companion", "printer_release"}, k = 1, mv = {1, 1, 15})
public final class BluetoothManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f11118a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BluetoothService f11119b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f11120c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Context f11121d;

    /* JADX INFO: renamed from: id.anteraja.a.a.b$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lid/anteraja/printer/sf/BluetoothManager$Companion;", "Lid/anteraja/printer/sf/SingletonHolder;", "Lid/anteraja/printer/sf/BluetoothManager;", "Landroid/content/Context;", "()V", "printer_release"}, k = 1, mv = {1, 1, 15})
    public static final class a extends SingletonHolder<BluetoothManager, Context> {

        /* JADX INFO: renamed from: id.anteraja.a.a.b$a$1, reason: invalid class name */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0015\u0010\u0002\u001a\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lid/anteraja/printer/sf/BluetoothManager;", "p1", "Landroid/content/Context;", "Lkotlin/ParameterName;", "name", "context", "invoke"}, k = 3, mv = {1, 1, 15})
        static final /* synthetic */ class AnonymousClass1 extends i implements Function1<Context, BluetoothManager> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final AnonymousClass1 f11122a = new AnonymousClass1();

            AnonymousClass1() {
                super(1);
            }

            @Override // kotlin.jvm.internal.c
            public final KDeclarationContainer a() {
                return t.b(BluetoothManager.class);
            }

            @Override // kotlin.jvm.internal.c, kotlin.reflect.KCallable
            public final String b() {
                return "<init>";
            }

            @Override // kotlin.jvm.internal.c
            public final String c() {
                return "<init>(Landroid/content/Context;)V";
            }

            @Override // kotlin.jvm.functions.Function1
            public final BluetoothManager a(Context context) {
                j.c(context, "p1");
                return new BluetoothManager(context);
            }
        }

        private a() {
            super(AnonymousClass1.f11122a);
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public BluetoothManager(Context context) {
        j.c(context, "context");
        this.f11121d = context;
        this.f11120c = context;
    }

    public final void a() {
        Context context = this.f11120c;
        if (context != null) {
            PrinterIni.f11139a.a(context);
            this.f11119b = new BluetoothService(context);
        }
    }

    public final boolean b() {
        BluetoothService bluetoothService = this.f11119b;
        if (bluetoothService != null) {
            return bluetoothService.getH();
        }
        return false;
    }

    public final void a(String str, List<String> list, boolean z) {
        BluetoothService bluetoothService;
        if (list == null || (bluetoothService = this.f11119b) == null) {
            return;
        }
        bluetoothService.a(str, list, z);
    }

    public final void c() {
        BluetoothService bluetoothService = this.f11119b;
        if (bluetoothService != null) {
            bluetoothService.b();
        }
    }

    public final void a(OnBluetoothServiceListener onBluetoothServiceListener) {
        BluetoothService bluetoothService;
        if (onBluetoothServiceListener == null || (bluetoothService = this.f11119b) == null) {
            return;
        }
        bluetoothService.a(onBluetoothServiceListener);
    }
}
