package id.anteraja.maa.agent.model.request;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lid/anteraja/maa/agent/model/request/CashOpInfo;", BuildConfig.FLAVOR, "cashId", BuildConfig.FLAVOR, "(Ljava/lang/String;)V", "getCashId", "()Ljava/lang/String;", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class CashOpInfo {

    @c(a = "detail_cash_id")
    private final String cashId;

    public CashOpInfo(String str) {
        j.c(str, "cashId");
        this.cashId = str;
    }

    public final String getCashId() {
        return this.cashId;
    }
}
