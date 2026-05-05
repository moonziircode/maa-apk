package id.anteraja.maa.agent.model.request;

import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lid/anteraja/maa/agent/model/request/GetDataOrderReq;", BuildConfig.FLAVOR, "waybillNo", BuildConfig.FLAVOR, "(Ljava/lang/String;)V", "getWaybillNo", "()Ljava/lang/String;", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class GetDataOrderReq {
    private final String waybillNo;

    public GetDataOrderReq(String str) {
        j.c(str, "waybillNo");
        this.waybillNo = str;
    }

    public final String getWaybillNo() {
        return this.waybillNo;
    }
}
