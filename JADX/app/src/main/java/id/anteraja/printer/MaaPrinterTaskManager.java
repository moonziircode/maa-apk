package id.anteraja.printer;

import android.content.Context;
import com.karumi.dexter.BuildConfig;
import id.anteraja.printer.sf.BluetoothManager;
import id.anteraja.printer.sf.OnBluetoothServiceListener;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;
import kotlin.text.n;
import kotlin.v;

/* JADX INFO: renamed from: id.anteraja.a.g, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000G\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\f\b\u0000\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u0006J\u0006\u0010\u0014\u001a\u00020\u0013J\u001e\u0010\u0015\u001a\u00020\u00132\u0016\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\b0\u000fj\b\u0012\u0004\u0012\u00020\b`\u0010J\u0010\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0004H\u0002J\u000e\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u001bJ\u0006\u0010\u001c\u001a\u00020\u0013J\u000e\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\rR\"\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\b\u0018\u00010\u000fj\n\u0012\u0004\u0012\u00020\b\u0018\u0001`\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R>\u0010\u0011\u001a2\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\b0\u000fj\b\u0012\u0004\u0012\u00020\b`\u00100\u000fj\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\b0\u000fj\b\u0012\u0004\u0012\u00020\b`\u0010`\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lid/anteraja/printer/MaaPrinterTaskManager;", BuildConfig.FLAVOR, "()V", "isPrint", BuildConfig.FLAVOR, "listener", "Lid/anteraja/printer/OnPrintingListener;", "mAddress", BuildConfig.FLAVOR, "mBluetoothManager", "Lid/anteraja/printer/sf/BluetoothManager;", "mOnBluetoothServiceListener", "id/anteraja/printer/MaaPrinterTaskManager$mOnBluetoothServiceListener$1", "Lid/anteraja/printer/MaaPrinterTaskManager$mOnBluetoothServiceListener$1;", "printDatas", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "printQueue", "addOnPrintingListener", BuildConfig.FLAVOR, "closeSocketConnect", "execute", "datas", "executePrint", "isWantClose", "init", "context", "Landroid/content/Context;", "removeOnPrintingListener", "setMacAddress", "macAddress", "Companion", "printer_release"}, k = 1, mv = {1, 1, 15})
public final class MaaPrinterTaskManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f11165a = new a(null);
    private static MaaPrinterTaskManager i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f11166b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayList<ArrayList<String>> f11167c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private BluetoothManager f11168d;
    private String e;
    private ArrayList<String> f;
    private OnPrintingListener g;
    private final b h;

    /* JADX INFO: renamed from: id.anteraja.a.g$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lid/anteraja/printer/MaaPrinterTaskManager$Companion;", BuildConfig.FLAVOR, "()V", "instance", "Lid/anteraja/printer/MaaPrinterTaskManager;", "getInstance", "()Lid/anteraja/printer/MaaPrinterTaskManager;", "mMaaPrinterTaskManager", "printer_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final MaaPrinterTaskManager a() {
            if (MaaPrinterTaskManager.i == null) {
                synchronized (MaaPrinterTaskManager.class) {
                    if (MaaPrinterTaskManager.i == null) {
                        MaaPrinterTaskManager.i = new MaaPrinterTaskManager(null);
                    }
                    v vVar = v.f17480a;
                }
            }
            MaaPrinterTaskManager maaPrinterTaskManager = MaaPrinterTaskManager.i;
            if (maaPrinterTaskManager == null) {
                j.a();
            }
            return maaPrinterTaskManager;
        }
    }

    private MaaPrinterTaskManager() {
        this.f11167c = new ArrayList<>();
        this.h = new b();
    }

    public /* synthetic */ MaaPrinterTaskManager(g gVar) {
        this();
    }

    public final void a(Context context) {
        j.c(context, "context");
        BluetoothManager.a aVar = BluetoothManager.f11118a;
        Context applicationContext = context.getApplicationContext();
        j.a((Object) applicationContext, "context.applicationContext");
        BluetoothManager bluetoothManagerA = aVar.a(applicationContext);
        this.f11168d = bluetoothManagerA;
        if (bluetoothManagerA == null) {
            j.a();
        }
        bluetoothManagerA.a();
        BluetoothManager bluetoothManager = this.f11168d;
        if (bluetoothManager == null) {
            j.a();
        }
        bluetoothManager.a(this.h);
    }

    public final void a(String str) {
        j.c(str, "macAddress");
        this.e = str;
    }

    /* JADX INFO: renamed from: id.anteraja.a.g$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J<\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\u0012"}, d2 = {"id/anteraja/printer/MaaPrinterTaskManager$mOnBluetoothServiceListener$1", "Lid/anteraja/printer/sf/OnBluetoothServiceListener;", "executeNextPrint", BuildConfig.FLAVOR, "isWantClose", BuildConfig.FLAVOR, "onPrintCompleteState", "state", BuildConfig.FLAVOR, "onPrintProgressUpdate", "sendStatus", "printCurrCount", "printSumCount", "delayedTime", "printerModel", BuildConfig.FLAVOR, "firmwareVersion", "onPrintState", "printer_release"}, k = 1, mv = {1, 1, 15})
    public static final class b implements OnBluetoothServiceListener {
        b() {
        }

        @Override // id.anteraja.printer.sf.OnBluetoothServiceListener
        public void a(int i) {
            d.a.a.a("Print state").a(String.valueOf(i), new Object[0]);
        }

        @Override // id.anteraja.printer.sf.OnBluetoothServiceListener
        public void a(int i, boolean z) {
            d.a.a.a("Complete print state").a(String.valueOf(i), new Object[0]);
            if (!MaaPrinterTaskManager.this.f11167c.isEmpty()) {
                MaaPrinterTaskManager.this.f11167c.remove(0);
            }
            if (!(!MaaPrinterTaskManager.this.f11167c.isEmpty())) {
                if (i == 3) {
                    OnPrintingListener onPrintingListener = MaaPrinterTaskManager.this.g;
                    if (onPrintingListener != null) {
                        onPrintingListener.a(MaaPrintState.SUCCESS);
                    }
                } else {
                    OnPrintingListener onPrintingListener2 = MaaPrinterTaskManager.this.g;
                    if (onPrintingListener2 != null) {
                        onPrintingListener2.a(MaaPrintState.FAILED);
                    }
                }
                if (z) {
                    MaaPrinterTaskManager.this.a();
                }
                MaaPrinterTaskManager.this.f11166b = false;
                return;
            }
            a(z);
        }

        @Override // id.anteraja.printer.sf.OnBluetoothServiceListener
        public void a(int i, int i2, int i3, int i4, String str, String str2) {
            d.a.a.a("Print progress update").a("sendStatus " + i + "\nprintCurrCount " + i2 + "\nprintSumCount " + i3 + "\ndelayedTime " + i4 + "\nprinterModel " + str + "\nfirmwareVersion " + str2, new Object[0]);
            OnPrintingListener onPrintingListener = MaaPrinterTaskManager.this.g;
            if (onPrintingListener != null) {
                onPrintingListener.a(MaaPrintState.PRINTING);
            }
        }

        private final void a(boolean z) {
            try {
                MaaPrinterTaskManager.this.f11166b = false;
                MaaPrinterTaskManager.this.a(z);
            } catch (Exception e) {
                d.a.a.a("Next print").c("Next Print " + e.getMessage(), new Object[0]);
            }
        }
    }

    public final synchronized void a(ArrayList<String> arrayList) throws UnsupportedEncodingException {
        j.c(arrayList, "datas");
        this.f11167c.add(arrayList);
        a(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void a(boolean z) throws UnsupportedEncodingException {
        if (!this.f11167c.isEmpty()) {
            this.f = (ArrayList) kotlin.collections.j.d((List) this.f11167c);
            BluetoothManager bluetoothManager = this.f11168d;
            if (bluetoothManager == null) {
                j.a();
            }
            if (!bluetoothManager.b() && !this.f11166b) {
                this.f11166b = true;
                ArrayList arrayList = new ArrayList();
                ArrayList<String> arrayList2 = this.f;
                if (arrayList2 != null) {
                    for (String str : arrayList2) {
                        StringBuilder sb = new StringBuilder();
                        if (str == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
                        }
                        sb.append(n.b((CharSequence) str).toString());
                        sb.append("\n");
                        arrayList.add(sb.toString());
                    }
                }
                BluetoothManager bluetoothManager2 = this.f11168d;
                if (bluetoothManager2 == null) {
                    j.a();
                }
                bluetoothManager2.a(this.e, arrayList, z);
            }
        }
    }

    public final void a() {
        BluetoothManager bluetoothManager = this.f11168d;
        if (bluetoothManager != null) {
            bluetoothManager.c();
        }
    }

    public final void a(OnPrintingListener onPrintingListener) {
        j.c(onPrintingListener, "listener");
        this.g = onPrintingListener;
    }

    public final void b() {
        this.g = (OnPrintingListener) null;
    }
}
