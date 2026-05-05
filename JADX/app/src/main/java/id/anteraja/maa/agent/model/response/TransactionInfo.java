package id.anteraja.maa.agent.model.response;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lid/anteraja/maa/agent/model/response/TransactionInfo;", "Ljava/io/Serializable;", "message", BuildConfig.FLAVOR, "total", BuildConfig.FLAVOR, "date", "tfCode", "(Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;)V", "getDate", "()Ljava/lang/String;", "getMessage", "getTfCode", "getTotal", "()D", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class TransactionInfo implements Serializable {

    @c(a = "transaction_date")
    private final String date;
    private final String message;

    @c(a = "transfer_code")
    private final String tfCode;

    @c(a = "total_transaction")
    private final double total;

    public TransactionInfo(String str, double d2, String str2, String str3) {
        j.c(str2, "date");
        j.c(str3, "tfCode");
        this.message = str;
        this.total = d2;
        this.date = str2;
        this.tfCode = str3;
    }

    public /* synthetic */ TransactionInfo(String str, double d2, String str2, String str3, int i, g gVar) {
        this((i & 1) != 0 ? (String) null : str, d2, str2, str3);
    }

    public final String getMessage() {
        return this.message;
    }

    public final double getTotal() {
        return this.total;
    }

    public final String getDate() {
        return this.date;
    }

    public final String getTfCode() {
        return this.tfCode;
    }
}
