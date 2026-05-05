package id.anteraja.maa.agent.printer.utils;

import com.karumi.dexter.BuildConfig;
import com.karumi.dexter.R;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.model.LabelResponse;
import id.anteraja.maa.agent.model.MaaPayment;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.utils.StringUtils;
import id.anteraja.maa.common.utils.s;
import id.anteraja.maa.db.service.model.MaaUser;
import id.anteraja.maa.db.service.repository.MaaUserRepository;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.text.n;

/* JADX INFO: renamed from: id.anteraja.maa.agent.e.a.c, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0002\u0010\tJ\b\u0010\u0011\u001a\u00020\u0005H\u0002J\b\u0010\u0012\u001a\u00020\u0005H\u0002J\u0015\u0010\u0013\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0002\u0010\u0016J\u0018\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0018j\b\u0012\u0004\u0012\u00020\u0005`\u0019H\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lid/anteraja/maa/agent/printer/utils/MaaSnbcResiPrinterTemplateRevamp;", BuildConfig.FLAVOR, "label", "Lid/anteraja/maa/agent/model/LabelResponse;", "taskCode", BuildConfig.FLAVOR, "totalBill", BuildConfig.FLAVOR, "orderSource", "(Lid/anteraja/maa/agent/model/LabelResponse;Ljava/lang/String;ILjava/lang/String;)V", "getLabel", "()Lid/anteraja/maa/agent/model/LabelResponse;", "getOrderSource", "()Ljava/lang/String;", "getTaskCode", "getTotalBill", "()I", "getDimension", "getNia", "gramsToKgFormatted", "grams", BuildConfig.FLAVOR, "(Ljava/lang/Double;)Ljava/lang/String;", "setData", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaSnbcResiPrinterTemplateRevamp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LabelResponse f12068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f12069b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f12070c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f12071d;

    public MaaSnbcResiPrinterTemplateRevamp(LabelResponse labelResponse, String str, int i, String str2) {
        j.c(labelResponse, "label");
        j.c(str, "taskCode");
        j.c(str2, "orderSource");
        this.f12068a = labelResponse;
        this.f12069b = str;
        this.f12070c = i;
        this.f12071d = str2;
    }

    public final ArrayList<String> a() {
        String paymentMethod;
        StringBuilder sb = new StringBuilder();
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.a("750", "576"));
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.b(0, 12, 574, 681, "1"));
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.b());
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.a("4", "0.1", 0, 22, "TANDA TERIMA"));
        MaaSnbcPrinterTemplateUtil maaSnbcPrinterTemplateUtil = MaaSnbcPrinterTemplateUtil.f12067a;
        String str = this.f12071d;
        Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
        String upperCase = str.toUpperCase();
        j.b(upperCase, "(this as java.lang.String).toUpperCase()");
        sb.append(maaSnbcPrinterTemplateUtil.a("55", "0", 0, 67, upperCase));
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.c());
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.a("55", "0", 440, 67, new SimpleDateFormat("dd-MM-yyyy hh:mm").format(new Date())));
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.a("55", "0", 30, 67, BuildConfig.FLAVOR));
        MaaSnbcPrinterTemplateUtil maaSnbcPrinterTemplateUtil2 = MaaSnbcPrinterTemplateUtil.f12067a;
        String waybill = this.f12068a.getWaybill();
        Objects.requireNonNull(waybill, "null cannot be cast to non-null type kotlin.CharSequence");
        sb.append(maaSnbcPrinterTemplateUtil2.a("128", "2", "2", "80", 28, 92, n.b((CharSequence) waybill).toString()));
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.a("4", "1.5", 438, R.styleable.AppCompatTheme_textAppearanceSmallPopupMenu, this.f12068a.getProductCode()));
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.c());
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.a("24", "0", 20, 187, "Nomor Resi: " + this.f12068a.getWaybill()));
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.a(0, 221, 574, 221, "1"));
        MaaSnbcPrinterTemplateUtil maaSnbcPrinterTemplateUtil3 = MaaSnbcPrinterTemplateUtil.f12067a;
        String string = CommonLib.f16471b.a().getString(b.l.bi, this.f12068a.getRecipientInfo().getName());
        j.a((Object) string, "CommonLib.mContext.getSt…fo.name\n                )");
        sb.append(maaSnbcPrinterTemplateUtil3.a("24", "0", 10, 224, n.e(string, 30)));
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.a("24", "0", 360, 224, s.a(StringUtils.f16651a.e(this.f12068a.getRecipientInfo().getPhone()))));
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.a(0, 253, 574, 253, "1"));
        MaaSnbcPrinterTemplateUtil maaSnbcPrinterTemplateUtil4 = MaaSnbcPrinterTemplateUtil.f12067a;
        String string2 = CommonLib.f16471b.a().getString(b.l.bm, this.f12068a.getShipperInfo().getName());
        j.a((Object) string2, "CommonLib.mContext.getSt…fo.name\n                )");
        sb.append(maaSnbcPrinterTemplateUtil4.a("24", "0", 10, 263, n.e(string2, 30)));
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.a("24", "0", 360, 263, StringUtils.f16651a.e(this.f12068a.getShipperInfo().getPhone())));
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.a(0, 293, 574, 293, "1"));
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.a("7", "0", 10, 301, "Ongkir             :" + StringUtils.a(StringUtils.f16651a, Double.valueOf(this.f12068a.getDeliveryPrice()), 0.0d, false, 3, null) + " IDR"));
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.a("7", "0", 10, 325, "Insurance          :" + StringUtils.a(StringUtils.f16651a, this.f12068a.getInsurancePrice(), 0.0d, false, 3, null) + " IDR"));
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.a("7", "0", 10, 349, "Packaging          :" + this.f12068a.getPackingPrice() + ",00 IDR"));
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.a("7", "0", 10, 373, "Harga Total"));
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.a("0", "0", 140, 373, "(*)"));
        MaaSnbcPrinterTemplateUtil maaSnbcPrinterTemplateUtil5 = MaaSnbcPrinterTemplateUtil.f12067a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(':');
        MaaPayment payment = this.f12068a.getPayment();
        sb2.append(payment != null ? Double.valueOf(payment.getTotalPrice()) : Integer.valueOf(this.f12070c));
        sb2.append(",00 IDR");
        sb.append(maaSnbcPrinterTemplateUtil5.a("7", "0", 239, 373, sb2.toString()));
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.a("7", "0", 10, 397, "Berat Sebenarnya   :" + StringUtils.f16651a.a(Double.valueOf(this.f12068a.getParcelTotalWeight())) + " kg"));
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.a("7", "0", 10, 421, "Dimensi Sebenarnya :" + b()));
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.a(0, 449, 574, 449, "1"));
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.a("7", "0", 10, 451, "Item Value         :" + StringUtils.a(StringUtils.f16651a, this.f12068a.getItemValue(), 0.0d, false, 3, null) + " IDR"));
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.a(0, 481, 574, 481, "1"));
        MaaSnbcPrinterTemplateUtil maaSnbcPrinterTemplateUtil6 = MaaSnbcPrinterTemplateUtil.f12067a;
        StringBuilder sb3 = new StringBuilder();
        sb3.append("Payment Method     :");
        MaaPayment payment2 = this.f12068a.getPayment();
        if (payment2 == null || (paymentMethod = payment2.getPaymentMethod()) == null) {
            paymentMethod = "-";
        }
        sb3.append(paymentMethod);
        sb.append(maaSnbcPrinterTemplateUtil6.a("7", "0", 10, 481, sb3.toString()));
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.a(0, 511, 574, 511, "1"));
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.a("24", "0", 8, 517, "JENIS: " + this.f12068a.getItems().get(0).getItemName()));
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.a(0, 548, 574, 548, "1"));
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.a("24", "0", 8, 552, "JUMLAH: " + this.f12068a.getItems().size()));
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.a(0, 583, 574, 583, "1"));
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.a("24", "0", 8, 583, c()));
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.a(0, 613, 574, 613, "1"));
        String itemDesc = this.f12068a.getItems().get(0).getItemDesc();
        if (itemDesc == null) {
            itemDesc = BuildConfig.FLAVOR;
        }
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.a("24", "0", 8, 617, "KETERANGAN: " + itemDesc));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.a("0", "0", 8, 643, "*"));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.a("7", "0", 18, 647, "Harga sudah termasuk PPN"));
        sb.append(MaaSnbcPrinterTemplateUtil.f12067a.a());
        String string3 = sb.toString();
        j.a((Object) string3, "sb.toString()");
        return new ArrayList<>(n.f(string3));
    }

    private final String b() {
        Double length = this.f12068a.getItems().get(0).getLength();
        double d2 = 0;
        if ((length != null ? length.doubleValue() : 0.0d) > d2) {
            Double width = this.f12068a.getItems().get(0).getWidth();
            if ((width != null ? width.doubleValue() : 0.0d) > d2) {
                Double height = this.f12068a.getItems().get(0).getHeight();
                if ((height != null ? height.doubleValue() : 0.0d) > d2) {
                    String string = CommonLib.f16471b.a().getString(b.l.aL, String.valueOf(this.f12068a.getItems().get(0).getLength()), String.valueOf(this.f12068a.getItems().get(0).getWidth()), String.valueOf(this.f12068a.getItems().get(0).getHeight()));
                    j.a((Object) string, "CommonLib.mContext.getSt….toString()\n            )");
                    return string;
                }
            }
        }
        return BuildConfig.FLAVOR;
    }

    private final String c() {
        MaaUser maaUserA = MaaUserRepository.f16690a.a().a().a();
        if (maaUserA == null) {
            j.a();
        }
        return "MAA ID: " + maaUserA.getUserId();
    }
}
