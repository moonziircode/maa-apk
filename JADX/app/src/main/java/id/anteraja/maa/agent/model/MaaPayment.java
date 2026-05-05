package id.anteraja.maa.agent.model;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b%\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u0005¢\u0006\u0002\u0010\u000fR\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\t\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u001e\u0010\u000b\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0017\"\u0004\b\u001b\u0010\u0019R\u001e\u0010\u0007\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0011\"\u0004\b\u001d\u0010\u0013R\u001e\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0017\"\u0004\b\u001f\u0010\u0019R\u001e\u0010\b\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0011\"\u0004\b!\u0010\u0013R\u001e\u0010\f\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0011\"\u0004\b#\u0010\u0013R\u001e\u0010\n\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0017\"\u0004\b%\u0010\u0019R\u001e\u0010\r\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0011\"\u0004\b'\u0010\u0013R\u001e\u0010\u000e\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0011\"\u0004\b)\u0010\u0013¨\u0006*"}, d2 = {"Lid/anteraja/maa/agent/model/MaaPayment;", "Ljava/io/Serializable;", "paymentMethod", BuildConfig.FLAVOR, "basePrice", BuildConfig.FLAVOR, "promoCode", "promoAmount", "totalPrice", "cashPaid", "transactionNo", "invoiceNo", "transactionAmount", "transactionPromoAmount", "transactionTotalAmount", "(Ljava/lang/String;DLjava/lang/String;DDDLjava/lang/String;Ljava/lang/String;DDD)V", "getBasePrice", "()D", "setBasePrice", "(D)V", "getCashPaid", "setCashPaid", "getInvoiceNo", "()Ljava/lang/String;", "setInvoiceNo", "(Ljava/lang/String;)V", "getPaymentMethod", "setPaymentMethod", "getPromoAmount", "setPromoAmount", "getPromoCode", "setPromoCode", "getTotalPrice", "setTotalPrice", "getTransactionAmount", "setTransactionAmount", "getTransactionNo", "setTransactionNo", "getTransactionPromoAmount", "setTransactionPromoAmount", "getTransactionTotalAmount", "setTransactionTotalAmount", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaPayment implements Serializable {

    @c(a = "base_price")
    private double basePrice;

    @c(a = "cash_paid")
    private double cashPaid;

    @c(a = "invoice_no")
    private String invoiceNo;

    @c(a = "payment_method")
    private String paymentMethod;

    @c(a = "promo_amount")
    private double promoAmount;

    @c(a = "promoCode")
    private String promoCode;

    @c(a = "total_price")
    private double totalPrice;

    @c(a = "transaction_amount")
    private double transactionAmount;

    @c(a = "transactionNo")
    private String transactionNo;

    @c(a = "transaction_promo_amount")
    private double transactionPromoAmount;

    @c(a = "transaction_total_amount")
    private double transactionTotalAmount;

    public MaaPayment(String str, double d2, String str2, double d3, double d4, double d5, String str3, String str4, double d6, double d7, double d8) {
        j.c(str, "paymentMethod");
        j.c(str2, "promoCode");
        j.c(str3, "transactionNo");
        j.c(str4, "invoiceNo");
        this.paymentMethod = str;
        this.basePrice = d2;
        this.promoCode = str2;
        this.promoAmount = d3;
        this.totalPrice = d4;
        this.cashPaid = d5;
        this.transactionNo = str3;
        this.invoiceNo = str4;
        this.transactionAmount = d6;
        this.transactionPromoAmount = d7;
        this.transactionTotalAmount = d8;
    }

    public final String getPaymentMethod() {
        return this.paymentMethod;
    }

    public final void setPaymentMethod(String str) {
        j.c(str, "<set-?>");
        this.paymentMethod = str;
    }

    public final double getBasePrice() {
        return this.basePrice;
    }

    public final void setBasePrice(double d2) {
        this.basePrice = d2;
    }

    public final String getPromoCode() {
        return this.promoCode;
    }

    public final void setPromoCode(String str) {
        j.c(str, "<set-?>");
        this.promoCode = str;
    }

    public final double getPromoAmount() {
        return this.promoAmount;
    }

    public final void setPromoAmount(double d2) {
        this.promoAmount = d2;
    }

    public final double getTotalPrice() {
        return this.totalPrice;
    }

    public final void setTotalPrice(double d2) {
        this.totalPrice = d2;
    }

    public final double getCashPaid() {
        return this.cashPaid;
    }

    public final void setCashPaid(double d2) {
        this.cashPaid = d2;
    }

    public final String getTransactionNo() {
        return this.transactionNo;
    }

    public final void setTransactionNo(String str) {
        j.c(str, "<set-?>");
        this.transactionNo = str;
    }

    public final String getInvoiceNo() {
        return this.invoiceNo;
    }

    public final void setInvoiceNo(String str) {
        j.c(str, "<set-?>");
        this.invoiceNo = str;
    }

    public final double getTransactionAmount() {
        return this.transactionAmount;
    }

    public final void setTransactionAmount(double d2) {
        this.transactionAmount = d2;
    }

    public final double getTransactionPromoAmount() {
        return this.transactionPromoAmount;
    }

    public final void setTransactionPromoAmount(double d2) {
        this.transactionPromoAmount = d2;
    }

    public final double getTransactionTotalAmount() {
        return this.transactionTotalAmount;
    }

    public final void setTransactionTotalAmount(double d2) {
        this.transactionTotalAmount = d2;
    }
}
