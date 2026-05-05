package id.anteraja.maa.agent.model.request;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\u0018\u00002\u00020\u0001BW\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\rR\u001a\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R!\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lid/anteraja/maa/agent/model/request/MaaPaymentRequestBody;", BuildConfig.FLAVOR, "promoCode", BuildConfig.FLAVOR, "task", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/request/TaskDetail;", "Lkotlin/collections/ArrayList;", "cashReceived", BuildConfig.FLAVOR, "cashReceivedBy", "paymentCode", "shipperPhoneNumber", "(Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCashReceived", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCashReceivedBy", "()Ljava/lang/String;", "getPaymentCode", "getPromoCode", "getShipperPhoneNumber", "getTask", "()Ljava/util/ArrayList;", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaPaymentRequestBody {

    @c(a = "cash_received")
    private final Integer cashReceived;

    @c(a = "cash_received_by")
    private final String cashReceivedBy;

    @c(a = "payment_code")
    private final String paymentCode;

    @c(a = "promo_code")
    private final String promoCode;

    @c(a = "payment_phone")
    private final String shipperPhoneNumber;
    private final ArrayList<TaskDetail> task;

    public MaaPaymentRequestBody(String str, ArrayList<TaskDetail> arrayList, Integer num, String str2, String str3, String str4) {
        j.c(arrayList, "task");
        this.promoCode = str;
        this.task = arrayList;
        this.cashReceived = num;
        this.cashReceivedBy = str2;
        this.paymentCode = str3;
        this.shipperPhoneNumber = str4;
    }

    public final String getPromoCode() {
        return this.promoCode;
    }

    public final ArrayList<TaskDetail> getTask() {
        return this.task;
    }

    public /* synthetic */ MaaPaymentRequestBody(String str, ArrayList arrayList, Integer num, String str2, String str3, String str4, int i, g gVar) {
        this(str, arrayList, (i & 4) != 0 ? (Integer) null : num, (i & 8) != 0 ? (String) null : str2, (i & 16) != 0 ? (String) null : str3, (i & 32) != 0 ? (String) null : str4);
    }

    public final Integer getCashReceived() {
        return this.cashReceived;
    }

    public final String getCashReceivedBy() {
        return this.cashReceivedBy;
    }

    public final String getPaymentCode() {
        return this.paymentCode;
    }

    public final String getShipperPhoneNumber() {
        return this.shipperPhoneNumber;
    }
}
