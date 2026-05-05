package id.anteraja.maa.agent.model.response;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\"\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00030\bj\b\u0012\u0004\u0012\u00020\u0003`\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003¢\u0006\u0002\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\u001e\u0010\r\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001e\u0010\f\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0018\"\u0004\b\u001c\u0010\u001aR\u001e\u0010\u000e\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0018\"\u0004\b\u001e\u0010\u001aR\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0018\"\u0004\b \u0010\u001aR\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0018\"\u0004\b\"\u0010\u001aR\u001e\u0010\u000f\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0018\"\u0004\b$\u0010\u001aR\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0018\"\u0004\b&\u0010\u001aR*\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00030\bj\b\u0012\u0004\u0012\u00020\u0003`\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lid/anteraja/maa/agent/model/response/MaaCashflowDetails;", "Ljava/io/Serializable;", "historyNo", BuildConfig.FLAVOR, "amount", BuildConfig.FLAVOR, "amountReceived", "waybill", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "pic", "url", "bankTransferNo", "bankTransferName", "cashHistoryType", "transTimeStamp", "(Ljava/lang/String;DDLjava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAmount", "()D", "setAmount", "(D)V", "getAmountReceived", "setAmountReceived", "getBankTransferName", "()Ljava/lang/String;", "setBankTransferName", "(Ljava/lang/String;)V", "getBankTransferNo", "setBankTransferNo", "getCashHistoryType", "setCashHistoryType", "getHistoryNo", "setHistoryNo", "getPic", "setPic", "getTransTimeStamp", "setTransTimeStamp", "getUrl", "setUrl", "getWaybill", "()Ljava/util/ArrayList;", "setWaybill", "(Ljava/util/ArrayList;)V", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaCashflowDetails implements Serializable {
    private double amount;

    @c(a = "amount_received")
    private double amountReceived;

    @c(a = "bank_transfer_name")
    private String bankTransferName;

    @c(a = "bank_transfer_no")
    private String bankTransferNo;

    @c(a = "cash_history_type")
    private String cashHistoryType;

    @c(a = "cash_history_no")
    private String historyNo;
    private String pic;

    @c(a = "transaction_timestamp")
    private String transTimeStamp;
    private String url;
    private ArrayList<String> waybill;

    public MaaCashflowDetails(String str, double d2, double d3, ArrayList<String> arrayList, String str2, String str3, String str4, String str5, String str6, String str7) {
        j.c(str, "historyNo");
        j.c(arrayList, "waybill");
        j.c(str2, "pic");
        j.c(str3, "url");
        j.c(str4, "bankTransferNo");
        j.c(str5, "bankTransferName");
        j.c(str6, "cashHistoryType");
        j.c(str7, "transTimeStamp");
        this.historyNo = str;
        this.amount = d2;
        this.amountReceived = d3;
        this.waybill = arrayList;
        this.pic = str2;
        this.url = str3;
        this.bankTransferNo = str4;
        this.bankTransferName = str5;
        this.cashHistoryType = str6;
        this.transTimeStamp = str7;
    }

    public final String getHistoryNo() {
        return this.historyNo;
    }

    public final void setHistoryNo(String str) {
        j.c(str, "<set-?>");
        this.historyNo = str;
    }

    public final double getAmount() {
        return this.amount;
    }

    public final void setAmount(double d2) {
        this.amount = d2;
    }

    public final double getAmountReceived() {
        return this.amountReceived;
    }

    public final void setAmountReceived(double d2) {
        this.amountReceived = d2;
    }

    public final ArrayList<String> getWaybill() {
        return this.waybill;
    }

    public final void setWaybill(ArrayList<String> arrayList) {
        j.c(arrayList, "<set-?>");
        this.waybill = arrayList;
    }

    public final String getPic() {
        return this.pic;
    }

    public final void setPic(String str) {
        j.c(str, "<set-?>");
        this.pic = str;
    }

    public final String getUrl() {
        return this.url;
    }

    public final void setUrl(String str) {
        j.c(str, "<set-?>");
        this.url = str;
    }

    public final String getBankTransferNo() {
        return this.bankTransferNo;
    }

    public final void setBankTransferNo(String str) {
        j.c(str, "<set-?>");
        this.bankTransferNo = str;
    }

    public final String getBankTransferName() {
        return this.bankTransferName;
    }

    public final void setBankTransferName(String str) {
        j.c(str, "<set-?>");
        this.bankTransferName = str;
    }

    public final String getCashHistoryType() {
        return this.cashHistoryType;
    }

    public final void setCashHistoryType(String str) {
        j.c(str, "<set-?>");
        this.cashHistoryType = str;
    }

    public final String getTransTimeStamp() {
        return this.transTimeStamp;
    }

    public final void setTransTimeStamp(String str) {
        j.c(str, "<set-?>");
        this.transTimeStamp = str;
    }
}
