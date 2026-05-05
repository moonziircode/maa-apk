package id.anteraja.maa.agent.printer.utils;

import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.model.ExtInfo;
import id.anteraja.maa.agent.model.LabelResponse;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.utils.StringUtils;
import id.anteraja.maa.common.utils.s;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.text.Regex;
import kotlin.text.n;
import kotlin.v;
import net.sqlcipher.database.SQLiteDatabase;

/* JADX INFO: renamed from: id.anteraja.maa.agent.e.a.a, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\u0018\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u000ej\b\u0012\u0004\u0012\u00020\u0005`\u000fH\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0010"}, d2 = {"Lid/anteraja/maa/agent/printer/utils/MaaSnbcAwbPrinterTemplate;", BuildConfig.FLAVOR, "label", "Lid/anteraja/maa/agent/model/LabelResponse;", "taskCode", BuildConfig.FLAVOR, "orderSource", "(Lid/anteraja/maa/agent/model/LabelResponse;Ljava/lang/String;Ljava/lang/String;)V", "getLabel", "()Lid/anteraja/maa/agent/model/LabelResponse;", "getOrderSource", "()Ljava/lang/String;", "getTaskCode", "setData", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaSnbcAwbPrinterTemplate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LabelResponse f12064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f12065b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f12066c;

    public MaaSnbcAwbPrinterTemplate(LabelResponse labelResponse, String str, String str2) {
        j.c(labelResponse, "label");
        j.c(str, "taskCode");
        j.c(str2, "orderSource");
        this.f12064a = labelResponse;
        this.f12065b = str;
        this.f12066c = str2;
    }

    public final ArrayList<String> a() {
        StringBuilder sb = new StringBuilder();
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.a("735", "576"));
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.b(0, 20, 574, 685, "1"));
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.a("55", "0", 30, 40, BuildConfig.FLAVOR));
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.b());
        String sourceOrderNo = this.f12064a.getSourceOrderNo();
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.a("55", "0", 0, 40, !(sourceOrderNo == null || sourceOrderNo.length() == 0) ? this.f12064a.getSourceOrderNo() : this.f12065b));
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.c());
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.a("55", "0", 440, 40, new SimpleDateFormat("dd-MM-yyyy hh:mm").format(new Date())));
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.b());
        MaaSnbcPrinterTemplateUtil maaSnbcPrinterTemplateUtil = MaaSnbcPrinterTemplateUtil.f12067a;
        String str = this.f12066c;
        Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
        String upperCase = str.toUpperCase();
        j.b(upperCase, "(this as java.lang.String).toUpperCase()");
        sb.append(maaSnbcPrinterTemplateUtil.a("55", "0", 0, 53, upperCase));
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.c());
        MaaSnbcPrinterTemplateUtil maaSnbcPrinterTemplateUtil2 = MaaSnbcPrinterTemplateUtil.f12067a;
        String waybill = this.f12064a.getWaybill();
        Objects.requireNonNull(waybill, "null cannot be cast to non-null type kotlin.CharSequence");
        sb.append(maaSnbcPrinterTemplateUtil2.a("128", "2", "2", "80", 28, 72, n.b((CharSequence) waybill).toString()));
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.a("4", "1.5", 470, 64, this.f12064a.getProductCode()));
        if (this.f12064a.getExtInfo() != null) {
            ExtInfo extInfo = this.f12064a.getExtInfo();
            Boolean boolValueOf = extInfo != null ? Boolean.valueOf(extInfo.getIsCod()) : null;
            if (boolValueOf == null) {
                j.a();
            }
            if (boolValueOf.booleanValue()) {
                sb.append(MaaSnbcPrinterTemplateUtil.f12067a.a("4", "1.5", 470, 140, "COD"));
            }
            v vVar = v.f17480a;
        }
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.c());
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.a("24", "0", 28, 157, "Nomor Resi: " + this.f12064a.getWaybill()));
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.a("4", "3", 10, 201, this.f12064a.getRecipientRouteLabel()));
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.a(0, 280, 574, 280, "1"));
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.c());
        MaaSnbcPrinterTemplateUtil maaSnbcPrinterTemplateUtil3 = MaaSnbcPrinterTemplateUtil.f12067a;
        String string = CommonLib.f16471b.a().getString(b.l.bi, this.f12064a.getRecipientInfo().getName());
        j.a((Object) string, "CommonLib.mContext.getSt…fo.name\n                )");
        sb.append(maaSnbcPrinterTemplateUtil3.a("24", "0", 10, 290, n.e(string, 30)));
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.a("24", "0", 395, 290, s.a(StringUtils.f16651a.e(this.f12064a.getRecipientInfo().getPhone()))));
        int i = 0;
        for (Object obj : n.c((CharSequence) new Regex("/\\r|\\n|\\s+/").a(new Regex("[^\\x00-\\x7F]").a(this.f12064a.getRecipientInfo().getAddress(), " "), BuildConfig.FLAVOR), 45)) {
            int i2 = i + 1;
            if (i < 0) {
                kotlin.collections.j.b();
            }
            String str2 = (String) obj;
            if (i < 3) {
                sb.append(MaaSnbcPrinterTemplateUtil.f12067a.a("24", "0", 10, 335 + (i * 30), str2));
            }
            i = i2;
        }
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.a(0, 425, 574, 425, "1"));
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.b("2", "5", 356, 440, this.f12064a.getTwoDimensionCode()));
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.a("4", "0.5", 10, 437, this.f12064a.getRecipientStagingCode()));
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.a(236, 427, 236, 562, "1"));
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.a(343, 427, 343, 654, "1"));
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.a("4", "0", SQLiteDatabase.MAX_SQL_CACHE_SIZE, 437, this.f12064a.getRecipientIataCode()));
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.a(0, 492, 343, 492, "1"));
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.a("7", "2", 10, 512, this.f12064a.getShipperRoutelabel()));
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.a("4", "0", SQLiteDatabase.MAX_SQL_CACHE_SIZE, 512, this.f12064a.getShipperIataCode()));
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.a(0, 562, 343, 562, "1"));
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.a("24", "0", 10, 577, CommonLib.f16471b.a().getString(b.l.bm, this.f12064a.getShipperInfo().getName())));
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.a(0, 607, 343, 607, "1"));
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.a("24", "0", 10, 622, "Berat Sebenarnya : " + StringUtils.f16651a.a(Double.valueOf(this.f12064a.getParcelTotalWeight())) + " kg"));
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.a(0, 652, 343, 652, "1"));
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.a("55", "0.95", 10, 662, "Syarat dan ketentuan layanan dapat diakses di www.anteraja.id"));
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.a());
        String string2 = sb.toString();
        j.a((Object) string2, "sb.toString()");
        return new ArrayList<>(n.f(string2));
    }
}
