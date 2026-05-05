package id.anteraja.maa.agent.printer.utils;

import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.e.a.b, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0015\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J>\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0004J.\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0004J\u0006\u0010\u0013\u001a\u00020\u0004J\u0006\u0010\u0014\u001a\u00020\u0004J\u0006\u0010\u0015\u001a\u00020\u0004J.\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0004J.\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0004J\u0006\u0010\u001a\u001a\u00020\u0004J\u0016\u0010\u001b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004J0\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u0004¨\u0006\u001f"}, d2 = {"Lid/anteraja/maa/agent/printer/utils/MaaSnbcPrinterTemplateUtil;", BuildConfig.FLAVOR, "()V", "barcode", BuildConfig.FLAVOR, "type", "width", "ratio", "height", "x", BuildConfig.FLAVOR, "y", "content", "box", "startX", "startY", "endX", "endY", "lineWidth", "center", "end", "left", "line", "qrData", "m", "u", "right", "start", "text", "textType", "textSize", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaSnbcPrinterTemplateUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final MaaSnbcPrinterTemplateUtil f12067a = new MaaSnbcPrinterTemplateUtil();

    public final String a() {
        return "GAP-SENSE\n FORM\n PRINT";
    }

    public final String b() {
        return "CENTER\n";
    }

    public final String c() {
        return "LEFT\n";
    }

    private MaaSnbcPrinterTemplateUtil() {
    }

    public final String a(String str, String str2) {
        j.c(str, "height");
        j.c(str2, "width");
        return "! 0 200 200 " + str + " 1\nPAGE-WIDTH " + str2 + '\n';
    }

    public final String a(String str, String str2, int i, int i2, String str3) {
        j.c(str, "textType");
        j.c(str2, "textSize");
        String str4 = str3;
        if (str4 == null || str4.length() == 0) {
            return BuildConfig.FLAVOR;
        }
        return "TEXT " + str + ' ' + str2 + ' ' + i + ' ' + i2 + ' ' + str3 + '\n';
    }

    public final String a(int i, int i2, int i3, int i4, String str) {
        j.c(str, "lineWidth");
        return "LINE " + i + ' ' + i2 + ' ' + i3 + ' ' + i4 + ' ' + str + '\n';
    }

    public final String b(int i, int i2, int i3, int i4, String str) {
        j.c(str, "lineWidth");
        return "BOX " + i + ' ' + i2 + ' ' + i3 + ' ' + i4 + ' ' + str + '\n';
    }

    public final String b(String str, String str2, int i, int i2, String str3) {
        j.c(str, "m");
        j.c(str2, "u");
        j.c(str3, "content");
        if (str3.length() == 0) {
            return BuildConfig.FLAVOR;
        }
        return "B QR " + i + ' ' + i2 + "  M " + str + " U " + str2 + "\nMA," + str3 + "\nENDQR\n";
    }

    public final String a(String str, String str2, String str3, String str4, int i, int i2, String str5) {
        j.c(str, "type");
        j.c(str2, "width");
        j.c(str3, "ratio");
        j.c(str4, "height");
        j.c(str5, "content");
        if (str5.length() == 0) {
            return BuildConfig.FLAVOR;
        }
        return "B " + str + ' ' + str2 + ' ' + str3 + ' ' + str4 + ' ' + i + ' ' + i2 + ' ' + str5 + '\n';
    }
}
