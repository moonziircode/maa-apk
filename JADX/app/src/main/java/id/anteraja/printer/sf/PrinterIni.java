package id.anteraja.printer.sf;

import android.content.Context;
import android.content.SharedPreferences;
import com.karumi.dexter.BuildConfig;
import id.anteraja.printer.sf.bean.PrinterInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.a.a.g, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\nJ\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u0010\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\u0014J\b\u0010\u0015\u001a\u0004\u0018\u00010\nJ\b\u0010\u0016\u001a\u0004\u0018\u00010\u0004J\b\u0010\u0017\u001a\u00020\u0012H\u0002J\b\u0010\u0018\u001a\u0004\u0018\u00010\u0004J\u000e\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u001bJ\u0010\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u0004H\u0002J\b\u0010\u001e\u001a\u00020\u0010H\u0002J\u000e\u0010\u001f\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u0004J\u000e\u0010!\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lid/anteraja/printer/sf/PrinterIni;", BuildConfig.FLAVOR, "()V", "DEFAULT", BuildConfig.FLAVOR, "PREFERNCE_NAME", "initiallized", BuildConfig.FLAVOR, "mList", BuildConfig.FLAVOR, "Lid/anteraja/printer/sf/bean/PrinterInfo;", "mSp", "Landroid/content/SharedPreferences;", "addPrinter", "info", "deletePrinter", BuildConfig.FLAVOR, "index", BuildConfig.FLAVOR, "getAddedPrinters", BuildConfig.FLAVOR, "getDefaultPrinter", "getDefaultPrinterAddr", "getDefaultPrinterIndex", "getDefaultPrinterName", "init", "context", "Landroid/content/Context;", "isExsitPrinter", "addr", "loadIni", "setDefaultPrinterAddr", "printerAddr", "setDefaultPrinterIndex", "printer_release"}, k = 1, mv = {1, 1, 15})
public final class PrinterIni {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final PrinterIni f11139a = new PrinterIni();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f11140b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static SharedPreferences f11141c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static List<PrinterInfo> f11142d;

    private PrinterIni() {
    }

    public final void a(Context context) {
        j.c(context, "context");
        if (f11140b) {
            return;
        }
        f11140b = true;
        f11142d = new ArrayList();
        f11141c = context.getApplicationContext().getSharedPreferences("bluetooth_printer", 0);
        a();
    }

    private final void a() {
        List<PrinterInfo> list = f11142d;
        if (list == null) {
            j.a();
        }
        list.clear();
        SharedPreferences sharedPreferences = f11141c;
        if (sharedPreferences == null) {
            j.a();
        }
        Map<String, ?> all = sharedPreferences.getAll();
        j.a((Object) all, "mSp!!.all");
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            if (entry == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.Map.Entry<kotlin.String, kotlin.String>");
            }
            Map.Entry<String, ?> entry2 = entry;
            if (!j.a((Object) "default", (Object) entry2.getKey())) {
                PrinterInfo printerInfo = new PrinterInfo(entry2.getKey(), (String) entry2.getValue());
                List<PrinterInfo> list2 = f11142d;
                if (list2 == null) {
                    j.a();
                }
                list2.add(printerInfo);
            }
        }
    }
}
