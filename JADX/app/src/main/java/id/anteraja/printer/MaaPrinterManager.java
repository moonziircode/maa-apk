package id.anteraja.printer;

import android.content.Context;
import com.karumi.dexter.BuildConfig;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;
import kotlin.v;

/* JADX INFO: renamed from: id.anteraja.a.f, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010\t\u001a\u00020\u0006J\"\u0010\n\u001a\u00020\u00062\u001a\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\r\u0018\u00010\fj\n\u0012\u0004\u0012\u00020\r\u0018\u0001`\u000eJ\u000e\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\u0006J\u000e\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\rR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lid/anteraja/printer/MaaPrinterManager;", BuildConfig.FLAVOR, "()V", "maaPrinterTaskManager", "Lid/anteraja/printer/MaaPrinterTaskManager;", "addOnPrintingListener", BuildConfig.FLAVOR, "listener", "Lid/anteraja/printer/OnPrintingListener;", "closeSocketConnent", "execute", "data", "Ljava/util/ArrayList;", BuildConfig.FLAVOR, "Lkotlin/collections/ArrayList;", "init", "context", "Landroid/content/Context;", "removeOnPrintingListener", "setMacAddress", "macAddress", "Companion", "printer_release"}, k = 1, mv = {1, 1, 15})
public final class MaaPrinterManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f11162a = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile MaaPrinterManager f11163c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MaaPrinterTaskManager f11164b;

    /* JADX INFO: renamed from: id.anteraja.a.f$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lid/anteraja/printer/MaaPrinterManager$Companion;", BuildConfig.FLAVOR, "()V", "instance", "Lid/anteraja/printer/MaaPrinterManager;", "getInstance", "()Lid/anteraja/printer/MaaPrinterManager;", "maaPrinterManager", "printer_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final MaaPrinterManager a() {
            if (MaaPrinterManager.f11163c == null) {
                synchronized (MaaPrinterManager.class) {
                    if (MaaPrinterManager.f11163c == null) {
                        MaaPrinterManager.f11163c = new MaaPrinterManager();
                    }
                    v vVar = v.f17480a;
                }
            }
            MaaPrinterManager maaPrinterManager = MaaPrinterManager.f11163c;
            if (maaPrinterManager == null) {
                j.a();
            }
            return maaPrinterManager;
        }
    }

    public final void a(Context context) {
        j.c(context, "context");
        MaaPrinterTaskManager maaPrinterTaskManagerA = MaaPrinterTaskManager.f11165a.a();
        this.f11164b = maaPrinterTaskManagerA;
        if (maaPrinterTaskManagerA == null) {
            j.a();
        }
        Context applicationContext = context.getApplicationContext();
        j.a((Object) applicationContext, "context.applicationContext");
        maaPrinterTaskManagerA.a(applicationContext);
    }

    public final void a(String str) {
        j.c(str, "macAddress");
        MaaPrinterTaskManager maaPrinterTaskManager = this.f11164b;
        if (maaPrinterTaskManager == null) {
            j.a();
        }
        maaPrinterTaskManager.a(str);
    }

    public final synchronized void a(ArrayList<String> arrayList) throws UnsupportedEncodingException {
        if (arrayList != null) {
            if (!arrayList.isEmpty()) {
                MaaPrinterTaskManager maaPrinterTaskManager = this.f11164b;
                if (maaPrinterTaskManager == null) {
                    j.a();
                }
                maaPrinterTaskManager.a(arrayList);
            }
        }
    }

    public final void a(OnPrintingListener onPrintingListener) {
        j.c(onPrintingListener, "listener");
        MaaPrinterTaskManager maaPrinterTaskManager = this.f11164b;
        if (maaPrinterTaskManager == null) {
            j.a();
        }
        maaPrinterTaskManager.a(onPrintingListener);
    }

    public final void a() {
        MaaPrinterTaskManager maaPrinterTaskManager = this.f11164b;
        if (maaPrinterTaskManager == null) {
            j.a();
        }
        maaPrinterTaskManager.b();
    }
}
