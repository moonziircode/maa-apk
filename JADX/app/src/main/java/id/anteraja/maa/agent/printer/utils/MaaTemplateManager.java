package id.anteraja.maa.agent.printer.utils;

import com.d.a.a.a;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.model.LabelResponse;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;
import kotlin.text.n;

/* JADX INFO: renamed from: id.anteraja.maa.agent.e.a.d, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u0016\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0017j\b\u0012\u0004\u0012\u00020\u0005`\u0018J\u0016\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0017j\b\u0012\u0004\u0012\u00020\u0005`\u0018R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\r\"\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001a"}, d2 = {"Lid/anteraja/maa/agent/printer/utils/MaaTemplateManager;", BuildConfig.FLAVOR, "label", "Lid/anteraja/maa/agent/model/LabelResponse;", "taskCode", BuildConfig.FLAVOR, "orderSource", "totalBill", BuildConfig.FLAVOR, "(Lid/anteraja/maa/agent/model/LabelResponse;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getLabel", "()Lid/anteraja/maa/agent/model/LabelResponse;", "getOrderSource", "()Ljava/lang/String;", "printerName", "getPrinterName", "setPrinterName", "(Ljava/lang/String;)V", "getTaskCode", "getTotalBill", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getAwbTemplate", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getResiTemplate", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaTemplateManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f12072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LabelResponse f12073b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f12074c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f12075d;
    private final Integer e;

    public MaaTemplateManager(LabelResponse labelResponse, String str, String str2, Integer num) {
        j.c(labelResponse, "label");
        j.c(str, "taskCode");
        j.c(str2, "orderSource");
        this.f12073b = labelResponse;
        this.f12074c = str;
        this.f12075d = str2;
        this.e = num;
        String strA = a.a("defaultPrinter", BuildConfig.FLAVOR);
        j.a((Object) strA, "defaultPrinterPrefs");
        String str3 = strA;
        if (str3.length() > 0) {
            this.f12072a = (String) n.a((CharSequence) str3, new char[]{','}, false, 0, 6, (Object) null).get(0);
        }
    }

    public /* synthetic */ MaaTemplateManager(LabelResponse labelResponse, String str, String str2, Integer num, int i, g gVar) {
        this(labelResponse, str, str2, (i & 8) != 0 ? 0 : num);
    }

    public final ArrayList<String> a() {
        new ArrayList();
        String str = this.f12072a;
        if (str == null) {
            j.b("printerName");
        }
        if (n.b(str, "BTP", false, 2, (Object) null)) {
            return new MaaSnbcAwbPrinterTemplate(this.f12073b, this.f12074c, this.f12075d).a();
        }
        String str2 = this.f12072a;
        if (str2 == null) {
            j.b("printerName");
        }
        if (n.b(str2, "3R20", false, 2, (Object) null)) {
            return new MaaZenpertAwbPrinterTemplate(this.f12073b, this.f12074c, this.f12075d).a();
        }
        return new MaaSnbcAwbPrinterTemplate(this.f12073b, this.f12074c, this.f12075d).a();
    }

    public final ArrayList<String> b() {
        new ArrayList();
        String str = this.f12072a;
        if (str == null) {
            j.b("printerName");
        }
        if (n.b(str, "BTP", false, 2, (Object) null)) {
            LabelResponse labelResponse = this.f12073b;
            String str2 = this.f12074c;
            Integer num = this.e;
            return new MaaSnbcResiPrinterTemplateRevamp(labelResponse, str2, num != null ? num.intValue() : 0, this.f12075d).a();
        }
        String str3 = this.f12072a;
        if (str3 == null) {
            j.b("printerName");
        }
        if (n.b(str3, "3R20", false, 2, (Object) null)) {
            LabelResponse labelResponse2 = this.f12073b;
            String str4 = this.f12074c;
            Integer num2 = this.e;
            return new MaaZenpertResiPrinterTemplateRevamp(labelResponse2, str4, num2 != null ? num2.intValue() : 0, this.f12075d).a();
        }
        LabelResponse labelResponse3 = this.f12073b;
        String str5 = this.f12074c;
        Integer num3 = this.e;
        return new MaaSnbcResiPrinterTemplateRevamp(labelResponse3, str5, num3 != null ? num3.intValue() : 0, this.f12075d).a();
    }
}
