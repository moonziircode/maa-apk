package id.anteraja.maa.agent.model.request;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lid/anteraja/maa/agent/model/request/MaaTransferProofReqBody;", BuildConfig.FLAVOR, "url", BuildConfig.FLAVOR, "cashHistoryNo", "(Ljava/lang/String;Ljava/lang/String;)V", "getCashHistoryNo", "()Ljava/lang/String;", "setCashHistoryNo", "(Ljava/lang/String;)V", "getUrl", "setUrl", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaTransferProofReqBody {

    @c(a = "cash_history_no")
    private String cashHistoryNo;
    private String url;

    public MaaTransferProofReqBody(String str, String str2) {
        j.c(str, "url");
        j.c(str2, "cashHistoryNo");
        this.url = str;
        this.cashHistoryNo = str2;
    }

    public final String getUrl() {
        return this.url;
    }

    public final void setUrl(String str) {
        j.c(str, "<set-?>");
        this.url = str;
    }

    public final String getCashHistoryNo() {
        return this.cashHistoryNo;
    }

    public final void setCashHistoryNo(String str) {
        j.c(str, "<set-?>");
        this.cashHistoryNo = str;
    }
}
