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

/* JADX INFO: renamed from: id.anteraja.maa.agent.e.a.g, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0002\u0010\tJ\b\u0010\u0011\u001a\u00020\u0005H\u0002J\b\u0010\u0012\u001a\u00020\u0005H\u0002J\u000e\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0015J\u0018\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0017j\b\u0012\u0004\u0012\u00020\u0005`\u0018H\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0019"}, d2 = {"Lid/anteraja/maa/agent/printer/utils/MaaZenpertResiPrinterTemplateRevamp;", BuildConfig.FLAVOR, "label", "Lid/anteraja/maa/agent/model/LabelResponse;", "taskCode", BuildConfig.FLAVOR, "totalBill", BuildConfig.FLAVOR, "orderSource", "(Lid/anteraja/maa/agent/model/LabelResponse;Ljava/lang/String;ILjava/lang/String;)V", "getLabel", "()Lid/anteraja/maa/agent/model/LabelResponse;", "getOrderSource", "()Ljava/lang/String;", "getTaskCode", "getTotalBill", "()I", "getDimension", "getNia", "gramsToKgFormatted", "grams", BuildConfig.FLAVOR, "setData", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaZenpertResiPrinterTemplateRevamp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LabelResponse f12080a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f12081b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f12082c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f12083d;

    public MaaZenpertResiPrinterTemplateRevamp(LabelResponse labelResponse, String str, int i, String str2) {
        j.c(labelResponse, "label");
        j.c(str, "taskCode");
        j.c(str2, "orderSource");
        this.f12080a = labelResponse;
        this.f12081b = str;
        this.f12082c = i;
        this.f12083d = str2;
    }

    public final ArrayList<String> a() {
        String paymentMethod;
        StringBuilder sb = new StringBuilder();
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.a("751", "591"));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.a(12, 75, 583, 736, "2"));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.b());
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.a("4", "0.1", 0, 75, "TANDA TERIMA"));
        String clientName = j.a((Object) this.f12080a.getOrderSource(), (Object) "CORE") ? this.f12080a.getClientName() : this.f12080a.getOrderSource();
        MaaZenpertPrinterTemplateUtil maaZenpertPrinterTemplateUtil = MaaZenpertPrinterTemplateUtil.f12079a;
        Objects.requireNonNull(clientName, "null cannot be cast to non-null type java.lang.String");
        String upperCase = clientName.toUpperCase();
        j.b(upperCase, "(this as java.lang.String).toUpperCase()");
        sb.append(maaZenpertPrinterTemplateUtil.a("0", "0", 0, R.styleable.AppCompatTheme_windowMinWidthMinor, upperCase));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.c());
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.a("0", "0", 440, R.styleable.AppCompatTheme_windowMinWidthMinor, new SimpleDateFormat("dd-MM-yyyy hh:mm").format(new Date())));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.a("4", "1", 30, 67, BuildConfig.FLAVOR));
        MaaZenpertPrinterTemplateUtil maaZenpertPrinterTemplateUtil2 = MaaZenpertPrinterTemplateUtil.f12079a;
        String waybill = this.f12080a.getWaybill();
        Objects.requireNonNull(waybill, "null cannot be cast to non-null type kotlin.CharSequence");
        sb.append(maaZenpertPrinterTemplateUtil2.a("B", "128", "2", "2", "80", 28, 135, n.b((CharSequence) waybill).toString()));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.a("4", "1.5", 438, 150, this.f12080a.getProductCode()));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.c());
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.a("7", "0", 20, 235, "Nomor Resi: " + this.f12080a.getWaybill()));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.b(0, 260, 574, 260, "1"));
        MaaZenpertPrinterTemplateUtil maaZenpertPrinterTemplateUtil3 = MaaZenpertPrinterTemplateUtil.f12079a;
        String string = CommonLib.f16471b.a().getString(b.l.bi, this.f12080a.getRecipientInfo().getName());
        j.a((Object) string, "CommonLib.mContext.getSt…fo.name\n                )");
        sb.append(maaZenpertPrinterTemplateUtil3.a("7", "0", 20, 265, n.e(string, 30)));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.a("7", "0", 370, 265, s.a(StringUtils.f16651a.e(this.f12080a.getRecipientInfo().getPhone()))));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.b(0, 290, 574, 290, "1"));
        MaaZenpertPrinterTemplateUtil maaZenpertPrinterTemplateUtil4 = MaaZenpertPrinterTemplateUtil.f12079a;
        String string2 = CommonLib.f16471b.a().getString(b.l.bm, this.f12080a.getShipperInfo().getName());
        j.a((Object) string2, "CommonLib.mContext.getSt…fo.name\n                )");
        sb.append(maaZenpertPrinterTemplateUtil4.a("7", "0", 20, 295, n.e(string2, 30)));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.a("7", "0", 370, 295, StringUtils.f16651a.e(this.f12080a.getShipperInfo().getPhone())));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.b(0, 320, 574, 320, "1"));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.a("7", "0", 20, 325, "Ongkir             :" + StringUtils.a(StringUtils.f16651a, Double.valueOf(this.f12080a.getDeliveryPrice()), 0.0d, false, 3, null) + " IDR"));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.a("7", "0", 20, 350, "Insurance          :" + StringUtils.a(StringUtils.f16651a, this.f12080a.getInsurancePrice(), 0.0d, false, 3, null) + " IDR"));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.a("7", "0", 20, 375, "Packaging          :" + StringUtils.a(StringUtils.f16651a, this.f12080a.getPackingPrice(), 0.0d, false, 3, null) + " IDR"));
        MaaZenpertPrinterTemplateUtil maaZenpertPrinterTemplateUtil5 = MaaZenpertPrinterTemplateUtil.f12079a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Harga Total(*)     :");
        MaaPayment payment = this.f12080a.getPayment();
        sb2.append(payment != null ? Double.valueOf(payment.getTotalPrice()) : Integer.valueOf(this.f12082c));
        sb2.append(",00 IDR");
        sb.append(maaZenpertPrinterTemplateUtil5.a("7", "0", 20, 400, sb2.toString()));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.a("7", "0", 20, 425, "Berat Sebenarnya   :" + StringUtils.f16651a.a(Double.valueOf(this.f12080a.getParcelTotalWeight())) + " kg"));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.a("7", "0", 20, 450, "Dimensi Sebenarnya :" + b()));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.b(0, 475, 574, 475, "1"));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.a("7", "0", 20, 485, "Item Value         :" + StringUtils.a(StringUtils.f16651a, this.f12080a.getItemValue(), 0.0d, false, 3, null) + " IDR"));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.b(0, 510, 574, 510, "1"));
        MaaZenpertPrinterTemplateUtil maaZenpertPrinterTemplateUtil6 = MaaZenpertPrinterTemplateUtil.f12079a;
        StringBuilder sb3 = new StringBuilder();
        sb3.append("Payment Method     :");
        MaaPayment payment2 = this.f12080a.getPayment();
        if (payment2 == null || (paymentMethod = payment2.getPaymentMethod()) == null) {
            paymentMethod = "-";
        }
        sb3.append(paymentMethod);
        sb.append(maaZenpertPrinterTemplateUtil6.a("7", "0", 20, 520, sb3.toString()));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.b(0, 545, 574, 545, "1"));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.a("7", "0", 20, 555, "JENIS: " + this.f12080a.getItems().get(0).getItemName()));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.b(0, 580, 574, 580, "1"));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.a("7", "0", 20, 590, "JUMLAH: " + this.f12080a.getItems().size()));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.b(0, 615, 574, 615, "1"));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.a("7", "0", 20, 625, c()));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.b(0, 650, 574, 650, "1"));
        String itemDesc = this.f12080a.getItems().get(0).getItemDesc();
        if (itemDesc == null) {
            itemDesc = BuildConfig.FLAVOR;
        }
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.a("7", "0", 20, 660, "KETERANGAN: " + itemDesc));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.a("7", "0", 20, 683, "*Harga sudah termasuk PPN"));
        sb.append(MaaZenpertPrinterTemplateUtil.f12079a.a());
        String string3 = sb.toString();
        j.a((Object) string3, "sb.toString()");
        return new ArrayList<>(n.f(string3));
    }

    private final String b() {
        Double length = this.f12080a.getItems().get(0).getLength();
        double d2 = 0;
        if ((length != null ? length.doubleValue() : 0.0d) > d2) {
            Double width = this.f12080a.getItems().get(0).getWidth();
            if ((width != null ? width.doubleValue() : 0.0d) > d2) {
                Double height = this.f12080a.getItems().get(0).getHeight();
                if ((height != null ? height.doubleValue() : 0.0d) > d2) {
                    String string = CommonLib.f16471b.a().getString(b.l.aL, String.valueOf(this.f12080a.getItems().get(0).getLength()), String.valueOf(this.f12080a.getItems().get(0).getWidth()), String.valueOf(this.f12080a.getItems().get(0).getHeight()));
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
