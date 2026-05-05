package id.anteraja.maa.agent.model.response;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\r\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007R\u001e\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000b¨\u0006\u0012"}, d2 = {"Lid/anteraja/maa/agent/model/response/PaymentResp;", BuildConfig.FLAVOR, "transactionNumber", BuildConfig.FLAVOR, "totalPayment", BuildConfig.FLAVOR, "paymentUrl", "(Ljava/lang/String;DLjava/lang/String;)V", "getPaymentUrl", "()Ljava/lang/String;", "setPaymentUrl", "(Ljava/lang/String;)V", "getTotalPayment", "()D", "setTotalPayment", "(D)V", "getTransactionNumber", "setTransactionNumber", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class PaymentResp {

    @c(a = "payment_url")
    private String paymentUrl;

    @c(a = "total_payment")
    private double totalPayment;

    @c(a = "transaction_number")
    private String transactionNumber;

    public PaymentResp(String str, double d2, String str2) {
        j.c(str, "transactionNumber");
        j.c(str2, "paymentUrl");
        this.transactionNumber = str;
        this.totalPayment = d2;
        this.paymentUrl = str2;
    }

    public final String getTransactionNumber() {
        return this.transactionNumber;
    }

    public final void setTransactionNumber(String str) {
        j.c(str, "<set-?>");
        this.transactionNumber = str;
    }

    public final double getTotalPayment() {
        return this.totalPayment;
    }

    public final void setTotalPayment(double d2) {
        this.totalPayment = d2;
    }

    public final String getPaymentUrl() {
        return this.paymentUrl;
    }

    public final void setPaymentUrl(String str) {
        j.c(str, "<set-?>");
        this.paymentUrl = str;
    }
}
