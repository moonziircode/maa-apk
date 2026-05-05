package id.anteraja.maa.agent.printer.utils;

import com.karumi.dexter.BuildConfig;
import com.karumi.dexter.R;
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

/* JADX INFO: renamed from: id.anteraja.maa.agent.e.a.e, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\u0018\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u000ej\b\u0012\u0004\u0012\u00020\u0005`\u000fH\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0010"}, d2 = {"Lid/anteraja/maa/agent/printer/utils/MaaZenpertAwbPrinterTemplate;", BuildConfig.FLAVOR, "label", "Lid/anteraja/maa/agent/model/LabelResponse;", "taskCode", BuildConfig.FLAVOR, "orderSource", "(Lid/anteraja/maa/agent/model/LabelResponse;Ljava/lang/String;Ljava/lang/String;)V", "getLabel", "()Lid/anteraja/maa/agent/model/LabelResponse;", "getOrderSource", "()Ljava/lang/String;", "getTaskCode", "setData", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaZenpertAwbPrinterTemplate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LabelResponse f12076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f12077b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f12078c;

    public MaaZenpertAwbPrinterTemplate(LabelResponse labelResponse, String str, String str2) {
        j.c(labelResponse, "label");
        j.c(str, "taskCode");
        j.c(str2, "orderSource");
        this.f12076a = labelResponse;
        this.f12077b = str;
        this.f12078c = str2;
    }

    public final ArrayList<String> a() {
        StringBuilder sb = new StringBuilder();
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.a("751", "591"));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.a(8, 75, 583, 736, "2"));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.b());
        String sourceOrderNo = this.f12076a.getSourceOrderNo();
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.a("0", "0", 0, 95, !(sourceOrderNo == null || sourceOrderNo.length() == 0) ? this.f12076a.getSourceOrderNo() : this.f12077b));
        MaaZenpertPrinterTemplateUtil maaZenpertPrinterTemplateUtil = MaaZenpertPrinterTemplateUtil.f12079a;
        String str = this.f12078c;
        Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
        String upperCase = str.toUpperCase();
        j.b(upperCase, "(this as java.lang.String).toUpperCase()");
        sb.append(maaZenpertPrinterTemplateUtil.a("0", "0", 0, R.styleable.AppCompatTheme_windowActionBar, upperCase));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.c());
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.a("0", "0", 440, 95, new SimpleDateFormat("dd-MM-yyyy hh:mm").format(new Date())));
        MaaZenpertPrinterTemplateUtil maaZenpertPrinterTemplateUtil2 = MaaZenpertPrinterTemplateUtil.f12079a;
        String waybill = this.f12076a.getWaybill();
        Objects.requireNonNull(waybill, "null cannot be cast to non-null type kotlin.CharSequence");
        sb.append(maaZenpertPrinterTemplateUtil2.a("B", "128", "2", "30", "80", 35, 140, n.b((CharSequence) waybill).toString()));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.a("4", "1.5", 475, R.styleable.AppCompatTheme_windowFixedHeightMajor, this.f12076a.getProductCode()));
        if (this.f12076a.getExtInfo() != null) {
            ExtInfo extInfo = this.f12076a.getExtInfo();
            Boolean boolValueOf = extInfo != null ? Boolean.valueOf(extInfo.getIsCod()) : null;
            if (boolValueOf == null) {
                j.a();
            }
            if (boolValueOf.booleanValue()) {
                sb.append(MaaZenpertPrinterTemplateUtil.f12079a.a("4", "1.5", 475, 185, "COD"));
            }
            v vVar = v.f17480a;
        }
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.a("7", "0", 35, 220, "Nomor Resi: " + this.f12076a.getWaybill()));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.a("4", "1.5", 20, 249, this.f12076a.getRecipientRouteLabel()));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.b(0, 336, 574, 336, "1"));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.a("0", "0", 0, 336, "AA"));
        MaaZenpertPrinterTemplateUtil maaZenpertPrinterTemplateUtil3 = MaaZenpertPrinterTemplateUtil.f12079a;
        String string = CommonLib.f16471b.a().getString(b.l.bi, this.f12076a.getRecipientInfo().getName());
        j.a((Object) string, "CommonLib.mContext.getSt…fo.name\n                )");
        sb.append(maaZenpertPrinterTemplateUtil3.a("5", "0", 25, 339, n.e(string, 30)));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.a("5", "0", 402, 338, s.a(StringUtils.f16651a.e(this.f12076a.getRecipientInfo().getPhone()))));
        int i = 0;
        for (Object obj : n.c((CharSequence) new Regex("/\\r|\\n|\\s+/").a(new Regex("[^\\x00-\\x7F]").a(this.f12076a.getRecipientInfo().getAddress(), " "), BuildConfig.FLAVOR), 45)) {
            int i2 = i + 1;
            if (i < 0) {
                kotlin.collections.j.b();
            }
            String str2 = (String) obj;
            if (i < 3) {
                sb.append(MaaZenpertPrinterTemplateUtil.f12079a.a("5", "0", 20, (i * 30) + 373, str2));
            }
            i = i2;
        }
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.b(0, 463, 574, 463, "1"));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.a("0", "0", 0, 463, "BB"));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.b("2", "5", 362, 488, this.f12076a.getTwoDimensionCode()));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.a("4", "0", 20, 469, this.f12076a.getRecipientStagingCode()));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.a("4", "0", 224, 468, this.f12076a.getRecipientIataCode()));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.a("5", "1", 20, 538, this.f12076a.getShipperRoutelabel()));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.a("4", "0", 227, 532, this.f12076a.getShipperIataCode()));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.a("5", "0", 20, 601, CommonLib.f16471b.a().getString(b.l.bm, this.f12076a.getShipperInfo().getName())));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.a("5", "0", 20, 647, "Berat Sebenarnya : " + StringUtils.f16651a.a(Double.valueOf(this.f12076a.getParcelTotalWeight())) + " kg"));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.a("0", "0", 20, 701, "Syarat dan ketentuan layanan dapat diakses di www.anteraja.id"));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.b(0, 20, 574, 20, "1"));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.a("0", "0", 0, 20, "CC"));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.b(236, 447, 239, 562, BuildConfig.FLAVOR));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.a("0", "0", 0, 562, "DD"));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.b(343, 447, 343, 654, BuildConfig.FLAVOR));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.a("0", "0", 0, 654, "EE"));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.b(0, 517, 343, 517, "1"));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.a("0", "0", 0, 517, "GG"));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.b(0, 580, 343, 580, "1"));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.a("0", "0", 0, 580, "HH"));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.b(0, 675, 343, 675, "1"));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.a("0", "0", 0, 675, "JJ"));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.b(337, 461, 337, 686, "2"));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.a("0", "0", 0, 686, "KK"));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.b(217, 461, 217, 577, "3"));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.a("0", "0", 0, 577, "JJ"));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.a());
        String string2 = sb.toString();
        j.a((Object) string2, "sb.toString()");
        return new ArrayList<>(n.f(string2));
    }
}
