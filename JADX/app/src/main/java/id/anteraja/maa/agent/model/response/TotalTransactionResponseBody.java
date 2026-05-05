package id.anteraja.maa.agent.model.response;

import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lid/anteraja/maa/agent/model/response/TotalTransactionResponseBody;", "Ljava/io/Serializable;", "status", BuildConfig.FLAVOR, "info", BuildConfig.FLAVOR, "content", "Lid/anteraja/maa/agent/model/response/TransactionInfo;", "(ILjava/lang/String;Lid/anteraja/maa/agent/model/response/TransactionInfo;)V", "getContent", "()Lid/anteraja/maa/agent/model/response/TransactionInfo;", "getInfo", "()Ljava/lang/String;", "getStatus", "()I", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class TotalTransactionResponseBody implements Serializable {
    private final TransactionInfo content;
    private final String info;
    private final int status;

    public TotalTransactionResponseBody(int i, String str, TransactionInfo transactionInfo) {
        j.c(str, "info");
        j.c(transactionInfo, "content");
        this.status = i;
        this.info = str;
        this.content = transactionInfo;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getInfo() {
        return this.info;
    }

    public final TransactionInfo getContent() {
        return this.content;
    }
}
